package com.hbm.inventory.recipes;

import static com.hbm.inventory.OreDictManager.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.hbm.blocks.ModBlocks;
import com.hbm.blocks.generic.BlockCap.EnumCapBlock;
import com.hbm.config.GeneralConfig;
import com.hbm.inventory.FluidStack;
import com.hbm.inventory.OreDictManager;
import com.hbm.inventory.OreDictManager.DictFrame;
import com.hbm.inventory.RecipesCommon.AStack;
import com.hbm.inventory.RecipesCommon.ComparableStack;
import com.hbm.inventory.RecipesCommon.OreDictStack;
import com.hbm.inventory.fluid.FluidType;
import com.hbm.inventory.fluid.Fluids;
import com.hbm.inventory.material.Mats;
import com.hbm.inventory.recipes.loader.GenericRecipe;
import com.hbm.inventory.recipes.loader.GenericRecipes;
import com.hbm.items.ItemEnums.EnumCasingType;
import com.hbm.items.ItemEnums.EnumExpensiveType;
import com.hbm.items.ItemEnums.EnumSecretType;
import com.hbm.items.ItemGenericPart.EnumPartType;
import com.hbm.items.ModItems;
import com.hbm.items.machine.ItemArcElectrode.EnumElectrodeType;
import com.hbm.items.machine.ItemBatteryPack.EnumBatteryPack;
import com.hbm.items.machine.ItemBatterySC.EnumBatterySC;
import com.hbm.items.machine.ItemCircuit.EnumCircuitType;
import com.hbm.items.machine.ItemDrillbit.EnumDrillType;
import com.hbm.items.machine.ItemDrive.EnumDriveType;
import com.hbm.items.machine.ItemFluidIcon;
import com.hbm.items.machine.ItemPACoil.EnumCoilType;
import com.hbm.items.machine.ItemPileRodMK2.EnumPileRod;
import com.hbm.items.machine.ItemPistons.EnumPistonType;
import com.hbm.items.special.ItemSatellite.EnumSatType;
import com.hbm.items.weapon.ItemAmmoHIMARS;
import com.hbm.items.weapon.ItemAmmoRailgun;
import com.hbm.items.weapon.grenade.ItemGrenadeFuze.EnumGrenadeFuze;
import com.hbm.items.weapon.grenade.ItemGrenadeShell.EnumGrenadeShell;
import com.hbm.items.weapon.sedna.factory.GunFactory.EnumAmmo;
import com.hbm.items.weapon.sedna.factory.GunFactory.EnumAmmoSecret;


import cpw.mods.fml.common.Loader;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;

import cpw.mods.fml.common.registry.GameRegistry;

public class AssemblyMachineRecipes extends GenericRecipes<GenericRecipe> {

	public static final AssemblyMachineRecipes INSTANCE = new AssemblyMachineRecipes();

	@Override public int inputItemLimit() { return 12; }
	@Override public int inputFluidLimit() { return 1; }
	@Override public int outputItemLimit() { return 1; }
	@Override public int outputFluidLimit() { return 1; }

	@Override public String getFileName() { return "hbmAssemblyMachine.json"; }
	@Override public GenericRecipe instantiateRecipe(String name) { return new GenericRecipe(name); }

	@Override
	public void registerDefaults() {
		boolean no528 = !GeneralConfig.enable528;

		// plates and ingots
		String autoPlate = "..autoswitch.plates";
		this.register(new GenericRecipe("ass.plateiron").setup(60, 100).outputItems(new ItemStack(ModItems.plate_iron, 1)).inputItems(new OreDictStack(IRON.ingot())).setPools(GenericRecipes.POOL_PREFIX_ALT + "plates").setGroup(autoPlate, this));
		this.register(new GenericRecipe("ass.plategold").setup(60, 100).outputItems(new ItemStack(ModItems.plate_gold, 1)).inputItems(new OreDictStack(GOLD.ingot())).setPools(GenericRecipes.POOL_PREFIX_ALT + "plates").setGroup(autoPlate, this));
		this.register(new GenericRecipe("ass.platetitanium").setup(60, 100).outputItems(new ItemStack(ModItems.plate_titanium, 1)).inputItems(new OreDictStack(TI.ingot())).setPools(GenericRecipes.POOL_PREFIX_ALT + "plates").setGroup(autoPlate, this));
		this.register(new GenericRecipe("ass.platenickel").setup(60, 100).outputItems(new ItemStack(ModItems.plate_nickel, 1)).inputItems(new OreDictStack(NI.ingot())).setPools(GenericRecipes.POOL_PREFIX_ALT + "plates").setGroup(autoPlate, this));
		this.register(new GenericRecipe("ass.platealu").setup(60, 100).outputItems(new ItemStack(ModItems.plate_aluminium, 1)).inputItems(new OreDictStack(AL.ingot())).setPools(GenericRecipes.POOL_PREFIX_ALT + "plates").setGroup(autoPlate, this));
		this.register(new GenericRecipe("ass.platesteel").setup(60, 100).outputItems(new ItemStack(ModItems.plate_steel, 1)).inputItems(new OreDictStack(STEEL.ingot())).setPools(GenericRecipes.POOL_PREFIX_ALT + "plates").setGroup(autoPlate, this));
		this.register(new GenericRecipe("ass.platestainless").setup(60, 100).outputItems(new ItemStack(ModItems.plate_stainless, 1)).inputItems(new OreDictStack(STAINLESS.ingot())).setPools(GenericRecipes.POOL_PREFIX_ALT + "plates").setGroup(autoPlate, this));
		this.register(new GenericRecipe("ass.platelead").setup(60, 100).outputItems(new ItemStack(ModItems.plate_lead, 1)).inputItems(new OreDictStack(PB.ingot())).setPools(GenericRecipes.POOL_PREFIX_ALT + "plates").setGroup(autoPlate, this));
		this.register(new GenericRecipe("ass.platecopper").setup(60, 100).outputItems(new ItemStack(ModItems.plate_copper, 1)).inputItems(new OreDictStack(CU.ingot())).setPools(GenericRecipes.POOL_PREFIX_ALT + "plates").setGroup(autoPlate, this));
		this.register(new GenericRecipe("ass.plateschrab").setup(60, 100).outputItems(new ItemStack(ModItems.plate_schrabidium, 1)).inputItems(new OreDictStack(SA326.ingot())).setPools(GenericRecipes.POOL_PREFIX_ALT + "plates").setGroup(autoPlate, this));
		this.register(new GenericRecipe("ass.platecmb").setup(60, 100).outputItems(new ItemStack(ModItems.plate_combine_steel, 1)).inputItems(new OreDictStack(CMB.ingot())).setPools(GenericRecipes.POOL_PREFIX_ALT + "plates").setGroup(autoPlate, this));
		this.register(new GenericRecipe("ass.plategunmetal").setup(60, 100).outputItems(new ItemStack(ModItems.plate_gunmetal, 1)).inputItems(new OreDictStack(GUNMETAL.ingot())).setPools(GenericRecipes.POOL_PREFIX_ALT + "plates").setGroup(autoPlate, this));
		this.register(new GenericRecipe("ass.plateweaponsteel").setup(60, 100).outputItems(new ItemStack(ModItems.plate_weaponsteel, 1)).inputItems(new OreDictStack(WEAPONSTEEL.ingot())).setPools(GenericRecipes.POOL_PREFIX_ALT + "plates").setGroup(autoPlate, this));
		this.register(new GenericRecipe("ass.platesaturnite").setup(60, 100).outputItems(new ItemStack(ModItems.plate_saturnite, 1)).inputItems(new OreDictStack(BIGMT.ingot())).setPools(GenericRecipes.POOL_PREFIX_ALT + "plates").setGroup(autoPlate, this));
		this.register(new GenericRecipe("ass.platedura").setup(60, 100).outputItems(new ItemStack(ModItems.plate_dura_steel, 1)).inputItems(new OreDictStack(DURA.ingot())).setPools(GenericRecipes.POOL_PREFIX_ALT + "plates").setGroup(autoPlate, this));

		this.register(new GenericRecipe("ass.platemixed").setup(50, 100).outputItems(new ItemStack(ModItems.plate_mixed, 4))
				.inputItems(new OreDictStack(CU.plate(), 2), new ComparableStack(ModItems.neutron_reflector, 1), new OreDictStack(BIGMT.plate(), 1)));
		this.register(new GenericRecipe("ass.dalekanium").setup(200, 100).outputItems(new ItemStack(ModItems.plate_dalekanium, 1))
				.inputItems(new ComparableStack(ModBlocks.block_meteor, 1)));
		this.register(new GenericRecipe("ass.platedesh").setup(200, 100).outputItems(new ItemStack(ModItems.plate_desh, 4))
				.inputItems(new OreDictStack(DESH.ingot(), 4), new OreDictStack(ANY_PLASTIC.dust(), 2), new OreDictStack(DURA.ingot(), 1)));
		this.register(new GenericRecipe("ass.platebismuth").setup(200, 100).outputItems(new ItemStack(ModItems.plate_bismuth, 1))
				.inputItems(new ComparableStack(ModItems.nugget_bismuth, 2), new OreDictStack(U238.billet(), 2), new OreDictStack(NB.dust(), 1)));

		// expensive parts
		this.register(new GenericRecipe("ass.exsteelplating").setup(200, 400).outputItems(new ItemStack(ModItems.item_expensive, 1, EnumExpensiveType.STEEL_PLATING.ordinal()))
				.inputItems(new OreDictStack(STEEL.plateCast(), 4), new OreDictStack(TI.plate(), 4), new OreDictStack(STEEL.bolt(), 16)));
		this.register(new GenericRecipe("ass.exheavyframe").setup(600, 800).outputItems(new ItemStack(ModItems.item_expensive, 1, EnumExpensiveType.HEAVY_FRAME.ordinal()))
				.inputItems(new ComparableStack(ModItems.item_expensive, 3, EnumExpensiveType.STEEL_PLATING), new OreDictStack(ANY_PLASTIC.ingot(), 8), new OreDictStack(CU.plateWelded(), 4), new OreDictStack(DESH.ingot(), 1), new OreDictStack(DURA.bolt(), 32)));
		this.register(new GenericRecipe("ass.excircuit").setup(400, 4_000).outputItems(new ItemStack(ModItems.item_expensive, 1, EnumExpensiveType.CIRCUIT.ordinal()))
				.inputItems(new ComparableStack(ModItems.circuit, 12, EnumCircuitType.BASIC), new ComparableStack(ModItems.circuit, 8, EnumCircuitType.CAPACITOR), new OreDictStack(RUBBER.ingot(), 4))
				.inputFluids(new FluidStack(Fluids.SULFURIC_ACID, 1_000)));
		this.register(new GenericRecipe("ass.exleadplating").setup(400, 4_000).outputItems(new ItemStack(ModItems.item_expensive, 1, EnumExpensiveType.LEAD_PLATING.ordinal()))
				.inputItems(new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.STEEL_PLATING), new OreDictStack(PB.plateCast(), 8), new OreDictStack(B.ingot(), 2), new OreDictStack(W.bolt(), 32))
				.inputFluids(new FluidStack(Fluids.LUBRICANT, 1_000)));
		this.register(new GenericRecipe("ass.exferroplating").setup(1_200, 10_000).outputItems(new ItemStack(ModItems.item_expensive, 1, EnumExpensiveType.FERRO_PLATING.ordinal()))
				.inputItems(new ComparableStack(ModItems.item_expensive, 3, EnumExpensiveType.LEAD_PLATING), new OreDictStack(FERRO.plateCast(), 4), new OreDictStack(ANY_RESISTANTALLOY.ingot(), 4))
				.inputFluids(new FluidStack(Fluids.UNSATURATEDS, 1_000)));
		this.register(new GenericRecipe("ass.excomputer").setup(1_200, 16_000).outputItems(new ItemStack(ModItems.item_expensive, 1, EnumExpensiveType.COMPUTER.ordinal()))
				.inputItems(new ComparableStack(ModItems.item_expensive, 3, EnumExpensiveType.CIRCUIT), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.CONTROLLER), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.CAPACITOR_BOARD), new ComparableStack(ModBlocks.glass_quartz, 8))
				.inputFluids(new FluidStack(Fluids.PERFLUOROMETHYL, 2_000)));
		this.register(new GenericRecipe("ass.bronzetubes").setup(3_000, 250_000).outputItems(new ItemStack(ModItems.item_expensive, 1, EnumExpensiveType.BRONZE_TUBES.ordinal()))
				.inputItems(new ComparableStack(ModItems.item_expensive, 3, EnumExpensiveType.HEAVY_FRAME), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.FERRO_PLATING), new OreDictStack(ANY_BISMOIDBRONZE.plateCast(), 4), new OreDictStack(ZR.plateWelded(), 1))
				.inputFluids(new FluidStack(Fluids.PERFLUOROMETHYL_COLD, 4_000))
				.outputFluids(new FluidStack(Fluids.PERFLUOROMETHYL, 4_000)));
		this.register(new GenericRecipe("ass.explastic").setup(600, 20_000).outputItems(new ItemStack(ModItems.item_expensive, 1, EnumExpensiveType.PLASTIC.ordinal()))
				.inputItems(new OreDictStack(ANY_HARDPLASTIC.ingot(), 4), new OreDictStack(ANY_PLASTIC.ingot(), 16), new OreDictStack(RUBBER.ingot(), 8))
				.inputFluids(new FluidStack(Fluids.SOLVENT, 1_000)));
		this.register(new GenericRecipe("ass.exgold").setup(600, 10_000).outputItems(new ItemStack(ModItems.item_expensive, 1, EnumExpensiveType.GOLD_DUST.ordinal()))
				.inputItems(new OreDictStack(GOLD.dust(), 64), new OreDictStack(GOLD.dust(), 64)));

		// expsneive space
		this.register(new GenericRecipe("ass.exstainlessbeam").setup(600, 20_000).outputItems(new ItemStack(ModItems.item_expensive, 1, EnumExpensiveType.STAINLESS_BEAM.ordinal()))
				.inputItems(new OreDictStack(STAINLESS.plateWelded(), 8), new OreDictStack(AL.plateCast(), 8), new OreDictStack(TI.plateCast(), 4), new OreDictStack(STEEL.bolt(), 32))
				.inputFluids(new FluidStack(Fluids.KRYPTON, 1_000)));
		this.register(new GenericRecipe("ass.exstainlessbeamalt").setup(600, 20_000).outputItems(new ItemStack(ModItems.item_expensive, 1, EnumExpensiveType.STAINLESS_BEAM.ordinal()))
				.inputItems(new OreDictStack(STAINLESS.plateWelded(), 8), new OreDictStack(AL.plateCast(), 8), new OreDictStack(TI.plateCast(), 4), new OreDictStack(STEEL.bolt(), 32))
				.inputFluids(new FluidStack(Fluids.ARGON, 1_000)));
		this.register(new GenericRecipe("ass.exavionics").setup(1_600, 25_000).outputItems(new ItemStack(ModItems.item_expensive, 1, EnumExpensiveType.AVIONICS.ordinal()))
				.inputItems(new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.CIRCUIT), new ComparableStack(ModItems.circuit, 16, EnumCircuitType.CAPACITOR_LANTHANIUM), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.AVIONICS), new ComparableStack(ModItems.part_generic, 32, EnumPartType.GLASS_POLARIZED))
				.inputFluids(new FluidStack(Fluids.PERFLUOROMETHYL, 2_000)));
		this.register(new GenericRecipe("ass.exastro").setup(2_000, 100_000).outputItems(new ItemStack(ModItems.item_expensive, 1, EnumExpensiveType.ASTRO.ordinal()))
				.inputItems(new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.AVIONICS), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CONTROLLER_ADVANCED), new ComparableStack(ModItems.circuit, 32, EnumCircuitType.MOLYCHIP), new ComparableStack(ModItems.circuit, 16, EnumCircuitType.GASCHIP))
				.inputFluids(new FluidStack(GeneralConfig.enable528 ? Fluids.XENON : Fluids.ARGON, 1_000)));

		// cloth
		this.register(new GenericRecipe("ass.hazcloth").setup(50, 100).outputItems(new ItemStack(ModItems.hazmat_cloth, 4))
				.inputItems(new OreDictStack(PB.dust(), 4), new ComparableStack(Items.string, 8)));
		this.register(new GenericRecipe("ass.firecloth").setup(50, 100).outputItems(new ItemStack(ModItems.asbestos_cloth, 4))
				.inputItems(new OreDictStack(ASBESTOS.ingot(), 1), new ComparableStack(Items.string, 8)));
		this.register(new GenericRecipe("ass.filtercoal").setup(50, 100).outputItems(new ItemStack(ModItems.filter_coal, 1))
				.inputItems(new OreDictStack(COAL.dust(), 4), new ComparableStack(Items.string, 2), new ComparableStack(Items.paper, 1)));

		// crafting parts
		if(!GeneralConfig.enable528) { // precass otherwise
			this.register(new GenericRecipe("ass.chip").setup(50, 250).outputItems(DictFrame.fromOne(ModItems.circuit, EnumCircuitType.CHIP))
					.inputItems(new ComparableStack(ModItems.plate_polymer), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.SILICON), new OreDictStack(GOLD.wireFine())));
			this.register(new GenericRecipe("ass.chipBismoid").setup(100, 1_500).outputItems(DictFrame.fromOne(ModItems.circuit, EnumCircuitType.CHIP_BISMOID))
					.inputItems(new ComparableStack(ModItems.plate_polymer, 2), new ComparableStack(ModItems.circuit, 2, EnumCircuitType.SILICON), new OreDictStack(ANY_BISMOID.nugget()), new OreDictStack(GOLD.wireFine(), 2)));
			this.register(new GenericRecipe("ass.chipQuantum").setup(200, 15_000).outputItems(DictFrame.fromOne(ModItems.circuit, EnumCircuitType.CHIP_QUANTUM))
					.inputItems(new OreDictStack(ANY_HARDPLASTIC.ingot(), 2), new OreDictStack(BSCCO.wireDense()), new ComparableStack(ModItems.pellet_charged), new OreDictStack(GOLD.wireFine(), 8)));
			this.register(new GenericRecipe("ass.atomicClock").setup(300, 1_000).outputItems(DictFrame.fromOne(ModItems.circuit, EnumCircuitType.ATOMIC_CLOCK))
					.inputItems(new OreDictStack(ANY_PLASTIC.ingot(), 2), new ComparableStack(ModItems.circuit, 3, EnumCircuitType.CHIP), new OreDictStack(SR.dust(), 1)));

			// alternates
			this.register(new GenericRecipe("ass.analogAlt").setupNamed(200, 250).outputItems(DictFrame.fromOne(ModItems.circuit, EnumCircuitType.ANALOG))
					.inputItems(new ComparableStack(ModItems.circuit, 4, EnumCircuitType.PCB), new OreDictStack(ANY_PLASTIC.ingot(), 4), new OreDictStack(W.wireFine(), 8), new OreDictStack(NB.ingot())).setPools(POOL_PREFIX_ALT + ".circuit"));
			this.register(new GenericRecipe("ass.factorioChip").setupNamed(300, 20_000).outputItems(DictFrame.fromOne(ModItems.circuit, EnumCircuitType.BASIC))
					.inputItems(new OreDictStack(RUBBER.ingot(), 2), new OreDictStack(IRON.plate(), 4), new OreDictStack(CU.wireFine(), 8)).setPools(POOL_PREFIX_ALT + ".circuit"));
			this.register(new GenericRecipe("ass.atomicClockAlt").setupNamed(300, 20_000).outputItems(DictFrame.fromOne(ModItems.circuit, EnumCircuitType.ATOMIC_CLOCK, 4))
					.inputItems(new OreDictStack(ANY_PLASTIC.ingot(), 4), new ComparableStack(ModItems.circuit, 3, EnumCircuitType.CHIP), new OreDictStack(CS137.dust(), 1)).setPools(POOL_PREFIX_ALT + ".circuit"));
		}

		this.register(new GenericRecipe("ass.flashdrive").setup(100, 250).outputItems(DictFrame.fromOne(ModItems.drive, EnumDriveType.FLASH_EMPTY))
				.inputItems(new OreDictStack(ANY_PLASTIC.ingot(), 2), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CHIP), new OreDictStack(GOLD.plate())));
		this.register(new GenericRecipe("ass.diskdrive").setup(200, 250).outputItems(DictFrame.fromOne(ModItems.drive, EnumDriveType.DISK_EMPTY))
				.inputItems(new OreDictStack(ANY_PLASTIC.ingot(), 8), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.BASIC), new OreDictStack(ND.wireDense())));
			
		// spuh-ace chips (will do 528 precass later)
		this.register(new GenericRecipe("ass.gasChip").setup(50, 250).outputItems(DictFrame.fromOne(ModItems.circuit, EnumCircuitType.GASCHIP))
				.inputItems(new ComparableStack(ModItems.plate_polymer), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.GAAS), new OreDictStack(GOLD.wireFine())));
		this.register(new GenericRecipe("ass.hfChip").setup(100, 2_000).outputItems(DictFrame.fromOne(ModItems.circuit, EnumCircuitType.HFCHIP))
				.inputItems(new ComparableStack(ModItems.nugget_hafnium), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.GAAS), new OreDictStack(GOLD.wireFine(), 2)));
		this.register(new GenericRecipe("ass.molyChip").setup(100, 1_500).outputItems(DictFrame.fromOne(ModItems.circuit, EnumCircuitType.MOLYCHIP))
				.inputItems(new ComparableStack(ModItems.powder_molysite), new OreDictStack(MINGRADE.billet(), 1), new OreDictStack(GOLD.wireFine())));

		// machine parts
		this.register(new GenericRecipe("ass.centrifugetower").setup(100, 100).outputItems(new ItemStack(ModItems.centrifuge_element, 1))
				.inputItems(new OreDictStack(DURA.plate(), 4), new OreDictStack(TI.plate(), 4), new ComparableStack(ModItems.motor, 1)));
		this.register(new GenericRecipe("ass.reactorcore").setup(100, 100).outputItems(new ItemStack(ModItems.reactor_core, 1))
				.inputItems(new OreDictStack(PB.plateCast(), 4), new OreDictStack(BE.ingot(), 8), new OreDictStack(DURA.plate(), 8), new OreDictStack(ASBESTOS.ingot(), 4)));
		this.register(new GenericRecipe("ass.thermoelement").setup(60, 100).outputItems(new ItemStack(ModItems.thermo_element, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 1), new OreDictStack(MINGRADE.wireFine(), 2), new OreDictStack(NETHERQUARTZ.dust(), 2)));
		this.register(new GenericRecipe("ass.thermoelementsilicon").setup(60, 100).outputItems(new ItemStack(ModItems.thermo_element, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 1), new OreDictStack(GOLD.wireFine(), 2), new OreDictStack(SI.billet(), 1)));
		this.register(new GenericRecipe("ass.rtgunit").setup(100, 100).outputItems(new ItemStack(ModItems.rtg_unit, 1))
				.inputItems(new OreDictStack(PB.plateCast(), 2), new OreDictStack(CU.plate(), 4), new ComparableStack(ModItems.thermo_element, 2)));
		this.register(new GenericRecipe("ass.magnetron").setup(40, 100).outputItems(new ItemStack(ModItems.magnetron, 1))
				.inputItems(new OreDictStack(CU.plate(), 3), new OreDictStack(W.wireFine(), 4)));
		this.register(new GenericRecipe("ass.titaniumdrill").setup(100, 100).outputItems(new ItemStack(ModItems.drill_titanium, 1))
				.inputItems(new OreDictStack(DURA.plateCast(), 1), new OreDictStack(TI.plate(), 8)));
		this.register(new GenericRecipe("ass.entanglementkit").setup(200, 100).outputItems(new ItemStack(ModItems.entanglement_kit, 1))
				.inputItems(new OreDictStack(DURA.plateCast(), 4), new OreDictStack(CU.plate(), 24), new OreDictStack(GOLD.wireDense(), 16))
				.inputFluids(new FluidStack(Fluids.KRYPTON, 8_000)));
		this.register(new GenericRecipe("ass.protoreactor").setup(200, 100).outputItems(new ItemStack(ModItems.dysfunctional_reactor, 1))
				.inputItems(new OreDictStack(STEEL.shell(), 4), new OreDictStack(PB.plateCast(), 4), new ComparableStack(ModItems.rod_quad_empty, 10), new OreDictStack(KEY_BROWN, 3)));

		// pile rods
		String autoPileRod = "..autoswitch.pilerod";
		this.register(new GenericRecipe("ass.pilepabe").setup(40, 200).outputItems(new ItemStack(ModItems.pile_rod, 1, EnumPileRod.RA226BE.ordinal()))
				.inputItems(new ComparableStack(ModItems.billet_ra226be, 3)).setGroup(autoPileRod, INSTANCE));
		this.register(new GenericRecipe("ass.pilepobe").setup(40, 200).outputItems(new ItemStack(ModItems.pile_rod, 1, EnumPileRod.PO210BE.ordinal()))
				.inputItems(new ComparableStack(ModItems.billet_po210be, 3)).setGroup(autoPileRod, INSTANCE));
		this.register(new GenericRecipe("ass.pilezr").setup(40, 200).outputItems(new ItemStack(ModItems.pile_rod, 3, EnumPileRod.ZR.ordinal()))
				.inputItems(new OreDictStack(ZR.billet(), 1)).setGroup(autoPileRod, INSTANCE));
		this.register(new GenericRecipe("ass.pilenu").setup(40, 200).outputItems(new ItemStack(ModItems.pile_rod, 1, EnumPileRod.NU.ordinal()))
				.inputItems(new OreDictStack(U.billet(), 3)).setGroup(autoPileRod, INSTANCE));
		this.register(new GenericRecipe("ass.pilethorium").setup(40, 200).outputItems(new ItemStack(ModItems.pile_rod, 1, EnumPileRod.THORIUM.ordinal()))
				.inputItems(new OreDictStack(TH232.billet(), 3)).setGroup(autoPileRod, INSTANCE));

		// powders
		String autoCyclotron = "..autoswitch.cyclotron";
		this.register(new GenericRecipe("ass.partlith").setup(40, 100).outputItems(new ItemStack(ModItems.part_lithium, 8))
				.inputItems(new OreDictStack(LI.dust(), 1)).setGroup(autoCyclotron, INSTANCE));
		this.register(new GenericRecipe("ass.partberyl").setup(40, 100).outputItems(new ItemStack(ModItems.part_beryllium, 8))
				.inputItems(new OreDictStack(BE.dust(), 1)).setGroup(autoCyclotron, INSTANCE));
		this.register(new GenericRecipe("ass.partcoal").setup(40, 100).outputItems(new ItemStack(ModItems.part_carbon, 8))
				.inputItems(new OreDictStack(COAL.dust(), 1)).setGroup(autoCyclotron, INSTANCE));
		this.register(new GenericRecipe("ass.partcop").setup(40, 100).outputItems(new ItemStack(ModItems.part_copper, 8))
				.inputItems(new OreDictStack(CU.dust(), 1)).setGroup(autoCyclotron, INSTANCE));
		this.register(new GenericRecipe("ass.partplut").setup(40, 100).outputItems(new ItemStack(ModItems.part_plutonium, 8))
				.inputItems(new OreDictStack(PU.dust(), 1)).setGroup(autoCyclotron, INSTANCE));

		// bunker blocks
		this.register(new GenericRecipe("ass.cmbtile").setup(100, 100).outputItems(new ItemStack(ModBlocks.cmb_brick, 8))
				.inputItems(new OreDictStack(ANY_CONCRETE.any(), 4), new OreDictStack(CMB.plate(), 4)));
		this.register(new GenericRecipe("ass.cmbbrick").setup(100, 100).outputItems(new ItemStack(ModBlocks.cmb_brick_reinforced, 8))
				.inputItems(new OreDictStack(MAGTUNG.ingot(), 8), new ComparableStack(ModBlocks.ducrete, 4), new ComparableStack(ModBlocks.cmb_brick, 8)));
		this.register(new GenericRecipe("ass.sealframe").setup(100, 100).outputItems(new ItemStack(ModBlocks.seal_frame, 1))
				.inputItems(new OreDictStack(DURA.ingot(), 1), new OreDictStack(STEEL.plateCast(), 1), new OreDictStack(MINGRADE.wireDense(), 1)));
		this.register(new GenericRecipe("ass.sealcontroller").setup(100, 100).outputItems(new ItemStack(ModBlocks.seal_controller, 1))
				.inputItems(new OreDictStack(DURA.ingot(), 1), new OreDictStack(STEEL.plateCast(), 1), new OreDictStack(ANY_PLASTIC.ingot(), 4), new OreDictStack(MINGRADE.wireDense(), 4)));

		// blocks
		this.register(new GenericRecipe("ass.yellowbarrel").setup(400, 400).outputItems(new ItemStack(ModBlocks.yellow_barrel, 1))
			.inputItems(new ComparableStack(ModItems.tank_steel, 1), new OreDictStack(PB.plate(), 2), new ComparableStack(ModItems.nuclear_waste, 10)));
		this.register(new GenericRecipe("ass.vitrifiedbarrel").setup(400, 400).outputItems(new ItemStack(ModBlocks.vitrified_barrel, 1))
			.inputItems(new ComparableStack(ModItems.tank_steel, 1), new OreDictStack(PB.plate(), 2), new ComparableStack(ModItems.nuclear_waste_vitrified, 10)));

		// nuclear door mod
		this.register(new GenericRecipe("ass.vaultdoor").setup(600, 100).outputItems(new ItemStack(ModBlocks.vault_door, 1))
				.inputItems(new OreDictStack(STEEL.ingot(), 32), new OreDictStack(DURA.ingot(), 32), new OreDictStack(PB.plateCast(), 8), new OreDictStack(ANY_RUBBER.ingot(), 12), new OreDictStack(DURA.bolt(), 32), new ComparableStack(ModItems.motor, 3)));
		this.register(new GenericRecipe("ass.blastdoor").setup(200, 100).outputItems(new ItemStack(ModBlocks.blast_door, 1))
				.inputItems(new OreDictStack(STEEL.ingot(), 12), new OreDictStack(PB.plate(), 6), new OreDictStack(ANY_RUBBER.ingot(), 2), new OreDictStack(DURA.bolt(), 8), new ComparableStack(ModItems.motor, 1)));
		this.register(new GenericRecipe("ass.firedoor").setup(300, 100).outputItems(new ItemStack(ModBlocks.fire_door, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 16), new OreDictStack(DURA.bolt(), 8), new ComparableStack(ModItems.motor, 2)));
		this.register(new GenericRecipe("ass.seal").setup(1_200, 100).outputItems(new ItemStack(ModBlocks.transition_seal, 1))
				.inputItems(new ComparableStack(ModBlocks.cmb_brick_reinforced, 16), new OreDictStack(STEEL.plate(), 64), new OreDictStack(ANY_RUBBER.ingot(), 36), new OreDictStack(STEEL.block(), 32), new ComparableStack(ModItems.motor_desh, 16), new OreDictStack(KEY_YELLOW, 4)));
		this.register(new GenericRecipe("ass.slidingdoor").setup(200, 100).outputItems(new ItemStack(ModBlocks.sliding_blast_door, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 16), new OreDictStack(W.ingot(), 8), new ComparableStack(ModBlocks.reinforced_glass, 4), new OreDictStack(ANY_RUBBER.ingot(), 4), new OreDictStack(DURA.bolt(), 16), new ComparableStack(ModItems.motor, 2)));
		this.register(new GenericRecipe("ass.vehicledoor").setup(400, 100).outputItems(new ItemStack(ModBlocks.large_vehicle_door, 1))
				.inputItems(new OreDictStack(STEEL.plateCast(), 16), new ComparableStack(ModItems.plate_polymer, 4), new ComparableStack(ModItems.motor, 4), new OreDictStack(DURA.bolt(), 16), new OreDictStack(KEY_GREEN, 4)));
		this.register(new GenericRecipe("ass.waterdoor").setup(200, 100).outputItems(new ItemStack(ModBlocks.water_door, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 16), new OreDictStack(DURA.bolt(), 4), new OreDictStack(KEY_RED, 1)));
		this.register(new GenericRecipe("ass.qedoor").setup(400, 100).outputItems(new ItemStack(ModBlocks.qe_containment, 1))
				.inputItems(new OreDictStack(STEEL.plateCast(), 6), new ComparableStack(ModItems.plate_polymer, 8), new ComparableStack(ModItems.motor, 2), new OreDictStack(DURA.bolt(), 32), new OreDictStack(KEY_BLACK, 4)));
		this.register(new GenericRecipe("ass.queslidingdoor").setup(200, 100).outputItems(new ItemStack(ModBlocks.qe_sliding_door, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 4), new ComparableStack(ModItems.plate_polymer, 4), new ComparableStack(ModItems.motor, 2), new OreDictStack(DURA.bolt(), 4), new OreDictStack(KEY_WHITE, 4), new ComparableStack(Blocks.glass, 4)));
		this.register(new GenericRecipe("ass.roundairlock").setup(400, 100).outputItems(new ItemStack(ModBlocks.round_airlock_door, 1))
				.inputItems(new OreDictStack(STEEL.plateCast(), 12), new ComparableStack(ModItems.plate_polymer, 16), new ComparableStack(ModItems.motor, 4), new OreDictStack(DURA.bolt(), 16), new OreDictStack(KEY_GREEN, 4)));
		this.register(new GenericRecipe("ass.secureaccess").setup(400, 100).outputItems(new ItemStack(ModBlocks.secure_access_door, 1))
				.inputItems(new OreDictStack(STEEL.plateCast(), 12), new ComparableStack(ModItems.plate_polymer, 8), new ComparableStack(ModItems.motor, 4), new OreDictStack(DURA.bolt(), 32), new OreDictStack(KEY_RED, 8)));
		this.register(new GenericRecipe("ass.slidingseal").setup(200, 100).outputItems(new ItemStack(ModBlocks.sliding_seal_door, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 12), new ComparableStack(ModItems.plate_polymer, 4), new ComparableStack(ModItems.motor, 2), new OreDictStack(DURA.bolt(), 4), new OreDictStack(KEY_WHITE, 2)));
		this.register(new GenericRecipe("ass.silohatch").setup(200, 100).outputItems(new ItemStack(ModBlocks.silo_hatch, 1))
				.inputItems(new OreDictStack(STEEL.plateWelded(), 4), new ComparableStack(ModItems.plate_polymer, 4), new ComparableStack(ModItems.motor, 2), new OreDictStack(STEEL.bolt(), 16), new OreDictStack(KEY_GREEN, 4)));
		this.register(new GenericRecipe("ass.silohatchlarge").setup(300, 100).outputItems(new ItemStack(ModBlocks.silo_hatch_large, 1))
				.inputItems(new OreDictStack(STEEL.plateWelded(), 6), new ComparableStack(ModItems.plate_polymer, 8), new ComparableStack(ModItems.motor, 2), new OreDictStack(STEEL.bolt(), 16), new OreDictStack(KEY_GREEN, 8)));
		this.register(new GenericRecipe("ass.cargodoor").setup(200, 100).outputItems(new ItemStack(ModBlocks.cargo_door, 1))
			.inputItems(new ComparableStack(ModBlocks.steel_beam, 32), new OreDictStack(STEEL.plate(), 4), new OreDictStack(DURA.bolt(), 4), new ComparableStack(ModItems.motor, 2), new OreDictStack(KEY_GRAY, 1)));
		// decoration
		this.register(new GenericRecipe("ass.capnuka").setup(10, 100).outputItems(DictFrame.fromOne(ModBlocks.block_cap, EnumCapBlock.NUKA))
				.inputItems(new ComparableStack(ModItems.cap_nuka, 64), new ComparableStack(ModItems.cap_nuka, 64)));
		this.register(new GenericRecipe("ass.capquantum").setup(10, 100).outputItems(DictFrame.fromOne(ModBlocks.block_cap, EnumCapBlock.QUANTUM))
				.inputItems(new ComparableStack(ModItems.cap_quantum, 64), new ComparableStack(ModItems.cap_quantum, 64)));
		this.register(new GenericRecipe("ass.capsparkle").setup(10, 100).outputItems(DictFrame.fromOne(ModBlocks.block_cap, EnumCapBlock.SPARKLE))
				.inputItems(new ComparableStack(ModItems.cap_sparkle, 64), new ComparableStack(ModItems.cap_sparkle, 64)));
		this.register(new GenericRecipe("ass.caprad").setup(10, 100).outputItems(DictFrame.fromOne(ModBlocks.block_cap, EnumCapBlock.RAD))
				.inputItems(new ComparableStack(ModItems.cap_rad, 64), new ComparableStack(ModItems.cap_rad, 64)));
		this.register(new GenericRecipe("ass.capfritz").setup(10, 100).outputItems(DictFrame.fromOne(ModBlocks.block_cap, EnumCapBlock.FRITZ))
				.inputItems(new ComparableStack(ModItems.cap_fritz, 64), new ComparableStack(ModItems.cap_fritz, 64)));
		this.register(new GenericRecipe("ass.capkorl").setup(10, 100).outputItems(DictFrame.fromOne(ModBlocks.block_cap, EnumCapBlock.KORL))
				.inputItems(new ComparableStack(ModItems.cap_korl, 64), new ComparableStack(ModItems.cap_korl, 64)));

		// machines
		this.register(new GenericRecipe("ass.shredder").setup(100, 100).outputItems(new ItemStack(ModBlocks.machine_shredder, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 8), new OreDictStack(CU.plate(), 4), new ComparableStack(ModItems.motor, 2))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.STEEL_PLATING), new OreDictStack(CU.plate(), 4), new ComparableStack(ModItems.motor, 2)));
		this.register(new GenericRecipe("ass.assembler").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_assembly_machine, 1))
				.inputItems(new OreDictStack(STEEL.ingot(), 4), new OreDictStack(CU.plate(), 4), new ComparableStack(ModItems.motor, 2), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.BASIC)));
		this.register(new GenericRecipe("ass.chemplant").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_chemical_plant, 1))
				.inputItems(new OreDictStack(STEEL.ingot(), 8), new OreDictStack(CU.pipe(), 2), new ComparableStack(ModItems.plate_polymer, 16), new ComparableStack(ModItems.motor, 2), new ComparableStack(ModItems.coil_tungsten, 2), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ANALOG))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 3, EnumExpensiveType.STEEL_PLATING), new OreDictStack(CU.pipe(), 2), new ComparableStack(ModItems.plate_polymer, 16), new ComparableStack(ModItems.motor, 2), new ComparableStack(ModItems.coil_tungsten, 2), new ComparableStack(ModItems.circuit, 3, EnumCircuitType.ANALOG)));
		this.register(new GenericRecipe("ass.chemplantAlt").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_chemical_plant, 1))
				.inputItems(new OreDictStack(DURA.plate(), 8), new OreDictStack(CU.pipe(), 4), new ComparableStack(ModItems.motor, 2), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.BASIC))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 5, EnumExpensiveType.STEEL_PLATING), new OreDictStack(CU.pipe(), 4), new ComparableStack(ModItems.motor, 2), new ComparableStack(ModItems.circuit, 2, EnumCircuitType.BASIC)));
		this.register(new GenericRecipe("ass.purex").setup(300, 100).outputItems(new ItemStack(ModBlocks.machine_purex, 1))
				.inputItems(new OreDictStack(STEEL.shell(), 4), new OreDictStack(RUBBER.pipe(), 8), new OreDictStack(PB.plateCast(), 4), new ComparableStack(ModItems.motor_desh, 1), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BASIC))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.LEAD_PLATING), new OreDictStack(STEEL.shell(), 4), new OreDictStack(RUBBER.pipe(), 12), new ComparableStack(ModItems.motor_desh, 3), new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.CIRCUIT)));
		this.register(new GenericRecipe("ass.moxer").setup(400, 100).outputItems(new ItemStack(ModBlocks.machine_moxer, 1))
				.inputItems(new OreDictStack(STEEL.shell(), 4), new OreDictStack(RUBBER.pipe(), 8), new OreDictStack(PB.plateCast(), 6), new ComparableStack(ModItems.motor_desh, 2), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BASIC))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 3, EnumExpensiveType.LEAD_PLATING), new OreDictStack(STEEL.shell(), 4), new OreDictStack(RUBBER.pipe(), 12), new ComparableStack(ModItems.motor_desh, 4), new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.CIRCUIT)));
		this.register(new GenericRecipe("ass.precass").setup(1_200, 100).outputItems(new ItemStack(ModBlocks.machine_precass, 1))
				.inputItems(new OreDictStack(STEEL.plateCast(), 8), new OreDictStack(ZR.ingot(), 8), new ComparableStack(ModItems.motor, 4), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.CAPACITOR_BOARD))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.STEEL_PLATING), new OreDictStack(ZR.ingot(), 8), new ComparableStack(ModItems.motor, 4), new ComparableStack(ModItems.circuit, 8, EnumCircuitType.CAPACITOR_BOARD)));
		this.register(new GenericRecipe("ass.sal9000").setup(400, 1000).outputItems(new ItemStack(ModBlocks.machine_supercomputer, 1))
				.inputItems(new OreDictStack(ANY_RESISTANTALLOY.ingot(), 16), new OreDictStack(ANY_PLASTIC.ingot(), 64), new OreDictStack(GOLD.wireDense(), 32), new OreDictStack(CU.pipe(), 8), new ComparableStack(ModItems.circuit, 32, EnumCircuitType.BASIC), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.BISMOID))
				.inputItemsEx(new OreDictStack(ANY_RESISTANTALLOY.ingot(), 16), new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.PLASTIC), new OreDictStack(GOLD.wireDense(), 64), new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.COMPUTER), new ComparableStack(ModItems.circuit, 8, EnumCircuitType.BISMOID)));
		this.register(new GenericRecipe("ass.centrifuge").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_centrifuge, 1))
				.inputItems(new ComparableStack(ModItems.centrifuge_element, 1), new OreDictStack(ANY_PLASTIC.ingot(), 4), new OreDictStack(STEEL.plate(), 8), new OreDictStack(CU.plate(), 4), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ANALOG))
				.inputItemsEx(new ComparableStack(ModItems.centrifuge_element, 1), new OreDictStack(ANY_PLASTIC.ingot(), 4), new ComparableStack(ModItems.item_expensive, 3, EnumExpensiveType.STEEL_PLATING), new OreDictStack(CU.plateCast(), 4), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ANALOG)));
		this.register(new GenericRecipe("ass.gascent").setup(400, 100).outputItems(new ItemStack(ModBlocks.machine_gascent, 1))
				.inputItems(new ComparableStack(ModItems.centrifuge_element, 4), new OreDictStack(ANY_PLASTIC.ingot(), 8), new OreDictStack(DESH.ingot(), 2), new OreDictStack(STEEL.plate(), 8), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ADVANCED.ordinal()))
				.inputItemsEx(new ComparableStack(ModItems.centrifuge_element, 4), new OreDictStack(STEEL.plateWelded(), 4), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.HEAVY_FRAME), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.CIRCUIT))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "gascent"));
		this.register(new GenericRecipe("ass.arcfurnace").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_arc_furnace, 1))
				.inputItems(new OreDictStack(ANY_CONCRETE.any(), 12), new OreDictStack(ANY_PLASTIC.ingot(), 8), new ComparableStack(ModItems.ingot_firebrick, 16),new OreDictStack(STEEL.plateCast(), 8), new ComparableStack(ModBlocks.machine_transformer, 1), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ANALOG.ordinal()))
				.inputItemsEx(new OreDictStack(ANY_CONCRETE.any(), 12), new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.HEAVY_FRAME), new ComparableStack(ModItems.ingot_firebrick, 16), new ComparableStack(ModBlocks.machine_transformer, 1), new ComparableStack(ModItems.circuit, 3, EnumCircuitType.ANALOG.ordinal())));
		this.register(new GenericRecipe("ass.acidizer").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_crystallizer, 1))
				.inputItems(new OreDictStack(STEEL.plateWelded(), 2), new OreDictStack(TI.shell(), 3), new OreDictStack(DESH.ingot(), 4), new ComparableStack(ModItems.motor, 1), new ComparableStack(ModItems.circuit, 2, EnumCircuitType.BASIC))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.HEAVY_FRAME), new OreDictStack(TI.shell(), 3), new ComparableStack(ModItems.motor, 1), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.CIRCUIT)));
		this.register(new GenericRecipe("ass.electrolyzer").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_electrolyser, 1))
				.inputItems(new OreDictStack(STEEL.plateCast(), 8), new OreDictStack(CU.plate(), 16), new OreDictStack(RUBBER.ingot(), 8), new ComparableStack(ModItems.ingot_firebrick, 16), new ComparableStack(ModItems.arc_electrode, 1), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BASIC))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.HEAVY_FRAME), new OreDictStack(RUBBER.ingot(), 8), new ComparableStack(ModItems.ingot_firebrick, 16), new ComparableStack(ModItems.coil_copper, 16), new ComparableStack(ModItems.circuit, 24, EnumCircuitType.ANALOG)));
		this.register(new GenericRecipe("ass.rtg").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_rtg, 1))
				.inputItems(new ComparableStack(ModItems.rtg_unit, 3), new OreDictStack(STEEL.plate(), 4), new OreDictStack(MINGRADE.wireFine(), 16), new OreDictStack(ANY_PLASTIC.ingot(), 4)));
		this.register(new GenericRecipe("ass.derrick").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_well, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 8), new OreDictStack(CU.plateCast(), 2), new OreDictStack(STEEL.pipe(), 4), new ComparableStack(ModItems.motor, 1), new ComparableStack(ModItems.drill_titanium, 1))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.STEEL_PLATING), new OreDictStack(STEEL.pipe(), 4), new ComparableStack(ModItems.motor, 3), new ComparableStack(ModItems.drill_titanium, 1))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "steel"));
		this.register(new GenericRecipe("ass.pumpjack").setup(400, 100).outputItems(new ItemStack(ModBlocks.machine_pumpjack, 1))
				.inputItems(new OreDictStack(DURA.plate(), 8), new OreDictStack(STEEL.plateWelded(), 8), new OreDictStack(STEEL.pipe(), 12), new ComparableStack(ModItems.motor_desh), new ComparableStack(ModItems.drill_titanium, 1))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.HEAVY_FRAME), new OreDictStack(STEEL.pipe(), 12), new ComparableStack(ModItems.motor_desh, 3), new ComparableStack(ModItems.drill_titanium, 1))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "steel"));
		this.register(new GenericRecipe("ass.fracker").setup(600, 100).outputItems(new ItemStack(ModBlocks.machine_fracking_tower, 1))
				.inputItems(new OreDictStack(STEEL.shell(), 24), new OreDictStack(STEEL.pipe(), 12), new ComparableStack(ModBlocks.concrete_smooth, 64), new ComparableStack(ModItems.drill_titanium), new ComparableStack(ModItems.motor_desh, 2), new ComparableStack(ModItems.plate_desh, 24), new ComparableStack(ModItems.circuit, 16, EnumCircuitType.CAPACITOR))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.HEAVY_FRAME), new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.FERRO_PLATING), new OreDictStack(STEEL.pipe(), 12), new ComparableStack(ModBlocks.concrete_smooth, 64), new ComparableStack(ModItems.drill_titanium), new ComparableStack(ModItems.motor_desh, 5), new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.CIRCUIT))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "plastic"));
		this.register(new GenericRecipe("ass.flarestack").setup(100, 100).outputItems(new ItemStack(ModBlocks.machine_flare, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 12), new OreDictStack(CU.plate(), 4), new OreDictStack(STEEL.shell(), 4), new ComparableStack(ModItems.thermo_element, 3))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.STEEL_PLATING), new OreDictStack(CU.plate(), 4), new ComparableStack(ModItems.thermo_element, 3))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "plastic"));
		this.register(new GenericRecipe("ass.refinery").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_refinery, 1))
				.inputItems(new OreDictStack(STEEL.plateWelded(), 3), new OreDictStack(CU.plate(), 8), new OreDictStack(STEEL.shell(), 4), new OreDictStack(STEEL.pipe(), 12), new ComparableStack(ModItems.plate_polymer, 8), new ComparableStack(ModItems.circuit, 3, EnumCircuitType.ANALOG))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.STEEL_PLATING), new OreDictStack(STEEL.pipe(), 12), new ComparableStack(ModItems.plate_polymer, 8), new ComparableStack(ModItems.circuit, 5, EnumCircuitType.ANALOG)));
		this.register(new GenericRecipe("ass.crackingtower").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_catalytic_cracker, 1))
				.inputItems(new ComparableStack(ModBlocks.steel_scaffold, 16), new OreDictStack(STEEL.shell(), 6), new OreDictStack(DESH.ingot(), 12), new OreDictStack(NB.ingot(), 4))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.HEAVY_FRAME), new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.STEEL_PLATING), new OreDictStack(ANY_PLASTIC.ingot(), 16), new OreDictStack(NB.ingot(), 4))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "plastic"));
		this.register(new GenericRecipe("ass.radiolysis").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_radiolysis, 1))
				.inputItems(new OreDictStack(STEEL.shell(), 4), new OreDictStack(ANY_RESISTANTALLOY.ingot(), 4), new OreDictStack(PB.plate(), 12), new OreDictStack(CU.plateCast(), 4), new OreDictStack(RUBBER.ingot(), 8), new ComparableStack(ModItems.thermo_element, 8))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.HEAVY_FRAME), new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.LEAD_PLATING), new OreDictStack(CU.plateCast(), 4), new OreDictStack(RUBBER.ingot(), 16), new ComparableStack(ModItems.thermo_element, 8)));
		this.register(new GenericRecipe("ass.coker").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_coker, 1))
				.inputItems(new OreDictStack(STEEL.plateWelded(), 8), new OreDictStack(STEEL.shell(), 4), new OreDictStack(CU.plate(), 8), new OreDictStack(RUBBER.ingot(), 4), new OreDictStack(NB.ingot(), 4))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.HEAVY_FRAME), new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.STEEL_PLATING), new OreDictStack(RUBBER.ingot(), 16), new OreDictStack(NB.ingot(), 4))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "rubber"));
		this.register(new GenericRecipe("ass.vaccumrefinery").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_vacuum_distill, 1))
				.inputItems(new OreDictStack(STEEL.plateCast(), 16), new OreDictStack(CU.plate(), 16), new OreDictStack(ANY_RESISTANTALLOY.ingot(), 4), new ComparableStack(ModItems.sphere_steel, 1), new OreDictStack(STEEL.pipe(), 12), new ComparableStack(ModItems.motor_desh, 3), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.CHIP_BISMOID))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.BRONZE_TUBES), new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.FERRO_PLATING), new OreDictStack(DURA.pipe(), 16), new ComparableStack(ModItems.motor_bismuth, 3), new ComparableStack(ModItems.circuit, 16, EnumCircuitType.CHIP_BISMOID), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.COMPUTER)));
		this.register(new GenericRecipe("ass.reformer").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_catalytic_reformer, 1))
				.inputItems(new OreDictStack(STEEL.plateCast(), 12), new OreDictStack(CU.plate(), 8), new OreDictStack(NB.ingot(), 8), new OreDictStack(ANY_RESISTANTALLOY.ingot(), 4), new OreDictStack(STEEL.shell(), 3), new OreDictStack(STEEL.pipe(), 8), new ComparableStack(ModItems.motor, 1), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.BISMOID))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.BRONZE_TUBES), new OreDictStack(NB.ingot(), 8), new OreDictStack(ANY_RESISTANTALLOY.ingot(), 4), new OreDictStack(DURA.pipe(), 16), new ComparableStack(ModItems.motor_bismuth, 8), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BISMOID), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.COMPUTER))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "hardplastic"));
		this.register(new GenericRecipe("ass.hydrotreater").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_hydrotreater, 1))
				.inputItems(new OreDictStack(STEEL.plateWelded(), 8), new OreDictStack(CU.plateCast(), 4), new OreDictStack(NB.ingot(), 8), new OreDictStack(ANY_RESISTANTALLOY.ingot(), 4), new OreDictStack(STEEL.shell(), 2), new OreDictStack(STEEL.pipe(), 8), new ComparableStack(ModItems.motor_desh, 2), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.BISMOID))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.BRONZE_TUBES), new OreDictStack(NB.ingot(), 8), new OreDictStack(ANY_RESISTANTALLOY.ingot(), 4), new OreDictStack(DURA.pipe(), 16), new ComparableStack(ModItems.motor_bismuth, 8), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BISMOID), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.COMPUTER))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "hardplastic"));
		this.register(new GenericRecipe("ass.pyrooven").setup(300, 100).outputItems(new ItemStack(ModBlocks.machine_pyrooven, 1))
				.inputItems(new OreDictStack(STEEL.plateWelded(), 16), new OreDictStack(ANY_HARDPLASTIC.ingot(), 24), new OreDictStack(CU.pipe(), 12), new ComparableStack(ModItems.motor_desh, 1), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.BISMOID))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 6, EnumExpensiveType.BRONZE_TUBES), new OreDictStack(ANY_HARDPLASTIC.ingot(), 32), new ComparableStack(ModItems.ingot_cft, 4), new ComparableStack(ModItems.motor_bismuth, 4), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BISMOID), new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.COMPUTER))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "hardplastic"));
		this.register(new GenericRecipe("ass.liquefactor").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_liquefactor, 1))
				.inputItems(new OreDictStack(STEEL.shell(), 4), new OreDictStack(CU.plate(), 12), new OreDictStack(ANY_TAR.any(), 4), new ComparableStack(ModItems.circuit, 12, EnumCircuitType.CAPACITOR), new ComparableStack(ModItems.coil_tungsten, 8))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.HEAVY_FRAME), new OreDictStack(ANY_TAR.any(), 16), new ComparableStack(ModItems.circuit, 16, EnumCircuitType.CAPACITOR)));
		this.register(new GenericRecipe("ass.solidifier").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_solidifier, 1))
				.inputItems(new OreDictStack(STEEL.shell(), 4), new OreDictStack(AL.plate(), 12), new OreDictStack(ANY_PLASTIC.ingot(), 4), new ComparableStack(ModItems.circuit, 12, EnumCircuitType.CAPACITOR), new ComparableStack(ModItems.coil_copper, 4))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.HEAVY_FRAME), new OreDictStack(ANY_PLASTIC.ingot(), 16), new ComparableStack(ModItems.circuit, 16, EnumCircuitType.CAPACITOR)));
		this.register(new GenericRecipe("ass.compressor").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_compressor, 1))
				.inputItems(new OreDictStack(STEEL.plateCast(), 8), new OreDictStack(CU.plate(), 4), new OreDictStack(STEEL.shell(), 2), new ComparableStack(ModItems.motor, 3), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ANALOG))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 3, EnumExpensiveType.STEEL_PLATING), new OreDictStack(STEEL.shell(), 4), new ComparableStack(ModItems.motor, 3), new ComparableStack(ModItems.circuit, 3, EnumCircuitType.ANALOG)));
		this.register(new GenericRecipe("ass.compactcompressor").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_compressor_compact, 1))
				.inputItems(new OreDictStack(STEEL.plateCast(), 8), new OreDictStack(TI.shell(), 4), new OreDictStack(CU.pipe(), 4), new ComparableStack(ModItems.motor, 2), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BASIC))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.STEEL_PLATING), new OreDictStack(CU.pipe(), 16), new ComparableStack(ModItems.motor, 3), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.CIRCUIT)));
		this.register(new GenericRecipe("ass.epress").setup(100, 100).outputItems(new ItemStack(ModBlocks.machine_epress, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 8), new OreDictStack(ANY_RUBBER.ingot(), 4), new ComparableStack(ModItems.part_generic, 2, EnumPartType.PISTON_HYDRAULIC.ordinal()), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.BASIC))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.HEAVY_FRAME), new ComparableStack(ModItems.part_generic, 4, EnumPartType.PISTON_HYDRAULIC.ordinal()), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BASIC)));
		this.register(new GenericRecipe("ass.fel").setup(400, 100).outputItems(new ItemStack(ModBlocks.machine_fel, 1))
				.inputItems(new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.BATTERY_LITHIUM), new OreDictStack(GOLD.wireDense(), 64), new OreDictStack(STEEL.plateCast(), 12), new OreDictStack(ANY_PLASTIC.ingot(), 16), new ComparableStack(ModItems.part_generic, 4, EnumPartType.GLASS_POLARIZED), new ComparableStack(ModItems.circuit, 16, EnumCircuitType.CAPACITOR), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BASIC))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 3, EnumExpensiveType.FERRO_PLATING), new OreDictStack(GOLD.wireDense(), 64), new OreDictStack(ANY_PLASTIC.ingot(), 16), new ComparableStack(ModItems.part_generic, 4, EnumPartType.GLASS_POLARIZED), new ComparableStack(ModItems.item_expensive, 3, EnumExpensiveType.CIRCUIT)));
		this.register(new GenericRecipe("ass.silex").setup(400, 100).outputItems(new ItemStack(ModBlocks.machine_silex, 1))
				.inputItems(new ComparableStack(ModBlocks.glass_quartz, 16), new OreDictStack(STEEL.plateCast(), 8), new OreDictStack(DESH.ingot(), 4), new OreDictStack(RUBBER.ingot(), 8), new OreDictStack(STEEL.pipe(), 8))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.FERRO_PLATING), new ComparableStack(ModBlocks.glass_quartz, 16), new OreDictStack(RUBBER.ingot(), 16)));
		this.register(new GenericRecipe("ass.excavator").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_excavator, 1))
				.inputItems(new ComparableStack(Blocks.stonebrick, 8), new OreDictStack(STEEL.ingot(), 8), new OreDictStack(IRON.ingot(), 8), new ComparableStack(ModItems.motor, 2), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ANALOG)));
		this.register(new GenericRecipe("ass.drillsteel").setup(100, 100).outputItems(new ItemStack(ModItems.drillbit, 1, EnumDrillType.STEEL.ordinal()))
				.inputItems(new OreDictStack(STEEL.ingot(), 12), new OreDictStack(W.ingot(), 4)));
		this.register(new GenericRecipe("ass.drillsteeldiamond").setup(100, 100).outputItems(new ItemStack(ModItems.drillbit, 1, EnumDrillType.STEEL_DIAMOND.ordinal()))
				.inputItems(new ComparableStack(ModItems.drillbit, 1, EnumDrillType.STEEL.ordinal()), new OreDictStack(DIAMOND.dust(), 16)));
		this.register(new GenericRecipe("ass.drilldura").setup(100, 100).outputItems(new ItemStack(ModItems.drillbit, 1, EnumDrillType.HSS.ordinal()))
				.inputItems(new OreDictStack(DURA.ingot(), 12), new OreDictStack(ANY_PLASTIC.ingot(), 12), new OreDictStack(TI.ingot(), 8)));
		this.register(new GenericRecipe("ass.drillduradiamond").setup(100, 100).outputItems(new ItemStack(ModItems.drillbit, 1, EnumDrillType.HSS_DIAMOND.ordinal()))
				.inputItems(new ComparableStack(ModItems.drillbit, 1, EnumDrillType.HSS.ordinal()), new OreDictStack(DIAMOND.dust(), 24)));
		this.register(new GenericRecipe("ass.drilldesh").setup(100, 100).outputItems(new ItemStack(ModItems.drillbit, 1, EnumDrillType.DESH.ordinal()))
				.inputItems(new OreDictStack(DESH.ingot(), 16), new OreDictStack(RUBBER.ingot(), 12), new OreDictStack(NB.ingot(), 4)));
		this.register(new GenericRecipe("ass.drilldeshdiamond").setup(100, 100).outputItems(new ItemStack(ModItems.drillbit, 1, EnumDrillType.DESH_DIAMOND.ordinal()))
				.inputItems(new ComparableStack(ModItems.drillbit, 1, EnumDrillType.DESH.ordinal()), new OreDictStack(DIAMOND.dust(), 32)));
		this.register(new GenericRecipe("ass.drilltc").setup(100, 100).outputItems(new ItemStack(ModItems.drillbit, 1, EnumDrillType.TCALLOY.ordinal()))
				.inputItems(new OreDictStack(ANY_RESISTANTALLOY.ingot(), 20), new OreDictStack(DESH.ingot(), 12), new OreDictStack(RUBBER.ingot(), 8)));
		this.register(new GenericRecipe("ass.drilltcdiamond").setup(100, 100).outputItems(new ItemStack(ModItems.drillbit, 1, EnumDrillType.TCALLOY_DIAMOND.ordinal()))
				.inputItems(new ComparableStack(ModItems.drillbit, 1, EnumDrillType.TCALLOY.ordinal()), new OreDictStack(DIAMOND.dust(), 48)));
		this.register(new GenericRecipe("ass.drillferro").setup(100, 100).outputItems(new ItemStack(ModItems.drillbit, 1, EnumDrillType.FERRO.ordinal()))
				.inputItems(new OreDictStack(FERRO.ingot(), 24), new OreDictStack(ANY_RESISTANTALLOY.ingot(), 12), new OreDictStack(BI.ingot(), 4)));
		this.register(new GenericRecipe("ass.drillferrodiamond").setup(100, 100).outputItems(new ItemStack(ModItems.drillbit, 1, EnumDrillType.FERRO_DIAMOND.ordinal()))
				.inputItems(new ComparableStack(ModItems.drillbit, 1, EnumDrillType.FERRO.ordinal()), new OreDictStack(DIAMOND.dust(), 56)));
		this.register(new GenericRecipe("ass.slopper").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_ore_slopper, 1))
				.inputItems(new OreDictStack(STEEL.plateCast(), 6), new OreDictStack(TI.plate(), 8), new OreDictStack(CU.pipe(), 3), new ComparableStack(ModItems.motor, 3), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ANALOG)));
		this.register(new GenericRecipe("ass.mininglaser").setup(400, 100).outputItems(new ItemStack(ModBlocks.machine_mining_laser, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 16), new OreDictStack(TI.shell(), 4), new OreDictStack(DURA.plate(), 4), new ComparableStack(ModItems.crystal_redstone, 3), new ComparableStack(Items.diamond, 3), new OreDictStack(ANY_PLASTIC.ingot(), 8), new ComparableStack(ModItems.motor, 3))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.HEAVY_FRAME), new OreDictStack(DURA.plate(), 4), new ComparableStack(ModItems.crystal_redstone, 12), new OreDictStack(ANY_PLASTIC.ingot(), 16), new ComparableStack(ModItems.motor_desh, 3)));
		this.register(new GenericRecipe("ass.teleporter").setup(100, 100).outputItems(new ItemStack(ModBlocks.machine_teleporter, 1))
				.inputItems(new OreDictStack(TI.plate(), 12), new OreDictStack(DURA.plate(), 12), new OreDictStack(GOLD.wireFine(), 32), new ComparableStack(ModItems.entanglement_kit, 1), new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.BATTERY_LITHIUM)));
		this.register(new GenericRecipe("ass.radar").setup(300, 100).outputItems(new ItemStack(ModBlocks.machine_radar, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 12), new OreDictStack(ANY_RUBBER.ingot(), 12), new ComparableStack(ModItems.magnetron, 5), new ComparableStack(ModItems.motor, 1), new ComparableStack(ModItems.circuit, 8, EnumCircuitType.BASIC.ordinal()), new ComparableStack(ModItems.crt_display, 4))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.HEAVY_FRAME), new ComparableStack(ModItems.magnetron, 16), new ComparableStack(ModItems.motor, 3), new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.CIRCUIT), new ComparableStack(ModItems.crt_display, 4)));
		this.register(new GenericRecipe("ass.radarlarge").setup(400, 100).outputItems(new ItemStack(ModBlocks.machine_radar_large, 1))
				.inputItems(new OreDictStack(STEEL.plateWelded(), 6), new OreDictStack(ANY_RESISTANTALLOY.ingot(), 4), new OreDictStack(ANY_RUBBER.ingot(), 24), new ComparableStack(ModItems.magnetron, 16), new ComparableStack(ModItems.motor_desh, 1), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.ADVANCED), new ComparableStack(ModItems.crt_display, 4))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.HEAVY_FRAME), new OreDictStack(ANY_RESISTANTALLOY.ingot(), 8), new OreDictStack(ANY_RUBBER.ingot(), 24), new ComparableStack(ModItems.magnetron, 16), new ComparableStack(ModItems.motor_desh, 3), new ComparableStack(ModItems.item_expensive, 6, EnumExpensiveType.CIRCUIT), new ComparableStack(ModItems.crt_display, 4)));
		this.register(new GenericRecipe("ass.forcefield").setup(600, 100).outputItems(new ItemStack(ModBlocks.machine_forcefield, 1))
				.inputItems(new OreDictStack(DURA.plate(), 8), new ComparableStack(ModItems.plate_desh, 4), new ComparableStack(ModItems.coil_gold_torus, 6), new ComparableStack(ModItems.coil_magnetized_tungsten, 12), new ComparableStack(ModItems.motor, 1), new ComparableStack(ModItems.upgrade_radius, 1), new ComparableStack(ModItems.upgrade_health, 1), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.ADVANCED), new ComparableStack(ModBlocks.machine_transformer, 1)));
		this.register(new GenericRecipe("ass.strandcaster").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_strand_caster, 1))
				.inputItems(new ComparableStack(ModItems.ingot_firebrick, 16), new OreDictStack(STEEL.plateCast(), 6), new OreDictStack(CU.plateWelded(), 2), new OreDictStack(STEEL.shell(), 2), new OreDictStack(ANY_CONCRETE.any(), 8))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.STEEL_PLATING), new ComparableStack(ModItems.ingot_firebrick, 16), new OreDictStack(STEEL.shell(), 4), new OreDictStack(ANY_CONCRETE.any(), 8)));
		this.register(new GenericRecipe("ass.assemfac").setup(400, 100).outputItems(new ItemStack(ModBlocks.machine_assembly_factory, 1))
				.inputItems(new OreDictStack(DURA.ingot(), 16), new OreDictStack(ANY_RESISTANTALLOY.ingot(), 8), new OreDictStack(RUBBER.ingot(), 16), new OreDictStack(B.ingot(), 8), new OreDictStack(STEEL.shell(), 4), new ComparableStack(ModItems.motor, 12), new ComparableStack(ModItems.circuit, 16, EnumCircuitType.BASIC))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.HEAVY_FRAME), new OreDictStack(ANY_RESISTANTALLOY.ingot(), 16), new OreDictStack(RUBBER.ingot(), 16), new OreDictStack(B.ingot(), 8), new OreDictStack(STEEL.shell(), 4), new ComparableStack(ModItems.motor, 24), new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.CIRCUIT)));
		this.register(new GenericRecipe("ass.chemfac").setup(400, 100).outputItems(new ItemStack(ModBlocks.machine_chemical_factory, 1))
				.inputItems(new OreDictStack(DURA.ingot(), 16), new OreDictStack(ANY_RESISTANTALLOY.ingot(), 8), new OreDictStack(RUBBER.ingot(), 16), new OreDictStack(STEEL.shell(), 12), new OreDictStack(CU.pipe(), 8), new ComparableStack(ModItems.motor_desh, 4), new ComparableStack(ModItems.coil_tungsten, 16), new ComparableStack(ModItems.circuit, 16, EnumCircuitType.BASIC))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.HEAVY_FRAME), new OreDictStack(ANY_RESISTANTALLOY.ingot(), 16), new OreDictStack(RUBBER.ingot(), 16), new OreDictStack(STEEL.shell(), 12), new OreDictStack(CU.pipe(), 16), new ComparableStack(ModItems.motor_desh, 16), new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.CIRCUIT)));

		// generators
		this.register(new GenericRecipe("ass.dieselgen").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_diesel, 1))
				.inputItems(new OreDictStack(STEEL.shell(), 1), new OreDictStack(CU.plateCast(), 2), new ComparableStack(ModItems.coil_copper, 4))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.STEEL_PLATING), new OreDictStack(CU.pipe(), 2), new ComparableStack(ModItems.coil_copper, 4)));
		this.register(new GenericRecipe("ass.combustiongen").setup(300, 100).outputItems(new ItemStack(ModBlocks.machine_combustion_engine, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 16), new OreDictStack(CU.ingot(), 12), new OreDictStack(GOLD.wireDense(), 8), new ComparableStack(ModItems.canister_empty, 4), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.BASIC))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.HEAVY_FRAME), new OreDictStack(GOLD.wireDense(), 16), new ComparableStack(ModItems.canister_empty, 4), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.CIRCUIT)));
		this.register(new GenericRecipe("ass.pistonsetsteel").setup(200, 100).outputItems(new ItemStack(ModItems.piston_set, 1, EnumPistonType.STEEL.ordinal()))
				.inputItems(new OreDictStack(STEEL.plate(), 16), new OreDictStack(CU.plate(), 4), new OreDictStack(W.ingot(), 8), new OreDictStack(W.bolt(), 16)));
		this.register(new GenericRecipe("ass.pistonsetdura").setup(200, 100).outputItems(new ItemStack(ModItems.piston_set, 1, EnumPistonType.DURA.ordinal()))
				.inputItems(new OreDictStack(DURA.ingot(), 24), new OreDictStack(TI.plate(), 8), new OreDictStack(W.ingot(), 8), new OreDictStack(DURA.bolt(), 16)));
		this.register(new GenericRecipe("ass.pistonsetdesh").setup(200, 100).outputItems(new ItemStack(ModItems.piston_set, 1, EnumPistonType.DESH.ordinal()))
				.inputItems(new OreDictStack(DESH.ingot(), 24), new OreDictStack(ANY_PLASTIC.ingot(), 12), new OreDictStack(CU.plate(), 24), new OreDictStack(W.ingot(), 16), new OreDictStack(DURA.pipe(), 4)));
		this.register(new GenericRecipe("ass.pistonsetstar").setup(200, 100).outputItems(new ItemStack(ModItems.piston_set, 1, EnumPistonType.STARMETAL.ordinal()))
				.inputItems(new OreDictStack(STAR.ingot(), 24), new OreDictStack(RUBBER.ingot(), 16), new OreDictStack(BIGMT.plate(), 24), new OreDictStack(NB.ingot(), 16), new OreDictStack(DURA.pipe(), 4)));
		this.register(new GenericRecipe("ass.turbofan").setup(300, 100).outputItems(new ItemStack(ModBlocks.machine_turbofan, 1))
				.inputItems(new OreDictStack(TI.shell(), 8), new OreDictStack(DURA.pipe(), 4), new OreDictStack(ANY_PLASTIC.ingot(), 12), new ComparableStack(ModItems.turbine_tungsten, 1), new OreDictStack(GOLD.wireDense(), 12), new ComparableStack(ModItems.circuit, 3, EnumCircuitType.BASIC.ordinal()))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 3, EnumExpensiveType.HEAVY_FRAME), new OreDictStack(ANY_PLASTIC.ingot(), 16), new ComparableStack(ModItems.turbine_tungsten, 3), new OreDictStack(GOLD.wireDense(), 16), new ComparableStack(ModItems.item_expensive, 3, EnumExpensiveType.CIRCUIT)));
		this.register(new GenericRecipe("ass.gasturbine").setup(400, 100).outputItems(new ItemStack(ModBlocks.machine_turbinegas, 1))
				.inputItems(new OreDictStack(STEEL.shell(), 10), new OreDictStack(GOLD.wireDense(), 12), new OreDictStack(DURA.pipe(), 4),new OreDictStack(STEEL.pipe(), 4), new ComparableStack(ModItems.turbine_tungsten, 1), new OreDictStack(RUBBER.ingot(), 12), new ComparableStack(ModItems.circuit, 3, EnumCircuitType.BASIC.ordinal()))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.HEAVY_FRAME), new OreDictStack(GOLD.wireDense(), 16), new OreDictStack(DURA.pipe(), 16), new ComparableStack(ModItems.turbine_tungsten, 2), new ComparableStack(ModItems.item_expensive, 3, EnumExpensiveType.CIRCUIT)));
		this.register(new GenericRecipe("ass.hephaestus").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_hephaestus, 1))
				.inputItems(new OreDictStack(STEEL.pipe(), 12), new OreDictStack(STEEL.ingot(), 24), new OreDictStack(CU.plate(), 24), new OreDictStack(NB.ingot(), 4), new OreDictStack(RUBBER.ingot(), 12), new ComparableStack(ModBlocks.glass_quartz, 16))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.HEAVY_FRAME), new OreDictStack(NB.ingot(), 16), new OreDictStack(RUBBER.ingot(), 16), new ComparableStack(ModBlocks.glass_quartz, 16)));
		this.register(new GenericRecipe("ass.iturbine").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_industrial_turbine, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 16), new OreDictStack(RUBBER.ingot(), 4), new ComparableStack(ModItems.turbine_titanium, 2), new OreDictStack(GOLD.wireDense(), 4), new OreDictStack(DURA.pipe(), 4), new ComparableStack(ModItems.circuit, 2, EnumCircuitType.BASIC))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.HEAVY_FRAME), new ComparableStack(ModItems.turbine_titanium, 3), new OreDictStack(GOLD.wireDense(), 16), new OreDictStack(DURA.pipe(), 16), new ComparableStack(ModItems.item_expensive, 3, EnumExpensiveType.CIRCUIT)));
		this.register(new GenericRecipe("ass.leviturbine").setup(600, 100).outputItems(new ItemStack(ModBlocks.machine_chungus, 1))
				.inputItems(new OreDictStack(STEEL.shell(), 6), new OreDictStack(STEEL.plateWelded(), 16), new OreDictStack(TI.plate(), 12), new OreDictStack(ANY_RESISTANTALLOY.ingot(), 16), new ComparableStack(ModItems.turbine_tungsten, 5), new ComparableStack(ModItems.turbine_titanium, 3), new ComparableStack(ModItems.flywheel_beryllium, 1), new OreDictStack(GOLD.wireDense(), 48), new OreDictStack(DURA.pipe(), 16), new OreDictStack(STEEL.pipe(), 16))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.HEAVY_FRAME), new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.FERRO_PLATING), new ComparableStack(ModItems.turbine_tungsten, 5), new ComparableStack(ModItems.turbine_titanium, 12), new ComparableStack(ModItems.flywheel_beryllium, 1), new OreDictStack(GOLD.wireDense(), 64)));
		this.register(new GenericRecipe("ass.radgen").setup(400, 100).outputItems(new ItemStack(ModBlocks.machine_radgen, 1)).setPools(GenericRecipes.POOL_PREFIX_DISCOVER + "radgen")
				.inputItems(new OreDictStack(STEEL.ingot(), 8), new OreDictStack(STEEL.plate(), 32), new ComparableStack(ModItems.coil_magnetized_tungsten, 6), new OreDictStack(MAGTUNG.wireFine(), 24), new ComparableStack(ModItems.circuit, 16, EnumCircuitType.BASIC), new ComparableStack(ModItems.reactor_core, 3), new OreDictStack(STAR.ingot(), 1), new OreDictStack(KEY_RED, 1))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.HEAVY_FRAME), new ComparableStack(ModItems.coil_magnetized_tungsten, 16), new ComparableStack(ModItems.reactor_core, 3), new OreDictStack(STAR.ingot(), 1), new OreDictStack(KEY_RED, 1), new ComparableStack(ModItems.item_expensive, 3, EnumExpensiveType.CIRCUIT)));

		// condensers
		this.register(new GenericRecipe("ass.hpcondenser").setup(600, 100).outputItems(new ItemStack(ModBlocks.machine_condenser_powered, 1))
				.inputItems(new OreDictStack(STEEL.plateWelded(), 8), new OreDictStack(ANY_RESISTANTALLOY.plateWelded(), 4), new OreDictStack(CU.plate(), 16), new ComparableStack(ModItems.motor_desh, 3), new OreDictStack(STEEL.pipe(), 24), new OreDictStack(Fluids.LUBRICANT.getDict(1_000), 4))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.FERRO_PLATING), new ComparableStack(ModItems.motor_desh, 5), new OreDictStack(STEEL.pipe(), 24), new OreDictStack(Fluids.LUBRICANT.getDict(1_000), 16)));

		// batteries
		this.register(new GenericRecipe("ass.capacitorgold").setup(100, 100).outputItems(new ItemStack(ModItems.battery_pack, 1, EnumBatteryPack.CAPACITOR_GOLD.ordinal()))
				.inputItems(new OreDictStack(STEEL.plate(), 8),
						new OreDictStack(GOLD.wireDense(), 16)));
		this.register(new GenericRecipe("ass.capacitorniobium").setup(100, 1_000).outputItems(new ItemStack(ModItems.battery_pack, 1, EnumBatteryPack.CAPACITOR_NIOBIUM.ordinal()))
				.inputItems(new OreDictStack(ANY_PLASTIC.ingot(), 12),
						new OreDictStack(NB.wireDense(), 24)));
		this.register(new GenericRecipe("ass.capacitortantalum").setup(100, 10_000).outputItems(new ItemStack(ModItems.battery_pack, 1, EnumBatteryPack.CAPACITOR_TANTALUM.ordinal()))
				.inputItems(new OreDictStack(ANY_HARDPLASTIC.ingot(), 16),
						new OreDictStack(TA.ingot(), 24)));
		this.register(new GenericRecipe("ass.capacitorbismuth").setup(100, 25_000).outputItems(new ItemStack(ModItems.battery_pack, 1, EnumBatteryPack.CAPACITOR_BISMUTH.ordinal()))
				.inputItems(new OreDictStack(ANY_HARDPLASTIC.ingot(), 24),
						new OreDictStack(BI.ingot(), 24),
						new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CHIP_QUANTUM)));
		this.register(new GenericRecipe("ass.capacitorspark").setup(100, 100_000).outputItems(new ItemStack(ModItems.battery_pack, 1, EnumBatteryPack.CAPACITOR_SPARK.ordinal()))
				.inputItems(new OreDictStack(CMB.plateCast(), 12),
						new ComparableStack(ModItems.powder_spark_mix, 32),
						new ComparableStack(ModItems.pellet_charged, 32),
						new ComparableStack(ModItems.circuit, 16, EnumCircuitType.CHIP_QUANTUM))
				.inputFluids(new FluidStack(Fluids.PERFLUOROMETHYL_COLD, 8_000))
				.outputFluids(new FluidStack(Fluids.PERFLUOROMETHYL, 8_000)));

		// fluid tanks
		this.register(new GenericRecipe("ass.tank").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_fluidtank, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 8), new OreDictStack(STEEL.shell(), 4))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.STEEL_PLATING), new OreDictStack(ANY_TAR.any(), 16)));
		this.register(new GenericRecipe("ass.bat9k").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_bat9000, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 16), new OreDictStack(ANY_RESISTANTALLOY.plateWelded(), 2), new ComparableStack(ModBlocks.steel_scaffold, 16), new OreDictStack(ANY_TAR.any(), 16))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.FERRO_PLATING), new ComparableStack(ModBlocks.steel_scaffold, 16), new OreDictStack(ANY_TAR.any(), 16)));
		this.register(new GenericRecipe("ass.bigasstank").setup(400, 100).outputItems(new ItemStack(ModBlocks.machine_bigasstank, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 32), new OreDictStack(ANY_RESISTANTALLOY.plateWelded(), 4), new ComparableStack(ModBlocks.steel_scaffold, 32), new OreDictStack(ANY_TAR.any(), 32))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.FERRO_PLATING), new ComparableStack(ModBlocks.steel_scaffold, 32), new OreDictStack(ANY_TAR.any(), 32)));
		this.register(new GenericRecipe("ass.orbus").setup(300, 100).outputItems(new ItemStack(ModBlocks.machine_orbus, 1))
				.inputItems(new OreDictStack(ANY_RESISTANTALLOY.plateWelded(), 8), new OreDictStack(BIGMT.plateCast(), 4), new OreDictStack(BSCCO.wireDense(), 8), new ComparableStack(ModItems.battery_sc, 1, EnumBatterySC.PO210))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.FERRO_PLATING), new OreDictStack(BIGMT.plateCast(), 16), new OreDictStack(BSCCO.wireDense(), 16), new ComparableStack(ModItems.battery_sc, 1, EnumBatterySC.PO210)));

		// accelerators
		this.register(new GenericRecipe("ass.cyclotron").setup(600, 100).outputItems(new ItemStack(ModBlocks.machine_cyclotron, 1))
				.inputItems(new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.BATTERY_LITHIUM), new OreDictStack(ND.wireDense(), 32), new OreDictStack(STEEL.plateCast(), 16), new OreDictStack(ANY_PLASTIC.ingot(), 24), new OreDictStack(RUBBER.ingot(), 24), new ComparableStack(ModItems.circuit, 16, EnumCircuitType.BASIC))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.FERRO_PLATING), new OreDictStack(ND.wireDense(), 32), new OreDictStack(AL.plateWelded(), 16), new OreDictStack(RUBBER.ingot(), 32), new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.CIRCUIT)));
		this.register(new GenericRecipe("ass.beamline").setup(200, 100).outputItems(new ItemStack(ModBlocks.pa_beamline, 1))
				.inputItems(new OreDictStack(STEEL.plateCast(), 8), new OreDictStack(CU.plate(), 16), new OreDictStack(GOLD.wireDense(), 4))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.STEEL_PLATING), new OreDictStack(CU.plate(), 16), new OreDictStack(GOLD.wireDense(), 4))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "chip_quantum"));
		this.register(new GenericRecipe("ass.rfc").setup(400, 100).outputItems(new ItemStack(ModBlocks.pa_rfc, 1))
				.inputItems(new ComparableStack(ModBlocks.pa_beamline, 3), new OreDictStack(STEEL.plateCast(), 16), new OreDictStack(CU.plate(), 64), new OreDictStack(ANY_HARDPLASTIC.ingot(), 16), new ComparableStack(ModItems.magnetron, 16))
				.inputItemsEx(new ComparableStack(ModBlocks.pa_beamline, 3), new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.LEAD_PLATING), new OreDictStack(CU.plate(), 64), new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.PLASTIC), new ComparableStack(ModItems.magnetron, 16))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "chip_quantum"));
		this.register(new GenericRecipe("ass.quadrupole").setup(400, 100).outputItems(new ItemStack(ModBlocks.pa_quadrupole, 1))
				.inputItems(new ComparableStack(ModBlocks.pa_beamline, 1), new OreDictStack(STEEL.plateCast(), 16), new OreDictStack(ANY_HARDPLASTIC.ingot(), 16), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.BISMOID))
				.inputItemsEx(new ComparableStack(ModBlocks.pa_beamline, 1), new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.CMB_TUBES), new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.PLASTIC), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BISMOID), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.COMPUTER))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "chip_quantum"));
		this.register(new GenericRecipe("ass.dipole").setup(400, 100).outputItems(new ItemStack(ModBlocks.pa_dipole, 1))
				.inputItems(new ComparableStack(ModBlocks.pa_beamline, 2), new OreDictStack(STEEL.plateCast(), 16), new OreDictStack(ANY_HARDPLASTIC.ingot(), 32), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BISMOID))
				.inputItemsEx(new ComparableStack(ModBlocks.pa_beamline, 2), new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.CMB_TUBES), new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.PLASTIC), new ComparableStack(ModItems.circuit, 16, EnumCircuitType.BISMOID), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.COMPUTER))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "chip_quantum"));
		this.register(new GenericRecipe("ass.source").setup(400, 100).outputItems(new ItemStack(ModBlocks.pa_source, 1))
				.inputItems(new ComparableStack(ModBlocks.pa_beamline, 3), new OreDictStack(STEEL.plateCast(), 16), new OreDictStack(ANY_HARDPLASTIC.ingot(), 16), new ComparableStack(ModItems.magnetron, 16), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.QUANTUM))
				.inputItemsEx(new ComparableStack(ModBlocks.pa_beamline, 3), new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.CMB_TUBES), new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.PLASTIC), new ComparableStack(ModItems.magnetron, 16), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.QUANTUM), new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.COMPUTER))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "chip_quantum"));
		this.register(new GenericRecipe("ass.detector").setup(400, 100).outputItems(new ItemStack(ModBlocks.pa_detector, 1))
				.inputItems(new ComparableStack(ModBlocks.pa_beamline, 3), new OreDictStack(STEEL.plateCast(), 24), new OreDictStack(GOLD.wireDense(), 16), new OreDictStack(ANY_HARDPLASTIC.ingot(), 16), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.QUANTUM))
				.inputItemsEx(new ComparableStack(ModBlocks.pa_beamline, 3), new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.CMB_TUBES), new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.PLASTIC), new OreDictStack(GOLD.wireDense(), 64), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.QUANTUM), new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.COMPUTER))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "chip_quantum"));
		this.register(new GenericRecipe("ass.pagold").setup(400, 100).outputItems(new ItemStack(ModItems.pa_coil, 1, EnumCoilType.GOLD.ordinal())).inputItems(new OreDictStack(GOLD.wireDense(), 64), new OreDictStack(GOLD.wireDense(), 64)));
		this.register(new GenericRecipe("ass.panbti").setup(400, 100).outputItems(new ItemStack(ModItems.pa_coil, 1, EnumCoilType.NIOBIUM.ordinal())).inputItems(new OreDictStack(NB.wireDense(), 64), new OreDictStack(TI.wireDense(), 64)));
		this.register(new GenericRecipe("ass.pabscco").setup(400, 100).outputItems(new ItemStack(ModItems.pa_coil, 1, EnumCoilType.BSCCO.ordinal())).inputItems(new OreDictStack(BSCCO.wireDense(), 64), new OreDictStack(ANY_PLASTIC.ingot(), 64)));
		this.register(new GenericRecipe("ass.pachlorophyte").setup(400, 100).outputItems(new ItemStack(ModItems.pa_coil, 1, EnumCoilType.CHLOROPHYTE.ordinal())).inputItems(new OreDictStack(CU.wireDense(), 64), new OreDictStack(CU.wireDense(), 64), new ComparableStack(ModItems.powder_chlorophyte, 16)));
		this.register(new GenericRecipe("ass.exposurechamber").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_exposure_chamber, 1))
				.inputItems(new OreDictStack(AL.plateCast(), 12), new OreDictStack(ANY_RESISTANTALLOY.ingot(), 4), new OreDictStack(ANY_HARDPLASTIC.ingot(), 12), new OreDictStack(GOLD.wireDense(), 32), new ComparableStack(ModItems.motor_desh, 2), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BISMOID), new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.CAPACITOR_TANTALUM), new ComparableStack(ModBlocks.glass_quartz, 16))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.LEAD_PLATING), new OreDictStack(ANY_HARDPLASTIC.ingot(), 24), new OreDictStack(GOLD.wireDense(), 32), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BISMOID), new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.COMPUTER))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "chip_quantum"));

		// pile
		this.register(new GenericRecipe("ass.pileblock").setup(20, 250).outputItems(new ItemStack(ModBlocks.pile_brick, 1))
				.inputItems(new OreDictStack(KEY_PLANKS, 1), new OreDictStack(GRAPHITE.ingot(), 2), new OreDictStack(STEEL.bolt(), 2))
				.inputItemsEx(new OreDictStack(KEY_PLANKS, 1), new OreDictStack(GRAPHITE.ingot(), 8), new OreDictStack(STEEL.plate(), 1)));

		// reactors
		this.register(new GenericRecipe("ass.cirnox").setup(600, 100).outputItems(new ItemStack(ModBlocks.reactor_zirnox, 1))
				.inputItems(new OreDictStack(STEEL.shell(), 4), new OreDictStack(STEEL.pipe(), 8), new OreDictStack(B.ingot(), 8), new OreDictStack(GRAPHITE.ingot(), 16), new OreDictStack(RUBBER.ingot(), 16), new OreDictStack(ANY_CONCRETE.any(), 16), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BASIC))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.LEAD_PLATING), new OreDictStack(GRAPHITE.ingot(), 16), new OreDictStack(RUBBER.ingot(), 16), new OreDictStack(ANY_CONCRETE.any(), 16), new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.CIRCUIT)));
		this.register(new GenericRecipe("ass.rbmk").setup(100, 100).outputItems(new ItemStack(ModBlocks.rbmk_blank, 1))
				.inputItems(new ComparableStack(ModBlocks.concrete_asbestos, 4), new OreDictStack(STEEL.plateCast(), 2), new OreDictStack(CU.plate(), 4), new OreDictStack(RUBBER.ingot(), 2))
				.inputItemsEx(new ComparableStack(ModBlocks.concrete_asbestos, 4), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.LEAD_PLATING), new OreDictStack(CU.plate(), 16))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "ferrouranium"));
		this.register(new GenericRecipe("ass.rbmkautoloader").setup(100, 100).outputItems(new ItemStack(ModBlocks.rbmk_autoloader, 1))
				.inputItems(new OreDictStack(STEEL.plateWelded(), 4), new OreDictStack(PB.plateCast(), 4), new OreDictStack(B.ingot(), 4), new ComparableStack(ModItems.motor, 3))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.FERRO_PLATING), new ComparableStack(ModItems.motor_desh, 3))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "ferrouranium"));

		// PWR
		this.register(new GenericRecipe("ass.pwrfuel").setup(200, 500).outputItems(new ItemStack(ModBlocks.pwr_fuel, 4))
				.inputItems(new OreDictStack(PB.plateCast(), 4), new OreDictStack(ZR.plateWelded(), 2))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.LEAD_PLATING), new OreDictStack(ZR.plateWelded(), 2)));
		this.register(new GenericRecipe("ass.pwrcontrol").setup(200, 500).outputItems(new ItemStack(ModBlocks.pwr_control, 4))
				.inputItems(new OreDictStack(STEEL.plateCast(), 2), new OreDictStack(B.ingot(), 4), new ComparableStack(ModItems.motor, 1))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.STEEL_PLATING), new OreDictStack(B.ingot(), 4), new ComparableStack(ModItems.motor, 1)));
		this.register(new GenericRecipe("ass.pwrchannel").setup(200, 500).outputItems(new ItemStack(ModBlocks.pwr_channel, 4))
				.inputItems(new OreDictStack(STEEL.pipe(), 4), new OreDictStack(CU.plate(), 4))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.STEEL_PLATING), new OreDictStack(STEEL.pipe(), 4)));
		this.register(new GenericRecipe("ass.pwrheatex").setup(200, 500).outputItems(new ItemStack(ModBlocks.pwr_heatex, 4))
				.inputItems(new OreDictStack(CU.plateCast(), 4), new ComparableStack(ModItems.motor, 1))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.STEEL_PLATING), new OreDictStack(CU.plateCast(), 4))
				.inputFluidsEx(new FluidStack(Fluids.PERFLUOROMETHYL, 4_000)));
		this.register(new GenericRecipe("ass.pwrheatsink").setup(200, 500).outputItems(new ItemStack(ModBlocks.pwr_heatsink, 4))
				.inputItems(new OreDictStack(BIGMT.plateCast(), 4), new OreDictStack(CU.plateCast(), 4))
				.inputItemsEx(new OreDictStack(BIGMT.plateCast(), 4), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.FERRO_PLATING)));
		this.register(new GenericRecipe("ass.pwrreflector").setup(200, 500).outputItems(new ItemStack(ModBlocks.pwr_reflector, 4))
				.inputItems(new OreDictStack(STEEL.plateCast(), 2), new ComparableStack(ModItems.neutron_reflector, 4))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.STEEL_PLATING), new ComparableStack(ModItems.neutron_reflector, 16)));
		this.register(new GenericRecipe("ass.pwrreflectoralt").setup(200, 500).outputItems(new ItemStack(ModBlocks.pwr_reflector, 4))
				.inputItems(new OreDictStack(STEEL.plateCast(), 2), new OreDictStack(WEAPONSTEEL.plate(), 16))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.STEEL_PLATING), new OreDictStack(WEAPONSTEEL.plate(), 32)));
		this.register(new GenericRecipe("ass.pwrcasing").setup(200, 500).outputItems(new ItemStack(ModBlocks.pwr_casing, 4))
				.inputItems(new OreDictStack(PB.plate(), 4), new OreDictStack(ANY_CONCRETE.any(), 4))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.LEAD_PLATING), new OreDictStack(ANY_CONCRETE.any(), 4)));
		this.register(new GenericRecipe("ass.pwrcontroller").setup(200, 500).outputItems(new ItemStack(ModBlocks.pwr_controller, 1))
				.inputItems(new OreDictStack(PB.plateCast(), 4), new OreDictStack(RUBBER.ingot(), 4), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BASIC))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.LEAD_PLATING), new ComparableStack(ModItems.item_expensive, 3, EnumExpensiveType.CIRCUIT)));
		this.register(new GenericRecipe("ass.pwrport").setup(200, 500).outputItems(new ItemStack(ModBlocks.pwr_port, 4))
				.inputItems(new OreDictStack(PB.plate(), 4), new OreDictStack(ANY_CONCRETE.any(), 4), new OreDictStack(STEEL.pipe(), 4))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.LEAD_PLATING), new OreDictStack(ANY_CONCRETE.any(), 4), new OreDictStack(STEEL.pipe(), 4)));
		this.register(new GenericRecipe("ass.pwrneutronsource").setup(200, 500).outputItems(new ItemStack(ModBlocks.pwr_neutron_source, 1))
				.inputItems(new OreDictStack(ZR.plateWelded(), 1), new ComparableStack(ModItems.billet_ra226be, 3))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.LEAD_PLATING), new OreDictStack(ZR.plateWelded(), 1), new ComparableStack(ModItems.billet_ra226be, 3)));

		// fusion reactor
		this.register(new GenericRecipe("ass.fusioncore").setup(600, 100).outputItems(new ItemStack(ModBlocks.struct_torus_core, 1))
				.inputItems(new OreDictStack(ANY_RESISTANTALLOY.plateWelded(), 8), new OreDictStack(ANY_HARDPLASTIC.ingot(), 32), new ComparableStack(ModItems.circuit, 8, EnumCircuitType.BISMOID), new ComparableStack(ModItems.drive, 4, EnumDriveType.FLASH_PARTICLESIM))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.BRONZE_TUBES), new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.PLASTIC), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.COMPUTER), new ComparableStack(ModItems.circuit, 8, EnumCircuitType.BISMOID), new ComparableStack(ModItems.drive, 16, EnumDriveType.FLASH_PARTICLESIM))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "tcalloy"));
		this.register(new GenericRecipe("ass.fusionbscco").setup(100, 100).outputItems(new ItemStack(ModBlocks.fusion_component, 2, 0))
				.inputItems(new OreDictStack(BSCCO.wireDense(), 1), new OreDictStack(CU.pipe(), 1), new OreDictStack(ANY_RESISTANTALLOY.ingot(), 1), new OreDictStack(ANY_PLASTIC.ingot(), 4))
				.inputItemsEx(new OreDictStack(BSCCO.wireDense(), 4), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.FERRO_PLATING), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.PLASTIC))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "tcalloy"));
		this.register(new GenericRecipe("ass.fusionblanket").setup(100, 100).outputItems(new ItemStack(ModBlocks.fusion_component, 4, 2))
				.inputItems(new OreDictStack(W.plateWelded(), 1), new OreDictStack(STEEL.plateWelded(), 2), new OreDictStack(BE.ingot(), 4))
				.inputItemsEx(new OreDictStack(W.plateWelded(), 4), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.HEAVY_FRAME), new OreDictStack(BE.ingot(), 4))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "tcalloy"));
		this.register(new GenericRecipe("ass.fusionpipes").setup(100, 100).outputItems(new ItemStack(ModBlocks.fusion_component, 4, 3))
				.inputItems(new OreDictStack(ANY_HARDPLASTIC.ingot(), 4), new OreDictStack(CU.pipe(), 2), new ComparableStack(ModItems.motor, 2), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.BASIC))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.PLASTIC), new OreDictStack(CU.pipe(), 4), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.CIRCUIT))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "tcalloy"));

		this.register(new GenericRecipe("ass.fusionklystron").setup(300, 100).outputItems(new ItemStack(ModBlocks.fusion_klystron, 1))
				.inputItems(new OreDictStack(W.plateWelded(), 4), new OreDictStack(ANY_RESISTANTALLOY.plateCast(), 16), new OreDictStack(CU.plate(), 32), new OreDictStack(ANY_HARDPLASTIC.ingot(), 16), new OreDictStack(BSCCO.wireDense(), 8), new ComparableStack(ModItems.circuit, 2, EnumCircuitType.BISMOID))
				.inputItemsEx(new OreDictStack(BSCCO.wireDense(), 32), new ComparableStack(ModItems.item_expensive, 16, EnumExpensiveType.FERRO_PLATING), new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.PLASTIC), new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.COMPUTER)));
		this.register(new GenericRecipe("ass.fusioncollector").setup(300, 100).outputItems(new ItemStack(ModBlocks.fusion_collector, 1))
				.inputItems(new OreDictStack(ANY_RESISTANTALLOY.plateCast(), 4), new OreDictStack(STEEL.plate(), 16), new OreDictStack(GRAPHITE.ingot(), 16), new OreDictStack(ANY_HARDPLASTIC.ingot(), 4))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.FERRO_PLATING), new OreDictStack(GRAPHITE.ingot(), 64), new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.PLASTIC)));
		this.register(new GenericRecipe("ass.fusionbreeder").setup(300, 100).outputItems(new ItemStack(ModBlocks.fusion_breeder, 1))
				.inputItems(new OreDictStack(ANY_RESISTANTALLOY.plateCast(), 4), new OreDictStack(STEEL.pipe(), 4), new OreDictStack(B.ingot(), 16), new OreDictStack(ANY_HARDPLASTIC.ingot(), 16))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.FERRO_PLATING), new OreDictStack(B.ingot(), 64), new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.PLASTIC)));
		this.register(new GenericRecipe("ass.fusionboiler").setup(300, 100).outputItems(new ItemStack(ModBlocks.fusion_boiler, 1))
				.inputItems(new OreDictStack(ANY_RESISTANTALLOY.plateCast(), 16), new OreDictStack(CU.shell(), 16), new OreDictStack(STEEL.pipe(), 8), new OreDictStack(ANY_HARDPLASTIC.ingot(), 16))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.FERRO_PLATING), new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.HEAVY_FRAME), new ComparableStack(ModItems.item_expensive, 16, EnumExpensiveType.PLASTIC)));
		this.register(new GenericRecipe("ass.fusionmhdt").setup(1_200, 100).outputItems(new ItemStack(ModBlocks.fusion_mhdt, 1))
				.inputItems(new OreDictStack(ANY_RESISTANTALLOY.plateWelded(), 16), new OreDictStack(CU.plateWelded(), 64), new OreDictStack(ANY_BISMOIDBRONZE.plateCast(), 16), new OreDictStack(SBD.wireDense(), 64), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.QUANTUM))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 16, EnumExpensiveType.FERRO_PLATING), new ComparableStack(ModItems.item_expensive, 16, EnumExpensiveType.PLASTIC), new OreDictStack(ANY_BISMOIDBRONZE.plateCast(), 32), new ComparableStack(ModItems.circuit, 8, EnumCircuitType.QUANTUM))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "chlorophyte"));
		this.register(new GenericRecipe("ass.fusioncoupler").setup(300, 100).outputItems(new ItemStack(ModBlocks.fusion_coupler, 1))
				.inputItems(new OreDictStack(ANY_RESISTANTALLOY.plateWelded(), 4), new OreDictStack(CU.plate(), 32), new OreDictStack(BSCCO.wireDense(), 16), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BISMOID))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.FERRO_PLATING), new OreDictStack(BSCCO.wireDense(), 16), new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.COMPUTER)));
		this.register(new GenericRecipe("ass.fusionplasmaforge").setup(1_200, 100).outputItems(new ItemStack(ModBlocks.fusion_plasma_forge, 1))
				.inputItems(new OreDictStack(ANY_RESISTANTALLOY.plateWelded(), 8), new OreDictStack(BSCCO.wireDense(), 32), new OreDictStack(ANY_BISMOIDBRONZE.plateCast(), 16), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BISMOID))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 16, EnumExpensiveType.FERRO_PLATING), new ComparableStack(ModItems.item_expensive, 16, EnumExpensiveType.PLASTIC), new OreDictStack(BSCCO.wireDense(), 32), new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.COMPUTER))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "chlorophyte"));

		// watz
		this.register(new GenericRecipe("ass.watzrod").setup(200, 100).outputItems(new ItemStack(ModBlocks.watz_element, 3))
				.inputItems(new OreDictStack(STEEL.plateCast(), 2), new OreDictStack(ZR.ingot(), 2), new OreDictStack(BIGMT.ingot(), 2), new OreDictStack(ANY_HARDPLASTIC.ingot(), 4))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 3, EnumExpensiveType.FERRO_PLATING), new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.PLASTIC), new OreDictStack(BIGMT.plateCast(), 3), new OreDictStack(ZR.plateCast(), 3))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "tcalloy"));
		this.register(new GenericRecipe("ass.watzcooler").setup(200, 100).outputItems(new ItemStack(ModBlocks.watz_cooler, 3))
				.inputItems(new OreDictStack(STEEL.plateCast(), 2), new OreDictStack(CU.plateCast(), 4), new OreDictStack(RUBBER.ingot(), 2))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 3, EnumExpensiveType.FERRO_PLATING), new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.PLASTIC))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "tcalloy"));
		this.register(new GenericRecipe("ass.watzcasing").setup(100, 100).outputItems(new ItemStack(ModBlocks.watz_end, 3))
				.inputItems(new OreDictStack(ANY_RESISTANTALLOY.plateWelded()), new OreDictStack(B.ingot(), 3), new OreDictStack(STEEL.plateWelded(), 2))
				.inputItemsEx(new ComparableStack(ModItems.item_expensive, 6, EnumExpensiveType.FERRO_PLATING), new OreDictStack(ANY_RESISTANTALLOY.plateWelded()), new OreDictStack(STEEL.plateWelded(), 2))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "tcalloy"));

		// upgrades
		if(no528) {
			this.register(new GenericRecipe("ass.overdrive1").setup(200, 100).outputItems(new ItemStack(ModItems.upgrade_overdrive_1, 1))
					.inputItems(new ComparableStack(ModItems.upgrade_speed_3, 1), new ComparableStack(ModItems.upgrade_effect_3, 1), new OreDictStack(BIGMT.ingot(), 16), new OreDictStack(ANY_HARDPLASTIC.ingot(), 16), new ComparableStack(ModItems.circuit, 16, EnumCircuitType.ADVANCED)));
			this.register(new GenericRecipe("ass.overdrive2").setup(600, 100).outputItems(new ItemStack(ModItems.upgrade_overdrive_2, 1))
					.inputItems(new ComparableStack(ModItems.upgrade_overdrive_1, 1), new ComparableStack(ModItems.upgrade_speed_3, 1), new ComparableStack(ModItems.upgrade_effect_3, 1), new OreDictStack(BIGMT.ingot(), 16), new ComparableStack(ModItems.ingot_cft, 8), new ComparableStack(ModItems.circuit, 16, EnumCircuitType.CAPACITOR_BOARD)));
			this.register(new GenericRecipe("ass.overdrive3").setup(1_200, 100).outputItems(new ItemStack(ModItems.upgrade_overdrive_3, 1))
					.inputItems(new ComparableStack(ModItems.upgrade_overdrive_2, 1), new ComparableStack(ModItems.upgrade_speed_3, 1), new ComparableStack(ModItems.upgrade_effect_3, 1), new OreDictStack(ANY_BISMOIDBRONZE.ingot(), 16), new ComparableStack(ModItems.ingot_cft, 16), new ComparableStack(ModItems.circuit, 16, EnumCircuitType.BISMOID)));
		}

		// rancid shit mob spawners
		this.register(new GenericRecipe("ass.chopper").setup(1_200, 100).outputItems(new ItemStack(ModItems.spawn_chopper, 1))
				.inputItems(new OreDictStack(CMB.plateCast(), 24), new OreDictStack(STEEL.plate(), 32), new OreDictStack(MAGTUNG.wireFine(), 48), new ComparableStack(ModItems.motor_desh, 5), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CONTROLLER_ADVANCED)));
		this.register(new GenericRecipe("ass.ballsotron").setup(1_200, 100).outputItems(new ItemStack(ModItems.spawn_worm, 1))
				.inputItems(new OreDictStack(TI.plateWelded(), 32), new OreDictStack(RUBBER.ingot(), 64), new ComparableStack(ModItems.motor, 64), new OreDictStack(GOLD.wireDense(), 64), new OreDictStack(U238.block(), 10), new ComparableStack(ModItems.mech_key, 1)));

		// weapon parts
		this.register(new GenericRecipe("ass.clusterpellets").setup(50, 100).outputItems(new ItemStack(ModItems.pellet_cluster, 1))
				.inputItems(new OreDictStack(STEEL.plate(), 4), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 1)));
		this.register(new GenericRecipe("ass.buckshot").setup(50, 100).outputItems(new ItemStack(ModItems.pellet_buckshot, 1))
				.inputItems(new OreDictStack(PB.nugget(), 6)));

		// bombs
		this.register(new GenericRecipe("ass.minenaval").setup(300, 100).outputItems(new ItemStack(ModBlocks.mine_naval, 1))
				.inputItems(new ComparableStack(ModItems.sphere_steel, 1), new OreDictStack(STEEL.pipe(), 3), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ADVANCED), new OreDictStack(ANY_PLASTICEXPLOSIVE.ingot(), 24)));
		this.register(new GenericRecipe("ass.gadget").setup(300, 100).outputItems(new ItemStack(ModBlocks.nuke_gadget, 1))
				.inputItems(new ComparableStack(ModItems.sphere_steel, 1), new ComparableStack(ModItems.fins_flat, 2), new ComparableStack(ModItems.pedestal_steel, 1), new ComparableStack(ModItems.circuit, 3, EnumCircuitType.CONTROLLER), new OreDictStack(KEY_GRAY, 8))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));
		this.register(new GenericRecipe("ass.littleboy").setup(300, 100).outputItems(new ItemStack(ModBlocks.nuke_boy, 1))
				.inputItems(new OreDictStack(STEEL.shell(), 2), new ComparableStack(ModItems.fins_small_steel, 1), new ComparableStack(ModItems.circuit, 2, EnumCircuitType.CONTROLLER), new OreDictStack(KEY_BLUE, 4))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));
		this.register(new GenericRecipe("ass.fatman").setup(300, 100).outputItems(new ItemStack(ModBlocks.nuke_man, 1))
				.inputItems(new ComparableStack(ModItems.sphere_steel, 1), new OreDictStack(STEEL.shell(), 2), new ComparableStack(ModItems.fins_big_steel, 1), new ComparableStack(ModItems.circuit, 3, EnumCircuitType.CONTROLLER), new OreDictStack(KEY_YELLOW, 6))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));
		this.register(new GenericRecipe("ass.ivymike").setup(600, 100).outputItems(new ItemStack(ModBlocks.nuke_mike, 1))
				.inputItems(new ComparableStack(ModItems.sphere_steel, 1), new OreDictStack(AL.shell(), 4), new ComparableStack(ModItems.circuit, 8, EnumCircuitType.CONTROLLER_ADVANCED), new OreDictStack(KEY_LIGHTGRAY, 16))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));
		this.register(new GenericRecipe("ass.tsarbomba").setup(1_200, 100).outputItems(new ItemStack(ModBlocks.nuke_tsar, 1))
				.inputItems(new ComparableStack(ModItems.sphere_steel, 1), new OreDictStack(TI.shell(), 6), new OreDictStack(STEEL.shell(), 2), new ComparableStack(ModItems.fins_tri_steel, 1), new ComparableStack(ModItems.circuit, 16, EnumCircuitType.CONTROLLER_ADVANCED), new OreDictStack(KEY_BLACK, 8))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));
		this.register(new GenericRecipe("ass.ninadidnothingwrong").setup(300, 100).outputItems(new ItemStack(ModBlocks.nuke_prototype, 1))
				.inputItems(new ComparableStack(ModItems.dysfunctional_reactor, 1), new OreDictStack(STEEL.shell(), 2), new ComparableStack(ModItems.ingot_euphemium, 3), new ComparableStack(ModItems.circuit, 8, EnumCircuitType.CONTROLLER_ADVANCED))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));
		this.register(new GenericRecipe("ass.fleija").setup(300, 100).outputItems(new ItemStack(ModBlocks.nuke_fleija, 1))
				.inputItems(new OreDictStack(AL.shell(), 1), new ComparableStack(ModItems.fins_quad_titanium, 1), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CONTROLLER), new OreDictStack(KEY_WHITE, 4))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));
		this.register(new GenericRecipe("ass.solinium").setup(300, 100).outputItems(new ItemStack(ModBlocks.nuke_solinium, 1))
				.inputItems(new OreDictStack(STEEL.shell(), 2), new ComparableStack(ModItems.fins_quad_titanium, 1), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CONTROLLER), new OreDictStack(KEY_GRAY, 8))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));
		this.register(new GenericRecipe("ass.n2mine").setup(200, 100).outputItems(new ItemStack(ModBlocks.nuke_n2, 1))
				.inputItems(new OreDictStack(STEEL.shell(), 6), new OreDictStack(MAGTUNG.wireFine(), 12), new ComparableStack(ModItems.circuit, 2, EnumCircuitType.CONTROLLER), new OreDictStack(KEY_GREEN, 8))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));
		this.register(new GenericRecipe("ass.balefirebomb").setup(400, 100).outputItems(new ItemStack(ModBlocks.nuke_fstbmb, 1))
				.inputItems(new ComparableStack(ModItems.sphere_steel, 1), new OreDictStack(TI.shell(), 6), new ComparableStack(ModItems.fins_big_steel, 1), new ComparableStack(ModItems.powder_magic, 8), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.CONTROLLER_ADVANCED), new OreDictStack(KEY_GRAY, 8))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));
		this.register(new GenericRecipe("ass.customnuke").setup(300, 100).outputItems(new ItemStack(ModBlocks.nuke_custom, 1))
				.inputItems(new OreDictStack(STEEL.shell(), 2), new ComparableStack(ModItems.fins_small_steel, 1), new ComparableStack(ModItems.circuit, 8, EnumCircuitType.CONTROLLER_ADVANCED), new OreDictStack(KEY_GRAY, 4))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));
		this.register(new GenericRecipe("ass.levibomb").setup(200, 100).outputItems(new ItemStack(ModBlocks.float_bomb, 1))
				.inputItems(new OreDictStack(TI.plate(), 12), new OreDictStack(SA326.nugget(), 3), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.ADVANCED), new OreDictStack(GOLD.wireDense(), 8)));
		this.register(new GenericRecipe("ass.endobomb").setup(200, 100).outputItems(new ItemStack(ModBlocks.therm_endo, 1))
				.inputItems(new OreDictStack(TI.plate(), 12), new ComparableStack(ModItems.powder_ice, 32), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ADVANCED), new ComparableStack(ModItems.coil_gold, 4)));
		this.register(new GenericRecipe("ass.exobomb").setup(200, 100).outputItems(new ItemStack(ModBlocks.therm_exo, 1))
				.inputItems(new OreDictStack(TI.plate(), 12), new OreDictStack(P_RED.dust(), 32), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ADVANCED), new ComparableStack(ModItems.coil_gold, 4)));

		// bomb parts
		this.register(new GenericRecipe("ass.explosivelenses1").setup(400, 100).outputItems(new ItemStack(ModItems.early_explosive_lenses, 1))
				.inputItems(new OreDictStack(AL.plate(), 8), new ComparableStack(ModBlocks.det_cord, 8), new OreDictStack(BIGMT.plate(), 2), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 20), new OreDictStack(ANY_PLASTIC.ingot(), 4)));
		this.register(new GenericRecipe("ass.explosivelenses2").setup(400, 100).outputItems(new ItemStack(ModItems.explosive_lenses, 1))
				.inputItems(new OreDictStack(AL.plate(), 8), new OreDictStack(ANY_PLASTICEXPLOSIVE.ingot(), 4), new ComparableStack(ModItems.neutron_reflector, 2), new ComparableStack(ModItems.ball_tatb, 16), new OreDictStack(RUBBER.ingot(), 2)));
		this.register(new GenericRecipe("ass.wiring").setup(200, 100).outputItems(new ItemStack(ModItems.gadget_wireing, 1))
				.inputItems(new OreDictStack(GOLD.wireFine(), 24)));
		this.register(new GenericRecipe("ass.core1").setup(1_200, 100).outputItems(new ItemStack(ModItems.gadget_core, 1))
				.inputItems(new OreDictStack(PU239.nugget(), 7), new OreDictStack(U238.nugget(), 3)));
		this.register(new GenericRecipe("ass.boyshield").setup(200, 100).outputItems(new ItemStack(ModItems.boy_shielding, 1))
				.inputItems(new ComparableStack(ModItems.neutron_reflector, 12), new OreDictStack(STEEL.plate(), 4)));
		this.register(new GenericRecipe("ass.boytarget").setup(200, 100).outputItems(new ItemStack(ModItems.boy_target, 1))
				.inputItems(new OreDictStack(U235.nugget(), 18)));
		this.register(new GenericRecipe("ass.boybullet").setup(200, 100).outputItems(new ItemStack(ModItems.boy_bullet, 1))
				.inputItems(new OreDictStack(U235.nugget(), 9)));
		this.register(new GenericRecipe("ass.boypropellant").setup(200, 100).outputItems(new ItemStack(ModItems.boy_propellant, 1))
				.inputItems(new ComparableStack(ModItems.cordite, 8), new OreDictStack(IRON.plate(), 8), new OreDictStack(AL.plate(), 4), new OreDictStack(MINGRADE.wireFine(), 4)));
		this.register(new GenericRecipe("ass.boyigniter").setup(200, 100).outputItems(new ItemStack(ModItems.boy_igniter, 1))
				.inputItems(new OreDictStack(AL.shell(), 3), new OreDictStack(DURA.plateCast(), 1), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ADVANCED.ordinal()), new OreDictStack(MINGRADE.wireFine(), 16)));
		this.register(new GenericRecipe("ass.manigniter").setup(200, 100).outputItems(new ItemStack(ModItems.man_igniter, 1))
				.inputItems(new ComparableStack(ModItems.circuit, 3, EnumCircuitType.ADVANCED.ordinal()), new OreDictStack(GOLD.wireFine(), 24)));
		this.register(new GenericRecipe("ass.mancore").setup(1_200, 100).outputItems(new ItemStack(ModItems.man_core, 1))
				.inputItems(new OreDictStack(PU239.nugget(), 8), new OreDictStack(BE.nugget(), 2)));
		this.register(new GenericRecipe("ass.mikecore").setup(1_200, 100).outputItems(new ItemStack(ModItems.mike_core, 1))
				.inputItems(new OreDictStack(U238.nugget(), 24), new OreDictStack(PB.plate(), 6)));
		this.register(new GenericRecipe("ass.mikedeut").setup(600, 100).outputItems(new ItemStack(ModItems.mike_deut, 1))
				.inputItems(new OreDictStack(WEAPONSTEEL.plate(), 16), new OreDictStack(TI.plate(), 16))
				.inputFluids(new FluidStack(Fluids.DEUTERIUM, 10_000)));
		this.register(new GenericRecipe("ass.mikecooler").setup(300, 100).outputItems(new ItemStack(ModItems.mike_cooling_unit, 1))
				.inputItems(new OreDictStack(DURA.plate(), 8), new ComparableStack(ModItems.coil_copper, 5), new ComparableStack(ModItems.coil_tungsten, 5), new ComparableStack(ModItems.motor, 2)));
		this.register(new GenericRecipe("ass.fleijaigniter").setup(200, 100).outputItems(new ItemStack(ModItems.fleija_igniter, 1))
				.inputItems(new OreDictStack(TI.plate(), 6), new OreDictStack(SA326.wireFine(), 2), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ADVANCED.ordinal())));
		this.register(new GenericRecipe("ass.fleijacore").setup(600, 100).outputItems(new ItemStack(ModItems.fleija_core, 1))
				.inputItems(new OreDictStack(U235.nugget(), 8), new OreDictStack(NP237.nugget(), 2), new OreDictStack(BE.nugget(), 4), new ComparableStack(ModItems.coil_copper, 2)));
		this.register(new GenericRecipe("ass.fleijacharge").setup(300, 100).outputItems(new ItemStack(ModItems.fleija_propellant, 1))
				.inputItems(new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 3), new OreDictStack(SA326.plate(), 8)));
		this.register(new GenericRecipe("ass.soliniumigniter").setup(200, 100).outputItems(new ItemStack(ModItems.solinium_igniter, 1))
				.inputItems(new OreDictStack(TI.plate(), 4), new OreDictStack(MINGRADE.wireFine(), 8), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ADVANCED.ordinal()), new ComparableStack(ModItems.coil_gold, 1)));
		this.register(new GenericRecipe("ass.soliniumcore").setup(600, 100).outputItems(new ItemStack(ModItems.solinium_core, 1))
				.inputItems(new OreDictStack(SA327.nugget(), 9), new OreDictStack(EUPH.nugget(), 1)));
		this.register(new GenericRecipe("ass.soliniumcharge").setup(300, 100).outputItems(new ItemStack(ModItems.solinium_propellant, 1))
				.inputItems(new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 3), new ComparableStack(ModItems.neutron_reflector, 2), new ComparableStack(ModItems.plate_polymer, 6), new OreDictStack(W.wireFine(), 6), new ComparableStack(ModItems.biomass_compressed, 4)));

		// turrets
		this.register(new GenericRecipe("ass.turretchekhov").setup(200, 100).outputItems(new ItemStack(ModBlocks.turret_chekhov, 1))
				.inputItems(new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.BATTERY_LEAD), new OreDictStack(STEEL.ingot(), 16), new ComparableStack(ModItems.motor, 3), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ADVANCED), new OreDictStack(STEEL.pipe(), 3), new OreDictStack(GUNMETAL.mechanism(), 3), new ComparableStack(ModBlocks.crate_iron, 1), new ComparableStack(ModItems.crt_display, 1))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "bmg"));
		this.register(new GenericRecipe("ass.turretfriendly").setup(200, 100).outputItems(new ItemStack(ModBlocks.turret_friendly, 1))
				.inputItems(new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.BATTERY_LEAD), new OreDictStack(STEEL.ingot(), 16), new ComparableStack(ModItems.motor, 3), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.BASIC), new OreDictStack(STEEL.pipe(), 3), new OreDictStack(GUNMETAL.mechanism(), 1), new ComparableStack(ModBlocks.crate_iron, 1), new ComparableStack(ModItems.crt_display, 1))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "bmg"));
		this.register(new GenericRecipe("ass.turretjeremy").setup(200, 100).outputItems(new ItemStack(ModBlocks.turret_jeremy, 1))
				.inputItems(new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.BATTERY_LEAD), new OreDictStack(STEEL.ingot(), 16), new ComparableStack(ModItems.motor, 2), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ADVANCED), new ComparableStack(ModItems.motor_desh, 1), new OreDictStack(STEEL.shell(), 3), new OreDictStack(WEAPONSTEEL.mechanism(), 3), new ComparableStack(ModBlocks.crate_steel, 1), new ComparableStack(ModItems.crt_display, 1))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "bmg"));
		this.register(new GenericRecipe("ass.turrettauon").setup(200, 100).outputItems(new ItemStack(ModBlocks.turret_tauon, 1))
				.inputItems(new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.CAPACITOR_NIOBIUM), new OreDictStack(STEEL.ingot(), 16), new OreDictStack(ANY_PLASTIC.ingot(), 4), new ComparableStack(ModItems.motor, 2), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ADVANCED), new ComparableStack(ModItems.motor_desh, 1), new OreDictStack(CU.ingot(), 32), new OreDictStack(BIGMT.mechanism(), 3), new ComparableStack(ModItems.crt_display, 1))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "bmg"));
		this.register(new GenericRecipe("ass.turretrichard").setup(200, 100).outputItems(new ItemStack(ModBlocks.turret_richard, 1))
				.inputItems(new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.BATTERY_LEAD), new OreDictStack(STEEL.ingot(), 16), new ComparableStack(ModItems.motor, 2), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ADVANCED), new OreDictStack(ANY_PLASTIC.ingot(), 2), new OreDictStack(STEEL.shell(), 8), new OreDictStack(WEAPONSTEEL.mechanism(), 3), new ComparableStack(ModBlocks.crate_steel, 1), new ComparableStack(ModItems.crt_display, 1))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "bmg"));
		this.register(new GenericRecipe("ass.turrethoward").setup(200, 100).outputItems(new ItemStack(ModBlocks.turret_howard, 1))
				.inputItems(new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.BATTERY_LEAD), new OreDictStack(STEEL.ingot(), 24), new ComparableStack(ModItems.motor, 2), new ComparableStack(ModItems.motor_desh, 2), new ComparableStack(ModItems.circuit, 3, EnumCircuitType.ADVANCED), new OreDictStack(STEEL.pipe(), 10), new OreDictStack(WEAPONSTEEL.mechanism(), 3), new ComparableStack(ModBlocks.crate_steel, 1), new ComparableStack(ModItems.crt_display, 1))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "bmg"));
		this.register(new GenericRecipe("ass.maxwell").setup(200, 100).outputItems(new ItemStack(ModBlocks.turret_maxwell, 1))
				.inputItems(new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.CAPACITOR_NIOBIUM), new OreDictStack(STEEL.ingot(), 24), new ComparableStack(ModItems.motor, 2), new ComparableStack(ModItems.circuit, 2, EnumCircuitType.ADVANCED), new OreDictStack(STEEL.pipe(), 4), new OreDictStack(BIGMT.mechanism(), 3), new ComparableStack(ModItems.magnetron, 16), new OreDictStack(ANY_RESISTANTALLOY.ingot(), 8), new ComparableStack(ModItems.crt_display, 1))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "bmg"));
		this.register(new GenericRecipe("ass.fritz").setup(200, 100).outputItems(new ItemStack(ModBlocks.turret_fritz, 1))
				.inputItems(new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.BATTERY_LEAD), new OreDictStack(STEEL.ingot(), 16), new ComparableStack(ModItems.motor, 3), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ADVANCED), new OreDictStack(STEEL.pipe(), 8), new OreDictStack(GUNMETAL.mechanism(), 3), new ComparableStack(ModBlocks.barrel_steel))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "bmg"));
		this.register(new GenericRecipe("ass.arty").setup(1_200, 100).outputItems(new ItemStack(ModBlocks.turret_arty, 1))
				.inputItems(new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.BATTERY_LITHIUM), new OreDictStack(STEEL.ingot(), 64), new OreDictStack(STEEL.ingot(), 64), new ComparableStack(ModItems.motor_desh, 5), new ComparableStack(ModItems.circuit, 3, EnumCircuitType.ADVANCED), new OreDictStack(STEEL.pipe(), 12), new OreDictStack(WEAPONSTEEL.mechanism(), 16), new ComparableStack(ModBlocks.machine_radar, 1), new ComparableStack(ModItems.crt_display, 1))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "arty"));
		this.register(new GenericRecipe("ass.himars").setup(1_200, 100).outputItems(new ItemStack(ModBlocks.turret_himars, 1))
				.inputItems(new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.BATTERY_LITHIUM), new OreDictStack(STEEL.ingot(), 64), new OreDictStack(STEEL.ingot(), 64), new OreDictStack(ANY_PLASTIC.ingot(), 64), new ComparableStack(ModItems.motor_desh, 5), new ComparableStack(ModItems.circuit, 8, EnumCircuitType.ADVANCED), new OreDictStack(BIGMT.mechanism(), 8), new ComparableStack(ModBlocks.machine_radar, 1), new ComparableStack(ModItems.crt_display, 1))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "arty"));
		this.register(new GenericRecipe("ass.himarssmall").setup(100, 100).outputItems(new ItemStack(ModItems.ammo_himars, 1, ItemAmmoHIMARS.SMALL))
				.inputItems(new OreDictStack(STEEL.plate(), 24), new OreDictStack(ANY_PLASTIC.ingot(), 12), new ComparableStack(ModItems.rocket_fuel, 48), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 48), new ComparableStack(ModItems.circuit, 6, EnumCircuitType.BASIC)));
		this.register(new GenericRecipe("ass.himarssmallhe").setup(100, 100).outputItems(new ItemStack(ModItems.ammo_himars, 1, ItemAmmoHIMARS.SMALL_HE))
				.inputItems(new OreDictStack(STEEL.plate(), 24), new OreDictStack(ANY_PLASTIC.ingot(), 24), new ComparableStack(ModItems.rocket_fuel, 48), new OreDictStack(ANY_PLASTICEXPLOSIVE.ingot(), 18), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 48), new ComparableStack(ModItems.circuit, 6, EnumCircuitType.BASIC)));
		this.register(new GenericRecipe("ass.himarssmallwp").setup(100, 100).outputItems(new ItemStack(ModItems.ammo_himars, 1, ItemAmmoHIMARS.SMALL_WP))
				.inputItems(new OreDictStack(STEEL.plate(), 24), new OreDictStack(ANY_PLASTIC.ingot(), 24), new ComparableStack(ModItems.rocket_fuel, 48), new OreDictStack(P_WHITE.ingot(), 18), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 48), new ComparableStack(ModItems.circuit, 6, EnumCircuitType.BASIC)));
		this.register(new GenericRecipe("ass.himarssmalltb").setup(100, 100).outputItems(new ItemStack(ModItems.ammo_himars, 1, ItemAmmoHIMARS.SMALL_TB))
				.inputItems(new OreDictStack(STEEL.plate(), 24), new OreDictStack(ANY_PLASTIC.ingot(), 24), new ComparableStack(ModItems.rocket_fuel, 48), new ComparableStack(ModItems.ball_tatb, 32), new OreDictStack(Fluids.KEROSENE_REFORM.getDict(1_000), 12), new OreDictStack(Fluids.PEROXIDE.getDict(1_000), 12), new ComparableStack(ModItems.circuit, 6, EnumCircuitType.BASIC)));
		this.register(new GenericRecipe("ass.himarssmallnuke").setup(100, 100).outputItems(new ItemStack(ModItems.ammo_himars, 1, ItemAmmoHIMARS.SMALL_MINI_NUKE))
				.inputItems(new OreDictStack(STEEL.plate(), 24), new OreDictStack(ANY_PLASTIC.ingot(), 24), new ComparableStack(ModItems.rocket_fuel, 48), new ComparableStack(ModItems.ball_tatb, 6), new OreDictStack(PU239.nugget(), 12), new ComparableStack(ModItems.neutron_reflector, 12), new ComparableStack(ModItems.circuit, 6, EnumCircuitType.BASIC)));
		this.register(new GenericRecipe("ass.himarssmalllava").setup(100, 100).outputItems(new ItemStack(ModItems.ammo_himars, 1, ItemAmmoHIMARS.SMALL_LAVA))
				.inputItems(new OreDictStack(STEEL.plate(), 24), new OreDictStack(ANY_HARDPLASTIC.ingot(), 12), new ComparableStack(ModItems.rocket_fuel, 32), new ComparableStack(ModItems.ball_tatb, 4), new OreDictStack(VOLCANIC.gem(), 1), new ComparableStack(ModItems.circuit, 6, EnumCircuitType.BASIC)));
		this.register(new GenericRecipe("ass.himarslarge").setup(200, 100).outputItems(new ItemStack(ModItems.ammo_himars, 1, ItemAmmoHIMARS.LARGE))
				.inputItems(new OreDictStack(STEEL.plate(), 24), new OreDictStack(ANY_HARDPLASTIC.ingot(), 12), new ComparableStack(ModItems.rocket_fuel, 36), new ComparableStack(ModItems.ball_tatb, 16), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ADVANCED)));
		this.register(new GenericRecipe("ass.himarslargetb").setup(200, 100).outputItems(new ItemStack(ModItems.ammo_himars, 1, ItemAmmoHIMARS.LARGE_TB))
				.inputItems(new OreDictStack(STEEL.plate(), 24), new OreDictStack(ANY_HARDPLASTIC.ingot(), 12), new ComparableStack(ModItems.rocket_fuel, 36), new ComparableStack(ModItems.ball_tatb, 24), new OreDictStack(Fluids.KEROSENE_REFORM.getDict(1_000), 16), new OreDictStack(Fluids.PEROXIDE.getDict(1_000), 16), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ADVANCED)));

		this.register(new GenericRecipe("ass.railgun").setup(1_600, 100).outputItems(new ItemStack(ModBlocks.turret_railgun, 1))
				.inputItems(new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.BATTERY_LITHIUM), new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.CAPACITOR_BISMUTH), new OreDictStack(STAINLESS.ingot(), 64), new ComparableStack(ModBlocks.concrete, 16), new ComparableStack(ModItems.motor_bismuth, 3), new ComparableStack(ModItems.circuit, 8, EnumCircuitType.ADVANCED), new OreDictStack(WEAPONSTEEL.mechanism(), 20), new ComparableStack(ModBlocks.machine_radar, 1), new ComparableStack(ModItems.crt_display, 2), new ComparableStack(ModItems.coil_copper, 16))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "arty"));
		this.register(new GenericRecipe("ass.railguntungsten").setup(200, 100).outputItems(new ItemStack(ModItems.ammo_railgun, 1, ItemAmmoRailgun.TUNGSTEN))
				.inputItems(new OreDictStack(STAINLESS.plate(), 3), new OreDictStack(W.block(), 2), new OreDictStack(W.bolt(), 16)));
		this.register(new GenericRecipe("ass.railgundu").setup(200, 100).outputItems(new ItemStack(ModItems.ammo_railgun, 1, ItemAmmoRailgun.DU))
				.inputItems(new OreDictStack(STAINLESS.plate(), 3), new OreDictStack(U238.block(), 1), new OreDictStack(W.block(), 1), new OreDictStack(W.bolt(), 16)));
		this.register(new GenericRecipe("ass.railgunnuke").setup(800, 100).outputItems(new ItemStack(ModItems.ammo_railgun, 1, ItemAmmoRailgun.NUKE))
				.inputItems(new OreDictStack(STAINLESS.plate(), 3), new ComparableStack(ModItems.warhead_nuclear, 1), new ComparableStack(ModItems.cell_sas3, 1), new OreDictStack(W.block(), 2), new OreDictStack(W.bolt(), 16)));
		this.register(new GenericRecipe("ass.railgundesh").setup(200, 100).outputItems(new ItemStack(ModItems.ammo_railgun, 1, ItemAmmoRailgun.DESH))
				.inputItems(new OreDictStack(STAINLESS.plate(), 3), new OreDictStack(DESH.block(), 2), new OreDictStack(W.bolt(), 16)));
		this.register(new GenericRecipe("ass.railgunstarmetal").setup(200, 100).outputItems(new ItemStack(ModItems.ammo_railgun, 1, ItemAmmoRailgun.STARMETAL))
				.inputItems(new OreDictStack(STAINLESS.plate(), 3), new OreDictStack(STAR.block(), 2), new OreDictStack(W.bolt(), 16)));
		this.register(new GenericRecipe("ass.railgunfluid").setup(200, 100).outputItems(new ItemStack(ModItems.ammo_railgun, 1, ItemAmmoRailgun.FLUID))
				.inputItems(new OreDictStack(STAINLESS.plate(), 3), new OreDictStack(W.block(), 2), new OreDictStack(W.bolt(), 16), new ComparableStack(ModItems.fluid_tank_lead_empty, 1)));

		// missile parts
		this.register(new GenericRecipe("ass.missileassembly").setup(200, 100).outputItems(new ItemStack(ModItems.missile_assembly, 1))
				.inputItems(new OreDictStack(AL.shell(), 2), new OreDictStack(TI.shell(), 4), new OreDictStack(ANY_PLASTIC.ingot(), 8), new ComparableStack(ModItems.rocket_fuel, 8), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.BASIC)));
		this.register(new GenericRecipe("ass.warheadhe1").setup(100, 100).outputItems(new ItemStack(ModItems.warhead_generic_small, 1))
				.inputItems(new OreDictStack(TI.plate(), 4), new ComparableStack(ModItems.ball_dynamite, 2), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CHIP)));
		this.register(new GenericRecipe("ass.warheadhe2").setup(200, 100).outputItems(new ItemStack(ModItems.warhead_generic_medium, 1))
				.inputItems(new OreDictStack(TI.plate(), 8), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 4), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.BASIC)));
		this.register(new GenericRecipe("ass.warheadhe3").setup(400, 100).outputItems(new ItemStack(ModItems.warhead_generic_large, 1))
				.inputItems(new OreDictStack(TI.plate(), 16), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 8), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ADVANCED)));
		this.register(new GenericRecipe("ass.warheadinc1").setup(100, 100).outputItems(new ItemStack(ModItems.warhead_incendiary_small, 1))
				.inputItems(new ComparableStack(ModItems.warhead_generic_small, 1), new OreDictStack(P_RED.dust(), 2)));
		this.register(new GenericRecipe("ass.warheadinc2").setup(200, 100).outputItems(new ItemStack(ModItems.warhead_incendiary_medium, 1))
				.inputItems(new ComparableStack(ModItems.warhead_generic_medium, 1), new OreDictStack(P_RED.dust(), 4)));
		this.register(new GenericRecipe("ass.warheadinc3").setup(400, 100).outputItems(new ItemStack(ModItems.warhead_incendiary_large, 1))
				.inputItems(new ComparableStack(ModItems.warhead_generic_large, 1), new OreDictStack(P_RED.dust(), 8)));
		this.register(new GenericRecipe("ass.warheadcl1").setup(100, 100).outputItems(new ItemStack(ModItems.warhead_cluster_small, 1))
				.inputItems(new ComparableStack(ModItems.warhead_generic_small, 1), new ComparableStack(ModItems.pellet_cluster, 2)));
		this.register(new GenericRecipe("ass.warheadcl2").setup(200, 100).outputItems(new ItemStack(ModItems.warhead_cluster_medium, 1))
				.inputItems(new ComparableStack(ModItems.warhead_generic_medium, 1), new ComparableStack(ModItems.pellet_cluster, 4)));
		this.register(new GenericRecipe("ass.warheadcl3").setup(400, 100).outputItems(new ItemStack(ModItems.warhead_cluster_large, 1))
				.inputItems(new ComparableStack(ModItems.warhead_generic_large, 1), new ComparableStack(ModItems.pellet_cluster, 8)));
		this.register(new GenericRecipe("ass.warheadbb1").setup(100, 100).outputItems(new ItemStack(ModItems.warhead_buster_small, 1))
				.inputItems(new ComparableStack(ModItems.warhead_generic_small, 1), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 2)));
		this.register(new GenericRecipe("ass.warheadbb2").setup(200, 100).outputItems(new ItemStack(ModItems.warhead_buster_medium, 1))
				.inputItems(new ComparableStack(ModItems.warhead_generic_medium, 1), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 4)));
		this.register(new GenericRecipe("ass.warheadbb3").setup(400, 100).outputItems(new ItemStack(ModItems.warhead_buster_large, 1))
				.inputItems(new ComparableStack(ModItems.warhead_generic_large, 1), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 8)));
		this.register(new GenericRecipe("ass.warheadnuke").setup(400, 100).outputItems(new ItemStack(ModItems.warhead_nuclear, 1))
				.inputItems(new OreDictStack(TI.plateCast(), 12), new OreDictStack(PB.plateCast(), 6), new OreDictStack(U235.billet(), 6), new ComparableStack(ModItems.cordite, 12), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CONTROLLER))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));
		this.register(new GenericRecipe("ass.warheadthermonuke").setup(600, 100).outputItems(new ItemStack(ModItems.warhead_mirv, 1))
				.inputItems(new OreDictStack(TI.plateCast(), 12), new OreDictStack(PB.plateCast(), 6), new OreDictStack(PU239.billet(), 8), new ComparableStack(ModItems.ball_tatb, 12), new ComparableStack(ModItems.circuit, 2, EnumCircuitType.CONTROLLER_ADVANCED))
				.inputFluids(new FluidStack(Fluids.DEUTERIUM, 4_000))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));
		this.register(new GenericRecipe("ass.warheadvolcano").setup(600, 100).outputItems(new ItemStack(ModItems.warhead_volcano, 1))
				.inputItems(new OreDictStack(TI.plateCast(), 12), new OreDictStack(STEEL.plateCast(), 6), new ComparableStack(ModBlocks.det_nuke, 3), new OreDictStack(U238.block(), 24), new ComparableStack(ModItems.circuit, 5, EnumCircuitType.CAPACITOR_BOARD.ordinal())));
		this.register(new GenericRecipe("ass.thrusternerva").setup(600, 100).outputItems(new ItemStack(ModItems.thruster_nuclear, 1))
				.inputItems(new OreDictStack(DURA.ingot(), 32), new OreDictStack(B.ingot(), 8), new OreDictStack(PB.plate(), 16), new OreDictStack(STEEL.pipe(), 4)));
		this.register(new GenericRecipe("ass.stealthmissile").setup(1_200, 100).outputItems(new ItemStack(ModItems.missile_stealth, 1))
				.inputItems(new OreDictStack(TI.plate(), 20), new OreDictStack(AL.plate(), 20), new OreDictStack(KEY_BLACK, 16), new OreDictStack(ANY_HARDPLASTIC.ingot(), 16), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 4), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.ADVANCED.ordinal()), new OreDictStack(STEEL.bolt(), 32)));
		this.register(new GenericRecipe("ass.shuttlemissile").setup(200, 100).outputItems(new ItemStack(ModItems.missile_shuttle, 1))
				.inputItems(new ComparableStack(ModItems.missile_generic, 1), new ComparableStack(ModItems.missile_strong, 1), new OreDictStack(KEY_ORANGE, 5), new ComparableStack(ModItems.canister_full, 24, Fluids.GASOLINE_LEADED.getID()), new OreDictStack(FIBER.ingot(), 12), new ComparableStack(ModItems.circuit, 3, EnumCircuitType.BASIC), new OreDictStack(ANY_PLASTICEXPLOSIVE.ingot(), 8), new OreDictStack(KEY_ANYPANE, 6), new OreDictStack(STEEL.plate(), 4)));
		this.register(new GenericRecipe("ass.launchpad").setup(200, 100).outputItems(new ItemStack(ModBlocks.launch_pad_large, 1))
				.inputItems(new OreDictStack(STEEL.plateCast(), 6), new OreDictStack(ANY_CONCRETE.any(), 64), new OreDictStack(ANY_PLASTIC.ingot(), 16), new ComparableStack(ModBlocks.steel_scaffold, 24), new ComparableStack(ModItems.circuit, 2, EnumCircuitType.ADVANCED)));
		this.register(new GenericRecipe("ass.launchpadsilo").setup(200, 100).outputItems(new ItemStack(ModBlocks.launch_pad, 1))
				.inputItems(new OreDictStack(STEEL.plateWelded(), 8), new OreDictStack(ANY_CONCRETE.any(), 8), new OreDictStack(ANY_HARDPLASTIC.ingot(), 16), new ComparableStack(ModItems.circuit, 4, EnumCircuitType.ADVANCED)));




		// We keep the old recipes for these, for balancing (saturnite + desh requirements)

		// // custom missile thrusters
		// this.register(new GenericRecipe("ass.mpt10kero").setup(100, 100).outputItems(new ItemStack(ModItems.mp_thruster_10_kerosene, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_10, 1), new OreDictStack(STEEL.pipe(), 1), new OreDictStack(W.ingot(), 4), new OreDictStack(STEEL.plate(), 4)));
		// this.register(new GenericRecipe("ass.mpt10solid").setup(100, 100).outputItems(new ItemStack(ModItems.mp_thruster_10_solid, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_10, 1), new OreDictStack(DURA.pipe(), 1), new OreDictStack(W.ingot(), 4), new OreDictStack(STEEL.plate(), 4)));
		// this.register(new GenericRecipe("ass.mpt10xenon").setup(100, 100).outputItems(new ItemStack(ModItems.mp_thruster_10_xenon, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_10, 1), new OreDictStack(DURA.plate(), 4), new ComparableStack(ModItems.arc_electrode, 1)));
		// this.register(new GenericRecipe("ass.mpt15kero").setup(200, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_kerosene, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(STEEL.pipe(), 3), new OreDictStack(W.ingot(), 8), new OreDictStack(STEEL.plate(), 8)));
		// this.register(new GenericRecipe("ass.mpt15kerodual").setup(200, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_kerosene_dual, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(STEEL.pipe(), 3), new OreDictStack(W.ingot(), 8), new OreDictStack(STEEL.plate(), 8)));
		// this.register(new GenericRecipe("ass.mpt15kerotriple").setup(200, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_kerosene_triple, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(STEEL.pipe(), 3), new OreDictStack(W.ingot(), 8), new OreDictStack(STEEL.plate(), 8)));
		// this.register(new GenericRecipe("ass.mpt15solid").setup(200, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_solid, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(DURA.pipe(), 3), new OreDictStack(W.ingot(), 8), new OreDictStack(STEEL.plate(), 8)));
		// this.register(new GenericRecipe("ass.mpt15solid16").setup(200, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_solid_hexdecuple, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(DURA.pipe(), 3), new OreDictStack(W.ingot(), 8), new OreDictStack(STEEL.plate(), 8)));
		// this.register(new GenericRecipe("ass.mpt15hydro").setup(200, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_hydrogen, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(DURA.pipe(), 3), new OreDictStack(W.ingot(), 8), new OreDictStack(DESH.ingot(), 4)));
		// this.register(new GenericRecipe("ass.mpt15hydrodual").setup(200, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_hydrogen_dual, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(DURA.pipe(), 3), new OreDictStack(W.ingot(), 8), new OreDictStack(DESH.ingot(), 4)));
		// this.register(new GenericRecipe("ass.mpt15bfshort").setup(200, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_balefire_short, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(DURA.pipe(), 5), new OreDictStack(W.plateCast(), 8), new OreDictStack(BIGMT.plate(), 8)));
		// this.register(new GenericRecipe("ass.mpt15bf").setup(200, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_balefire, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(DURA.pipe(), 5), new OreDictStack(W.plateCast(), 16), new OreDictStack(BIGMT.plate(), 16)));
		// this.register(new GenericRecipe("ass.mpt15bflarge").setup(200, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_balefire_large, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(DURA.pipe(), 10), new OreDictStack(W.plateCast(), 16), new OreDictStack(BIGMT.plate(), 24)));
		// this.register(new GenericRecipe("ass.mpt20kero").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_20_kerosene, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_20, 1), new OreDictStack(STEEL.pipe(), 6), new OreDictStack(W.ingot(), 16), new OreDictStack(STEEL.plate(), 16)));
		// this.register(new GenericRecipe("ass.mpt20kerodual").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_20_kerosene_dual, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_20, 1), new OreDictStack(STEEL.pipe(), 6), new OreDictStack(W.ingot(), 16), new OreDictStack(STEEL.plate(), 16)));
		// this.register(new GenericRecipe("ass.mpt20kerotriple").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_20_kerosene_triple, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_20, 1), new OreDictStack(STEEL.pipe(), 6), new OreDictStack(W.ingot(), 16), new OreDictStack(STEEL.plate(), 16)));
		// this.register(new GenericRecipe("ass.mpt20solid").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_20_solid, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_20, 1), new OreDictStack(DURA.pipe(), 6), new OreDictStack(W.ingot(), 16), new OreDictStack(STEEL.plate(), 16)));
		// this.register(new GenericRecipe("ass.mpt20solidmulti").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_20_solid_multi, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_20, 1), new OreDictStack(DURA.pipe(), 6), new OreDictStack(W.ingot(), 16), new OreDictStack(STEEL.plate(), 16)));
		// this.register(new GenericRecipe("ass.mpt20solidmultier").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_20_solid_multier, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_20, 1), new OreDictStack(DURA.pipe(), 6), new OreDictStack(W.ingot(), 16), new OreDictStack(STEEL.plate(), 16)));

		// // custom missile fuselages
		// this.register(new GenericRecipe("ass.mpf10kero").setup(100, 100).outputItems(new ItemStack(ModItems.mp_fuselage_10_kerosene, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_10, 2), new OreDictStack(AL.plate(), 12), new OreDictStack(STEEL.plate(), 3)));
		// this.register(new GenericRecipe("ass.mpf10kerolong").setup(100, 100).outputItems(new ItemStack(ModItems.mp_fuselage_10_long_kerosene, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_10, 2), new OreDictStack(AL.plate(), 16), new OreDictStack(STEEL.plate(), 6)));
		// this.register(new GenericRecipe("ass.mpf10solid").setup(100, 100).outputItems(new ItemStack(ModItems.mp_fuselage_10_solid, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_10, 2), new OreDictStack(TI.plate(), 12), new OreDictStack(STEEL.plate(), 3)));
		// this.register(new GenericRecipe("ass.mpf10solidlong").setup(100, 100).outputItems(new ItemStack(ModItems.mp_fuselage_10_long_solid, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_10, 2), new OreDictStack(TI.plate(), 16), new OreDictStack(STEEL.plate(), 6)));
		// this.register(new GenericRecipe("ass.mpf10xenon").setup(100, 100).outputItems(new ItemStack(ModItems.mp_fuselage_10_xenon, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_10, 2), new OreDictStack(CU.plate(), 12), new OreDictStack(STEEL.plate(), 3)));
		// this.register(new GenericRecipe("ass.mpf1015kero").setup(200, 100).outputItems(new ItemStack(ModItems.mp_fuselage_10_15_kerosene, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_10, 1), new ComparableStack(ModItems.seg_15, 1), new OreDictStack(AL.plate(), 24), new OreDictStack(STEEL.plate(), 8)));
		// this.register(new GenericRecipe("ass.mpf1015solid").setup(200, 100).outputItems(new ItemStack(ModItems.mp_fuselage_10_15_solid, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_10, 1), new ComparableStack(ModItems.seg_15, 1), new OreDictStack(TI.plate(), 24), new OreDictStack(STEEL.plate(), 8)));
		// this.register(new GenericRecipe("ass.mpf1015hydro").setup(200, 100).outputItems(new ItemStack(ModItems.mp_fuselage_10_15_hydrogen, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_10, 1), new ComparableStack(ModItems.seg_15, 1), new OreDictStack(CU.plate(), 24), new OreDictStack(STEEL.plate(), 8)));
		// this.register(new GenericRecipe("ass.mpf1015bf").setup(200, 100).outputItems(new ItemStack(ModItems.mp_fuselage_10_15_balefire, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_10, 1), new ComparableStack(ModItems.seg_15, 1), new OreDictStack(BIGMT.plate(), 24), new OreDictStack(STEEL.plate(), 8)));
		// this.register(new GenericRecipe("ass.mpf15kero").setup(200, 100).outputItems(new ItemStack(ModItems.mp_fuselage_15_kerosene, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_15, 2), new OreDictStack(AL.plate(), 32), new OreDictStack(STEEL.plate(), 12)));
		// this.register(new GenericRecipe("ass.mpf15solid").setup(200, 100).outputItems(new ItemStack(ModItems.mp_fuselage_15_solid, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_15, 2), new OreDictStack(TI.plate(), 32), new OreDictStack(STEEL.plate(), 12)));
		// this.register(new GenericRecipe("ass.mpf15hydro").setup(200, 100).outputItems(new ItemStack(ModItems.mp_fuselage_15_hydrogen, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_15, 2), new OreDictStack(CU.plate(), 32), new OreDictStack(STEEL.plate(), 12)));
		// this.register(new GenericRecipe("ass.mpf1520kero").setup(400, 100).outputItems(new ItemStack(ModItems.mp_fuselage_15_20_kerosene, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_15, 1), new ComparableStack(ModItems.seg_20, 1), new OreDictStack(AL.plate(), 48), new OreDictStack(STEEL.plate(), 16)));
		// this.register(new GenericRecipe("ass.mpf1520solid").setup(400, 100).outputItems(new ItemStack(ModItems.mp_fuselage_15_20_solid, 1))
		// 		.inputItems(new ComparableStack(ModItems.seg_15, 1), new ComparableStack(ModItems.seg_20, 1), new OreDictStack(TI.plate(), 48), new OreDictStack(STEEL.plate(), 16)));

		// custom missile warheads
		this.register(new GenericRecipe("ass.mpw10he").setup(100, 100).outputItems(new ItemStack(ModItems.mp_warhead_10_he, 1))
				.inputItems(new ComparableStack(ModItems.seg_10, 1), new OreDictStack(STEEL.plate(), 6), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 3), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.BASIC)));
		this.register(new GenericRecipe("ass.mpw10inc").setup(100, 100).outputItems(new ItemStack(ModItems.mp_warhead_10_incendiary, 1))
				.inputItems(new ComparableStack(ModItems.seg_10, 1), new OreDictStack(STEEL.plate(), 6), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 2), new OreDictStack(P_RED.dust(), 6), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.BASIC)));
		this.register(new GenericRecipe("ass.mpw10bus").setup(100, 100).outputItems(new ItemStack(ModItems.mp_warhead_10_buster, 1))
				.inputItems(new ComparableStack(ModItems.seg_10, 1), new OreDictStack(WEAPONSTEEL.plate(), 6), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 6), new ComparableStack(ModItems.circuit, 2, EnumCircuitType.BASIC)));
		this.register(new GenericRecipe("ass.mpw10nukesmall").setup(200, 100).outputItems(new ItemStack(ModItems.mp_warhead_10_nuclear, 1))
				.inputItems(new ComparableStack(ModItems.seg_10, 1), new OreDictStack(WEAPONSTEEL.plate(), 16), new OreDictStack(PU239.billet(), 2), new ComparableStack(ModItems.neutron_reflector, 4), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 4), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CONTROLLER))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));
		this.register(new GenericRecipe("ass.mpw10nukelarge").setup(200, 100).outputItems(new ItemStack(ModItems.mp_warhead_10_nuclear_large, 1))
				.inputItems(new ComparableStack(ModItems.seg_10, 1), new OreDictStack(WEAPONSTEEL.plate(), 16), new OreDictStack(PU239.billet(), 6), new ComparableStack(ModItems.neutron_reflector, 8), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 12), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CONTROLLER))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));
		this.register(new GenericRecipe("ass.mpw10taint").setup(100, 100).outputItems(new ItemStack(ModItems.mp_warhead_10_taint, 1))
				.inputItems(new ComparableStack(ModItems.seg_10, 1), new OreDictStack(STEEL.plate(), 12), new ComparableStack(ModBlocks.det_cord, 2), new ComparableStack(ModItems.powder_magic, 12), new OreDictStack(Fluids.WATZ.getDict(1_000), 1)));
		this.register(new GenericRecipe("ass.mpw10cloud").setup(100, 100).outputItems(new ItemStack(ModItems.mp_warhead_10_cloud, 1))
				.inputItems(new ComparableStack(ModItems.seg_10, 1), new OreDictStack(STEEL.plate(), 12), new ComparableStack(ModBlocks.det_cord, 2), new ComparableStack(ModItems.powder_magic, 16)));
		this.register(new GenericRecipe("ass.mpw15he").setup(200, 100).outputItems(new ItemStack(ModItems.mp_warhead_15_he, 1))
				.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(STEEL.plate(), 12), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 12), new ComparableStack(ModItems.circuit, 3, EnumCircuitType.BASIC)));
		this.register(new GenericRecipe("ass.mpw15inc").setup(200, 100).outputItems(new ItemStack(ModItems.mp_warhead_15_incendiary, 1))
				.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(STEEL.plate(), 12), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 8), new OreDictStack(P_RED.dust(), 16), new ComparableStack(ModItems.circuit, 3, EnumCircuitType.BASIC)));
		this.register(new GenericRecipe("ass.mpw15nuke").setup(400, 100).outputItems(new ItemStack(ModItems.mp_warhead_15_nuclear, 1))
				.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(WEAPONSTEEL.plate(), 32), new OreDictStack(PU239.billet(), 12), new ComparableStack(ModItems.neutron_reflector, 12), new ComparableStack(ModItems.ball_tatb, 24), new ComparableStack(ModItems.circuit, 3, EnumCircuitType.CONTROLLER))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));
		this.register(new GenericRecipe("ass.mpw15n2").setup(400, 100).outputItems(new ItemStack(ModItems.mp_warhead_15_n2, 1))
				.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(WEAPONSTEEL.plate(), 32), new ComparableStack(ModItems.ball_tatb, 32), new ComparableStack(ModItems.circuit, 8, EnumCircuitType.ADVANCED))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));
		this.register(new GenericRecipe("ass.mpw15bf").setup(400, 100).outputItems(new ItemStack(ModItems.mp_warhead_15_balefire, 1))
				.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(WEAPONSTEEL.plate(), 32), new ComparableStack(ModItems.neutron_reflector, 16), new ComparableStack(ModItems.powder_magic, 8), new ComparableStack(ModItems.egg_balefire_shard, 4), new OreDictStack(ANY_HIGHEXPLOSIVE.ingot(), 16), new ComparableStack(ModItems.circuit, 2, EnumCircuitType.CONTROLLER))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));

		// ammo
		this.register(new GenericRecipe("ass.50bmgsm").setup(100, 100).outputItems(new ItemStack(ModItems.ammo_standard, 6, EnumAmmo.BMG50_SM.ordinal()))
				.inputItems(new ComparableStack(ModItems.casing, 1, EnumCasingType.LARGE_STEEL), new OreDictStack(ANY_SMOKELESS.dust(), 6), new OreDictStack(STAR.ingot(), 3))
				.setPools(GenericRecipes.POOL_PREFIX_DISCOVER + "silverstorm"));
		this.register(new GenericRecipe("ass.50bmgbypass").setup(100, 100).outputItems(new ItemStack(ModItems.ammo_secret, 12, EnumAmmoSecret.BMG50_BLACK.ordinal()))
				.inputItems(new ComparableStack(ModItems.casing, 2, EnumCasingType.LARGE_STEEL), new OreDictStack(ANY_SMOKELESS.dust(), 24), new ComparableStack(ModItems.item_secret, 1, EnumSecretType.SELENIUM_STEEL), new ComparableStack(ModItems.black_diamond))
				.setPools(GenericRecipes.POOL_PREFIX_SECRET + "psalm"));
		this.register(new GenericRecipe("chem.shellchlorine").setup(100, 1_000).outputItems(new ItemStack(ModItems.ammo_arty, 1, 9))
				.inputItems(new ComparableStack(ModItems.ammo_arty, 1, 0), new OreDictStack(ANY_PLASTIC.ingot(), 1))
				.inputFluids(new FluidStack(Fluids.CHLORINE, 4_000)));
		this.register(new GenericRecipe("ass.shellphosgene").setup(100, 1_000).outputItems(new ItemStack(ModItems.ammo_arty, 1, 10))
				.inputItems(new ComparableStack(ModItems.ammo_arty, 1, 0), new OreDictStack(ANY_PLASTIC.ingot(), 1))
				.inputFluids(new FluidStack(Fluids.PHOSGENE, 4_000)));
		this.register(new GenericRecipe("ass.shellmustard").setup(100, 1_000).outputItems(new ItemStack(ModItems.ammo_arty, 1, 11))
				.inputItems(new ComparableStack(ModItems.ammo_arty, 1, 0), new OreDictStack(ANY_PLASTIC.ingot(), 1))
				.inputFluids(new FluidStack(Fluids.MUSTARDGAS, 4_000)));

		// space
		this.register(new GenericRecipe("ass.launchpadsoyuz").setup(1_200, 5_000).outputItems(new ItemStack(ModBlocks.launchpad_soyuz, 1))
				.inputItems(new ComparableStack(ModBlocks.concrete_rebar, 64), new OreDictStack(STEEL.plateWelded(), 48), new OreDictStack(ANY_RESISTANTALLOY.plateWelded(), 12), new OreDictStack(ANY_HARDPLASTIC.ingot(), 24), new ComparableStack(ModItems.motor, 24), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CONTROLLER_ADVANCED))
				.inputItemsEx(new ComparableStack(ModBlocks.concrete_rebar, 64), new ComparableStack(ModItems.item_expensive, 32, EnumExpensiveType.FERRO_PLATING), new OreDictStack(ANY_HARDPLASTIC.ingot(), 64), new ComparableStack(ModItems.motor, 32), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CONTROLLER_ADVANCED)));
		this.register(new GenericRecipe("ass.launchpadlambda").setup(1_200, 5_000).outputItems(new ItemStack(ModBlocks.launchpad_lambda, 1))
				.inputItems(new ComparableStack(ModBlocks.concrete_rebar, 64), new OreDictStack(STEEL.plateWelded(), 24), new ComparableStack(ModItems.motor_bismuth, 4), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CONTROLLER_ADVANCED), new ComparableStack(ModItems.drive, 1, EnumDriveType.DISK_FLIGHTDATA_PROCESSED))
				.inputItemsEx(new ComparableStack(ModBlocks.concrete_rebar, 64), new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.BRONZE_TUBES), new ComparableStack(ModItems.circuit, 3, EnumCircuitType.CONTROLLER_ADVANCED), new ComparableStack(ModItems.drive, 16, EnumDriveType.DISK_FLIGHTDATA_PROCESSED)));
		this.register(new GenericRecipe("ass.satdock").setup(100, 5_000).outputItems(new ItemStack(ModBlocks.sat_dock, 1))
				.inputItems(new OreDictStack(ANY_RESISTANTALLOY.ingot(), 2), new OreDictStack(ANY_HARDPLASTIC.ingot(), 8), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CONTROLLER)));
		
		this.register(new GenericRecipe("ass.alclad").setupNamed(200, 50_000).outputItems(new ItemStack(ModItems.part_generic, 1, EnumPartType.ALCLAD.ordinal()))
				.inputItems(new OreDictStack(AL.dust(), 8), new OreDictStack(CU.plate(), 2)));
		this.register(new GenericRecipe("ass.titaniumconstruction").setupNamed(600, 1_000).outputItems(new ItemStack(ModItems.part_generic, 1, EnumPartType.ALCLAD.ordinal()))
				.inputItems(new OreDictStack(TI.plate(), 4), new OreDictStack(ANY_PLASTIC.ingot(), 8)));
		
		this.register(new GenericRecipe("ass.soyuz").setup(6_000, 25_000).outputItems(new ItemStack(ModItems.missile_soyuz, 1))
				.inputItems(new OreDictStack(TI.shell(), 32),
						new OreDictStack(RUBBER.ingot(), 64),
						new ComparableStack(ModItems.rocket_fuel, 64),
						new ComparableStack(ModItems.thruster_small, 12),
						new ComparableStack(ModItems.thruster_medium, 12),
						new ComparableStack(ModItems.circuit, 4, EnumCircuitType.CONTROLLER),
						new ComparableStack(ModItems.part_generic, 32, EnumPartType.LDE),
						new ComparableStack(ModItems.drive, 4, EnumDriveType.FLASH_FLIGHTSIM)).setPools528(GenericRecipes.POOL_PREFIX_528 + "soyuz"));
		this.register(new GenericRecipe("ass.lander").setup(2_400, 25_000).outputItems(new ItemStack(ModItems.missile_soyuz_lander, 1))
				.inputItems(new OreDictStack(AL.shell(), 4),
						new OreDictStack(RUBBER.ingot(), 16),
						new ComparableStack(ModItems.rocket_fuel, 16),
						new ComparableStack(ModItems.thruster_small, 3),
						new ComparableStack(ModItems.circuit, 3, EnumCircuitType.CONTROLLER_ADVANCED),
						new ComparableStack(ModItems.part_generic, 12, EnumPartType.LDE),
						new ComparableStack(ModItems.drive, 8, EnumDriveType.FLASH_FLIGHTSIM)).setPools528(GenericRecipes.POOL_PREFIX_528 + "soyuz"));
		this.register(new GenericRecipe("ass.lambdarocket").setup(1_200, 50_000).outputItems(new ItemStack(ModItems.missile_lambda, 1))
				.inputItems(new ComparableStack(ModItems.part_generic, 32, EnumPartType.ALCLAD),
						new ComparableStack(ModItems.ingot_tungsten_carbide, 12),
						new ComparableStack(ModItems.rocket_fuel, 64),
						new ComparableStack(ModItems.circuit, 24, EnumCircuitType.BASIC),
						new ComparableStack(ModItems.drive, 1, EnumDriveType.DISK_FLIGHTDATA_PROCESSED)).setPools528(GenericRecipes.POOL_PREFIX_528 + "soyuz"));

		this.register(new GenericRecipe("ass.spacelab").setup(1_200, 25_000).outputItems(new ItemStack(ModItems.sat_science))
				.inputItems(new OreDictStack(AL.shell(), 16),
						new ComparableStack(ModItems.photo_panel, 32),
						new ComparableStack(ModItems.circuit, 16, EnumCircuitType.BASIC),
						new ComparableStack(ModItems.circuit, 4, EnumCircuitType.ATOMIC_CLOCK),
						new ComparableStack(ModItems.part_generic, 16, EnumPartType.LDE),
						new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CONTROLLER)));
		this.register(new GenericRecipe("ass.sensorrelay").setup(600, 25_000).outputItems(new ItemStack(ModItems.satellite, 1, EnumSatType.SCIENCE_SENSOR.ordinal()))
				.inputItems(new OreDictStack(AL.shell(), 1),
						new ComparableStack(ModItems.coil_gold, 4),
						new ComparableStack(ModItems.circuit, 1, EnumCircuitType.QUANTUM),
						new ComparableStack(ModItems.part_generic, 1, EnumPartType.LDE))
				.inputItemsEx( new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.BRONZE_TUBES),
						new ComparableStack(ModItems.circuit, 1, EnumCircuitType.QUANTUM),
						new ComparableStack(ModItems.part_generic, 1, EnumPartType.LDE)));
		this.register(new GenericRecipe("ass.0gassembler").setup(600, 25_000).outputItems(new ItemStack(ModItems.satellite, 1, EnumSatType.SCIENCE_ASSEMBLER.ordinal()))
				.inputItems(new OreDictStack(AL.shell(), 4),
						new OreDictStack(ANY_BISMOIDBRONZE.plateCast(), 4),
						new OreDictStack(PURG.billet(), 16),
						new ComparableStack(ModItems.motor_bismuth, 4),
						new ComparableStack(ModItems.circuit, 4, EnumCircuitType.QUANTUM),
						new ComparableStack(ModItems.part_generic, 4, EnumPartType.LDE)));
		this.register(new GenericRecipe("ass.spysat").setup(1_200, 25_000).outputItems(new ItemStack(ModItems.sat_mapper, 1))
				.inputItems(new OreDictStack(AL.shell(), 16),
						new ComparableStack(ModItems.photo_panel, 32),
						new ComparableStack(ModItems.circuit, 16, EnumCircuitType.BASIC),
						new ComparableStack(ModItems.part_generic, 8, EnumPartType.GLASS_POLARIZED),
						new ComparableStack(ModItems.part_generic, 16, EnumPartType.LDE),
						new ComparableStack(ModItems.circuit, 3, EnumCircuitType.CONTROLLER)));
		this.register(new GenericRecipe("ass.scansat").setup(1_200, 25_000).outputItems(new ItemStack(ModItems.sat_scanner, 1))
				.inputItems(new OreDictStack(AL.shell(), 16),
						new ComparableStack(ModItems.photo_panel, 32),
						new OreDictStack(GOLD.wireDense(), 32),
						new ComparableStack(ModItems.circuit, 16, EnumCircuitType.BISMOID),
						new ComparableStack(ModItems.part_generic, 16, EnumPartType.LDE),
						new ComparableStack(ModItems.circuit, 3, EnumCircuitType.CONTROLLER)));
		this.register(new GenericRecipe("ass.radarsat").setup(1_200, 25_000).outputItems(new ItemStack(ModItems.sat_radar, 1))
				.inputItems(new OreDictStack(GOLD.plateCast(), 16),
						new ComparableStack(ModItems.photo_panel, 32),
						new ComparableStack(ModItems.magnetron, 32),
						new ComparableStack(ModItems.circuit, 16, EnumCircuitType.BISMOID),
						new ComparableStack(ModItems.part_generic, 4, EnumPartType.LDE),
						new ComparableStack(ModItems.circuit, 3, EnumCircuitType.CONTROLLER)));
		this.register(new GenericRecipe("ass.astrominer").setup(1_200, 25_000).outputItems(new ItemStack(ModItems.sat_miner, 1))
				.inputItems(new OreDictStack(BIGMT.plateCast(), 16),
						new ComparableStack(ModItems.photo_panel, 8),
						new ComparableStack(ModItems.thruster_medium, 1),
						new ComparableStack(ModItems.motor_bismuth, 4),
						new ComparableStack(ModItems.part_generic, 16, EnumPartType.LDE),
						new ComparableStack(ModItems.circuit, 2, EnumCircuitType.CONTROLLER_ADVANCED)));
		// this.register(new GenericRecipe("ass.lunarminer").setup(1_200, 25_000).outputItems(new ItemStack(ModItems.sat_lunar_miner, 1))
		// 		.inputItems(new OreDictStack(BIGMT.plateCast(), 16),
		// 				new ComparableStack(ModItems.photo_panel, 8),
		// 				new ComparableStack(ModItems.thruster_medium, 1),
		// 				new ComparableStack(ModItems.motor_bismuth, 4),
		// 				new ComparableStack(ModItems.part_generic, 16, EnumPartType.LDE),
		// 				new ComparableStack(ModItems.circuit, 2, EnumCircuitType.CONTROLLER_ADVANCED)));
		this.register(new GenericRecipe("ass.orbitallaser").setup(1_200, 25_000).outputItems(new ItemStack(ModItems.sat_precision_laser, 1))
				.inputItems(new OreDictStack(WEAPONSTEEL.shell(), 16),
						new ComparableStack(ModItems.photo_panel, 32),
						new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.CAPACITOR_TANTALUM),
						new ComparableStack(ModItems.crystal_redstone, 16),
						new ComparableStack(ModItems.part_generic, 16, EnumPartType.LDE),
						new ComparableStack(ModItems.circuit, 3, EnumCircuitType.CONTROLLER_ADVANCED)));
		this.register(new GenericRecipe("ass.deathray").setup(1_200, 25_000).outputItems(new ItemStack(ModItems.sat_laser, 1))
				.inputItems(new OreDictStack(WEAPONSTEEL.shell(), 32),
						new OreDictStack(PURG.billet(), 32),
						new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.CAPACITOR_BISMUTH),
						new OreDictStack(EMERALD.gem(), 32),
						new ComparableStack(ModItems.part_generic, 16, EnumPartType.LDE),
						new ComparableStack(ModItems.circuit, 5, EnumCircuitType.CONTROLLER_ADVANCED)));
		this.register(new GenericRecipe("ass.xenrelay").setup(1_200, 25_000).outputItems(new ItemStack(ModItems.sat_resonator, 1))
				.inputItems(new OreDictStack(GOLD.plateCast(), 16),
						new ComparableStack(ModItems.photo_panel, 32),
						new ComparableStack(ModItems.crystal_xen, 1),
						new ComparableStack(ModItems.circuit, 24, EnumCircuitType.BISMOID),
						new ComparableStack(ModItems.part_generic, 4, EnumPartType.LDE),
						new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CONTROLLER_ADVANCED)));
		this.register(new GenericRecipe("ass.relaysat").setup(1_200, 25_000).outputItems(new ItemStack(ModItems.sat_relay))
				.inputItems(new OreDictStack(AL.shell(), 16),
						new ComparableStack(ModItems.photo_panel, 16),
						new ComparableStack(ModItems.circuit, 24, EnumCircuitType.BASIC),
						new ComparableStack(ModItems.part_generic, 16, EnumPartType.LDE),
						new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CONTROLLER)));
		this.register(new GenericRecipe("ass.detectorsat").setup(1_200, 25_000).outputItems(new ItemStack(ModItems.sat_detector, 1))
				.inputItems(new OreDictStack(GOLD.plateCast(), 16),
						new ComparableStack(ModItems.photo_panel, 64),
						new OreDictStack(BSCCO.wireDense(), 16),
						new ComparableStack(ModItems.circuit, 24, EnumCircuitType.BISMOID),
						new ComparableStack(ModItems.part_generic, 16, EnumPartType.LDE),
						new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CONTROLLER_ADVANCED)));
		this.register(new GenericRecipe("ass.rayscansat").setup(1_200, 25_000).outputItems(new ItemStack(ModItems.sat_ray_scan, 1))
				.inputItems(new OreDictStack(BIGMT.shell(), 16),
						new ComparableStack(ModItems.photo_panel, 32),
						new OreDictStack(SBD.wireDense(), 16),
						new ComparableStack(ModItems.circuit, 16, EnumCircuitType.QUANTUM),
						new ComparableStack(ModItems.part_generic, 16, EnumPartType.LDE),
						new ComparableStack(ModItems.circuit, 3, EnumCircuitType.CONTROLLER_ADVANCED)));

		this.register(new GenericRecipe("ass.satlink").setup(100, 1_000).outputItems(new ItemStack(ModBlocks.machine_satlink))
				.inputItems(new ComparableStack(ModBlocks.steel_scaffold, 16),
						new OreDictStack(AL.plate(), 16),
						new ComparableStack(ModItems.magnetron, 3),
						new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CONTROLLER)));


		registerAdditionalDefaults();
	
		registerMigratedRecipes1();
		registerMigratedRecipes2();
		registerMigratedRecipes3();
		registerMigratedRecipes4();
		registerMigratedRecipes5();
		registerMigratedRecipes6();
		registerMigratedRecipes7();
		removeObsoleteRecipes();
	}

	private void registerMigratedRecipes1() {
		this.replace(new GenericRecipe("ass.atmo_vent").setup(1000, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 0), Migrate.ore("ntmpipeStainlessSteel", 4), Migrate.comp("hbm:item.shell", 4, 1300), Migrate.comp("hbm:tile.concrete_smooth", 32, 0), Migrate.comp("hbm:item.turbine_titanium", 3, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_atmo_vent"))));
		this.replace(new GenericRecipe("ass.airscbber").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 1, 10), Migrate.ore("dustCalcium", 8), Migrate.ore("dustLithium", 16), Migrate.comp("hbm:item.motor", 1, 0), Migrate.comp("hbm:item.turbine_titanium", 1, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.air_scrubber"))).setPoolsAllow528("528.stainless"));
		this.replace(new GenericRecipe("ass.oc.assembler").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("hbm:tile.machine_autocrafter", 1, 0), Migrate.comp("hbm:item.part_generic", 2, 1), Migrate.comp("OpenComputers:item", 1, 25), Migrate.comp("hbm:item.circuit", 1, 3)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:assembler"))));
		this.replace(new GenericRecipe("ass.oc.capacitor").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("OpenComputers:item", 1, 23), Migrate.ore("dustRedstone", 1), Migrate.ore("dyeGreen", 1), Migrate.comp("hbm:item.circuit", 1, 3)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:capacitor"))));
		this.replace(new GenericRecipe("ass.oc.case1").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("minecraft:chest", 1, 0), Migrate.comp("OpenComputers:item", 1, 24), Migrate.comp("hbm:item.circuit", 1, 3)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:case1"))));
		this.replace(new GenericRecipe("ass.oc.case2").setup(200, 100).inputItems(Migrate.comp("OpenComputers:case1", 1, 0), Migrate.ore("plateTripleSteel", 2), Migrate.comp("OpenComputers:item", 1, 25), Migrate.comp("hbm:item.circuit", 1, 8)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:case2"))));
		this.replace(new GenericRecipe("ass.oc.case3").setup(200, 100).inputItems(Migrate.comp("OpenComputers:case2", 1, 0), Migrate.ore("plateSextupleSteel", 6), Migrate.comp("OpenComputers:item", 1, 26), Migrate.comp("hbm:item.circuit", 1, 9)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:case3"))));
		this.replace(new GenericRecipe("ass.oc.charger").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("OpenComputers:capacitor", 2, 0), Migrate.comp("OpenComputers:item", 1, 25)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:charger"))));
		this.replace(new GenericRecipe("ass.oc.disassembler").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("hbm:item.part_generic", 2, 1), Migrate.comp("OpenComputers:item", 1, 24), Migrate.comp("OpenComputers:item", 1, 28)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:disassembler"))));
		this.replace(new GenericRecipe("ass.oc.adapter").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("hbm:item.part_generic", 2, 1), Migrate.comp("OpenComputers:item", 1, 24), Migrate.comp("OpenComputers:item", 1, 28)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:adapter"))));
		this.replace(new GenericRecipe("ass.oc.drive").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("hbm:item.part_generic", 2, 1), Migrate.comp("OpenComputers:item", 1, 25), Migrate.comp("hbm:item.circuit", 1, 3)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:diskDrive"))));
		this.replace(new GenericRecipe("ass.oc.geolyzer").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("hbm:item.survey_scanner", 1, 0), Migrate.comp("OpenComputers:item", 1, 24), Migrate.comp("hbm:item.circuit", 2, 3), Migrate.comp("hbm:tile.reinforced_glass", 1, 0)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:geolyzer"))));
		this.replace(new GenericRecipe("ass.oc.hologram1").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.ore("dustGlowstone", 1), Migrate.comp("OpenComputers:item", 1, 24), Migrate.comp("hbm:item.circuit", 2, 3), Migrate.comp("hbm:tile.reinforced_glass", 1, 0)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:hologram1"))));
		this.replace(new GenericRecipe("ass.oc.hologram2").setup(200, 100).inputItems(Migrate.comp("OpenComputers:item", 1, 25), Migrate.comp("OpenComputers:hologram1", 1, 0), Migrate.comp("hbm:item.circuit", 2, 9)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:hologram2"))));
		this.replace(new GenericRecipe("ass.oc.motionsensor").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("minecraft:daylight_detector", 6, 0), Migrate.comp("hbm:item.circuit", 1, 3)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:motionSensor"))));
		this.replace(new GenericRecipe("ass.oc.powerconverter").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("OpenComputers:cable", 1, 0), Migrate.comp("OpenComputers:item", 1, 24), Migrate.comp("hbm:item.circuit", 1, 3)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:powerConverter"))));
		this.replace(new GenericRecipe("ass.oc.powerdistributor").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("OpenComputers:cable", 2, 0), Migrate.comp("OpenComputers:item", 1, 24), Migrate.comp("hbm:item.circuit", 1, 3)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:powerDistributor"))));
		this.replace(new GenericRecipe("ass.oc.raid").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("OpenComputers:diskDrive", 1, 0), Migrate.comp("OpenComputers:item", 1, 25), Migrate.comp("OpenComputers:item", 1, 2), Migrate.comp("OpenComputers:item", 1, 42)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:raid"))));
		this.replace(new GenericRecipe("ass.oc.redstone").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("minecraft:redstone_block", 1, 0), Migrate.comp("OpenComputers:item", 1, 6)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:redstone"))));
		this.replace(new GenericRecipe("ass.oc.relay").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("OpenComputers:cable", 6, 0), Migrate.comp("OpenComputers:item", 1, 11), Migrate.comp("hbm:item.circuit", 1, 3)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:relay"))));
		this.replace(new GenericRecipe("ass.oc.screen1").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("OpenComputers:item", 1, 24), Migrate.ore("blockGlass", 1), Migrate.ore("ingotSteel", 7)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:screen1"))));
		this.replace(new GenericRecipe("ass.oc.screen2").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("OpenComputers:item", 1, 25), Migrate.ore("blockGlass", 1), Migrate.ore("ingotSteel", 7)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:screen2"))));
		this.replace(new GenericRecipe("ass.oc.screen3").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("OpenComputers:item", 1, 26), Migrate.ore("blockGlass", 1), Migrate.ore("ingotSteel", 7)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:screen3"))));
		this.replace(new GenericRecipe("ass.oc.rack").setup(200, 100).inputItems(Migrate.comp("OpenComputers:item", 1, 23), Migrate.comp("OpenComputers:relay", 1, 0), Migrate.comp("OpenComputers:powerDistributor", 1, 0)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:rack"))));
		this.replace(new GenericRecipe("ass.oc.printer").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("OpenComputers:cable", 6, 0), Migrate.comp("OpenComputers:item", 1, 24), Migrate.comp("hbm:item.circuit", 1, 3)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:printer"))));
		this.replace(new GenericRecipe("ass.oc.waypoint").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("OpenComputers:item", 1, 24), Migrate.comp("OpenComputers:item", 1, 23), Migrate.comp("hbm:item.circuit", 1, 3)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:waypoint"))));
		this.replace(new GenericRecipe("ass.oc.netsplitter").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("OpenComputers:cable", 6, 0), Migrate.comp("OpenComputers:item", 1, 24), Migrate.ore("dustRedstone", 1), Migrate.comp("hbm:item.circuit", 1, 3)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:netSplitter"))));
		this.replace(new GenericRecipe("ass.oc.transposer").setup(200, 100).inputItems(Migrate.comp("hbm:tile.case", 1, 0), Migrate.comp("hbm:tile.crate_steel", 1, 0), Migrate.comp("hbm:item.part_generic", 2, 1)).outputItems(Migrate.chance(Migrate.stack("OpenComputers:transposer"))));
		this.replace(new GenericRecipe("ass.mm.manipulator1").setup(200, 100).inputItems(Migrate.comp("matter-manipulator:metaitem", 1, 6), Migrate.comp("matter-manipulator:metaitem", 1, 7), Migrate.comp("matter-manipulator:metaitem", 1, 8), Migrate.comp("matter-manipulator:metaitem", 1, 9), Migrate.comp("matter-manipulator:metaitem", 1, 10)).outputItems(Migrate.chance(Migrate.stack("matter-manipulator:itemMatterManipulator1"))));
		this.replace(new GenericRecipe("ass.machinecrucible").setup(200, 100).inputItems(Migrate.comp("hbm:item.ingot_firebrick", 64, 0), Migrate.ore("ingotCopper", 24), Migrate.ore("plateSteel", 24)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_crucible"))));
	}


	private void registerMigratedRecipes2() {
		this.replace(new GenericRecipe("ass.industrialboiler").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 0), Migrate.ore("plateTripleCopper", 4), Migrate.comp("hbm:item.plate_polymer", 24, 0), Migrate.ore("ingotAnyPlastic", 8)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_industrial_boiler"))));
		this.replace(new GenericRecipe("ass.arcwelder").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 0), Migrate.ore("ingotTungsten", 12), Migrate.comp("hbm:tile.machine_transformer", 2, 0), Migrate.comp("hbm:item.arc_electrode", 1, 0), Migrate.comp("hbm:item.arc_electrode", 1, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_arc_welder"))));
		this.replace(new GenericRecipe("ass.pump_electric").setup(200, 100).inputItems(Migrate.comp("minecraft:stonebrick", 16, 0), Migrate.ore("plateTripleSteel", 8), Migrate.ore("ntmpipeLead", 6), Migrate.comp("hbm:item.motor", 4, 0), Migrate.comp("hbm:item.circuit", 4, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pump_electric"))));
		this.replace(new GenericRecipe("ass.precass_alt").setup(600, 10000).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 0), Migrate.ore("ingotNiobium", 16), Migrate.comp("hbm:item.motor_desh", 4, 0), Migrate.comp("hbm:item.circuit", 4, 10)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_precass"))));
		this.replace(new GenericRecipe("ass.machine_tower_large").setup(60, 10000).inputItems(Migrate.comp("hbm:tile.concrete_smooth", 64, 0), Migrate.comp("hbm:tile.concrete_smooth", 64, 0), Migrate.comp("hbm:tile.steel_scaffold", 64, 0), Migrate.comp("hbm:tile.machine_condenser", 48, 0), Migrate.ore("ntmpipeStainlessSteel", 12)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_tower_large"))));
		this.replace(new GenericRecipe("ass.deuterium_tower").setup(1200, 10000).inputItems(Migrate.comp("hbm:item.deuterium_filter", 2, 0), Migrate.ore("shellSteel", 5), Migrate.ore("ntmpipeSteel", 12), Migrate.comp("hbm:item.item_expensive", 1, 10), Migrate.comp("hbm:tile.steel_scaffold", 16, 0), Migrate.ore("container1000sourgas", 8)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_deuterium_tower"))));
		this.replace(new GenericRecipe("ass.heater_oilburner").setup(200, 100).inputItems(Migrate.comp("hbm:item.tank_steel", 4, 0), Migrate.comp("hbm:item.item_expensive", 3, 0), Migrate.ore("plateTripleCopper", 4)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.heater_oilburner"))));
		this.replace(new GenericRecipe("ass.heater_heatex").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 0), Migrate.ore("plateTripleCopper", 4), Migrate.ore("ntmpipeStainlessSteel", 4)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.heater_heatex"))));
		this.replace(new GenericRecipe("ass.solderingstation").setup(100, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 0), Migrate.ore("plateAluminum", 8), Migrate.comp("hbm:item.coil_copper", 4, 0), Migrate.comp("hbm:item.circuit", 1, 8)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_soldering_station"))));
		this.replace(new GenericRecipe("ass.exheavyframe").setup(600, 800).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 0), Migrate.ore("ingotAnyPlastic", 16), Migrate.ore("plateSextupleCopper", 4), Migrate.ore("ingotDesh", 4), Migrate.ore("boltTungsten", 32)).outputItems(Migrate.chance(Migrate.stack("hbm:item.item_expensive", 1, 1))));
		this.replace(new GenericRecipe("ass.excircuit").setup(400, 4000).inputItems(Migrate.comp("hbm:item.circuit", 10, 9), Migrate.comp("hbm:item.circuit", 8, 1), Migrate.ore("ingotRubber", 4)).inputFluids(Migrate.fluid("FLUORINE", 1000)).outputItems(Migrate.chance(Migrate.stack("hbm:item.item_expensive", 1, 2))));
		this.replace(new GenericRecipe("ass.exleadplating").setup(400, 4000).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 0), Migrate.ore("plateTripleLead", 8), Migrate.ore("ingotBoron", 2), Migrate.ore("ingotRubber", 8)).inputFluids(Migrate.fluid("LUBRICANT", 1000)).outputItems(Migrate.chance(Migrate.stack("hbm:item.item_expensive", 1, 3))));
		this.replace(new GenericRecipe("ass.bronzetubes").setup(3000, 250000).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 10), Migrate.comp("hbm:item.item_expensive", 1, 4), Migrate.ore("plateTripleAnyBismoidBronze", 4), Migrate.ore("plateSextupleZirconium", 1)).inputFluids(Migrate.fluid("PERFLUOROMETHYL_COLD", 4000)).outputItems(Migrate.chance(Migrate.stack("hbm:item.item_expensive", 1, 6))).outputFluids(Migrate.fluid("PERFLUOROMETHYL", 4000)));
		this.replace(new GenericRecipe("ass.exstainlessbeam").setup(600, 20000).inputItems(Migrate.ore("plateSextupleStainlessSteel", 10), Migrate.ore("plateTripleAluminum", 8), Migrate.ore("plateTripleTitanium", 4), Migrate.ore("boltDuraSteel", 32)).inputFluids(Migrate.fluid("KRYPTON", 1000)).outputItems(Migrate.chance(Migrate.stack("hbm:item.item_expensive", 1, 10))));
		this.replace(new GenericRecipe("ass.exstainlessbeamalt").setup(600, 20000).inputItems(Migrate.ore("plateSextupleStainlessSteel", 8), Migrate.ore("plateTripleAluminum", 6), Migrate.ore("plateTripleTitanium", 4), Migrate.ore("boltDuraSteel", 16)).inputFluids(Migrate.fluid("ARGON", 1000)).outputItems(Migrate.chance(Migrate.stack("hbm:item.item_expensive", 1, 10))));
		this.replace(new GenericRecipe("ass.exastro").setup(2000, 100000).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 11), Migrate.comp("hbm:item.circuit", 1, 17), Migrate.comp("hbm:item.circuit", 32, 28), Migrate.comp("hbm:item.circuit", 16, 26)).inputFluids(Migrate.fluid("XENON", 1000)).outputItems(Migrate.chance(Migrate.stack("hbm:item.item_expensive", 1, 12))));
		this.replace(new GenericRecipe("ass.molyChip").setup(100, 1500).inputItems(Migrate.comp("hbm:item.powder_molysite", 4, 0), Migrate.ore("billetMingrade", 2), Migrate.ore("wireFineGold", 8)).inputFluids(Migrate.fluid("SOURGAS", 250)).outputItems(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 28))));
		this.replace(new GenericRecipe("ass.shredder").setup(100, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 5, 0), Migrate.ore("plateCopper", 8), Migrate.comp("hbm:item.motor", 4, 0), Migrate.ore("blockTungsten", 1)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_shredder"))));
		this.replace(new GenericRecipe("ass.assembler").setup(200, 100).inputItems(Migrate.ore("ingotSteel", 32), Migrate.ore("plateCopper", 16), Migrate.comp("hbm:item.motor_desh", 2, 0), Migrate.comp("hbm:item.circuit", 2, 9)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_assembly_machine"))));
		this.replace(new GenericRecipe("ass.chemplant").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 3, 0), Migrate.ore("ntmpipeCopper", 4), Migrate.comp("hbm:item.plate_polymer", 32, 0), Migrate.comp("hbm:item.motor", 3, 0), Migrate.comp("hbm:item.coil_tungsten", 2, 0), Migrate.comp("hbm:item.circuit", 4, 8)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_chemical_plant"))));
		this.replace(new GenericRecipe("ass.chemplantAlt").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 0), Migrate.ore("ntmpipeCopper", 3), Migrate.comp("hbm:item.motor", 3, 0), Migrate.comp("hbm:item.circuit", 3, 9)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_chemical_plant"))));
		this.replace(new GenericRecipe("ass.purex").setup(600, 100000).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 3), Migrate.comp("hbm:item.item_expensive", 4, 10), Migrate.ore("shellSteel", 4), Migrate.ore("ntmpipeRubber", 12), Migrate.comp("hbm:item.motor_desh", 4, 0), Migrate.comp("hbm:item.item_expensive", 2, 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_purex"))));
		this.replace(new GenericRecipe("ass.precass").setup(600, 10000).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 0), Migrate.ore("ingotZirconium", 8), Migrate.comp("hbm:item.motor", 4, 0), Migrate.comp("hbm:item.circuit", 8, 11)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_precass"))));
		this.replace(new GenericRecipe("ass.sal9000").setup(400, 1000).inputItems(Migrate.ore("ingotAnyResistantAlloy", 16), Migrate.comp("hbm:item.item_expensive", 8, 7), Migrate.ore("wireDenseGold", 64), Migrate.comp("hbm:item.item_expensive", 8, 5), Migrate.comp("hbm:item.circuit", 8, 12)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_supercomputer"))));
		this.replace(new GenericRecipe("ass.centrifuge").setup(200, 100).inputItems(Migrate.comp("hbm:item.centrifuge_element", 1, 0), Migrate.ore("ingotAnyPlastic", 4), Migrate.comp("hbm:item.item_expensive", 3, 0), Migrate.ore("plateTripleCopper", 4), Migrate.comp("hbm:item.circuit", 1, 8)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_centrifuge"))));
		this.replace(new GenericRecipe("ass.gascent").setup(1200, 20000).inputItems(Migrate.comp("hbm:item.centrifuge_element", 4, 0), Migrate.ore("plateSextupleStainlessSteel", 4), Migrate.comp("hbm:item.item_expensive", 1, 1), Migrate.comp("hbm:item.item_expensive", 1, 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_gascent"))).setPoolsAllow528("528.gascent"));
		this.replace(new GenericRecipe("ass.arcfurnace").setup(200, 100).inputItems(Migrate.ore("anyConcrete", 64), Migrate.comp("hbm:item.item_expensive", 6, 1), Migrate.comp("hbm:item.ingot_firebrick", 64, 0), Migrate.comp("hbm:tile.machine_transformer", 3, 0), Migrate.comp("hbm:item.circuit", 6, 8)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_arc_furnace"))));
		this.replace(new GenericRecipe("ass.acidizer").setup(600, 10000).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 1), Migrate.ore("shellStainlessSteel", 6), Migrate.comp("hbm:item.motor_desh", 2, 0), Migrate.comp("hbm:item.item_expensive", 1, 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_crystallizer"))));
		this.replace(new GenericRecipe("ass.electrolyzer").setup(800, 15000).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 1), Migrate.ore("ingotRubber", 32), Migrate.comp("hbm:item.ingot_firebrick", 64, 0), Migrate.comp("hbm:item.coil_copper", 16, 0), Migrate.comp("hbm:item.circuit", 24, 8)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_electrolyser"))));
		this.replace(new GenericRecipe("ass.derrick").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 0), Migrate.ore("ntmpipeSteel", 4), Migrate.comp("hbm:item.motor", 4, 0), Migrate.comp("hbm:item.drill_titanium", 1, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_well"))).setPoolsAllow528("528.steel"));
	}


	private void registerMigratedRecipes3() {
		this.replace(new GenericRecipe("ass.pumpjack").setup(400, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 1), Migrate.ore("ntmpipeSteel", 12), Migrate.comp("hbm:item.motor_desh", 4, 0), Migrate.comp("hbm:item.drill_titanium", 1, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_pumpjack"))).setPoolsAllow528("528.steel"));
		this.replace(new GenericRecipe("ass.fracker").setup(3000, 100000).inputItems(Migrate.comp("hbm:item.item_expensive", 5, 1), Migrate.comp("hbm:item.item_expensive", 2, 10), Migrate.ore("ntmpipeSteel", 16), Migrate.comp("hbm:tile.concrete_smooth", 64, 0), Migrate.comp("hbm:tile.concrete_smooth", 64, 0), Migrate.comp("hbm:item.drill_titanium", 4, 0), Migrate.comp("hbm:item.motor_desh", 10, 0), Migrate.comp("hbm:item.item_expensive", 3, 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_fracking_tower"))).setPoolsAllow528("528.plastic"));
		this.replace(new GenericRecipe("ass.flarestack").setup(100, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 8, 0), Migrate.ore("plateCopper", 4), Migrate.comp("hbm:item.thermo_element", 3, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_flare"))).setPoolsAllow528("528.plastic"));
		this.replace(new GenericRecipe("ass.refinery").setup(1000, 5000).inputItems(Migrate.comp("hbm:item.item_expensive", 8, 0), Migrate.ore("ntmpipeDuraSteel", 12), Migrate.ore("dustCobalt", 24), Migrate.ore("ingotAnyPlastic", 24), Migrate.comp("hbm:item.plate_polymer", 64, 0), Migrate.comp("hbm:item.circuit", 6, 8)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_refinery"))));
		this.replace(new GenericRecipe("ass.crackingtower").setup(1000, 10000).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 1), Migrate.comp("hbm:item.item_expensive", 2, 10), Migrate.ore("ingotAnyPlastic", 48), Migrate.ore("ingotNiobium", 12)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_catalytic_cracker"))).setPoolsAllow528("528.plastic"));
		this.replace(new GenericRecipe("ass.radiolysis").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 1), Migrate.comp("hbm:item.item_expensive", 4, 3), Migrate.ore("plateTripleCopper", 4), Migrate.ore("ingotRubber", 16), Migrate.comp("hbm:item.thermo_element", 8, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_radiolysis"))));
		this.replace(new GenericRecipe("ass.coker").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 1), Migrate.comp("hbm:item.item_expensive", 8, 0), Migrate.ore("ingotRubber", 16), Migrate.ore("ingotNiobium", 4)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_coker"))).setPoolsAllow528("528.rubber"));
		this.replace(new GenericRecipe("ass.vaccumrefinery").setup(1200, 70000).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 6), Migrate.ore("plateSextupleAnyResistantAlloy", 2), Migrate.ore("plateSextupleTungsten", 8), Migrate.ore("ntmpipeDuraSteel", 16), Migrate.comp("hbm:item.motor_bismuth", 4, 0), Migrate.comp("hbm:item.circuit", 16, 26), Migrate.comp("hbm:item.item_expensive", 1, 5)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_vacuum_distill"))).setPoolsAllow528("528.gaschip"));
		this.replace(new GenericRecipe("ass.reformer").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 6), Migrate.ore("ingotNiobium", 8), Migrate.ore("plateSextupleAnyResistantAlloy", 2), Migrate.ore("ntmpipeDuraSteel", 16), Migrate.comp("hbm:item.motor_bismuth", 8, 0), Migrate.comp("hbm:item.circuit", 4, 12), Migrate.comp("hbm:item.item_expensive", 1, 5)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_catalytic_reformer"))).setPoolsAllow528("528.hardplastic"));
		this.replace(new GenericRecipe("ass.hydrotreater").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 6), Migrate.ore("ingotNiobium", 8), Migrate.ore("plateSextupleAnyResistantAlloy", 2), Migrate.ore("ntmpipeDuraSteel", 16), Migrate.comp("hbm:item.motor_bismuth", 8, 0), Migrate.comp("hbm:item.circuit", 4, 12), Migrate.comp("hbm:item.item_expensive", 1, 5)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_hydrotreater"))).setPoolsAllow528("528.hardplastic"));
		this.replace(new GenericRecipe("ass.pyrooven").setup(300, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 6, 6), Migrate.comp("hbm:item.item_expensive", 8, 7), Migrate.comp("hbm:item.ingot_cft", 16, 0), Migrate.comp("hbm:item.motor_bismuth", 4, 0), Migrate.comp("hbm:item.circuit", 4, 12), Migrate.comp("hbm:item.item_expensive", 1, 12)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_pyrooven"))).setPoolsAllow528("528.hardplastic"));
		this.replace(new GenericRecipe("ass.liquefactor").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 1, 1), Migrate.ore("anyTar", 16), Migrate.comp("hbm:item.circuit", 16, 1)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_liquefactor"))));
		this.replace(new GenericRecipe("ass.solidifier").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 1, 1), Migrate.ore("ingotAnyPlastic", 16), Migrate.comp("hbm:item.circuit", 16, 1)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_solidifier"))));
		this.replace(new GenericRecipe("ass.compressor").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 3, 0), Migrate.ore("shellSteel", 4), Migrate.comp("hbm:item.motor", 3, 0), Migrate.comp("hbm:item.circuit", 3, 8)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_compressor"))));
		this.replace(new GenericRecipe("ass.compactcompressor").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 0), Migrate.ore("ntmpipeCopper", 16), Migrate.comp("hbm:item.motor", 3, 0), Migrate.comp("hbm:item.item_expensive", 1, 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_compressor_compact"))));
		this.replace(new GenericRecipe("ass.epress").setup(100, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 1, 1), Migrate.comp("hbm:item.part_generic", 4, 1), Migrate.comp("hbm:item.circuit", 4, 9)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_epress"))));
		this.replace(new GenericRecipe("ass.fel").setup(400, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 3, 4), Migrate.ore("wireDenseGold", 64), Migrate.ore("ingotAnyPlastic", 16), Migrate.comp("hbm:item.part_generic", 4, 5), Migrate.comp("hbm:item.item_expensive", 3, 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_fel"))));
		this.replace(new GenericRecipe("ass.silex").setup(400, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 4), Migrate.comp("hbm:tile.glass_quartz", 16, 0), Migrate.ore("ingotRubber", 16)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_silex"))));
		this.replace(new GenericRecipe("ass.excavator").setup(500, 10000).inputItems(Migrate.comp("hbm:item.item_expensive", 3, 1), Migrate.ore("plateSextupleSteel", 4), Migrate.comp("hbm:item.motor_desh", 4, 0), Migrate.comp("hbm:item.item_expensive", 1, 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_excavator"))));
		this.replace(new GenericRecipe("ass.slopper").setup(400, 2000).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 0), Migrate.ore("ntmpipeCopper", 4), Migrate.comp("hbm:item.motor", 4, 0), Migrate.comp("hbm:item.item_expensive", 1, 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_ore_slopper"))));
		this.replace(new GenericRecipe("ass.mininglaser").setup(400, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 1), Migrate.ore("plateDuraSteel", 4), Migrate.comp("hbm:item.crystal_redstone", 12, 0), Migrate.ore("ingotAnyPlastic", 16), Migrate.comp("hbm:item.motor_desh", 3, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_mining_laser"))));
		this.replace(new GenericRecipe("ass.radar").setup(300, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 1), Migrate.comp("hbm:item.magnetron", 16, 0), Migrate.comp("hbm:item.motor", 3, 0), Migrate.comp("hbm:item.item_expensive", 2, 2), Migrate.comp("hbm:item.crt_display", 4, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_radar"))));
		this.replace(new GenericRecipe("ass.radarlarge").setup(400, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 1), Migrate.ore("ingotAnyResistantAlloy", 8), Migrate.ore("ingotAnyRubber", 24), Migrate.comp("hbm:item.magnetron", 16, 0), Migrate.comp("hbm:item.motor_desh", 3, 0), Migrate.comp("hbm:item.item_expensive", 6, 2), Migrate.comp("hbm:item.crt_display", 4, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_radar_large"))));
		this.replace(new GenericRecipe("ass.strandcaster").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 1), Migrate.comp("hbm:item.ingot_firebrick", 32, 0), Migrate.ore("shellSteel", 3), Migrate.ore("ntmpipeSteel", 7), Migrate.ore("anyConcrete", 16)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_strand_caster"))));
		this.replace(new GenericRecipe("ass.assemfac").setup(6000, 100000).inputItems(Migrate.comp("hbm:item.item_expensive", 10, 10), Migrate.comp("hbm:item.item_expensive", 6, 1), Migrate.ore("ingotAnyResistantAlloy", 32), Migrate.ore("ingotRubber", 32), Migrate.comp("hbm:item.motor_desh", 24, 0), Migrate.comp("hbm:item.item_expensive", 4, 2), Migrate.comp("hbm:item.item_expensive", 1, 5)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_assembly_factory"))));
		this.replace(new GenericRecipe("ass.chemfac").setup(6000, 100000).inputItems(Migrate.comp("hbm:item.item_expensive", 10, 10), Migrate.comp("hbm:item.item_expensive", 6, 1), Migrate.ore("ingotAnyResistantAlloy", 32), Migrate.ore("ingotRubber", 32), Migrate.ore("shellAluminum", 12), Migrate.ore("ntmpipeDuraSteel", 16), Migrate.comp("hbm:item.motor_desh", 24, 0), Migrate.comp("hbm:item.item_expensive", 4, 2), Migrate.comp("hbm:item.item_expensive", 1, 5)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_chemical_factory"))));
		this.replace(new GenericRecipe("ass.dieselgen").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 1, 0), Migrate.ore("ntmpipeCopper", 2), Migrate.comp("hbm:item.coil_copper", 4, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_diesel"))));
		this.replace(new GenericRecipe("ass.combustiongen").setup(300, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 1), Migrate.ore("wireDenseGold", 16), Migrate.comp("hbm:item.canister_empty", 4, 0), Migrate.comp("hbm:item.item_expensive", 1, 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_combustion_engine"))));
		this.replace(new GenericRecipe("ass.turbofan").setup(1000, 20000).inputItems(Migrate.comp("hbm:item.item_expensive", 3, 1), Migrate.ore("ingotAnyPlastic", 16), Migrate.comp("hbm:item.turbine_tungsten", 3, 0), Migrate.ore("wireDenseGold", 16), Migrate.comp("hbm:item.item_expensive", 3, 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_turbofan"))));
		this.replace(new GenericRecipe("ass.gasturbine").setup(400, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 1), Migrate.ore("wireDenseGold", 16), Migrate.ore("ntmpipeDuraSteel", 16), Migrate.comp("hbm:item.turbine_tungsten", 2, 0), Migrate.comp("hbm:item.item_expensive", 3, 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_turbinegas"))));
	}


	private void registerMigratedRecipes4() {
		this.replace(new GenericRecipe("ass.hephaestus").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 1), Migrate.ore("ingotNiobium", 16), Migrate.ore("ingotRubber", 16), Migrate.comp("hbm:tile.glass_quartz", 16, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_hephaestus"))));
		this.replace(new GenericRecipe("ass.iturbine").setup(1200, 10000).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 1), Migrate.comp("hbm:item.turbine_titanium", 4, 0), Migrate.comp("hbm:item.turbine_syngas", 4, 0), Migrate.ore("wireDenseGold", 16), Migrate.ore("ntmpipeDuraSteel", 16), Migrate.comp("hbm:item.item_expensive", 2, 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_industrial_turbine"))));
		this.replace(new GenericRecipe("ass.leviturbine").setup(3600, 50000).inputItems(Migrate.comp("hbm:item.item_expensive", 8, 1), Migrate.comp("hbm:item.item_expensive", 6, 10), Migrate.comp("hbm:item.turbine_tungsten", 8, 0), Migrate.comp("hbm:item.turbine_syngas", 24, 0), Migrate.comp("hbm:item.flywheel_beryllium", 1, 0), Migrate.ore("wireDenseGold", 64)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_chungus"))));
		this.replace(new GenericRecipe("ass.radgen").setup(400, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 1), Migrate.comp("hbm:item.coil_magnetized_tungsten", 16, 0), Migrate.comp("hbm:item.reactor_core", 3, 0), Migrate.ore("ingotStarmetal", 1), Migrate.ore("dyeRed", 1), Migrate.comp("hbm:item.item_expensive", 3, 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_radgen"))).setPoolsAllow528("discover.radgen"));
		this.replace(new GenericRecipe("ass.hpcondenser").setup(600, 100000).inputItems(Migrate.comp("hbm:item.item_expensive", 6, 10), Migrate.comp("hbm:item.motor_bismuth", 8, 0), Migrate.ore("plateSextupleAnyResistantAlloy", 2), Migrate.ore("ntmpipeDuraSteel", 24), Migrate.ore("container1000lubricant", 16)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_condenser_powered"))));
		this.replace(new GenericRecipe("ass.tank").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 0), Migrate.ore("plateAluminum", 12), Migrate.ore("anyTar", 32)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_fluidtank"))));
		this.replace(new GenericRecipe("ass.bigasstank").setup(400, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 12, 4), Migrate.comp("hbm:tile.steel_scaffold", 64, 0), Migrate.ore("anyTar", 64)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_bigasstank"))));
		this.replace(new GenericRecipe("ass.orbus").setup(300, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 8, 4), Migrate.ore("plateTripleSaturnite", 16), Migrate.ore("wireDenseBSCCO", 16), Migrate.comp("hbm:item.battery_sc", 1, 6)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_orbus"))));
		this.replace(new GenericRecipe("ass.cyclotron").setup(1200, 1000000).inputItems(Migrate.comp("hbm:item.item_expensive", 64, 4), Migrate.comp("hbm:item.item_expensive", 48, 10), Migrate.comp("hbm:item.item_expensive", 32, 7), Migrate.ore("wireDenseNeodymium", 64), Migrate.ore("plateSextupleCMBSteel", 16), Migrate.comp("hbm:item.circuit", 1, 20)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_cyclotron"))));
		this.replace(new GenericRecipe("ass.beamline").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 0), Migrate.ore("plateCopper", 16), Migrate.ore("wireDenseGold", 4)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pa_beamline"))).setPoolsAllow528("528.chip_quantum"));
		this.replace(new GenericRecipe("ass.rfc").setup(400, 100).inputItems(Migrate.comp("hbm:tile.pa_beamline", 3, 0), Migrate.comp("hbm:item.item_expensive", 4, 3), Migrate.ore("plateCopper", 64), Migrate.comp("hbm:item.item_expensive", 12, 7), Migrate.comp("hbm:item.item_expensive", 12, 10)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pa_rfc"))).setPoolsAllow528("528.chip_quantum"));
		this.replace(new GenericRecipe("ass.quadrupole").setup(400, 100).inputItems(Migrate.comp("hbm:tile.pa_beamline", 1, 0), Migrate.comp("hbm:item.item_expensive", 4, 13), Migrate.comp("hbm:item.item_expensive", 8, 7), Migrate.comp("hbm:item.circuit", 12, 12), Migrate.comp("hbm:item.item_expensive", 2, 5)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pa_quadrupole"))).setPoolsAllow528("528.chip_quantum"));
		this.replace(new GenericRecipe("ass.dipole").setup(400, 100).inputItems(Migrate.comp("hbm:tile.pa_beamline", 2, 0), Migrate.comp("hbm:item.item_expensive", 2, 13), Migrate.comp("hbm:item.item_expensive", 4, 7), Migrate.comp("hbm:item.circuit", 16, 12), Migrate.comp("hbm:item.item_expensive", 1, 5)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pa_dipole"))).setPoolsAllow528("528.chip_quantum"));
		this.replace(new GenericRecipe("ass.source").setup(400, 100).inputItems(Migrate.comp("hbm:tile.pa_beamline", 3, 0), Migrate.comp("hbm:item.item_expensive", 8, 13), Migrate.comp("hbm:item.item_expensive", 8, 7), Migrate.comp("hbm:item.magnetron", 16, 0), Migrate.comp("hbm:item.circuit", 4, 18), Migrate.comp("hbm:item.item_expensive", 4, 5)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pa_source"))).setPoolsAllow528("528.chip_quantum"));
		this.replace(new GenericRecipe("ass.detector").setup(400, 100).inputItems(Migrate.comp("hbm:tile.pa_beamline", 3, 0), Migrate.comp("hbm:item.item_expensive", 8, 13), Migrate.comp("hbm:item.item_expensive", 8, 7), Migrate.ore("wireDenseGold", 64), Migrate.comp("hbm:item.circuit", 4, 18), Migrate.comp("hbm:item.item_expensive", 8, 5)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pa_detector"))).setPoolsAllow528("528.chip_quantum"));
		this.replace(new GenericRecipe("ass.exposurechamber").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 8, 3), Migrate.comp("hbm:item.item_expensive", 4, 7), Migrate.ore("wireDenseGold", 32), Migrate.comp("hbm:item.circuit", 4, 12), Migrate.comp("hbm:item.item_expensive", 2, 5)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_exposure_chamber"))).setPoolsAllow528("528.chip_quantum"));
		this.replace(new GenericRecipe("ass.pileblock").setup(20, 250).inputItems(Migrate.ore("plankWood", 1), Migrate.ore("ingotGraphite", 8), Migrate.ore("plateSteel", 1)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pile_brick"))));
		this.replace(new GenericRecipe("ass.cirnox").setup(1200, 50000).inputItems(Migrate.comp("hbm:item.item_expensive", 6, 3), Migrate.comp("hbm:item.item_expensive", 4, 10), Migrate.ore("ingotGraphite", 16), Migrate.ore("ntmpipeStainlessSteel", 12), Migrate.ore("anyConcrete", 64), Migrate.comp("hbm:item.item_expensive", 4, 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_zirnox"))));
		this.replace(new GenericRecipe("ass.rbmk").setup(100, 100).inputItems(Migrate.comp("hbm:tile.concrete_asbestos", 4, 0), Migrate.comp("hbm:item.item_expensive", 1, 3), Migrate.comp("hbm:item.item_expensive", 1, 10)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.rbmk_blank"))).setPoolsAllow528("528.ferrouranium"));
		this.replace(new GenericRecipe("ass.rbmkautoloader").setup(100, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 1, 4), Migrate.comp("hbm:item.motor_desh", 3, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.rbmk_autoloader"))).setPoolsAllow528("528.ferrouranium"));
		this.replace(new GenericRecipe("ass.pwrfuel").setup(200, 500).inputItems(Migrate.comp("hbm:item.item_expensive", 1, 3), Migrate.ore("plateSextupleZirconium", 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pwr_fuel", 4))));
		this.replace(new GenericRecipe("ass.pwrcontrol").setup(200, 500).inputItems(Migrate.comp("hbm:item.item_expensive", 1, 0), Migrate.ore("ingotBoron", 4), Migrate.comp("hbm:item.motor", 1, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pwr_control", 4))));
		this.replace(new GenericRecipe("ass.pwrchannel").setup(200, 500).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 0), Migrate.ore("ntmpipeSteel", 4)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pwr_channel", 4))));
		this.replace(new GenericRecipe("ass.pwrheatex").setup(200, 500).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 0), Migrate.ore("plateTripleCopper", 4)).inputFluids(Migrate.fluid("PERFLUOROMETHYL", 4000)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pwr_heatex", 4))));
		this.replace(new GenericRecipe("ass.pwrheatsink").setup(200, 500).inputItems(Migrate.ore("plateTripleSaturnite", 4), Migrate.comp("hbm:item.item_expensive", 1, 4)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pwr_heatsink", 4))));
		this.replace(new GenericRecipe("ass.pwrreflector").setup(200, 500).inputItems(Migrate.comp("hbm:item.item_expensive", 1, 0), Migrate.comp("hbm:item.neutron_reflector", 16, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pwr_reflector", 4))));
		this.replace(new GenericRecipe("ass.pwrreflectoralt").setup(200, 500).inputItems(Migrate.comp("hbm:item.item_expensive", 1, 0), Migrate.ore("plateWeaponSteel", 32)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pwr_reflector", 4))));
		this.replace(new GenericRecipe("ass.pwrcasing").setup(200, 500).inputItems(Migrate.comp("hbm:item.item_expensive", 1, 3), Migrate.ore("anyConcrete", 4)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pwr_casing", 4))));
		this.replace(new GenericRecipe("ass.pwrcontroller").setup(200, 500).inputItems(Migrate.comp("hbm:item.item_expensive", 1, 10), Migrate.comp("hbm:item.item_expensive", 3, 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pwr_controller"))));
		this.replace(new GenericRecipe("ass.pwrport").setup(200, 500).inputItems(Migrate.comp("hbm:item.item_expensive", 1, 3), Migrate.ore("anyConcrete", 4), Migrate.ore("ntmpipeSteel", 4)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pwr_port", 4))));
	}


	private void registerMigratedRecipes5() {
		this.replace(new GenericRecipe("ass.pwrneutronsource").setup(200, 500).inputItems(Migrate.comp("hbm:item.item_expensive", 1, 3), Migrate.ore("plateSextupleZirconium", 1), Migrate.comp("hbm:item.billet_ra226be", 3, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.pwr_neutron_source"))));
		this.replace(new GenericRecipe("ass.fusioncore").setup(600, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 6), Migrate.comp("hbm:item.item_expensive", 8, 7), Migrate.comp("hbm:item.item_expensive", 1, 12), Migrate.comp("hbm:item.circuit", 8, 12), Migrate.comp("hbm:item.drive", 16, 5)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.struct_torus_core"))).setPoolsAllow528("528.tcalloy"));
		this.replace(new GenericRecipe("ass.fusionbscco").setup(100, 100).inputItems(Migrate.ore("wireDenseBSCCO", 6), Migrate.comp("hbm:item.item_expensive", 1, 4), Migrate.comp("hbm:item.item_expensive", 2, 7)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.fusion_component", 2))).setPoolsAllow528("528.tcalloy"));
		this.replace(new GenericRecipe("ass.fusionblanket").setup(100, 100).inputItems(Migrate.ore("plateSextupleTungsten", 4), Migrate.comp("hbm:item.item_expensive", 1, 10), Migrate.ore("ingotBeryllium", 4)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.fusion_component", 2, 2))).setPoolsAllow528("528.tcalloy"));
		this.replace(new GenericRecipe("ass.fusionpipes").setup(100, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 7), Migrate.ore("ntmpipeCopper", 2), Migrate.comp("hbm:item.item_expensive", 2, 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.fusion_component", 2, 3))).setPoolsAllow528("528.tcalloy"));
		this.replace(new GenericRecipe("ass.fusionklystron").setup(300, 100).inputItems(Migrate.ore("wireDenseBSCCO", 32), Migrate.comp("hbm:item.item_expensive", 16, 4), Migrate.comp("hbm:item.item_expensive", 8, 7), Migrate.comp("hbm:item.item_expensive", 1, 5)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.fusion_klystron"))));
		this.replace(new GenericRecipe("ass.fusioncollector").setup(300, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 4), Migrate.ore("ingotGraphite", 64), Migrate.comp("hbm:item.item_expensive", 4, 7)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.fusion_collector"))));
		this.replace(new GenericRecipe("ass.fusionbreeder").setup(300, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 4), Migrate.ore("ingotBoron", 64), Migrate.comp("hbm:item.item_expensive", 4, 7)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.fusion_breeder"))));
		this.replace(new GenericRecipe("ass.fusionboiler").setup(300, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 6, 4), Migrate.comp("hbm:item.item_expensive", 4, 10), Migrate.comp("hbm:item.item_expensive", 16, 7)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.fusion_boiler"))));
		this.replace(new GenericRecipe("ass.fusionmhdt").setup(1200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 16, 6), Migrate.comp("hbm:item.item_expensive", 16, 7), Migrate.ore("plateSextupleCMBSteel", 32), Migrate.comp("hbm:item.circuit", 2, 20)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.fusion_mhdt"))).setPoolsAllow528("528.chlorophyte"));
		this.replace(new GenericRecipe("ass.fusioncoupler").setup(300, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 4), Migrate.ore("wireDenseBSCCO", 16), Migrate.comp("hbm:item.item_expensive", 2, 5)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.fusion_coupler"))));
		this.replace(new GenericRecipe("ass.fusionplasmaforge").setup(1200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 16, 4), Migrate.comp("hbm:item.item_expensive", 16, 7), Migrate.ore("wireDenseBSCCO", 32), Migrate.comp("hbm:item.item_expensive", 4, 5)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.fusion_plasma_forge"))).setPoolsAllow528("528.chlorophyte"));
		this.replace(new GenericRecipe("ass.watzrod").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 3, 4), Migrate.comp("hbm:item.item_expensive", 8, 7), Migrate.ore("plateTripleSaturnite", 3), Migrate.ore("plateTripleZirconium", 3)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.watz_element", 3))).setPoolsAllow528("528.tcalloy"));
		this.replace(new GenericRecipe("ass.watzcooler").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 3, 4), Migrate.comp("hbm:item.item_expensive", 4, 7)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.watz_cooler", 3))).setPoolsAllow528("528.tcalloy"));
		this.replace(new GenericRecipe("ass.watzcasing").setup(100, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 6, 4), Migrate.ore("plateSextupleAnyResistantAlloy", 1), Migrate.ore("plateSextupleSteel", 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.watz_end", 3))).setPoolsAllow528("528.tcalloy"));
		this.replace(new GenericRecipe("ass.gadget").setup(300, 100).inputItems(Migrate.comp("hbm:item.sphere_steel", 1, 0), Migrate.comp("hbm:item.fins_flat", 2, 0), Migrate.comp("hbm:item.pedestal_steel", 1, 0), Migrate.comp("hbm:item.circuit", 3, 16), Migrate.ore("dyeGray", 8)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.nuke_gadget"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.littleboy").setup(300, 100).inputItems(Migrate.ore("shellSteel", 2), Migrate.comp("hbm:item.fins_small_steel", 1, 0), Migrate.comp("hbm:item.circuit", 2, 16), Migrate.ore("dyeBlue", 4)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.nuke_boy"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.fatman").setup(300, 100).inputItems(Migrate.comp("hbm:item.sphere_steel", 1, 0), Migrate.ore("shellSteel", 2), Migrate.comp("hbm:item.fins_big_steel", 1, 0), Migrate.comp("hbm:item.circuit", 3, 16), Migrate.ore("dyeYellow", 6)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.nuke_man"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.ivymike").setup(600, 100).inputItems(Migrate.comp("hbm:item.sphere_steel", 1, 0), Migrate.ore("shellAluminum", 4), Migrate.comp("hbm:item.circuit", 8, 17), Migrate.ore("dyeLightGray", 16)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.nuke_mike"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.tsarbomba").setup(1200, 100).inputItems(Migrate.comp("hbm:item.sphere_steel", 1, 0), Migrate.ore("shellTitanium", 6), Migrate.ore("shellSteel", 2), Migrate.comp("hbm:item.fins_tri_steel", 1, 0), Migrate.comp("hbm:item.circuit", 16, 17), Migrate.ore("dyeBlack", 8)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.nuke_tsar"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.ninadidnothingwrong").setup(300, 100).inputItems(Migrate.comp("hbm:item.dysfunctional_reactor", 1, 0), Migrate.ore("shellSteel", 2), Migrate.comp("hbm:item.ingot_euphemium", 3, 0), Migrate.comp("hbm:item.circuit", 8, 17)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.nuke_prototype"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.fleija").setup(300, 100).inputItems(Migrate.ore("shellAluminum", 1), Migrate.comp("hbm:item.fins_quad_titanium", 1, 0), Migrate.comp("hbm:item.circuit", 1, 16), Migrate.ore("dyeWhite", 4)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.nuke_fleija"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.solinium").setup(300, 100).inputItems(Migrate.ore("shellSteel", 2), Migrate.comp("hbm:item.fins_quad_titanium", 1, 0), Migrate.comp("hbm:item.circuit", 1, 16), Migrate.ore("dyeGray", 8)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.nuke_solinium"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.n2mine").setup(200, 100).inputItems(Migrate.ore("shellSteel", 6), Migrate.ore("wireFineMagnetizedTungsten", 12), Migrate.comp("hbm:item.circuit", 2, 16), Migrate.ore("dyeGreen", 8)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.nuke_n2"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.balefirebomb").setup(400, 100).inputItems(Migrate.comp("hbm:item.sphere_steel", 1, 0), Migrate.ore("shellTitanium", 6), Migrate.comp("hbm:item.fins_big_steel", 1, 0), Migrate.comp("hbm:item.powder_magic", 8, 0), Migrate.comp("hbm:item.circuit", 4, 17), Migrate.ore("dyeGray", 8)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.nuke_fstbmb"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.customnuke").setup(300, 100).inputItems(Migrate.ore("shellSteel", 2), Migrate.comp("hbm:item.fins_small_steel", 1, 0), Migrate.comp("hbm:item.circuit", 8, 17), Migrate.ore("dyeGray", 4)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.nuke_custom"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.turretchekhov").setup(200, 100).inputItems(Migrate.comp("hbm:item.battery_pack", 1, 1), Migrate.ore("ingotSteel", 16), Migrate.comp("hbm:item.motor", 3, 0), Migrate.comp("hbm:item.circuit", 1, 10), Migrate.ore("ntmpipeSteel", 3), Migrate.ore("gunMechanismGunMetal", 3), Migrate.comp("hbm:tile.crate_iron", 1, 0), Migrate.comp("hbm:item.crt_display", 1, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.turret_chekhov"))).setPoolsAllow528("528.bmg"));
		this.replace(new GenericRecipe("ass.turretfriendly").setup(200, 100).inputItems(Migrate.comp("hbm:item.battery_pack", 1, 1), Migrate.ore("ingotSteel", 16), Migrate.comp("hbm:item.motor", 3, 0), Migrate.comp("hbm:item.circuit", 1, 9), Migrate.ore("ntmpipeSteel", 3), Migrate.ore("gunMechanismGunMetal", 1), Migrate.comp("hbm:tile.crate_iron", 1, 0), Migrate.comp("hbm:item.crt_display", 1, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.turret_friendly"))).setPoolsAllow528("528.bmg"));
		this.replace(new GenericRecipe("ass.turretjeremy").setup(200, 100).inputItems(Migrate.comp("hbm:item.battery_pack", 1, 1), Migrate.ore("ingotSteel", 16), Migrate.comp("hbm:item.motor", 2, 0), Migrate.comp("hbm:item.circuit", 1, 10), Migrate.comp("hbm:item.motor_desh", 1, 0), Migrate.ore("shellSteel", 3), Migrate.ore("gunMechanismWeaponSteel", 3), Migrate.comp("hbm:tile.crate_steel", 1, 0), Migrate.comp("hbm:item.crt_display", 1, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.turret_jeremy"))).setPoolsAllow528("528.bmg"));
		this.replace(new GenericRecipe("ass.turrettauon").setup(200, 100).inputItems(Migrate.comp("hbm:item.battery_pack", 1, 8), Migrate.ore("ingotSteel", 16), Migrate.ore("ingotAnyPlastic", 4), Migrate.comp("hbm:item.motor", 2, 0), Migrate.comp("hbm:item.circuit", 1, 10), Migrate.comp("hbm:item.motor_desh", 1, 0), Migrate.ore("ingotCopper", 32), Migrate.ore("gunMechanismSaturnite", 3), Migrate.comp("hbm:item.crt_display", 1, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.turret_tauon"))).setPoolsAllow528("528.bmg"));
	}


	private void registerMigratedRecipes6() {
		this.replace(new GenericRecipe("ass.turretrichard").setup(200, 100).inputItems(Migrate.comp("hbm:item.battery_pack", 1, 1), Migrate.ore("ingotSteel", 16), Migrate.comp("hbm:item.motor", 2, 0), Migrate.comp("hbm:item.circuit", 1, 10), Migrate.ore("ingotAnyPlastic", 2), Migrate.ore("shellSteel", 8), Migrate.ore("gunMechanismWeaponSteel", 3), Migrate.comp("hbm:tile.crate_steel", 1, 0), Migrate.comp("hbm:item.crt_display", 1, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.turret_richard"))).setPoolsAllow528("528.bmg"));
		this.replace(new GenericRecipe("ass.turrethoward").setup(200, 100).inputItems(Migrate.comp("hbm:item.battery_pack", 1, 1), Migrate.ore("ingotSteel", 24), Migrate.comp("hbm:item.motor", 2, 0), Migrate.comp("hbm:item.motor_desh", 2, 0), Migrate.comp("hbm:item.circuit", 3, 10), Migrate.ore("ntmpipeSteel", 10), Migrate.ore("gunMechanismWeaponSteel", 3), Migrate.comp("hbm:tile.crate_steel", 1, 0), Migrate.comp("hbm:item.crt_display", 1, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.turret_howard"))).setPoolsAllow528("528.bmg"));
		this.replace(new GenericRecipe("ass.maxwell").setup(200, 100).inputItems(Migrate.comp("hbm:item.battery_pack", 1, 8), Migrate.ore("ingotSteel", 24), Migrate.comp("hbm:item.motor", 2, 0), Migrate.comp("hbm:item.circuit", 2, 10), Migrate.ore("ntmpipeSteel", 4), Migrate.ore("gunMechanismSaturnite", 3), Migrate.comp("hbm:item.magnetron", 16, 0), Migrate.ore("ingotAnyResistantAlloy", 8), Migrate.comp("hbm:item.crt_display", 1, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.turret_maxwell"))).setPoolsAllow528("528.bmg"));
		this.replace(new GenericRecipe("ass.fritz").setup(200, 100).inputItems(Migrate.comp("hbm:item.battery_pack", 1, 1), Migrate.ore("ingotSteel", 16), Migrate.comp("hbm:item.motor", 3, 0), Migrate.comp("hbm:item.circuit", 1, 10), Migrate.ore("ntmpipeSteel", 8), Migrate.ore("gunMechanismGunMetal", 3), Migrate.comp("hbm:tile.barrel_steel", 1, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.turret_fritz"))).setPoolsAllow528("528.bmg"));
		this.replace(new GenericRecipe("ass.arty").setup(1200, 100).inputItems(Migrate.comp("hbm:item.battery_pack", 1, 2), Migrate.ore("ingotSteel", 64), Migrate.ore("ingotSteel", 64), Migrate.comp("hbm:item.motor_desh", 5, 0), Migrate.comp("hbm:item.circuit", 3, 10), Migrate.ore("ntmpipeSteel", 12), Migrate.ore("gunMechanismWeaponSteel", 16), Migrate.comp("hbm:tile.machine_radar", 1, 0), Migrate.comp("hbm:item.crt_display", 1, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.turret_arty"))).setPoolsAllow528("528.arty"));
		this.replace(new GenericRecipe("ass.himars").setup(1200, 100).inputItems(Migrate.comp("hbm:item.battery_pack", 1, 2), Migrate.ore("ingotSteel", 64), Migrate.ore("ingotSteel", 64), Migrate.ore("ingotAnyPlastic", 64), Migrate.comp("hbm:item.motor_desh", 5, 0), Migrate.comp("hbm:item.circuit", 8, 10), Migrate.ore("gunMechanismSaturnite", 8), Migrate.comp("hbm:tile.machine_radar", 1, 0), Migrate.comp("hbm:item.crt_display", 1, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.turret_himars"))).setPoolsAllow528("528.arty"));
		this.replace(new GenericRecipe("ass.railgun").setup(1600, 100).inputItems(Migrate.comp("hbm:item.battery_pack", 1, 2), Migrate.comp("hbm:item.battery_pack", 1, 10), Migrate.ore("ingotStainlessSteel", 64), Migrate.comp("hbm:tile.concrete", 16, 0), Migrate.comp("hbm:item.motor_bismuth", 3, 0), Migrate.comp("hbm:item.circuit", 8, 10), Migrate.ore("gunMechanismWeaponSteel", 20), Migrate.comp("hbm:tile.machine_radar", 1, 0), Migrate.comp("hbm:item.crt_display", 2, 0), Migrate.comp("hbm:item.coil_copper", 16, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.turret_railgun"))).setPoolsAllow528("528.arty"));
		this.replace(new GenericRecipe("ass.warheadnuke").setup(400, 100).inputItems(Migrate.ore("plateTripleTitanium", 12), Migrate.ore("plateTripleLead", 6), Migrate.ore("billetUranium235", 6), Migrate.comp("hbm:item.cordite", 12, 0), Migrate.comp("hbm:item.circuit", 1, 16)).outputItems(Migrate.chance(Migrate.stack("hbm:item.warhead_nuclear"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.warheadthermonuke").setup(600, 100).inputItems(Migrate.ore("plateTripleTitanium", 12), Migrate.ore("plateTripleLead", 6), Migrate.ore("billetPlutonium239", 8), Migrate.comp("hbm:item.ball_tatb", 12, 0), Migrate.comp("hbm:item.circuit", 2, 17)).inputFluids(Migrate.fluid("DEUTERIUM", 4000)).outputItems(Migrate.chance(Migrate.stack("hbm:item.warhead_mirv"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.warheadvolcano").setup(600, 100).inputItems(Migrate.ore("plateTripleTitanium", 12), Migrate.ore("plateTripleSteel", 6), Migrate.comp("hbm:tile.det_nuke", 3, 0), Migrate.ore("blockUranium233", 24), Migrate.comp("hbm:item.circuit", 5, 11)).outputItems(Migrate.chance(Migrate.stack("hbm:item.warhead_volcano"))));
		this.replace(new GenericRecipe("ass.mpw10nukesmall").setup(200, 100).inputItems(Migrate.comp("hbm:item.seg_10", 1, 0), Migrate.ore("plateWeaponSteel", 16), Migrate.ore("billetPlutonium239", 2), Migrate.comp("hbm:item.neutron_reflector", 4, 0), Migrate.ore("ingotAnyHighexplosive", 4), Migrate.comp("hbm:item.circuit", 1, 16)).outputItems(Migrate.chance(Migrate.stack("hbm:item.mp_warhead_10_nuclear"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.mpw10nukelarge").setup(200, 100).inputItems(Migrate.comp("hbm:item.seg_10", 1, 0), Migrate.ore("plateWeaponSteel", 16), Migrate.ore("billetPlutonium239", 6), Migrate.comp("hbm:item.neutron_reflector", 8, 0), Migrate.ore("ingotAnyHighexplosive", 12), Migrate.comp("hbm:item.circuit", 1, 16)).outputItems(Migrate.chance(Migrate.stack("hbm:item.mp_warhead_10_nuclear_large"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.mpw15nuke").setup(400, 100).inputItems(Migrate.comp("hbm:item.seg_15", 1, 0), Migrate.ore("plateWeaponSteel", 32), Migrate.ore("billetPlutonium239", 12), Migrate.comp("hbm:item.neutron_reflector", 12, 0), Migrate.comp("hbm:item.ball_tatb", 24, 0), Migrate.comp("hbm:item.circuit", 3, 16)).outputItems(Migrate.chance(Migrate.stack("hbm:item.mp_warhead_15_nuclear"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.mpw15n2").setup(400, 100).inputItems(Migrate.comp("hbm:item.seg_15", 1, 0), Migrate.ore("plateWeaponSteel", 32), Migrate.comp("hbm:item.ball_tatb", 32, 0), Migrate.comp("hbm:item.circuit", 8, 10)).outputItems(Migrate.chance(Migrate.stack("hbm:item.mp_warhead_15_n2"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.mpw15bf").setup(400, 100).inputItems(Migrate.comp("hbm:item.seg_15", 1, 0), Migrate.ore("plateWeaponSteel", 32), Migrate.comp("hbm:item.neutron_reflector", 16, 0), Migrate.comp("hbm:item.powder_magic", 8, 0), Migrate.comp("hbm:item.egg_balefire_shard", 4, 0), Migrate.ore("ingotAnyHighexplosive", 16), Migrate.comp("hbm:item.circuit", 2, 16)).outputItems(Migrate.chance(Migrate.stack("hbm:item.mp_warhead_15_balefire"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.launchpadsoyuz").setup(1200, 5000).inputItems(Migrate.comp("hbm:tile.concrete_rebar", 64, 0), Migrate.comp("hbm:item.item_expensive", 32, 4), Migrate.ore("ingotAnyHardPlastic", 64), Migrate.comp("hbm:item.motor", 32, 0), Migrate.comp("hbm:item.circuit", 1, 17)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.launchpad_soyuz"))));
		this.replace(new GenericRecipe("ass.launchpadlambda").setup(1200, 5000).inputItems(Migrate.comp("hbm:tile.concrete_rebar", 64, 0), Migrate.comp("hbm:item.item_expensive", 8, 6), Migrate.comp("hbm:item.circuit", 3, 17), Migrate.comp("hbm:item.drive", 16, 7)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.launchpad_lambda"))));
		this.replace(new GenericRecipe("ass.soyuz").setup(6000, 25000).inputItems(Migrate.ore("shellTitanium", 32), Migrate.ore("ingotRubber", 64), Migrate.comp("hbm:item.rocket_fuel", 64, 0), Migrate.comp("hbm:item.rocket_fuel", 64, 0), Migrate.comp("hbm:item.thruster_small", 12, 0), Migrate.comp("hbm:item.thruster_medium", 12, 0), Migrate.comp("hbm:item.circuit", 8, 16), Migrate.comp("hbm:item.part_generic", 64, 3), Migrate.comp("hbm:item.drive", 12, 4)).outputItems(Migrate.chance(Migrate.stack("hbm:item.missile_soyuz"))).setPoolsAllow528("528.soyuz"));
		this.replace(new GenericRecipe("ass.lander").setup(2400, 25000).inputItems(Migrate.ore("shellAluminum", 4), Migrate.ore("ingotRubber", 16), Migrate.comp("hbm:item.rocket_fuel", 16, 0), Migrate.comp("hbm:item.thruster_small", 3, 0), Migrate.comp("hbm:item.circuit", 3, 17), Migrate.comp("hbm:item.part_generic", 12, 3), Migrate.comp("hbm:item.drive", 8, 4)).outputItems(Migrate.chance(Migrate.stack("hbm:item.missile_soyuz_lander"))).setPoolsAllow528("528.soyuz"));
		this.replace(new GenericRecipe("ass.lambdarocket").setup(1200, 50000).inputItems(Migrate.comp("hbm:item.part_generic", 32, 6), Migrate.comp("hbm:item.ingot_tungsten_carbide", 12, 0), Migrate.comp("hbm:item.rocket_fuel", 64, 0), Migrate.comp("hbm:item.circuit", 24, 9), Migrate.comp("hbm:item.drive", 1, 7)).outputItems(Migrate.chance(Migrate.stack("hbm:item.missile_lambda"))).setPoolsAllow528("528.soyuz"));
		this.replace(new GenericRecipe("ass.sensorrelay").setup(600, 25000).inputItems(Migrate.comp("hbm:item.item_expensive", 1, 6), Migrate.comp("hbm:item.circuit", 1, 18), Migrate.comp("hbm:item.part_generic", 1, 3)).outputItems(Migrate.chance(Migrate.stack("hbm:item.satellite", 1, 13))));
		this.replace(new GenericRecipe("ass.astrominer").setup(1200, 25000).inputItems(Migrate.ore("plateTripleSaturnite", 16), Migrate.comp("hbm:item.photo_panel", 16, 0), Migrate.comp("hbm:item.thruster_medium", 4, 0), Migrate.comp("hbm:item.motor_bismuth", 4, 0), Migrate.comp("hbm:item.part_generic", 32, 3), Migrate.comp("hbm:item.drill_titanium", 1, 0), Migrate.comp("hbm:item.circuit", 2, 17)).outputItems(Migrate.chance(Migrate.stack("hbm:item.sat_miner"))));
		this.replace(new GenericRecipe("ass.nukeantimatter").setup(400, 100).inputItems(Migrate.ore("plateStainlessSteel", 16), Migrate.ore("wireFineMingrade", 32), Migrate.comp("hbm:item.ingot_hafnium", 2, 0), Migrate.comp("hbm:item.circuit", 1, 8), Migrate.comp("hbm:item.billet_gaas", 1, 0), Migrate.comp("hbm:item.magnetron", 4, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.nuke_antimatter"))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("ass.nitra").setup(200, 500).inputItems(Migrate.comp("hbm:item.nitra", 1, 0)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.casing", 1, 4), 1.0F, 20), Migrate.chance(Migrate.stack("hbm:item.casing", 1, 5), 1.0F, 10), Migrate.chance(Migrate.stack("hbm:item.casing", 2), 1.0F, 20), Migrate.chance(Migrate.stack("hbm:item.casing", 1, 1), 1.0F, 10), Migrate.chance(Migrate.stack("minecraft:gunpowder"), 1.0F, 30), Migrate.chance(Migrate.stack("hbm:item.cordite"), 1.0F, 20), Migrate.chance(Migrate.stack("hbm:item.ballistite"), 1.0F, 20), Migrate.chance(Migrate.stack("hbm:item.grenade_shell"), 1.0F, 5), Migrate.chance(Migrate.stack("hbm:item.grenade_shell", 1, 1), 1.0F, 5), Migrate.chance(Migrate.stack("hbm:item.grenade_fuze"), 1.0F, 10))).setNamed());
		this.replace(new GenericRecipe("ass.magma").setup(400, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 6, 10), Migrate.ore("plateSextupleTungsten", 4), Migrate.comp("hbm:item.drill_titanium", 5, 0), Migrate.comp("hbm:item.motor_bismuth", 4, 0), Migrate.comp("hbm:item.circuit", 24, 26)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_magma"))).setPoolsAllow528("528.gaschip"));
		this.replace(new GenericRecipe("ass.hydrobay").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 10), Migrate.ore("container16000water", 1), Migrate.ore("ntmpipeSteel", 6), Migrate.ore("blockGlassColorless", 8), Migrate.comp("minecraft:dirt", 8, 0), Migrate.ore("ingotAnyPlastic", 4)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.hydrobay"))).setPoolsAllow528("528.stainless"));
		this.replace(new GenericRecipe("ass.milkreformer").setup(600, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 0), Migrate.comp("hbm:item.motor", 4, 0), Migrate.ore("ntmpipeSteel", 8)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_milk_reformer"))));
		this.replace(new GenericRecipe("ass.algaefilm").setup(100, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 1, 10), Migrate.comp("hbm:item.saltleaf", 24, 0), Migrate.comp("hbm:tile.fence_metal", 4, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.algae_film"))));
		this.replace(new GenericRecipe("ass.alkylation").setup(400, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 4, 10), Migrate.comp("hbm:item.item_expensive", 8, 0), Migrate.comp("hbm:item.circuit", 32, 2), Migrate.comp("hbm:item.catalyst_clay", 12, 0), Migrate.comp("hbm:item.coil_tungsten", 8, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_alkylation"))).setPoolsAllow528("528.stainless"));
		this.replace(new GenericRecipe("ass.cryodistil").setup(600, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 1), Migrate.ore("plateSextupleStainlessSteel", 4), Migrate.ore("ingotNiobium", 4)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_cryo_distill"))).setPoolsAllow528("528.stainless"));
	}


	private void registerMigratedRecipes7() {
		this.replace(new GenericRecipe("ass.transporterrocket").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 10), Migrate.ore("plateSextupleTitanium", 4), Migrate.comp("hbm:tile.crate_iron", 2, 0), Migrate.comp("hbm:item.thruster_small", 1, 0), Migrate.comp("hbm:item.item_expensive", 2, 11)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.transporter_rocket", 2))));
		this.replace(new GenericRecipe("ass.gasdock").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 0), Migrate.ore("ingotAnyRubber", 4), Migrate.comp("hbm:item.thruster_small", 1, 0), Migrate.comp("hbm:item.item_expensive", 1, 11)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.gas_dock"))));
		this.replace(new GenericRecipe("ass.stardar").setup(200, 100).inputItems(Migrate.comp("hbm:item.motor_desh", 4, 0), Migrate.ore("plateTripleGold", 16), Migrate.comp("hbm:item.photo_panel", 32, 0), Migrate.comp("hbm:item.magnetron", 32, 0), Migrate.comp("hbm:item.item_expensive", 2, 1)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_stardar"))).setPoolsAllow528("528.aluminium"));
		this.replace(new GenericRecipe("ass.driveprocessor").setup(400, 100).inputItems(Migrate.ore("ingotAnyRubber", 2), Migrate.comp("hbm:item.item_expensive", 4, 0), Migrate.comp("hbm:item.crt_display", 2, 0), Migrate.comp("hbm:item.circuit", 8, 9)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_drive_processor"))).setPoolsAllow528("528.aluminium"));
		this.replace(new GenericRecipe("ass.vacuumcircuit").setup(200, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 2, 10), Migrate.ore("wireFineTungsten", 16), Migrate.comp("hbm:item.turbine_titanium", 1, 0), Migrate.comp("hbm:item.circuit", 2, 10)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_vacuum_circuit"))));
		this.replace(new GenericRecipe("ass.launchpadrocket").setup(400, 100).inputItems(Migrate.ore("plateSextupleSteel", 12), Migrate.ore("ntmpipeAluminum", 24), Migrate.ore("anyConcrete", 64), Migrate.ore("anyConcrete", 64), Migrate.ore("ingotAnyPlastic", 16), Migrate.comp("hbm:tile.steel_scaffold", 64, 0), Migrate.comp("hbm:item.circuit", 8, 9)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.launch_pad_rocket"))).setPoolsAllow528("528.aluminium"));
		this.replace(new GenericRecipe("ass.rocketassembly").setup(200, 100).inputItems(Migrate.ore("plateTripleSteel", 8), Migrate.ore("ntmpipeSteel", 12), Migrate.ore("anyConcrete", 16), Migrate.ore("ingotAnyPlastic", 8), Migrate.comp("hbm:tile.steel_scaffold", 64, 0), Migrate.comp("hbm:item.circuit", 4, 9)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_rocket_assembly"))).setPoolsAllow528("528.aluminium"));
		this.replace(new GenericRecipe("ass.orbitalstationport").setup(4000, 125000).inputItems(Migrate.comp("hbm:item.item_expensive", 8, 10), Migrate.comp("hbm:item.motor", 4, 0), Migrate.ore("blockGlassColorless", 8), Migrate.ore("ingotAnyPlastic", 8), Migrate.comp("hbm:item.item_expensive", 2, 2)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.orbital_station_port"))).setPoolsAllow528("528.stainless"));
		this.replace(new GenericRecipe("ass.orbitalstationlauncher").setup(400, 100).inputItems(Migrate.comp("hbm:item.item_expensive", 8, 10), Migrate.comp("hbm:item.motor", 4, 0), Migrate.ore("blockGlassColorless", 8), Migrate.ore("ingotAnyPlastic", 8), Migrate.comp("hbm:item.circuit", 4, 10)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.orbital_station_launcher"))).setPoolsAllow528("528.stainless"));
		this.replace(new GenericRecipe("ass.rpstationcore20").setup(3600, 1000000).inputItems(Migrate.comp("hbm:tile.orbital_station_port", 1, 0), Migrate.comp("hbm:item.part_generic", 32, 3), Migrate.comp("hbm:item.item_expensive", 4, 11)).outputItems(Migrate.chance(Migrate.stack("hbm:item.rp_sc_20"))));
		this.replace(new GenericRecipe("ass.rppod20").setup(1200, 50000).inputItems(Migrate.comp("hbm:item.part_generic", 64, 3), Migrate.comp("hbm:item.item_expensive", 1, 11), Migrate.comp("hbm:item.thruster_small", 8, 0)).outputItems(Migrate.chance(Migrate.stack("hbm:item.rp_pod_20"))));
		this.replace(new GenericRecipe("ass.orbitalstationcomputer").setup(200, 100).inputItems(Migrate.comp("hbm:item.part_generic", 48, 3), Migrate.comp("hbm:item.circuit", 24, 21), Migrate.comp("hbm:item.circuit", 24, 12), Migrate.comp("hbm:item.item_expensive", 4, 11)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.orbital_station_computer"))).setPoolsAllow528("528.stainless"));
		this.replace(new GenericRecipe("ass.lpw2").setup(2400, 40000).inputItems(Migrate.comp("hbm:item.item_expensive", 12, 10), Migrate.comp("hbm:item.part_generic", 64, 3), Migrate.comp("hbm:item.part_generic", 64, 6), Migrate.comp("hbm:item.shell", 8, 34), Migrate.comp("hbm:item.motor_bismuth", 8, 0), Migrate.comp("hbm:item.item_expensive", 2, 5), Migrate.comp("hbm:item.circuit", 1, 12)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_lpw2"))));
		this.replace(new GenericRecipe("ass.htrf4neo").setup(3600, 100000).inputItems(Migrate.comp("hbm:item.item_expensive", 16, 4), Migrate.comp("hbm:item.part_generic", 64, 3), Migrate.comp("hbm:item.item_expensive", 16, 10), Migrate.comp("hbm:item.item_expensive", 1, 12)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_htrf4neo"))).setPoolsAllow528("528.gaschip"));
		this.replace(new GenericRecipe("ass.mp_thruster_20_kerosene").setup(400, 100).inputItems(Migrate.comp("hbm:item.seg_20", 1, 0), Migrate.ore("ntmpipeSteel", 1), Migrate.ore("ingotTungsten", 8), Migrate.ore("plateSteel", 6), Migrate.ore("ingotDesh", 1)).outputItems(Migrate.chance(Migrate.stack("hbm:item.mp_thruster_20_kerosene"))));
		this.replace(new GenericRecipe("ass.mp_thruster_20_kerosene_dual").setup(400, 100).inputItems(Migrate.comp("hbm:item.seg_20", 1, 0), Migrate.ore("ntmpipeSteel", 1), Migrate.ore("ingotTungsten", 12), Migrate.ore("plateSteel", 8), Migrate.ore("ingotDesh", 2)).outputItems(Migrate.chance(Migrate.stack("hbm:item.mp_thruster_20_kerosene_dual"))));
		this.replace(new GenericRecipe("ass.mp_thruster_20_kerosene_triple").setup(400, 100).inputItems(Migrate.comp("hbm:item.seg_20", 1, 0), Migrate.ore("ntmpipeSteel", 1), Migrate.ore("ingotTungsten", 16), Migrate.ore("plateSteel", 12), Migrate.ore("ingotDesh", 3)).outputItems(Migrate.chance(Migrate.stack("hbm:item.mp_thruster_20_kerosene_triple"))));
		this.replace(new GenericRecipe("ass.centrifuge_alt").setup(200, 100).inputItems(Migrate.comp("hbm:item.centrifuge_element", 1, 0), Migrate.ore("ingotAnyPlastic", 4), Migrate.ore("plateSteel", 8), Migrate.comp("hbm:item.item_expensive", 3, 0), Migrate.comp("hbm:item.circuit", 1, 9)).outputItems(Migrate.chance(Migrate.stack("hbm:tile.machine_centrifuge"))));
	}


	private void registerAdditionalDefaults() {
		/// BENT FORK ///

		// bombs
		this.register(new GenericRecipe("ass.nukeantimatter").setup(400, 100).outputItems(new ItemStack(ModBlocks.nuke_antimatter, 1))
				.inputItems(
						//new ComparableStack(ModItems.hull_big_steel, 3),
						new OreDictStack(STAINLESS.plate(), 16),
						new OreDictStack(MINGRADE.wireFine(), 32),
						new ComparableStack(ModItems.ingot_hafnium, 2),
						new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ANALOG),
						new ComparableStack(ModItems.billet_gaas, 1),
						new ComparableStack(ModItems.magnetron, 4))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "controller"));

		// dyson
		this.register(new GenericRecipe("ass.dysonmember").setup(200, 100).outputItems(new ItemStack(ModItems.swarm_member, 1))
				.inputItems(
						new OreDictStack(W.plateWelded(), 1),
						new OreDictStack(ANY_HARDPLASTIC.ingot(), 2),
						new ComparableStack(ModItems.beryllium_mirror, 1),
						new OreDictStack(GOLD.wireDense(), 2),
						new OreDictStack(MINGRADE.wireFine(), 32),
						new OreDictStack(STAINLESS.plate(), 4),
						new ComparableStack(ModItems.circuit, 2, EnumCircuitType.CAPACITOR_BOARD),
						new ComparableStack(ModItems.circuit, 1, EnumCircuitType.HFCHIP)));

		this.register(new GenericRecipe("ass.satdysonrelay").setup(600, 100).outputItems(new ItemStack(ModItems.sat_dyson_relay, 1))
				.inputItems(
						new OreDictStack(BIGMT.plate(), 24),
						new ComparableStack(ModItems.motor_bismuth, 2),
						new ComparableStack(ModItems.circuit, 8, EnumCircuitType.ADVANCED),
						new ComparableStack(ModItems.fluid_barrel_full, 1, Fluids.KEROSENE.getID()),
						new ComparableStack(ModItems.thruster_small, 1),
						new OreDictStack(BSCCO.wireDense(), 64),
						new ComparableStack(ModItems.battery_pack, 1, EnumBatteryPack.BATTERY_LITHIUM)));

		this.register(new GenericRecipe("ass.nitra").setupNamed(200, 500)
				.inputItems(new ComparableStack(ModItems.nitra))
				.setIconToFirstIngredient()
				.outputItems(new ChanceOutputMulti(
						new ChanceOutput(new ItemStack(ModItems.casing, 1, EnumCasingType.SHOTSHELL.ordinal()), 20),
						new ChanceOutput(new ItemStack(ModItems.casing, 1, EnumCasingType.BUCKSHOT.ordinal()), 10),
						new ChanceOutput(new ItemStack(ModItems.casing, 2, EnumCasingType.SMALL.ordinal()), 20),
						new ChanceOutput(new ItemStack(ModItems.casing, 1, EnumCasingType.LARGE.ordinal()), 10),
						new ChanceOutput(new ItemStack(Items.gunpowder), 30),
						new ChanceOutput(new ItemStack(ModItems.cordite), 20),
						new ChanceOutput(new ItemStack(ModItems.ballistite), 20),
						new ChanceOutput(new ItemStack(ModItems.grenade_shell, 1, EnumGrenadeShell.FRAG.ordinal()), 5),
						new ChanceOutput(new ItemStack(ModItems.grenade_shell, 1, EnumGrenadeShell.STICK.ordinal()), 5),
						new ChanceOutput(new ItemStack(ModItems.grenade_fuze, 1, EnumGrenadeFuze.S3.ordinal()), 10)
				)));

		// machines
		this.register(new GenericRecipe("ass.magma").setup(400, 100).outputItems(new ItemStack(ModBlocks.machine_magma, 1))
				.inputItems(
						new ComparableStack(ModBlocks.steel_scaffold, 8),
						new OreDictStack(W.plateWelded(), 2),
						new OreDictStack(STEEL.plate(), 32),
						new ComparableStack(ModItems.drill_titanium, 1),
						new ComparableStack(ModItems.motor_bismuth),
						new ComparableStack(ModItems.circuit, 8, EnumCircuitType.GASCHIP))
				.inputItemsEx(
						new ComparableStack(ModItems.item_expensive, 6, EnumExpensiveType.STAINLESS_BEAM),
						new OreDictStack(W.plateWelded(), 4),
						new ComparableStack(ModItems.drill_titanium, 1),
						new ComparableStack(ModItems.motor_bismuth, 4),
						new ComparableStack(ModItems.circuit, 24, EnumCircuitType.GASCHIP))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "gaschip"));

		this.register(new GenericRecipe("ass.hydrobay").setup(200, 100).outputItems(new ItemStack(ModBlocks.hydrobay, 1))
				.inputItems(
						new OreDictStack(STAINLESS.plate(), 16),
						new OreDictStack(Fluids.WATER.getDict(16_000)),
						new OreDictStack(STEEL.pipe(), 6),
						new OreDictStack(KEY_CLEARGLASS, 8),
						new ComparableStack(Blocks.dirt, 8),
						new OreDictStack(ANY_PLASTIC.ingot(), 2))
				.inputItemsEx(
						new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.STAINLESS_BEAM),
						new OreDictStack(Fluids.WATER.getDict(16_000)),
						new OreDictStack(STEEL.pipe(), 6),
						new OreDictStack(KEY_CLEARGLASS, 8),
						new ComparableStack(Blocks.dirt, 8),
						new OreDictStack(ANY_PLASTIC.ingot(), 4))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "stainless"));

		this.register(new GenericRecipe("ass.radiator").setup(400, 100).outputItems(new ItemStack(ModBlocks.machine_radiator, 1))
				.inputItems(
						new OreDictStack(AL.plateCast(), 6),
						new OreDictStack(STAINLESS.plate(), 6),
						new OreDictStack(CU.pipe(), 4),
						new ComparableStack(ModItems.thermo_element, 3)));

		this.register(new GenericRecipe("ass.milkreformer").setup(600, 100).outputItems(new ItemStack(ModBlocks.machine_milk_reformer, 1))
				.inputItems(
						new OreDictStack(STEEL.plateCast(), 14),
						new OreDictStack(STEEL.ingot(), 2),
						new ComparableStack(ModItems.motor, 2),
						new OreDictStack(STEEL.pipe(), 8))
				.inputItemsEx(
						new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.STEEL_PLATING),
						new ComparableStack(ModItems.motor, 4),
						new OreDictStack(STEEL.pipe(), 8)));

		this.register(new GenericRecipe("ass.algaefilm").setup(100, 100).outputItems(new ItemStack(ModBlocks.algae_film, 1))
				.inputItems(
						new OreDictStack(AL.plate(), 8),
						new ComparableStack(ModItems.saltleaf, 16),
						new ComparableStack(ModBlocks.fan, 1),
						new ComparableStack(ModBlocks.steel_beam, 4),
						new ComparableStack(ModBlocks.fence_metal, 2))
				.inputItemsEx(
						new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.STAINLESS_BEAM),
						new ComparableStack(ModItems.saltleaf, 24),
						new ComparableStack(ModBlocks.fence_metal, 4)));


		this.register(new GenericRecipe("ass.airscrubber").setup(200, 100).outputItems(new ItemStack(ModBlocks.air_scrubber, 1))
				.inputItems(
						new OreDictStack(STAINLESS.plate(), 6),
						new OreDictStack(CA.dust(), 4),
						new OreDictStack(LI.dust(), 12),
						new ComparableStack(ModItems.motor, 1),
						new ComparableStack(ModItems.turbine_titanium, 1))
				.inputItemsEx(
						new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.STAINLESS_BEAM),
						new OreDictStack(CA.dust(), 8),
						new OreDictStack(LI.dust(), 16),
						new ComparableStack(ModItems.motor, 1),
						new ComparableStack(ModItems.turbine_titanium, 1))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "stainless"));

		this.register(new GenericRecipe("ass.alkylation").setup(400, 100).outputItems(new ItemStack(ModBlocks.machine_alkylation))
				.inputItems(
						new OreDictStack(STAINLESS.plate(), 12),
						new OreDictStack(STEEL.shell(), 6),
						new ComparableStack(ModItems.circuit, 8, EnumCircuitType.CAPACITOR),
						new ComparableStack(ModItems.catalyst_clay, 12),
						new ComparableStack(ModItems.coil_tungsten, 8))
				.inputItemsEx(
						new OreDictStack(STAINLESS.plateWelded(), 4),
						new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.STEEL_PLATING),
						new ComparableStack(ModItems.circuit, 8, EnumCircuitType.CAPACITOR),
						new ComparableStack(ModItems.catalyst_clay, 12),
						new ComparableStack(ModItems.coil_tungsten, 8))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "stainless"));

		this.register(new GenericRecipe("ass.cryodistil").setup(600, 100).outputItems(new ItemStack(ModBlocks.machine_cryo_distill))
				.inputItems(
						new OreDictStack(STEEL.plateCast(), 2),
						new OreDictStack(STAINLESS.plate(), 12),
						new OreDictStack(ANY_PLASTIC.ingot(), 4),
						new OreDictStack(NB.ingot(), 4))
				.inputItemsEx(
					new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.HEAVY_FRAME),
						new OreDictStack(STAINLESS.plateWelded(), 4),
						new OreDictStack(NB.ingot(), 4))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "stainless"));

		this.register(new GenericRecipe("ass.transporterrocket").setup(200, 100).outputItems(new ItemStack(ModBlocks.transporter_rocket, 2))
				.inputItems(
						new OreDictStack(STEEL.plateCast(), 2),
						new OreDictStack(TI.plateWelded(), 4),
						new ComparableStack(ModBlocks.crate_iron, 2),
						new ComparableStack(ModItems.thruster_small, 1),
						new ComparableStack(ModItems.circuit, 1, EnumCircuitType.AERO))
				.inputItemsEx(
						new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.STEEL_PLATING),
						new OreDictStack(TI.plateWelded(), 4),
						new ComparableStack(ModBlocks.crate_iron, 2),
						new ComparableStack(ModItems.thruster_small, 1),
						new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.AVIONICS)));

		this.register(new GenericRecipe("ass.gasdock").setup(200, 100).outputItems(new ItemStack(ModBlocks.gas_dock, 1))
				.inputItems(
						new OreDictStack(STEEL.plateWelded(), 5),
						new OreDictStack(ANY_RUBBER.ingot(), 4),
						new ComparableStack(ModItems.thruster_small, 1),
						new ComparableStack(ModItems.circuit, 1, EnumCircuitType.AVIONICS))
				.inputItemsEx(
						new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.STEEL_PLATING),
						new OreDictStack(ANY_RUBBER.ingot(), 4),
						new ComparableStack(ModItems.thruster_small, 1),
						new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.AVIONICS)));

		this.register(new GenericRecipe("ass.stardar").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_stardar, 1))
				.inputItems(
						new ComparableStack(ModItems.motor, 4),
						new OreDictStack(GOLD.plateCast(), 16),
						new ComparableStack(ModItems.photo_panel, 32),
						new ComparableStack(ModItems.magnetron, 32),
						new OreDictStack(ANY_CONCRETE.any(), 16),
						new ComparableStack(ModBlocks.steel_scaffold, 8),
						new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BASIC))
				.inputItemsEx(
						new ComparableStack(ModItems.motor, 4),
						new OreDictStack(GOLD.plateCast(), 16),
						new ComparableStack(ModItems.photo_panel, 32),
						new ComparableStack(ModItems.magnetron, 32),
						new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.HEAVY_FRAME),
						new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.CIRCUIT))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "aluminium"));

		this.register(new GenericRecipe("ass.driveprocessor").setup(400, 100).outputItems(new ItemStack(ModBlocks.machine_drive_processor, 1))
				.inputItems(
						new OreDictStack(ANY_RUBBER.ingot(), 2),
						new OreDictStack(CU.wireFine(), 8),
						new OreDictStack(STEEL.plateCast(), 2),
						new ComparableStack(ModItems.crt_display, 2),
						new ComparableStack(ModItems.circuit, 2, EnumCircuitType.BASIC))
				.inputItemsEx(
						new OreDictStack(ANY_RUBBER.ingot(), 2),
						new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.STEEL_PLATING),
						new ComparableStack(ModItems.crt_display, 2),
						new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.CIRCUIT))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "aluminium"));

		this.register(new GenericRecipe("ass.vacuumcircuit").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_vacuum_circuit, 1))
				.inputItems(
						new OreDictStack(STEEL.plateWelded(), 4),
						new OreDictStack(W.wireFine(), 16),
						new ComparableStack(ModItems.turbine_titanium, 1),
						new ComparableStack(ModItems.circuit, 2, EnumCircuitType.ADVANCED)));

		this.register(new GenericRecipe("ass.solarpanel").setup(100, 100).outputItems(new ItemStack(ModBlocks.machine_solar, 1))
				.inputItems(
						new OreDictStack(STAINLESS.plate(), 4),
						new ComparableStack(ModItems.photo_panel, 4),
						new OreDictStack(ANY_PLASTIC.ingot(), 2),
						new OreDictStack(MINGRADE.wireFine(), 8)));

		this.register(new GenericRecipe("ass.chungussolar").setup(400, 100).outputItems(new ItemStack(ModBlocks.machine_chungus_solar, 1))
				.inputItems(
						new OreDictStack(GOLD.plate(), 32),
						new OreDictStack(STAINLESS.plate(), 4),
						new ComparableStack(ModItems.photo_panel, 25),
						new OreDictStack(STEEL.plate(), 12),
						new OreDictStack(ANY_PLASTIC.ingot(), 4),
						new OreDictStack(MINGRADE.wireFine(), 16)));

		this.register(new GenericRecipe("ass.launchpadrocket").setup(400, 100).outputItems(new ItemStack(ModBlocks.launch_pad_rocket, 1))
				.inputItems(
						new OreDictStack(STEEL.plateWelded(), 12),
						new OreDictStack(AL.pipe(), 24),
						new OreDictStack(ANY_CONCRETE.any(), 64),
						new OreDictStack(ANY_CONCRETE.any(), 64),
						new OreDictStack(ANY_PLASTIC.ingot(), 16),
						new ComparableStack(ModBlocks.steel_scaffold, 64),
						new ComparableStack(ModItems.circuit, 4, EnumCircuitType.AERO))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "aluminium"));

		this.register(new GenericRecipe("ass.rocketassembly").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_rocket_assembly, 1))
				.inputItems(
						new OreDictStack(STEEL.plateCast(), 8),
						new OreDictStack(STEEL.pipe(), 12),
						new OreDictStack(ANY_CONCRETE.any(), 16),
						new OreDictStack(ANY_PLASTIC.ingot(), 8),
						new ComparableStack(ModBlocks.steel_scaffold, 64),
						new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BASIC))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "aluminium"));

		this.register(new GenericRecipe("ass.orrery").setup(400, 100).outputItems(new ItemStack(ModBlocks.orrery, 1))
				.inputItems(new OreDictStack(KEY_ANYGLASS, 16), new ComparableStack(ModItems.circuit, 12, EnumCircuitType.ADVANCED))
				.inputFluids(new FluidStack(Fluids.TRITIUM, 2_000)));

		// stations
		this.register(new GenericRecipe("ass.orbitalstationport").setup(400, 100).outputItems(new ItemStack(ModBlocks.orbital_station_port, 1))
				.inputItems(
						new OreDictStack(TI.plateWelded(), 6),
						new ComparableStack(ModItems.motor, 4),
						new OreDictStack(KEY_CLEARGLASS, 8),
						new OreDictStack(ANY_PLASTIC.ingot(), 8),
						new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BASIC),
						new OreDictStack(STAINLESS.plate(), 4))
				.inputItemsEx(
						new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.STAINLESS_BEAM),
						new ComparableStack(ModItems.motor, 4),
						new OreDictStack(KEY_CLEARGLASS, 8),
						new OreDictStack(ANY_PLASTIC.ingot(), 8),
						new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.CIRCUIT))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "stainless"));

		this.register(new GenericRecipe("ass.orbitalstationlauncher").setup(400, 100).outputItems(new ItemStack(ModBlocks.orbital_station_launcher, 1))
				.inputItems(
						new OreDictStack(TI.plateWelded(), 6),
						new ComparableStack(ModItems.motor, 4),
						new OreDictStack(KEY_CLEARGLASS, 8),
						new OreDictStack(ANY_PLASTIC.ingot(), 8),
						new ComparableStack(ModItems.circuit, 2, EnumCircuitType.ADVANCED),
						new OreDictStack(STAINLESS.plate(), 4))
				.inputItemsEx(
						new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.STAINLESS_BEAM),
						new ComparableStack(ModItems.motor, 4),
						new OreDictStack(KEY_CLEARGLASS, 8),
						new OreDictStack(ANY_PLASTIC.ingot(), 8),
						new ComparableStack(ModItems.circuit, 4, EnumCircuitType.ADVANCED))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "stainless"));

		this.register(new GenericRecipe("ass.rpstationcore20").setup(200, 100).outputItems(new ItemStack(ModItems.rp_station_core_20, 1))
				.inputItems(
						new ComparableStack(ModBlocks.orbital_station_port, 1), // we're basically sending up a port
						new OreDictStack(AL.plateCast(), 4), // wrapped in a fairing
						new ComparableStack(ModItems.circuit, 1, EnumCircuitType.AVIONICS)) // with a computer to navigate
				.inputItemsEx(
						new ComparableStack(ModBlocks.orbital_station_port, 1),
						new OreDictStack(AL.plateCast(), 4),
						new ComparableStack(ModItems.item_expensive, 1, EnumExpensiveType.AVIONICS)));

		this.register(new GenericRecipe("ass.rppod20").setup(200, 100).outputItems(new ItemStack(ModItems.rp_pod_20, 1))
				.inputItems(
						new OreDictStack(AL.shell(), 4),
						new OreDictStack(STAINLESS.plate(), 8),
						new OreDictStack(FIBER.ingot(), 4),
						new OreDictStack(ANY_PLASTIC.ingot(), 2),
						new ComparableStack(ModItems.circuit, 1, EnumCircuitType.AVIONICS),
						new ComparableStack(ModItems.thruster_small, 4)));

		this.register(new GenericRecipe("ass.orbitalstationcomputer").setup(200, 100).outputItems(new ItemStack(ModBlocks.orbital_station_computer, 1))
				.inputItems(
						new OreDictStack(AL.plateCast(), 4),
						new OreDictStack(STAINLESS.plate(), 4),
						new OreDictStack(ANY_HARDPLASTIC.ingot(), 2),
						new OreDictStack(QUARTZ.dust(), 4), // has a liquid crystal display
						new ComparableStack(ModItems.circuit, 4, EnumCircuitType.MOLYCHIP),
						new ComparableStack(ModItems.circuit, 4, EnumCircuitType.AERO))
				.inputItemsEx(
						new OreDictStack(AL.plateCast(), 4),
						new OreDictStack(STAINLESS.plateCast(), 4),
						new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.PLASTIC),
						new OreDictStack(QUARTZ.dust(), 16),
						new ComparableStack(ModItems.item_expensive, 2, EnumExpensiveType.ASTRO))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "stainless"));

		// thrusters
		this.register(new GenericRecipe("ass.lpw2").setup(600, 100).outputItems(new ItemStack(ModBlocks.machine_lpw2, 1))
				.inputItems(
						new OreDictStack(STEEL.plateWelded(), 16),
						new OreDictStack(STEEL.bolt(), 32),
						new OreDictStack(TI.shell(), 8),
						new ComparableStack(ModItems.motor_desh, 2),
						new ComparableStack(ModItems.coil_gold, 8),
						new OreDictStack(ANY_HARDPLASTIC.ingot(), 8),
						new ComparableStack(ModItems.circuit, 2, EnumCircuitType.ADVANCED),
						new OreDictStack(CU.pipe(), 4))
				.inputItemsEx(
						new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.HEAVY_FRAME),
						new OreDictStack(TI.shell(), 8),
						new ComparableStack(ModItems.motor_desh, 4),
						new OreDictStack(ANY_HARDPLASTIC.ingot(), 8),
						new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.CIRCUIT)));

		this.register(new GenericRecipe("ass.htr3").setup(400, 100).outputItems(new ItemStack(ModBlocks.machine_htr3, 1))
				.inputItems(
						new OreDictStack(ANY_RESISTANTALLOY.plateWelded(), 4),
						new OreDictStack(DURA.bolt(), 16),
						new OreDictStack(W.plateWelded(), 8),
						new ComparableStack(ModItems.motor_bismuth, 1),
						new OreDictStack(ANY_HARDPLASTIC.ingot(), 8),
						new ComparableStack(ModItems.circuit, 2, EnumCircuitType.AERO),
						new OreDictStack(DURA.pipe(), 8))
				.inputItemsEx(
						new ComparableStack(ModItems.item_expensive, 8, EnumExpensiveType.LEAD_PLATING),
						new OreDictStack(W.plateWelded(), 8),
						new ComparableStack(ModItems.motor_bismuth, 4),
						new OreDictStack(ANY_HARDPLASTIC.ingot(), 8),
						new ComparableStack(ModItems.item_expensive, 4, EnumExpensiveType.CIRCUIT)));

		this.register(new GenericRecipe("ass.htrf4neo").setup(1_200, 100).outputItems(new ItemStack(ModBlocks.machine_htrf4neo, 1))
				.inputItems(
						new OreDictStack(ANY_RESISTANTALLOY.plateWelded(), 16),
						new OreDictStack(CU.plateWelded(), 64),
						new OreDictStack(SBD.wireDense(), 64),
						new OreDictStack(STAINLESS.plateWelded(), 16),
						new ComparableStack(ModItems.circuit, 2, EnumCircuitType.BISMOID),
						new ComparableStack(ModItems.circuit, 4, EnumCircuitType.GASCHIP))
				.inputItemsEx(
						new ComparableStack(ModItems.item_expensive, 16, EnumExpensiveType.FERRO_PLATING),
						new ComparableStack(ModItems.item_expensive, 16, EnumExpensiveType.PLASTIC),
						new ComparableStack(ModItems.item_expensive, 16, EnumExpensiveType.STAINLESS_BEAM),
						new ComparableStack(ModItems.circuit, 64, EnumCircuitType.GASCHIP))
				.setPools528(GenericRecipes.POOL_PREFIX_528 + "gaschip"));

		// rocket parts
		this.register(new GenericRecipe("ass.mp_thruster_10_kerosene").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_10_kerosene, 1))
			.inputItems(new ComparableStack(ModItems.seg_10, 1), new OreDictStack(STEEL.pipe(), 1), new OreDictStack(W.ingot(), 4), new OreDictStack(STEEL.plate(), 4)));
		this.register(new GenericRecipe("ass.mp_thruster_10_solid").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_10_solid, 1))
			.inputItems(new ComparableStack(ModItems.seg_10, 1), new ComparableStack(ModItems.coil_tungsten, 1), new OreDictStack(DURA.ingot(), 4), new OreDictStack(STEEL.plate(), 4)));
		this.register(new GenericRecipe("ass.mp_thruster_10_xenon").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_10_xenon, 1))
			.inputItems(new ComparableStack(ModItems.seg_10, 1), new OreDictStack(STEEL.plate(), 4), new OreDictStack(STEEL.pipe(), 12), new ComparableStack(ModItems.arc_electrode, 1, EnumElectrodeType.LANTHANIUM)));
		this.register(new GenericRecipe("ass.mp_thruster_15_kerosene").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_kerosene, 1))
			.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(STEEL.pipe(), 1), new OreDictStack(W.ingot(), 8), new OreDictStack(STEEL.plate(), 6), new OreDictStack(DESH.ingot(), 4)));
		this.register(new GenericRecipe("ass.mp_thruster_15_kerosene_dual").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_kerosene_dual, 1))
			.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(STEEL.pipe(), 1), new OreDictStack(W.ingot(), 4), new OreDictStack(STEEL.plate(), 6), new OreDictStack(DESH.ingot(), 1)));
		this.register(new GenericRecipe("ass.mp_thruster_15_kerosene_triple").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_kerosene_triple, 1))
			.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(STEEL.pipe(), 1), new OreDictStack(W.ingot(), 6), new OreDictStack(STEEL.plate(), 6), new OreDictStack(DESH.ingot(), 2)));
		this.register(new GenericRecipe("ass.mp_thruster_15_solid").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_solid, 1))
			.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(STEEL.plate(), 6), new OreDictStack(DURA.ingot(), 6), new ComparableStack(ModItems.coil_tungsten, 3)));
		this.register(new GenericRecipe("ass.mp_thruster_15_solid_hexdecuple").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_solid_hexdecuple, 1))
			.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(STEEL.plate(), 6), new OreDictStack(DURA.ingot(), 12), new ComparableStack(ModItems.coil_tungsten, 6)));
		this.register(new GenericRecipe("ass.mp_thruster_15_hydrogen").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_hydrogen, 1))
			.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(STEEL.pipe(), 1), new OreDictStack(W.ingot(), 8), new OreDictStack(STEEL.plate(), 6), new OreDictStack(BIGMT.ingot(), 4)));
		this.register(new GenericRecipe("ass.mp_thruster_15_hydrogen_dual").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_hydrogen_dual, 1))
			.inputItems(new ComparableStack(ModItems.seg_15, 1), new OreDictStack(STEEL.pipe(), 1), new OreDictStack(W.ingot(), 4), new OreDictStack(STEEL.plate(), 6), new OreDictStack(BIGMT.ingot(), 1)));
		this.register(new GenericRecipe("ass.mp_thruster_15_balefire_short").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_balefire_short, 1))
			.inputItems(new ComparableStack(ModItems.seg_15, 1), new ComparableStack(ModItems.plate_polymer, 8), new ComparableStack(ModBlocks.pwr_fuel, 1), new OreDictStack(DESH.ingot(), 8), new OreDictStack(BIGMT.plate(), 12), new OreDictStack(CU.plateCast(), 2), new ComparableStack(ModItems.ingot_uranium_fuel, 4)));
		this.register(new GenericRecipe("ass.mp_thruster_15_balefire").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_balefire, 1))
			.inputItems(new ComparableStack(ModItems.seg_15, 1), new ComparableStack(ModItems.plate_polymer, 16), new ComparableStack(ModBlocks.pwr_fuel, 2), new OreDictStack(DESH.ingot(), 16), new OreDictStack(BIGMT.plate(), 24), new OreDictStack(CU.plateCast(), 4), new ComparableStack(ModItems.ingot_uranium_fuel, 8)));
		this.register(new GenericRecipe("ass.mp_thruster_15_balefire_large").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_15_balefire_large, 1))
			.inputItems(new ComparableStack(ModItems.seg_15, 1), new ComparableStack(ModItems.plate_polymer, 16), new ComparableStack(ModBlocks.pwr_fuel, 2), new OreDictStack(DESH.ingot(), 24), new OreDictStack(BIGMT.plate(), 32), new OreDictStack(CU.plateCast(), 4), new ComparableStack(ModItems.ingot_uranium_fuel, 8)));
		this.register(new GenericRecipe("ass.mp_thruster_20_kerosene").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_20_kerosene, 1))
			.inputItems(new ComparableStack(ModItems.seg_20, 1), new OreDictStack(STEEL.pipe(), 1), new OreDictStack(W.ingot(), 8), new OreDictStack(STEEL.plate(), 6), new OreDictStack(DESH.ingot(), 2)));
		this.register(new GenericRecipe("ass.mp_thruster_20_kerosene_dual").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_20_kerosene_dual, 1))
			.inputItems(new ComparableStack(ModItems.seg_20, 1), new OreDictStack(STEEL.pipe(), 1), new OreDictStack(W.ingot(), 12), new OreDictStack(STEEL.plate(), 8), new OreDictStack(DESH.ingot(), 4)));
		this.register(new GenericRecipe("ass.mp_thruster_20_kerosene_triple").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_20_kerosene_triple, 1))
			.inputItems(new ComparableStack(ModItems.seg_20, 1), new OreDictStack(STEEL.pipe(), 1), new OreDictStack(W.ingot(), 16), new OreDictStack(STEEL.plate(), 12), new OreDictStack(DESH.ingot(), 6)));
		this.register(new GenericRecipe("ass.mp_thruster_20_methalox").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_20_methalox, 1))
			.inputItems(new ComparableStack(ModItems.seg_20, 1), new OreDictStack(STEEL.pipe(), 1), new OreDictStack(W.ingot(), 8), new OreDictStack(STEEL.plate(), 6), new OreDictStack(DESH.ingot(), 2)));
		this.register(new GenericRecipe("ass.mp_thruster_20_methalox_dual").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_20_methalox_dual, 1))
			.inputItems(new ComparableStack(ModItems.seg_20, 1), new OreDictStack(STEEL.pipe(), 1), new OreDictStack(W.ingot(), 12), new OreDictStack(STEEL.plate(), 8), new OreDictStack(DESH.ingot(), 4)));
		this.register(new GenericRecipe("ass.mp_thruster_20_methalox_triple").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_20_methalox_triple, 1))
			.inputItems(new ComparableStack(ModItems.seg_20, 1), new OreDictStack(STEEL.pipe(), 1), new OreDictStack(W.ingot(), 16), new OreDictStack(STEEL.plate(), 12), new OreDictStack(DESH.ingot(), 6)));
		this.register(new GenericRecipe("ass.mp_thruster_20_hydrogen").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_20_hydrogen, 1))
			.inputItems(new ComparableStack(ModItems.seg_20, 1), new OreDictStack(STEEL.pipe(), 1), new OreDictStack(W.ingot(), 8), new OreDictStack(STEEL.plate(), 6), new OreDictStack(BIGMT.ingot(), 2)));
		this.register(new GenericRecipe("ass.mp_thruster_20_hydrogen_dual").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_20_hydrogen_dual, 1))
			.inputItems(new ComparableStack(ModItems.seg_20, 1), new OreDictStack(STEEL.pipe(), 1), new OreDictStack(W.ingot(), 12), new OreDictStack(STEEL.plate(), 8), new OreDictStack(BIGMT.ingot(), 4)));
		this.register(new GenericRecipe("ass.mp_thruster_20_hydrogen_triple").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_20_hydrogen_triple, 1))
			.inputItems(new ComparableStack(ModItems.seg_20, 1), new OreDictStack(STEEL.pipe(), 1), new OreDictStack(W.ingot(), 16), new OreDictStack(STEEL.plate(), 12), new OreDictStack(BIGMT.ingot(), 6)));
		this.register(new GenericRecipe("ass.mp_thruster_20_solid").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_20_solid, 1))
			.inputItems(new ComparableStack(ModItems.seg_20, 1), new ComparableStack(ModItems.coil_tungsten, 8), new OreDictStack(DURA.ingot(), 16), new OreDictStack(STEEL.plate(), 1)));
		this.register(new GenericRecipe("ass.mp_thruster_20_solid_multi").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_20_solid_multi, 1))
			.inputItems(new ComparableStack(ModItems.seg_20, 1), new ComparableStack(ModItems.coil_tungsten, 12), new OreDictStack(DURA.ingot(), 18), new OreDictStack(STEEL.plate(), 1)));
		this.register(new GenericRecipe("ass.mp_thruster_20_solid_multier").setup(400, 100).outputItems(new ItemStack(ModItems.mp_thruster_20_solid_multier, 1))
			.inputItems(new ComparableStack(ModItems.seg_20, 1), new ComparableStack(ModItems.coil_tungsten, 16), new OreDictStack(DURA.ingot(), 20), new OreDictStack(STEEL.plate(), 1)));
		this.register(new GenericRecipe("ass.mp_fuselage_10_kerosene").setup(400, 100).outputItems(new ItemStack(ModItems.mp_fuselage_10_kerosene, 1))
			.inputItems(new ComparableStack(ModItems.seg_10, 2), new ComparableStack(ModBlocks.steel_scaffold, 3), new OreDictStack(TI.plate(), 12), new OreDictStack(STEEL.plate(), 3)));
		this.register(new GenericRecipe("ass.mp_fuselage_10_solid").setup(400, 100).outputItems(new ItemStack(ModItems.mp_fuselage_10_solid, 1))
			.inputItems(new ComparableStack(ModItems.seg_10, 2), new ComparableStack(ModBlocks.steel_scaffold, 3), new OreDictStack(TI.plate(), 12), new OreDictStack(AL.plate(), 3)));
		this.register(new GenericRecipe("ass.mp_fuselage_10_xenon").setup(400, 100).outputItems(new ItemStack(ModItems.mp_fuselage_10_xenon, 1))
			.inputItems(new ComparableStack(ModItems.seg_10, 2), new ComparableStack(ModBlocks.steel_scaffold, 3), new OreDictStack(TI.plate(), 12), new OreDictStack(CU.plateCast(), 3)));
		this.register(new GenericRecipe("ass.mp_fuselage_10_long_kerosene").setup(400, 100).outputItems(new ItemStack(ModItems.mp_fuselage_10_long_kerosene, 1))
			.inputItems(new ComparableStack(ModItems.seg_10, 2), new ComparableStack(ModBlocks.steel_scaffold, 6), new OreDictStack(TI.plate(), 24), new OreDictStack(STEEL.plate(), 6)));
		this.register(new GenericRecipe("ass.mp_fuselage_10_long_solid").setup(400, 100).outputItems(new ItemStack(ModItems.mp_fuselage_10_long_solid, 1))
			.inputItems(new ComparableStack(ModItems.seg_10, 2), new ComparableStack(ModBlocks.steel_scaffold, 6), new OreDictStack(TI.plate(), 24), new OreDictStack(AL.plate(), 6)));
		this.register(new GenericRecipe("ass.mp_fuselage_10_15_kerosene").setup(400, 100).outputItems(new ItemStack(ModItems.mp_fuselage_10_15_kerosene, 1))
			.inputItems(new ComparableStack(ModItems.seg_10, 1), new ComparableStack(ModItems.seg_15, 1), new ComparableStack(ModBlocks.steel_scaffold, 9), new OreDictStack(TI.plate(), 36), new OreDictStack(STEEL.plate(), 9)));
		this.register(new GenericRecipe("ass.mp_fuselage_10_15_solid").setup(400, 100).outputItems(new ItemStack(ModItems.mp_fuselage_10_15_solid, 1))
			.inputItems(new ComparableStack(ModItems.seg_10, 1), new ComparableStack(ModItems.seg_15, 1), new ComparableStack(ModBlocks.steel_scaffold, 9), new OreDictStack(TI.plate(), 36), new OreDictStack(AL.plate(), 9)));
		this.register(new GenericRecipe("ass.mp_fuselage_10_15_hydrogen").setup(400, 100).outputItems(new ItemStack(ModItems.mp_fuselage_10_15_hydrogen, 1))
			.inputItems(new ComparableStack(ModItems.seg_10, 1), new ComparableStack(ModItems.seg_15, 1), new ComparableStack(ModBlocks.steel_scaffold, 9), new OreDictStack(TI.plate(), 36), new OreDictStack(IRON.plate(), 9)));
		this.register(new GenericRecipe("ass.mp_fuselage_10_15_balefire").setup(400, 100).outputItems(new ItemStack(ModItems.mp_fuselage_10_15_balefire, 1))
			.inputItems(new ComparableStack(ModItems.seg_10, 1), new ComparableStack(ModItems.seg_15, 1), new ComparableStack(ModBlocks.steel_scaffold, 9), new OreDictStack(TI.plate(), 36), new OreDictStack(BIGMT.plate(), 9)));
		this.register(new GenericRecipe("ass.mp_fuselage_15_kerosene").setup(400, 100).outputItems(new ItemStack(ModItems.mp_fuselage_15_kerosene, 1))
			.inputItems(new ComparableStack(ModItems.seg_15, 2), new ComparableStack(ModBlocks.steel_scaffold, 12), new OreDictStack(TI.plate(), 48), new OreDictStack(STEEL.plate(), 1)));
		this.register(new GenericRecipe("ass.mp_fuselage_15_solid").setup(400, 100).outputItems(new ItemStack(ModItems.mp_fuselage_15_solid, 1))
			.inputItems(new ComparableStack(ModItems.seg_15, 2), new ComparableStack(ModBlocks.steel_scaffold, 12), new OreDictStack(TI.plate(), 48), new OreDictStack(AL.plate(), 1)));
		this.register(new GenericRecipe("ass.mp_fuselage_15_hydrogen").setup(400, 100).outputItems(new ItemStack(ModItems.mp_fuselage_15_hydrogen, 1))
			.inputItems(new ComparableStack(ModItems.seg_15, 2), new ComparableStack(ModBlocks.steel_scaffold, 12), new OreDictStack(TI.plate(), 48), new OreDictStack(IRON.plate(), 1)));
		this.register(new GenericRecipe("ass.mp_fuselage_15_20_kerosene").setup(400, 100).outputItems(new ItemStack(ModItems.mp_fuselage_15_20_kerosene, 1))
			.inputItems(new ComparableStack(ModItems.seg_15, 1), new ComparableStack(ModItems.seg_20, 1), new ComparableStack(ModBlocks.steel_scaffold, 16), new OreDictStack(TI.plate(), 64), new OreDictStack(STEEL.plate(), 1)));
		this.register(new GenericRecipe("ass.mp_fuselage_15_20_solid").setup(400, 100).outputItems(new ItemStack(ModItems.mp_fuselage_15_20_solid, 1))
			.inputItems(new ComparableStack(ModItems.seg_15, 1), new ComparableStack(ModItems.seg_20, 1), new ComparableStack(ModBlocks.steel_scaffold, 16), new OreDictStack(TI.plate(), 64), new OreDictStack(AL.plate(), 1)));
		this.register(new GenericRecipe("ass.rp_fuselage_20_12").setup(400, 100).outputItems(new ItemStack(ModItems.rp_fuselage_20_12, 1))
			.inputItems(new ComparableStack(ModItems.seg_20, 2), new ComparableStack(ModBlocks.steel_scaffold, 16), new OreDictStack(TI.shell(), 12), new OreDictStack(AL.plateWelded(), 8)));
		this.register(new GenericRecipe("ass.rp_fuselage_20_6").setup(400, 100).outputItems(new ItemStack(ModItems.rp_fuselage_20_6, 1))
			.inputItems(new ComparableStack(ModItems.seg_20, 2), new ComparableStack(ModBlocks.steel_scaffold, 8), new OreDictStack(TI.shell(), 6), new OreDictStack(AL.plateWelded(), 4)));
		this.register(new GenericRecipe("ass.rp_fuselage_20_3").setup(400, 100).outputItems(new ItemStack(ModItems.rp_fuselage_20_3, 1))
			.inputItems(new ComparableStack(ModItems.seg_20, 2), new ComparableStack(ModBlocks.steel_scaffold, 4), new OreDictStack(TI.shell(), 3), new OreDictStack(AL.plateWelded(), 2)));
		this.register(new GenericRecipe("ass.rp_fuselage_20_1").setup(400, 100).outputItems(new ItemStack(ModItems.rp_fuselage_20_1, 1))
			.inputItems(new ComparableStack(ModItems.seg_20, 2), new ComparableStack(ModBlocks.steel_scaffold, 2), new OreDictStack(TI.shell(), 1), new OreDictStack(AL.plateWelded(), 1)));
		this.register(new GenericRecipe("ass.rp_fuselage_20_12_hydrazine").setup(400, 100).outputItems(new ItemStack(ModItems.rp_fuselage_20_12_hydrazine, 1))
			.inputItems(new ComparableStack(ModItems.seg_20, 2), new OreDictStack(TI.shell(), 12), new OreDictStack(AL.plateWelded(), 16), new OreDictStack(POLYMER.ingot(), 8)));

		this.register(new GenericRecipe("ass.rp_capsule_20").setup(200, 100).outputItems(new ItemStack(ModItems.rp_capsule_20, 1))
				.inputItems(
						new ComparableStack(ModItems.rocket_fuel, 8),
						new ComparableStack(ModItems.thruster_small, 4),
						new ComparableStack(ModItems.circuit, 1, EnumCircuitType.AERO),
						new OreDictStack(ANY_RUBBER.ingot(), 16),
						new OreDictStack(AL.shell(), 4),
						new OreDictStack(FIBER.ingot(), 12)));

		this.register(new GenericRecipe("ass.rp_legs_20").setup(100, 100).outputItems(new ItemStack(ModItems.rp_legs_20, 1))
				.inputItems(
						new OreDictStack(STEEL.pipe(), 4),
						new OreDictStack(AL.plate(), 8),
						new ComparableStack(ModItems.motor, 4)));

		// astrosmurf
		this.register(new GenericRecipe("ass.astroturf").setup(100, 100).outputItems(new ItemStack(ModBlocks.astroturf, 16))
				.inputItems(
						new ComparableStack(Blocks.dirt, 16),
						new OreDictStack(ANY_PLASTIC.ingot(), 1)));


		/// UNBEND ///

		this.register(new GenericRecipe("ass.emptypackage").setup(40, 100).outputItems(new ItemStack(ModItems.fluid_pack_empty, 1))
				.inputItems(new OreDictStack(TI.plate(), 4), new OreDictStack(ANY_PLASTIC.ingot(), 2)));

		FluidType[] order = Fluids.getInNiceOrder();
		for(int i = 1; i < order.length; ++i) {
			FluidType type = order[i];
			if(type.hasNoContainer()) continue;
			this.register(new GenericRecipe("ass.package" + type.getUnlocalizedName()).setup(40, 100).outputItems(new ItemStack(ModItems.fluid_pack_full, 1, type.getID()))
					.inputItems(new ComparableStack(ModItems.fluid_pack_empty)).inputFluids(new FluidStack(type, 32_000)));
			this.register(new GenericRecipe("ass.unpackage" + type.getUnlocalizedName()).setup(40, 100).setIcon(ItemFluidIcon.make(type, 32_000)).outputItems(new ItemStack(ModItems.fluid_pack_empty))
					.inputItems(new ComparableStack(ModItems.fluid_pack_full, 1, type.getID())).outputFluids(new FluidStack(type, 32_000)));
		}

		if(GeneralConfig.enableMekanismChanges && Loader.isModLoaded("Mekanism")) {
			Block mb = (Block) Block.blockRegistry.getObject("Mekanism:MachineBlock");
			if(mb != null) {

				this.register(new GenericRecipe("ass.digimemer").setup(1_200, 100).outputItems(new ItemStack(mb, 1, 4))
						.inputItems(new OreDictStack(BIGMT.plateCast(), 16),
								new OreDictStack(CU.plateWelded(), 12),
								new OreDictStack("alloyUltimate", 32),
								new ComparableStack(ModItems.circuit, 16, EnumCircuitType.BISMOID),
								new ComparableStack(ModItems.circuit, 32, EnumCircuitType.CAPACITOR_BOARD),
								new ComparableStack(ModItems.wire_dense, 32, Mats.MAT_GOLD.id),
								new ComparableStack(ModItems.motor_bismuth, 3)));
			}
		}



		// NTNH RECIPES

		if(Loader.isModLoaded("adventurebackpack")) {
			// coalJetpack needs {wearableData:{}} or its GUI NPEs (#129), like vanilla crafting.
			ItemStack jetpack = new ItemStack(GameRegistry.findItem("adventurebackpack", "coalJetpack"), 1);
			NBTTagCompound jetpackNBT = new NBTTagCompound();
			jetpackNBT.setTag("wearableData", new NBTTagCompound());
			jetpack.stackTagCompound = jetpackNBT;
			this.register(new GenericRecipe("ass.adv.jetpack").setup(200, 100)
				.outputItems(jetpack)
				.inputItems(
					new OreDictStack(CU.plateWelded(), 2),
					new OreDictStack(CU.pipe(), 2),
					new OreDictStack(STEEL.ingot(), 2),
					new ComparableStack(ModItems.coil_tungsten),
					new ComparableStack(ModItems.circuit, 1, 8),
					new ComparableStack(GameRegistry.findItem("adventurebackpack", "backpackComponent"), 1, 2)
				));
		}

		if(Loader.isModLoaded("OpenComputers")) {
		this.register(new GenericRecipe("ass.oc.assembler").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "assembler"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(ModBlocks.machine_autocrafter, 1),
				new ComparableStack(ModItems.part_generic, 2, 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 25),
				new ComparableStack(ModItems.circuit, 1, 3)
			));
		this.register(new GenericRecipe("ass.oc.capacitor").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "capacitor"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 23),
				new OreDictStack(REDSTONE.dust(), 1),
				new OreDictStack(KEY_GREEN, 1),
				new ComparableStack(ModItems.circuit, 1 ,3)
			));
		this.register(new GenericRecipe("ass.oc.case1").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "case1"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(Blocks.chest, 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 24),
				new ComparableStack(ModItems.circuit, 1, 3)
			));
		this.register(new GenericRecipe("ass.oc.case2").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "case2"), 1))
			.inputItems(
				new ComparableStack(GameRegistry.findBlock("OpenComputers", "case1"), 1),
				new OreDictStack(STEEL.plateCast(), 2),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 25),
				new ComparableStack(ModItems.circuit, 1, 8)
			));
		this.register(new GenericRecipe("ass.oc.case3").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "case3"), 1))
			.inputItems(
				new ComparableStack(GameRegistry.findBlock("OpenComputers", "case2"), 1),
				new OreDictStack(STEEL.plateWelded(), 6),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 26),
				new ComparableStack(ModItems.circuit, 1, 9)
			));
		this.register(new GenericRecipe("ass.oc.charger").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "charger"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "capacitor"), 2),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 25)
			));
		this.register(new GenericRecipe("ass.oc.disassembler").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "disassembler"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(ModItems.part_generic, 2, 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 24),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 28)
			));
		this.register(new GenericRecipe("ass.oc.adapter").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "adapter"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(ModItems.part_generic, 2, 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 24),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 28)
			));
		this.register(new GenericRecipe("ass.oc.drive").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "diskDrive"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(ModItems.part_generic, 2, 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 25),
				new ComparableStack(ModItems.circuit, 1, 3)
			));
		this.register(new GenericRecipe("ass.oc.geolyzer").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "geolyzer"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(ModItems.survey_scanner, 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 24),
				new ComparableStack(ModItems.circuit, 2, 3),
				new ComparableStack(ModBlocks.reinforced_glass, 1)
			));
		this.register(new GenericRecipe("ass.oc.hologram1").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "hologram1"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new OreDictStack(GLOWSTONE.dust(), 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 24),
				new ComparableStack(ModItems.circuit, 2, 3),
				new ComparableStack(ModBlocks.reinforced_glass, 1)
			));
		this.register(new GenericRecipe("ass.oc.hologram2").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "hologram2"), 1))
			.inputItems(
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 25),
				new ComparableStack(GameRegistry.findBlock("OpenComputers", "hologram1"), 1),
				new ComparableStack(ModItems.circuit, 2, 9)
			));
		this.register(new GenericRecipe("ass.oc.motionsensor").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "motionSensor"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(Blocks.daylight_detector, 6),
				new ComparableStack(ModItems.circuit, 1, EnumCircuitType.PCB.ordinal())
			));
		this.register(new GenericRecipe("ass.oc.powerconverter").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "powerConverter"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(GameRegistry.findBlock("OpenComputers", "cable"), 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 24),
				new ComparableStack(ModItems.circuit, 1, 3)
			));
		this.register(new GenericRecipe("ass.oc.powerdistributor").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "powerDistributor"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(GameRegistry.findBlock("OpenComputers", "cable"), 2),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 24),
				new ComparableStack(ModItems.circuit, 1, 3)
			));
		this.register(new GenericRecipe("ass.oc.raid").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "raid"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(GameRegistry.findBlock("OpenComputers", "diskDrive"), 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 25),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 2),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 42)
			));
		this.register(new GenericRecipe("ass.oc.redstone").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "redstone"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(Blocks.redstone_block, 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 6)
			));
		this.register(new GenericRecipe("ass.oc.relay").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "relay"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "cable"), 6),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 11),
				new ComparableStack(ModItems.circuit, 1, 3)
			));
		this.register(new GenericRecipe("ass.oc.screen1").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "screen1"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 24),
				new OreDictStack(KEY_ANYGLASS, 1),
				new OreDictStack(STEEL.ingot(), 7)
			));
		this.register(new GenericRecipe("ass.oc.screen2").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "screen2"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 25),
				new OreDictStack(KEY_ANYGLASS, 1),
				new OreDictStack(STEEL.ingot(), 7)
			));
		this.register(new GenericRecipe("ass.oc.screen3").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "screen3"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 26),
				new OreDictStack(KEY_ANYGLASS, 1),
				new OreDictStack(STEEL.ingot(), 7)
			));
		this.register(new GenericRecipe("ass.oc.rack").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "rack"), 1))
			.inputItems(
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 23),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "relay"), 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "powerDistributor"), 1)
			));
		this.register(new GenericRecipe("ass.oc.printer").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "printer"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "cable"), 6),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 24),
				new ComparableStack(ModItems.circuit, 1, 3)
			));
		this.register(new GenericRecipe("ass.oc.waypoint").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "waypoint"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 24),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 23),
				new ComparableStack(ModItems.circuit, 1, 3)
			));
		this.register(new GenericRecipe("ass.oc.netsplitter").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "netSplitter"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "cable"), 6),
				new ComparableStack(GameRegistry.findItem("OpenComputers", "item"), 1, 24),
				new OreDictStack(REDSTONE.dust(), 1),
				new ComparableStack(ModItems.circuit, 1, 3)
			));
		this.register(new GenericRecipe("ass.oc.transposer").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findBlock("OpenComputers", "transposer"), 1))
			.inputItems(
				new ComparableStack(ModBlocks.block_case, 1),
				new ComparableStack(ModBlocks.crate_steel, 1),
				new ComparableStack(ModItems.part_generic, 2, 1)
			));
		}


		// NTNH ARMOR RECIPES

		// Diesel Power Armor
		this.register(new GenericRecipe("zockernext.diesel.helmet").setup(200, 100)
			.outputItems(new ItemStack(ModItems.dieselsuit_helmet, 1))
			.inputItems(
				new ComparableStack(Blocks.wool, 4, 14),
				new ComparableStack(ModItems.circuit, 1, 8),
				new ComparableStack(ModItems.motor, 1),
				new OreDictStack(STEEL.ingot(), 2),
				new OreDictStack(CU.wireFine(), 2)
			));

		this.register(new GenericRecipe("zockernext.diesel.chestplate").setup(200, 100)
			.outputItems(new ItemStack(ModItems.dieselsuit_plate, 1))
			.inputItems(
				new ComparableStack(Blocks.wool, 3, 14),
				new ComparableStack(ModBlocks.machine_diesel, 1),
				new ComparableStack(ModItems.circuit, 2, 8),
				new ComparableStack(ModItems.motor, 1),
				new OreDictStack(STEEL.ingot(), 5),
				new OreDictStack(CU.wireFine(), 2)
			));
		this.register(new GenericRecipe("zockernext.diesel.legs").setup(200, 100)
			.outputItems(new ItemStack(ModItems.dieselsuit_legs, 1))
			.inputItems(
				new ComparableStack(Blocks.wool, 2, 14),
				new ComparableStack(ModItems.circuit, 1, 8),
				new ComparableStack(ModItems.motor, 2),
				new OreDictStack(STEEL.ingot(), 4),
				new OreDictStack(CU.wireFine(), 2)
			));
		this.register(new GenericRecipe("zockernext.diesel.boots").setup(200, 100)
			.outputItems(new ItemStack(ModItems.dieselsuit_boots, 1))
			.inputItems(
				new ComparableStack(Blocks.wool, 2, 14),
				new ComparableStack(ModItems.circuit, 1, 8),
				new OreDictStack(STEEL.ingot(), 2),
				new OreDictStack(CU.wireFine(), 2)
			));

		// T-51 Power Armor
		String t51armor = "..autoswitch.t51powerarmor";

		this.register(new GenericRecipe("zockernext.t51.helmet").setup(200, 100)
			.outputItems(new ItemStack(ModItems.t51_helmet, 1))
			.inputItems(
				new ComparableStack(ModItems.titanium_helmet, 1),
				new ComparableStack(ModItems.plate_armor_titanium, 4),
				new OreDictStack(ANY_RUBBER.ingot(), 3),
				new ComparableStack(ModItems.circuit, 2, 9),
				new ComparableStack(ModItems.gas_mask_m65, 1),
				new ComparableStack(ModItems.motor, 1),
				new OreDictStack(STEEL.wireFine(), 3)
			)
			.setPools(GenericRecipes.POOL_PREFIX_ALT + "t51powerarmor")
			.setGroup(t51armor, this)
		);

		this.register(new GenericRecipe("zockernext.t51.chestplate").setup(200, 100)
			.outputItems(new ItemStack(ModItems.t51_plate, 1))
			.inputItems(
				new ComparableStack(ModItems.titanium_plate, 1),
				new ComparableStack(ModItems.plate_armor_titanium, 7),
				new ComparableStack(ModItems.circuit, 1, 9),
				new ComparableStack(ModItems.gas_empty, 2),
				new ComparableStack(ModItems.motor, 2),
				new OreDictStack(STEEL.wireFine(), 3)
			)
			.setPools(GenericRecipes.POOL_PREFIX_ALT + "t51powerarmor")
			.setGroup(t51armor, this)
		);
		this.register(new GenericRecipe("zockernext.t51.legs").setup(200, 100)
			.outputItems(new ItemStack(ModItems.t51_legs, 1))
			.inputItems(
				new ComparableStack(ModItems.titanium_legs, 1),
				new ComparableStack(ModItems.plate_armor_titanium, 5),
				new ComparableStack(ModItems.circuit, 1, 9),
				new ComparableStack(ModItems.motor, 2),
				new OreDictStack(STEEL.wireFine(), 3)
			)
			.setPools(GenericRecipes.POOL_PREFIX_ALT + "t51powerarmor")
			.setGroup(t51armor, this)
		);
		this.register(new GenericRecipe("zockernext.t51.boots").setup(200, 100)
			.outputItems(new ItemStack(ModItems.t51_boots, 1))
			.inputItems(
				new ComparableStack(ModItems.titanium_boots, 1),
				new ComparableStack(ModItems.plate_armor_titanium, 4),
				new ComparableStack(ModItems.motor, 2),
				new OreDictStack(STEEL.wireFine(), 3)
			)
			.setPools(GenericRecipes.POOL_PREFIX_ALT + "t51powerarmor")
			.setGroup(t51armor, this)
		);

		// RPA ARMOR
		String rpapowerArmor = "..autoswitch.rpapowerarmor";

		this.register(new GenericRecipe("zockernext.rpa.helmet").setup(200, 100)
			.outputItems(new ItemStack(ModItems.rpa_helmet, 1))
			.inputItems(
				new ComparableStack(ModItems.cmb_helmet, 1),
				new ComparableStack(ModItems.plate_armor_ajr, 4),
				new OreDictStack(ANY_RUBBER.ingot(), 2),
				new ComparableStack(ModItems.circuit, 1, 10),
				new ComparableStack(ModItems.gas_mask_m65, 1),
				new ComparableStack(ModItems.motor, 1),
				new ComparableStack(ModItems.parts_legendary, 1, 1),
				new ComparableStack(ModItems.plate_kevlar, 2),
				new OreDictStack(W.wireFine(), 3)
			)
			.setPools(GenericRecipes.POOL_PREFIX_ALT + "rpapowerarmor")
			.setGroup(rpapowerArmor, this)
		);

		this.register(new GenericRecipe("zockernext.rpa.chestplate").setup(200, 100)
			.outputItems(new ItemStack(ModItems.rpa_plate, 1))
			.inputItems(
				new ComparableStack(ModItems.cmb_plate, 1),
				new ComparableStack(ModItems.plate_armor_ajr, 7),
				new ComparableStack(ModItems.circuit, 2, 10),
				new ComparableStack(ModItems.gas_empty, 2),
				new ComparableStack(ModItems.motor_desh, 2),
				new ComparableStack(ModItems.parts_legendary, 1, 1),
				new ComparableStack(ModItems.plate_kevlar, 4),
				new OreDictStack(W.wireFine(), 3)
			)
			.setPools(GenericRecipes.POOL_PREFIX_ALT + "rpapowerarmor")
			.setGroup(rpapowerArmor, this)
		);
		this.register(new GenericRecipe("zockernext.rpa.legs").setup(200, 100)
			.outputItems(new ItemStack(ModItems.rpa_legs, 1))
			.inputItems(
				new ComparableStack(ModItems.cmb_legs, 1),
				new ComparableStack(ModItems.plate_armor_ajr, 5),
				new ComparableStack(ModItems.circuit, 1, 10),
				new ComparableStack(ModItems.motor_desh, 2),
				new ComparableStack(ModItems.parts_legendary, 1, 1),
				new ComparableStack(ModItems.plate_kevlar, 2),
				new OreDictStack(W.wireFine(), 3)
			)
			.setPools(GenericRecipes.POOL_PREFIX_ALT + "rpapowerarmor")
			.setGroup(rpapowerArmor, this)
		);
		this.register(new GenericRecipe("zockernext.rpa.boots").setup(200, 100)
			.outputItems(new ItemStack(ModItems.rpa_boots, 1))
			.inputItems(
				new ComparableStack(ModItems.cmb_boots, 1),
				new ComparableStack(ModItems.plate_armor_ajr, 4),
				new ComparableStack(ModItems.motor_desh, 2),
				new ComparableStack(ModItems.parts_legendary, 1, 1),
				new ComparableStack(ModItems.plate_kevlar, 2),
				new OreDictStack(W.wireFine(), 3)
			)
			.setPools(GenericRecipes.POOL_PREFIX_ALT + "rpapowerarmor")
			.setGroup(rpapowerArmor, this)
		);

		// Steel Ranger Armor

		// RPA ARMOR
		String steelranger = "..autoswitch.steelrangerarmor";

		this.register(new GenericRecipe("zockernext.ranger.helmet").setup(200, 100)
			.outputItems(new ItemStack(ModItems.ajr_helmet, 1))
			.inputItems(
				new ComparableStack(ModItems.titanium_helmet, 1),
				new ComparableStack(ModItems.plate_armor_ajr, 3),
				new OreDictStack(ANY_RUBBER.ingot(), 2),
				new ComparableStack(ModItems.circuit, 1, 9),
				new ComparableStack(ModItems.gas_mask_m65, 1),
				new ComparableStack(ModItems.motor, 1),
				new OreDictStack(CU.wireFine(), 3)
			)
			.setPools(GenericRecipes.POOL_PREFIX_ALT + "steelrangerarmor")
			.setGroup(steelranger, this)
		);

		this.register(new GenericRecipe("zockernext.ranger.chestplate").setup(200, 100)
			.outputItems(new ItemStack(ModItems.ajr_plate, 1))
			.inputItems(
				new ComparableStack(ModItems.titanium_plate, 1),
				new ComparableStack(ModItems.plate_armor_ajr, 7),
				new ComparableStack(ModItems.circuit, 2, 9),
				new ComparableStack(ModItems.gas_empty, 2),
				new ComparableStack(ModItems.motor, 2),
				new OreDictStack(CU.wireFine(), 3)
			)
			.setPools(GenericRecipes.POOL_PREFIX_ALT + "steelrangerarmor")
			.setGroup(steelranger, this)
		);
		this.register(new GenericRecipe("zockernext.ranger.legs").setup(200, 100)
			.outputItems(new ItemStack(ModItems.ajr_legs, 1))
			.inputItems(
				new ComparableStack(ModItems.titanium_legs, 1),
				new ComparableStack(ModItems.plate_armor_ajr, 5),
				new ComparableStack(ModItems.circuit, 1, 9),
				new ComparableStack(ModItems.motor, 2),
				new OreDictStack(CU.wireFine(), 3)
			)
			.setPools(GenericRecipes.POOL_PREFIX_ALT + "steelrangerarmor")
			.setGroup(steelranger, this)
		);
		this.register(new GenericRecipe("zockernext.ranger.boots").setup(200, 100)
			.outputItems(new ItemStack(ModItems.ajr_boots, 1))
			.inputItems(
				new ComparableStack(ModItems.titanium_boots, 1),
				new ComparableStack(ModItems.plate_armor_ajr, 4),
				new ComparableStack(ModItems.motor, 1),
				new OreDictStack(CU.wireFine(), 3)
			)
			.setPools(GenericRecipes.POOL_PREFIX_ALT + "steelrangerarmor")
			.setGroup(steelranger, this)
		);

		this.register(new GenericRecipe("ass.centrifuge_alt").setup(200, 100).outputItems(new ItemStack(ModBlocks.machine_centrifuge, 1))
			.inputItems(new ComparableStack(ModItems.centrifuge_element, 1), new OreDictStack(ANY_PLASTIC.ingot(), 4), new OreDictStack(STEEL.plate(), 8), new ComparableStack(ModItems.circuit, 1, EnumCircuitType.BASIC)));

		if(Loader.isModLoaded("matter-manipulator")) {
		// Matter Manipulator
		this.register(new GenericRecipe("ass.mm.manipulator1").setup(200, 100)
			.outputItems(new ItemStack(GameRegistry.findItem("matter-manipulator", "itemMatterManipulator1"), 1))
			.inputItems(
				new ComparableStack(GameRegistry.findItem("matter-manipulator", "metaitem"), 1, 6),
				new ComparableStack(GameRegistry.findItem("matter-manipulator", "metaitem"), 1, 7),
				new ComparableStack(GameRegistry.findItem("matter-manipulator", "metaitem"), 1, 8),
				new ComparableStack(GameRegistry.findItem("matter-manipulator", "metaitem"), 1, 9),
				new ComparableStack(GameRegistry.findItem("matter-manipulator", "metaitem"), 1, 10)
			));
		}
	}

	public static HashMap getRecipes() {
		HashMap<Object, Object> recipes = new HashMap<Object, Object>();

		for(GenericRecipe recipe : INSTANCE.recipeOrderedList) {
			List input = new ArrayList();
			if(recipe.inputItem != null) for(AStack stack : recipe.inputItem) input.add(stack);
			if(recipe.inputFluid != null) for(FluidStack stack : recipe.inputFluid) input.add(ItemFluidIcon.make(stack));
			List output = new ArrayList();
			if(recipe.outputItem != null) for(IOutput stack : recipe.outputItem) output.add(stack.getAllPossibilities());
			if(recipe.outputFluid != null) for(FluidStack stack : recipe.outputFluid) output.add(ItemFluidIcon.make(stack));
			recipes.put(input.toArray(), output.toArray());
		}

		return recipes;
	}

	private void removeObsoleteRecipes() {
		removeRecipe("ass.chip");
		removeRecipe("ass.chipBismoid");
		removeRecipe("ass.chipQuantum");
		removeRecipe("ass.atomicClock");
		removeRecipe("ass.analogAlt");
		removeRecipe("ass.factorioChip");
		removeRecipe("ass.atomicClockAlt");
		removeRecipe("ass.gasChip");
		removeRecipe("ass.hfChip");
		removeRecipe("ass.moxer");
		removeRecipe("ass.bat9k");
		removeRecipe("ass.overdrive1");
		removeRecipe("ass.overdrive2");
		removeRecipe("ass.overdrive3");
		removeRecipe("ass.alclad");
		removeRecipe("ass.titaniumconstruction");
		removeRecipe("ass.airscrubber");
		removeRecipe("ass.htr3");
		removeRecipe("ass.mp_fuselage_10_xenon");
		removeRecipe("ass.packagehbmfluid.hydrogen_gas");
		removeRecipe("ass.unpackagehbmfluid.hydrogen_gas");
		removeRecipe("ass.packagehbmfluid.oxygen_gas");
		removeRecipe("ass.unpackagehbmfluid.oxygen_gas");
		removeRecipe("ass.packagehbmfluid.bromine_solution");
		removeRecipe("ass.unpackagehbmfluid.bromine_solution");
		removeRecipe("ass.packagehbmfluid.hematite_solution");
		removeRecipe("ass.unpackagehbmfluid.hematite_solution");
	}
}
