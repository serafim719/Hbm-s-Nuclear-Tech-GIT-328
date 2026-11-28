package com.hbm.tileentity.machine;

import java.util.HashMap;
import java.util.List;

import com.hbm.blocks.ModBlocks;
import com.hbm.dim.trait.CBT_Atmosphere;
import com.hbm.handler.atmosphere.ChunkAtmosphereManager;
import com.hbm.interfaces.IControlReceiver;
import com.hbm.inventory.UpgradeManagerNT;
import com.hbm.inventory.container.ContainerVacuumCircuit;
import com.hbm.inventory.fluid.Fluids;
import com.hbm.inventory.fluid.tank.FluidTank;
import com.hbm.inventory.gui.GUIVacuumCircuit;
import com.hbm.inventory.recipes.loader.GenericRecipe;
import com.hbm.items.ModItems;
import com.hbm.items.machine.ItemMachineUpgrade;
import com.hbm.items.machine.ItemMachineUpgrade.UpgradeType;
import com.hbm.lib.Library;
import com.hbm.module.machine.ModuleMachineVacuumCircuit;
import com.hbm.module.portmanager.ModulePortManFluidAdaptive;
import com.hbm.module.portmanager.ModulePortManPower;
import com.hbm.packet.PacketDispatcher;
import com.hbm.packet.toclient.AuxParticlePacketNT;
import com.hbm.tileentity.IGUIProvider;
import com.hbm.tileentity.IUpgradeInfoProvider;
import com.hbm.tileentity.TileEntityMachineBase;
import com.hbm.tileentity.TilePort.PortDef;
import com.hbm.util.i18n.I18nUtil;

import api.hbm.energymk2.IEnergyReceiverMK2;
import api.hbm.fluidmk2.IFluidStandardReceiverMK2;
import cpw.mods.fml.common.network.NetworkRegistry.TargetPoint;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class TileEntityMachineVacuumCircuit extends TileEntityMachineBase implements IEnergyReceiverMK2, IFluidStandardReceiverMK2, IControlReceiver, IGUIProvider, IUpgradeInfoProvider {

	public long power;
	public long maxPower = 2_000;

	public FluidTank[] inputTanks;
	public ModuleMachineVacuumCircuit circuitModule;
	public ItemStack display;

	public boolean canOperate = true;

	public UpgradeManagerNT upgradeManager = new UpgradeManagerNT();

	protected ModulePortManPower modulePowerPorts;
	protected ModulePortManFluidAdaptive moduleFluidPorts;

	public TileEntityMachineVacuumCircuit() {
		super(22);

		this.inputTanks = new FluidTank[3];
		for(int i = 0; i < 3; i++) this.inputTanks[i] = new FluidTank(Fluids.NONE, 8_000);

		this.circuitModule = new ModuleMachineVacuumCircuit(0, this, slots)
				.itemInput(4)
				.itemOutput(13)
				.fluidInput(inputTanks[0], inputTanks[1], inputTanks[2]);

		modulePowerPorts = new ModulePortManPower(this);
		moduleFluidPorts = new ModulePortManFluidAdaptive(this).setInputTanks(inputTanks);
	}


	@Override
	public String getName() {
		return "container.machineVacuumCircuit";
	}

	@Override
	public void setInventorySlotContents(int i, ItemStack stack) {
		super.setInventorySlotContents(i, stack);

		if(stack != null && stack.getItem() instanceof ItemMachineUpgrade && i >= 2 && i <= 3) {
			worldObj.playSoundEffect(xCoord + 0.5, yCoord + 0.5, zCoord + 0.5, "hbm:item.upgradePlug", 1.0F, 1.0F);
		}
	}

	@Override
	public void updateEntity() {

		if(!worldObj.isRemote) {
			modulePowerPorts.update(getPorts());
			moduleFluidPorts.update(getPorts());

			CBT_Atmosphere atmosphere = ChunkAtmosphereManager.proxy.getAtmosphere(worldObj, xCoord, yCoord, zCoord);
			canOperate = atmosphere == null || atmosphere.getPressure() <= 0.001;

			this.power = Library.chargeTEFromItems(slots, 0, this.getPower(), this.getMaxPower());

			upgradeManager.checkSlots(this, slots, 2, 3);
			int redLevel = upgradeManager.getLevel(UpgradeType.SPEED);
			int blueLevel = upgradeManager.getLevel(UpgradeType.POWER);

			double speed = 1D / (1D - redLevel / 6D + blueLevel / 3D);
			double pow = 1D + redLevel - blueLevel / 6D;

			circuitModule.update(speed, pow, canOperate, slots[1]);
			if(circuitModule.markDirty) this.markDirty();

			GenericRecipe recipe = circuitModule.getRecipe();
			this.maxPower = Math.max(recipe != null ? recipe.power * 20 : 2_000, power);

			if(circuitModule.didProcess && worldObj.getTotalWorldTime() % 20 == 0) {
				ForgeDirection dir = ForgeDirection.getOrientation(this.getBlockMetadata() - 10);
				ForgeDirection rot = dir.getRotation(ForgeDirection.UP);
				NBTTagCompound dPart = new NBTTagCompound();
				dPart.setString("type", "tau");
				dPart.setByte("count", (byte) 3);
				PacketDispatcher.wrapper.sendToAllAround(new AuxParticlePacketNT(dPart, xCoord + 0.5 + dir.offsetX * 0.625 + rot.offsetX * 0.5, yCoord + 1.25, zCoord + 0.5 + dir.offsetZ * 0.625 + rot.offsetZ * 0.5), new TargetPoint(worldObj.provider.dimensionId, xCoord, yCoord, zCoord, 25));
			}

			this.networkPackNT(25);
		}
	}

	@Override
	public boolean isItemValidForSlot(int slot, ItemStack stack) {
		if(slot == 0) return true;
		if(slot == 1) return stack.getItem() == ModItems.blueprints;
		if(slot >= 2 && slot <= 3) return this.isUpgradeValid(stack);
		return circuitModule.isItemValid(slot, stack);
	}

	@Override
	public boolean canExtractItem(int i, ItemStack itemStack, int j) {
		return i >= 13 || circuitModule.isSlotClogged(i);
	}

	@Override
	public int[] getAccessibleSlotsFromSide(int side) {
		return new int[] { 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21 };
	}

	protected PortDef[] cachedPorts;

	public PortDef[] getPorts() {
		if(cachedPorts == null) {
			cachedPorts = new PortDef[] {
				PortDef.make(xCoord + 1, yCoord, zCoord + 1, Library.POS_X),
				PortDef.make(xCoord + 1, yCoord, zCoord - 1, Library.POS_X),
				PortDef.make(xCoord - 1, yCoord, zCoord + 1, Library.NEG_X),
				PortDef.make(xCoord - 1, yCoord, zCoord - 1, Library.NEG_X),
				PortDef.make(xCoord + 1, yCoord, zCoord + 1, Library.POS_Z),
				PortDef.make(xCoord - 1, yCoord, zCoord + 1, Library.POS_Z),
				PortDef.make(xCoord + 1, yCoord, zCoord - 1, Library.NEG_Z),
				PortDef.make(xCoord - 1, yCoord, zCoord - 1, Library.NEG_Z)
			};
		}

		return cachedPorts;
	}

	@Override
	public void serialize(ByteBuf buf) {
		super.serialize(buf);

		for(FluidTank tank : inputTanks) tank.serialize(buf);
		buf.writeLong(power);
		buf.writeLong(maxPower);
		buf.writeBoolean(canOperate);
		buf.writeBoolean(circuitModule.didProcess);
		circuitModule.serialize(buf);
	}

	@Override
	public void deserialize(ByteBuf buf) {
		super.deserialize(buf);

		for(FluidTank tank : inputTanks) tank.deserialize(buf);
		power = buf.readLong();
		maxPower = buf.readLong();
		canOperate = buf.readBoolean();
		circuitModule.didProcess = buf.readBoolean();
		circuitModule.deserialize(buf);

		GenericRecipe recipe = circuitModule.getRecipe();
		display = circuitModule.didProcess && recipe != null ? recipe.getIcon() : null;
	}

	@Override
	public void readFromNBT(NBTTagCompound nbt) {
		super.readFromNBT(nbt);

		for(int i = 0; i < 3; i++) this.inputTanks[i].readFromNBT(nbt, "i" + i);
		this.power = nbt.getLong("power");
		this.maxPower = nbt.getLong("maxPower");
		this.circuitModule.readFromNBT(nbt);
	}

	@Override
	public void writeToNBT(NBTTagCompound nbt) {
		super.writeToNBT(nbt);

		for(int i = 0; i < 3; i++) this.inputTanks[i].writeToNBT(nbt, "i" + i);
		nbt.setLong("power", power);
		nbt.setLong("maxPower", maxPower);
		this.circuitModule.writeToNBT(nbt);
	}

	@Override
	public long getPower() {
		return Math.max(Math.min(power, maxPower), 0);
	}

	@Override
	public void setPower(long power) {
		this.power = power;
	}

	@Override
	public long getMaxPower() {
		return maxPower;
	}


	@Override public FluidTank[] getReceivingTanks() { return inputTanks; }
	@Override public FluidTank[] getAllTanks() { return inputTanks; }

	@Override public boolean hasPermission(EntityPlayer player) { return this.isUseableByPlayer(player); }

	@Override
	public void receiveControl(EntityPlayer player, NBTTagCompound data) {
		if(data.hasKey("index") && data.hasKey("selection") && data.getInteger("index") == 0) {
			this.circuitModule.setRecipe(data.getString("selection"), false);
			this.markChanged();
		}
	}

	@Override
	public Container provideContainer(int ID, EntityPlayer player, World world, int x, int y, int z) {
		return new ContainerVacuumCircuit(player.inventory, this);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public Object provideGUI(int ID, EntityPlayer player, World world, int x, int y, int z) {
		return new GUIVacuumCircuit(player.inventory, this);
	}

	AxisAlignedBB bb = null;

	@Override
	public AxisAlignedBB getRenderBoundingBox() {

		if(bb == null) {
			bb = AxisAlignedBB.getBoundingBox(
					xCoord - 1,
					yCoord,
					zCoord - 1,
					xCoord + 2,
					yCoord + 3,
					zCoord + 2
					);
		}

		return bb;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public double getMaxRenderDistanceSquared() {
		return 65536.0D;
	}

	@Override
	public boolean canProvideInfo(UpgradeType type, int level, boolean extendedInfo) {
		return type == UpgradeType.SPEED || type == UpgradeType.POWER;
	}

	@Override
	public void provideInfo(UpgradeType type, int level, List<String> info, boolean extendedInfo) {
		info.add(IUpgradeInfoProvider.getStandardLabel(ModBlocks.machine_vacuum_circuit));
		if(type == UpgradeType.SPEED) {
			info.add(EnumChatFormatting.GREEN + I18nUtil.resolveKey(KEY_DELAY, "-" + (level * 100 / 6) + "%"));
			info.add(EnumChatFormatting.RED + I18nUtil.resolveKey(KEY_CONSUMPTION, "+" + (level * 100) + "%"));
		}
		if(type == UpgradeType.POWER) {
			info.add(EnumChatFormatting.GREEN + I18nUtil.resolveKey(KEY_CONSUMPTION, "-" + (level * 100 / 6) + "%"));
			info.add(EnumChatFormatting.RED + I18nUtil.resolveKey(KEY_DELAY, "+" + (level * 100 / 3) + "%"));
		}
	}

	@Override
	public HashMap<UpgradeType, Integer> getValidUpgrades() {
		HashMap<UpgradeType, Integer> upgrades = new HashMap<>();
		upgrades.put(UpgradeType.SPEED, 3);
		upgrades.put(UpgradeType.POWER, 3);
		return upgrades;
	}

}
