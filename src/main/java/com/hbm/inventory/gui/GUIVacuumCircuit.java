package com.hbm.inventory.gui;

import org.lwjgl.opengl.GL11;

import com.hbm.interfaces.IControlReceiver;
import com.hbm.inventory.container.ContainerVacuumCircuit;
import com.hbm.inventory.recipes.loader.GenericRecipe;
import com.hbm.lib.RefStrings;
import com.hbm.module.machine.ModuleMachineBase;
import com.hbm.tileentity.machine.TileEntityMachineVacuumCircuit;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;

public class GUIVacuumCircuit extends GuiInfoContainerProcessor {

	private static ResourceLocation texture = new ResourceLocation(RefStrings.MODID + ":textures/gui/processing/gui_vac_cir_station.png");
	private TileEntityMachineVacuumCircuit sucker;

	public GUIVacuumCircuit(InventoryPlayer playerInv, TileEntityMachineVacuumCircuit tile) {
		super(new ContainerVacuumCircuit(playerInv, tile));

		this.sucker = tile;
		this.processorModule = new ModuleMachineBase[] {tile.circuitModule};
		this.xSize = 176;
		this.ySize = 256;
	}

	@Override public int[][] getSelectorPositions() { return new int[][] {{7, 125, 1}}; }
	@Override public IControlReceiver getControlReceiver() { return this.sucker; }
	@Override public ResourceLocation getTexture() { return this.texture; }

	@Override
	public void drawScreen(int mouseX, int mouseY, float f) {
		super.drawScreen(mouseX, mouseY, f);

		for(int i = 0; i < 3; i++) sucker.inputTanks[i].renderTankInfo(this, mouseX, mouseY, guiLeft + 8 + i * 42, guiTop + 99, 38, 16);

		this.drawElectricityInfo(this, mouseX, mouseY, guiLeft + 152, guiTop + 18, 16, 61, sucker.power, sucker.maxPower);
	}

	@Override
	protected void drawGuiContainerForegroundLayer(int i, int j) {
		String name = this.sucker.hasCustomInventoryName() ? this.sucker.getInventoryName() : I18n.format(this.sucker.getInventoryName());

		this.fontRendererObj.drawString(name, 70 - this.fontRendererObj.getStringWidth(name) / 2, 6, 4210752);
		this.fontRendererObj.drawString(I18n.format("container.inventory"), 8, this.ySize - 96 + 2, 4210752);
	}

	@Override
	protected void drawGuiContainerBackgroundLayer(float interp, int mouseX, int mouseY) {
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		Minecraft.getMinecraft().getTextureManager().bindTexture(texture);
		drawTexturedModalRect(guiLeft, guiTop, 0, 0, xSize, ySize);

		int p = (int) (sucker.power * 61 / Math.max(sucker.maxPower, 1));
		drawTexturedModalRect(guiLeft + 152, guiTop + 79 - p, 176, 61 - p, 16, p);

		if(sucker.circuitModule.progress > 0) {
			int j = (int) Math.ceil(70 * sucker.circuitModule.progress);
			drawTexturedModalRect(guiLeft + 62, guiTop + 126, 176, 61, j, 16);
		}

		GenericRecipe recipe = sucker.circuitModule.getRecipe();
		this.renderStandardLEDs(sucker.circuitModule.didProcess, recipe, sucker.power, 51, 121, 195, 0);

		this.renderRecipeIcons();

		for(int i = 0; i < 3; i++) sucker.inputTanks[i].renderTank(guiLeft + 8 + i * 42, guiTop + 115, this.zLevel, 38, 16, 1);
	}
}
