package com.hbm.inventory.recipes;

import static com.hbm.inventory.OreDictManager.*;

import com.hbm.config.GeneralConfig;
import com.hbm.inventory.FluidStack;
import com.hbm.inventory.OreDictManager.DictFrame;
import com.hbm.inventory.RecipesCommon.ComparableStack;
import com.hbm.inventory.RecipesCommon.NBTStack;
import com.hbm.inventory.RecipesCommon.OreDictStack;
import com.hbm.inventory.fluid.Fluids;
import com.hbm.inventory.recipes.loader.GenericRecipe;
import com.hbm.inventory.recipes.loader.GenericRecipes;
import com.hbm.items.BrokenItem;
import com.hbm.items.ItemEnums.EnumLegendaryType;
import com.hbm.items.ModItems;
import com.hbm.items.machine.ItemCircuit.EnumCircuitType;
import com.hbm.items.machine.ItemOrbitalAssembly.EnumOrbitalAssembly;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFishFood.FishType;
import net.minecraft.item.ItemStack;

public class PrecAssRecipes extends GenericRecipes<GenericRecipe> {

	public static final PrecAssRecipes INSTANCE = new PrecAssRecipes();

	@Override public int inputItemLimit() { return 9; }
	@Override public int inputFluidLimit() { return 1; }
	@Override public int outputItemLimit() { return 9; }
	@Override public int outputFluidLimit() { return 1; }

	@Override public String getFileName() { return "hbmPrecisionAssembly.json"; }
	@Override public GenericRecipe instantiateRecipe(String name) { return new GenericRecipe(name); }

	@Override
	public void registerDefaults() {
		
		registerPair(new GenericRecipe("precass.crystalcircuit").setup(600, 20_000L)
				.inputItems(new ComparableStack(ModItems.circuit, 4, EnumCircuitType.CHIP_QUANTUM),
						new ComparableStack(ModItems.ingot_cft, 4),
						new ComparableStack(ModItems.circuit, 16, EnumCircuitType.PCB),
						new OreDictStack(GOLD.wireFine(), 32))
				.inputItemsEx(new ComparableStack(ModItems.circuit, 8, EnumCircuitType.CHIP_QUANTUM),
						new ComparableStack(ModItems.circuit, 16, EnumCircuitType.CAPACITOR_TANTALIUM),
						new ComparableStack(ModItems.ingot_cft, 4),
						new ComparableStack(ModItems.circuit, 16, EnumCircuitType.PCB),
						new OreDictStack(BSCCO.wireDense(), 4)),
				DictFrame.fromOne(ModItems.orbital_assembly, EnumOrbitalAssembly.CRYSTAL_CIRCUIT), GeneralConfig.enableExpensiveMode ? 25 : 50, 100);

		// i cast: bleeding anus
		// i cast: XL horse dildo (unlubed)
		// i cast: salted lemon juice in stab wound
		// i cast: ovorial torsion
		// i cast: perpetually breaking and healing kneecaps
		// i cast: used needle sandwich
		if(GeneralConfig.enable528) {
			registerPair(new GenericRecipe("precass.chip").setup(100, 200L)
					.inputItems(new ComparableStack(ModItems.circuit, 1, EnumCircuitType.SILICON),
							new ComparableStack(ModItems.plate_polymer, 3),
							new OreDictStack(GOLD.wireFine(), 4)).setPools(POOL_PREFIX_528 + "chip"),
					DictFrame.fromOne(ModItems.circuit, EnumCircuitType.CHIP), 90, GeneralConfig.enableExpensiveMode ? 50 : 90);
			
			registerPair(new GenericRecipe("precass.chip_bismoid").setup(200, 1_000L)
					.inputItems(new ComparableStack(ModItems.circuit, 4, EnumCircuitType.SILICON),
							new ComparableStack(ModItems.plate_polymer, 8),
							new OreDictStack(ANY_BISMOID.nugget(), 2),
							new OreDictStack(GOLD.wireFine(), 4))
					.inputFluids(new FluidStack(Fluids.PERFLUOROMETHYL, 500)).setPools(POOL_PREFIX_528 + "chip_bismoid"),
					DictFrame.fromOne(ModItems.circuit, EnumCircuitType.CHIP_BISMOID), 75, GeneralConfig.enableExpensiveMode ? 50 : 75);
			
			registerPair(new GenericRecipe("precass.chip_quantum").setup(300, 20_000L)
					.inputItems(new ComparableStack(ModItems.circuit, 8, EnumCircuitType.SILICON),
							new OreDictStack(BSCCO.wireDense(), 2),
							new OreDictStack(ANY_HARDPLASTIC.ingot(), 4),
							new ComparableStack(ModItems.pellet_charged, 4),
							new OreDictStack(GOLD.wireFine(), 8))
					.inputFluids(new FluidStack(Fluids.HELIUM4, 250)).setPools(POOL_PREFIX_528 + "chip_quantum"),
					DictFrame.fromOne(ModItems.circuit, EnumCircuitType.CHIP_QUANTUM), 90, GeneralConfig.enableExpensiveMode ? 50 : 75);
			
			registerPair(new GenericRecipe("precass.atomic_clock").setup(200, 2_000L)
					.inputItems(new ComparableStack(ModItems.circuit, 8, EnumCircuitType.CHIP),
							new OreDictStack(ANY_PLASTIC.ingot(), 4),
							new OreDictStack(ZR.wireFine(), 8),
							new OreDictStack(SR.dust(), 1)).setPools(POOL_PREFIX_528 + "strontium"),
					DictFrame.fromOne(ModItems.circuit, EnumCircuitType.ATOMIC_CLOCK), 50, GeneralConfig.enableExpensiveMode ? 50 : 75);
			
			registerPair(new GenericRecipe("precass.controller").setup(400, 15_000L)
					.inputItems(new ComparableStack(ModItems.circuit, 32, EnumCircuitType.CHIP),
							new ComparableStack(ModItems.circuit, 32, EnumCircuitType.CAPACITOR),
							new ComparableStack(ModItems.circuit, 16, EnumCircuitType.CAPACITOR_TANTALIUM),
							new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CONTROLLER_CHASSIS),
							new ComparableStack(ModItems.upgrade_speed_1),
							new OreDictStack(PB.wireFine(), 16))
					.inputFluids(new FluidStack(Fluids.PERFLUOROMETHYL, 1_000)),
					DictFrame.fromOne(ModItems.circuit, EnumCircuitType.CONTROLLER), 75, GeneralConfig.enableExpensiveMode ? 50 : 90);

			registerPair(new GenericRecipe("precass.controller_advanced").setup(600, 25_000)
					.inputItems(new ComparableStack(ModItems.circuit, 16, EnumCircuitType.CHIP_BISMOID),
							new ComparableStack(ModItems.circuit, 48, EnumCircuitType.CAPACITOR_TANTALIUM),
							new ComparableStack(ModItems.circuit, 1, EnumCircuitType.ATOMIC_CLOCK),
							new ComparableStack(ModItems.circuit, 1, EnumCircuitType.CONTROLLER_CHASSIS),
							new ComparableStack(ModItems.upgrade_speed_3),
							new OreDictStack(PB.wireFine(), 24))
					.inputFluids(new FluidStack(Fluids.PERFLUOROMETHYL, 4_000)),
					DictFrame.fromOne(ModItems.circuit, EnumCircuitType.CONTROLLER_ADVANCED), 50, GeneralConfig.enableExpensiveMode ? 50 : 75);

			registerPair(new GenericRecipe("precass.controller_quantum").setup(600, 250_000)
					.inputItems(new ComparableStack(ModItems.circuit, 16, EnumCircuitType.CHIP_QUANTUM),
							new ComparableStack(ModItems.circuit, 48, EnumCircuitType.CHIP_BISMOID),
							new ComparableStack(ModItems.circuit, 8, EnumCircuitType.ATOMIC_CLOCK),
							new ComparableStack(ModItems.circuit, 2, EnumCircuitType.CONTROLLER_ADVANCED),
							new ComparableStack(ModItems.upgrade_overdrive_1),
							new OreDictStack(PB.wireFine(), 32))
					.inputFluids(new FluidStack(Fluids.PERFLUOROMETHYL_COLD, 6_000)),
					DictFrame.fromOne(ModItems.circuit, EnumCircuitType.CONTROLLER_QUANTUM), 75, GeneralConfig.enableExpensiveMode ? 50 : 75);
			
			addFirstUpgrade(ModItems.upgrade_speed_1, ModItems.upgrade_speed_2, "precass.upgrade_speed_ii");
			addSecondUpgrade(ModItems.upgrade_speed_2, ModItems.upgrade_speed_3, "precass.upgrade_speed_iii");
			addFirstUpgrade(ModItems.upgrade_effect_1, ModItems.upgrade_effect_2, "precass.upgrade_effect_ii");
			addSecondUpgrade(ModItems.upgrade_effect_2, ModItems.upgrade_effect_3, "precass.upgrade_effect_iii");
			addFirstUpgrade(ModItems.upgrade_power_1, ModItems.upgrade_power_2, "precass.upgrade_power_ii");
			addSecondUpgrade(ModItems.upgrade_power_2, ModItems.upgrade_power_3, "precass.upgrade_power_iii");
			addFirstUpgrade(ModItems.upgrade_fortune_1, ModItems.upgrade_fortune_2, "precass.upgrade_fortune_ii");
			addSecondUpgrade(ModItems.upgrade_fortune_2, ModItems.upgrade_fortune_3, "precass.upgrade_fortune_iii");
			addFirstUpgrade(ModItems.upgrade_afterburn_1, ModItems.upgrade_afterburn_2, "precass.upgrade_ab_ii");
			addSecondUpgrade(ModItems.upgrade_afterburn_2, ModItems.upgrade_afterburn_3, "precass.upgrade_ab_iii");

			registerPair(new GenericRecipe("precass.upgrade_overdive_i").setup(200, 1_000)
					.inputItems(new ComparableStack(ModItems.upgrade_speed_3, 1),
							new ComparableStack(ModItems.upgrade_effect_3, 1),
							new OreDictStack(BIGMT.ingot(), 16),
							new OreDictStack(ANY_HARDPLASTIC.ingot(), 16),
							new ComparableStack(ModItems.circuit, 16, EnumCircuitType.ADVANCED)),
					new ItemStack(ModItems.upgrade_overdrive_1), 50, GeneralConfig.enableExpensiveMode ? 50 : 75);
			registerPair(new GenericRecipe("precass.upgrade_overdive_ii").setup(600, 5_000)
					.inputItems(new ComparableStack(ModItems.upgrade_overdrive_1, 1),
							new ComparableStack(ModItems.upgrade_speed_3, 1),
							new ComparableStack(ModItems.upgrade_effect_3, 1),
							new OreDictStack(BIGMT.ingot(), 16),
							new ComparableStack(ModItems.ingot_cft, 8),
							new ComparableStack(ModItems.circuit, 16, EnumCircuitType.CAPACITOR_BOARD)),
					new ItemStack(ModItems.upgrade_overdrive_2), 50, GeneralConfig.enableExpensiveMode ? 50 : 75);
			registerPair(new GenericRecipe("precass.upgrade_overdive_iii").setup(1_200, 100_000)
					.inputItems(new ComparableStack(ModItems.upgrade_overdrive_2, 1),
							new ComparableStack(ModItems.upgrade_speed_3, 1),
							new ComparableStack(ModItems.upgrade_effect_3, 1),
							new OreDictStack(ANY_BISMOIDBRONZE.ingot(), 16),
							new ComparableStack(ModItems.ingot_cft, 16),
							new ComparableStack(ModItems.circuit, 16, EnumCircuitType.BISMOID)),
					new ItemStack(ModItems.upgrade_overdrive_3), 25, GeneralConfig.enableExpensiveMode ? 50 : 75);
		}
		
		int min = 1_200;
		
		// all hail the pufferfish, driver of all innovation
		this.register(new GenericRecipe("precass.blueprints").setup(5 * min, 20_000L)
				.inputItems(new ComparableStack(Items.paper, 16),
						new OreDictStack(KEY_BLUE, 16),
						new ComparableStack(Items.fish, 4, FishType.PUFFERFISH))
				.outputItems(new ChanceOutputMulti(
					new ChanceOutput(new ItemStack(ModItems.blueprint_folder, 1, 0), 10),
					new ChanceOutput(new ItemStack(Items.paper, 16, 0), 90))
				));
		this.register(new GenericRecipe("precass.beigeprints").setup(5 * min, 50_000L)
				.inputItems(new ComparableStack(Items.paper, 24),
						new OreDictStack(CINNABAR.gem(), 24),
						new ComparableStack(Items.fish, 8, FishType.PUFFERFISH))
				.outputItems(new ChanceOutputMulti(
					new ChanceOutput(new ItemStack(ModItems.blueprint_folder, 1, 1), 5),
					new ChanceOutput(new ItemStack(Items.paper, 24, 0), 95))
				));

		this.register(new GenericRecipe("precass.rpahelmet").setup(3 * min, 25_000L)
				.inputItems(new ComparableStack(ModItems.plate_armor_ajr, 12),
						new OreDictStack(BIGMT.plateCast(), 4),
						new ComparableStack(ModItems.circuit, 4, EnumCircuitType.ADVANCED),
						new ComparableStack(ModItems.plate_kevlar, 8))
				.outputItems(new ItemStack(ModItems.rpa_helmet)).setPools(this.POOL_PREFIX_DISCOVER + ".rpa"));
		this.register(new GenericRecipe("precass.rpaplate").setup(3 * min, 25_000L)
				.inputItems(new ComparableStack(ModItems.plate_armor_ajr, 24),
						new OreDictStack(BIGMT.plateCast(), 8),
						new OreDictStack(BIGMT.mechanism(), 8),
						new ComparableStack(ModItems.motor_desh, 8),
						new ComparableStack(ModItems.plate_kevlar, 16),
						new ComparableStack(ModItems.parts_legendary, 1, EnumLegendaryType.TIER2))
				.outputItems(new ItemStack(ModItems.rpa_plate)).setPools(this.POOL_PREFIX_DISCOVER + ".rpa"));
		this.register(new GenericRecipe("precass.rpalegs").setup(3 * min, 25_000L)
				.inputItems(new ComparableStack(ModItems.plate_armor_ajr, 24),
						new OreDictStack(BIGMT.plateCast(), 8),
						new ComparableStack(ModItems.motor_desh, 8),
						new ComparableStack(ModItems.plate_kevlar, 16))
				.outputItems(new ItemStack(ModItems.rpa_legs)).setPools(this.POOL_PREFIX_DISCOVER + ".rpa"));
		this.register(new GenericRecipe("precass.rpaboots").setup(3 * min, 25_000L)
				.inputItems(new ComparableStack(ModItems.plate_armor_ajr, 12),
						new OreDictStack(BIGMT.plateCast(), 4),
						new ComparableStack(ModItems.plate_kevlar, 8))
				.outputItems(new ItemStack(ModItems.rpa_boots)).setPools(this.POOL_PREFIX_DISCOVER + ".rpa"));
	
		registerMigratedRecipes1();
		registerMigratedRecipes2();
	}

	private void registerMigratedRecipes1() {
		this.replace(new GenericRecipe("6234624").setup(100, 10000).inputItems(Migrate.ore("billetGalliumArsenide", 1)).inputFluids(Migrate.fluid("BROMINE_SOLUTION", 100)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 5), 1.0F, 70), Migrate.chance(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:5}"), 1.0F, 30))));
		this.replace(new GenericRecipe("623424").setup(100, 10000).inputItems(Migrate.ore("billetGalliumArsenide", 1)).inputFluids(Migrate.fluid("HGAS", 100)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 5), 1.0F, 95), Migrate.chance(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:5}"), 1.0F, 5))));
		this.replace(new GenericRecipe("precass.billet gaas").setup(50, 1000).inputItems(Migrate.nbt("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:5}")).outputItems(Migrate.chance(Migrate.stack("hbm:item.nugget_gaas", 4), 1.0F), Migrate.chance(Migrate.stack("hbm:item.nugget_gaas"), 0.2F)).setNameWrapper("precass.recycle").setIcon(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:5}")));
		this.replace(new GenericRecipe("precass.chip").setup(100, 1000).inputItems(Migrate.comp("hbm:item.circuit", 2, 4), Migrate.comp("hbm:item.plate_polymer", 4, 0), Migrate.ore("wireFineGold", 6)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 6), 1.0F, 80), Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 4), 1.0F, 20))).setPoolsAllow528("528.chip"));
		this.replace(new GenericRecipe("precass.chip_alt").setup(100, 200).inputItems(Migrate.comp("hbm:item.circuit", 2, 4), Migrate.ore("wireFineGold", 6)).inputFluids(Migrate.fluid("POLYTHYLENE", 25, 2)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 6), 1.0F, 99), Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 4), 1.0F, 1))).setPoolsAllow528("528.chip"));
		this.replace(new GenericRecipe("ass.gasChip").setup(200, 1000).inputItems(Migrate.comp("hbm:item.circuit", 4, 5), Migrate.ore("wireFineGold", 12), Migrate.comp("hbm:item.plate_polymer", 16, 0)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 26), 1.0F, 55), Migrate.chance(Migrate.stack("hbm:item.circuit", 2, 5), 1.0F, 45))).setPoolsAllow528("528.gasar"));
		this.replace(new GenericRecipe("ass.gasChip_alt").setup(200, 2000).inputItems(Migrate.comp("hbm:item.circuit", 4, 5), Migrate.ore("wireFineGold", 12)).inputFluids(Migrate.fluid("POLYTHYLENE", 100, 2)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 26), 1.0F, 95), Migrate.chance(Migrate.stack("hbm:item.circuit", 2, 5), 1.0F, 5))).setPoolsAllow528("528.gasar"));
		this.replace(new GenericRecipe("ass.hfChip").setup(500, 2000).inputItems(Migrate.comp("hbm:item.nugget_hafnium", 2, 0), Migrate.comp("hbm:item.circuit", 8, 5), Migrate.comp("hbm:item.plate_polymer", 24, 0), Migrate.ore("wireFineGold", 24)).inputFluids(Migrate.fluid("OXYGEN_GAS", 400)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 27), 1.0F, 75), Migrate.chance(Migrate.stack("hbm:item.circuit", 4, 5), 1.0F, 25))).setPoolsAllow528("528.gf"));
		this.replace(new GenericRecipe("ass.hfChip_alt").setup(500, 10000).inputItems(Migrate.comp("hbm:item.nugget_hafnium", 2, 0), Migrate.comp("hbm:item.circuit", 8, 5), Migrate.ore("wireFineGold", 24)).inputFluids(Migrate.fluid("POLYTHYLENE", 150, 2)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 27), 1.0F, 90), Migrate.chance(Migrate.stack("hbm:item.circuit", 4, 5), 1.0F, 10))).setPoolsAllow528("528.gf"));
		this.replace(new GenericRecipe("precass.chip_bismoid").setup(200, 1000).inputItems(Migrate.comp("hbm:item.circuit", 6, 5), Migrate.comp("hbm:item.plate_polymer", 16, 0), Migrate.ore("nuggetBismuth", 4), Migrate.ore("wireFineGold", 16)).inputFluids(Migrate.fluid("PERFLUOROMETHYL", 500)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 7), 1.0F, 75), Migrate.chance(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:7}"), 1.0F, 25))).setPoolsAllow528("528.chip_bismoid"));
		this.replace(new GenericRecipe("precass.chip_bismoid.recycle").setup(200, 1000).inputItems(Migrate.nbt("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:7}")).outputItems(Migrate.chance(Migrate.stack("hbm:item.circuit", 4, 5), 0.9F), Migrate.chance(Migrate.stack("hbm:item.plate_polymer", 10), 1.0F), Migrate.chance(Migrate.stack("hbm:item.nugget_bismuth", 2), 1.0F)).outputFluids(Migrate.fluid("PERFLUOROMETHYL", 500)).setNameWrapper("precass.recycle").setIcon(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:7}")));
		this.replace(new GenericRecipe("Cutting-edge microchip").setup(1200, 20000).inputItems(Migrate.comp("hbm:item.circuit", 6, 27), Migrate.comp("hbm:item.circuit", 16, 26), Migrate.comp("hbm:item.circuit", 4, 11), Migrate.ore("ingotAnyHardPlastic", 6), Migrate.comp("hbm:item.circuit", 12, 3), Migrate.ore("wireFineLead", 24)).inputFluids(Migrate.fluid("SOLVENT", 2000, 3)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 12), 1.0F, 75), Migrate.chance(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:12}"), 1.0F, 25))).setPoolsAllow528("528.Cutting-edge microchip"));
		this.replace(new GenericRecipe("precass.Cutting-edge microchip").setup(1200, 20000).inputItems(Migrate.nbt("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:12}")).outputItems(Migrate.chance(Migrate.stack("hbm:item.circuit", 2, 27), 0.3F), Migrate.chance(Migrate.stack("hbm:item.circuit", 4, 26), 0.2F), Migrate.chance(Migrate.stack("hbm:item.circuit", 6, 2), 0.7F)).setNameWrapper("precass.recycle").setIcon(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:12}")));
		this.replace(new GenericRecipe("precass.chip_quantum").setup(300, 20000).inputItems(Migrate.comp("hbm:item.circuit", 12, 5), Migrate.ore("wireDenseBSCCO", 4), Migrate.ore("ingotAnyHardPlastic", 6), Migrate.comp("hbm:item.pellet_charged", 12, 0), Migrate.ore("wireFineGold", 12)).inputFluids(Migrate.fluid("HELIUM4", 500)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 19), 1.0F, 60), Migrate.chance(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:19}"), 1.0F, 40))).setPoolsAllow528("528.chip_quantum"));
		this.replace(new GenericRecipe("precass.chip_quantum.recycle").setup(300, 20000).inputItems(Migrate.nbt("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:19}")).outputItems(Migrate.chance(Migrate.stack("hbm:item.circuit", 4, 5), 1.0F), Migrate.chance(Migrate.stack("hbm:item.circuit", 2, 5), 0.5F), Migrate.chance(Migrate.stack("hbm:item.wire_dense", 2, 48), 0.9F), Migrate.chance(Migrate.stack("hbm:item.ingot_pc", 4), 0.6F), Migrate.chance(Migrate.stack("hbm:item.ingot_pc", 2), 0.1F)).setNameWrapper("precass.recycle").setIcon(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:19}")));
		this.replace(new GenericRecipe("precass.atomic_clock").setup(200, 2000).inputItems(Migrate.comp("hbm:item.circuit", 8, 27), Migrate.ore("ingotAnyPlastic", 4), Migrate.ore("wireFineZirconium", 8), Migrate.ore("dustStrontium", 1)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 21), 1.0F, 50), Migrate.chance(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:21}"), 1.0F, 50))).setPoolsAllow528("528.strontium"));
		this.replace(new GenericRecipe("precass.atomic_clock.recycle").setup(200, 2000).inputItems(Migrate.nbt("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:21}")).outputItems(Migrate.chance(Migrate.stack("hbm:item.circuit", 2, 27), 1.0F), Migrate.chance(Migrate.stack("hbm:item.circuit", 4, 26), 0.3F), Migrate.chance(Migrate.stack("hbm:item.ingot_polymer", 4), 0.7F)).setNameWrapper("precass.recycle").setIcon(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:21}")));
		this.replace(new GenericRecipe("precass.controller").setup(400, 15000).inputItems(Migrate.comp("hbm:item.circuit", 32, 6), Migrate.comp("hbm:item.circuit", 32, 1), Migrate.comp("hbm:item.circuit", 16, 2), Migrate.comp("hbm:item.circuit", 1, 15), Migrate.comp("hbm:item.upgrade_speed_1", 1, 0), Migrate.ore("wireFineLead", 16)).inputFluids(Migrate.fluid("PERFLUOROMETHYL", 1000)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 16), 1.0F, 6), Migrate.chance(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:16}"), 1.0F, 4))));
		this.replace(new GenericRecipe("precass.controller_alt").setup(200, 15000).inputItems(Migrate.comp("hbm:item.circuit", 12, 26), Migrate.comp("hbm:item.circuit", 16, 1), Migrate.comp("hbm:item.circuit", 8, 2), Migrate.comp("hbm:item.circuit", 1, 15), Migrate.ore("wireFineLead", 16)).inputFluids(Migrate.fluid("PERFLUOROMETHYL", 1000)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 16), 1.0F, 9), Migrate.chance(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:16}"), 1.0F, 1))));
		this.replace(new GenericRecipe("precass.controller.recycle").setup(400, 15000).inputItems(Migrate.nbt("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:16}")).outputItems(Migrate.chance(Migrate.stack("hbm:item.circuit", 16, 6), 1.0F), Migrate.chance(Migrate.stack("hbm:item.circuit", 12, 6), 0.4F), Migrate.chance(Migrate.stack("hbm:item.circuit", 16, 1), 0.9F), Migrate.chance(Migrate.stack("hbm:item.circuit", 8, 2), 0.9F), Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 15), 1.0F), Migrate.chance(Migrate.stack("hbm:item.upgrade_speed_1"), 0.8F)).setNameWrapper("precass.recycle").setIcon(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:16}")));
		this.replace(new GenericRecipe("precass.controller_advanced").setup(600, 25000).inputItems(Migrate.comp("hbm:item.circuit", 12, 27), Migrate.comp("hbm:item.circuit", 48, 2), Migrate.comp("hbm:item.circuit", 1, 21), Migrate.comp("hbm:item.circuit", 1, 15), Migrate.comp("hbm:item.upgrade_speed_3", 1, 0), Migrate.ore("wireFineLead", 24)).inputFluids(Migrate.fluid("PERFLUOROMETHYL", 4000)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 17), 1.0F, 50), Migrate.chance(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:17}"), 1.0F, 50))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("precass.controller_advanced.recycle").setup(600, 25000).inputItems(Migrate.nbt("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:17}")).outputItems(Migrate.chance(Migrate.stack("hbm:item.circuit", 12, 27), 0.4F), Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 21), 0.5F), Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 15), 1.0F), Migrate.chance(Migrate.stack("hbm:item.wire_fine", 24, 8200), 0.7F)).outputFluids(Migrate.fluid("PERFLUOROMETHYL", 2000)).setNameWrapper("precass.recycle").setIcon(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:17}")));
		this.replace(new GenericRecipe("precass.controller_quantum").setup(600, 250000).inputItems(Migrate.comp("hbm:item.circuit", 16, 19), Migrate.comp("hbm:item.circuit", 48, 7), Migrate.comp("hbm:item.circuit", 8, 21), Migrate.comp("hbm:item.circuit", 2, 17), Migrate.comp("hbm:item.item_expensive", 1, 12), Migrate.ore("wireFineLead", 32)).inputFluids(Migrate.fluid("PERFLUOROMETHYL_COLD", 6000)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 20), 1.0F, 75), Migrate.chance(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:20}"), 1.0F, 25))).setPoolsAllow528("528.NEE"));
		this.replace(new GenericRecipe("gaga").setup(600, 250000).inputItems(Migrate.nbt("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:18}")).outputItems(Migrate.chance(Migrate.stack("hbm:item.circuit", 6, 19), 0.7F), Migrate.chance(Migrate.stack("hbm:item.circuit", 12, 7), 0.5F), Migrate.chance(Migrate.stack("hbm:item.circuit", 2, 21), 0.9F), Migrate.chance(Migrate.stack("hbm:item.circuit", 32, 3), 0.8F)).setIcon(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:18}")));
		this.replace(new GenericRecipe("precass.controller_quantum.recycle").setup(600, 250000).inputItems(Migrate.nbt("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:20}")).outputItems(Migrate.chance(Migrate.stack("hbm:item.circuit", 6, 19), 0.7F), Migrate.chance(Migrate.stack("hbm:item.circuit", 36, 7), 0.9F), Migrate.chance(Migrate.stack("hbm:item.circuit", 6, 21), 0.6F), Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 17), 0.8F), Migrate.chance(Migrate.stack("hbm:item.item_expensive", 1, 12), 0.3F)).outputFluids(Migrate.fluid("PERFLUOROMETHYL", 6000)).setNameWrapper("precass.recycle").setIcon(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:20}")));
		this.replace(new GenericRecipe("precass.upgrade_speed_ii").setup(300, 10000).inputItems(Migrate.comp("hbm:item.circuit", 8, 6), Migrate.comp("hbm:item.circuit", 4, 2), Migrate.comp("hbm:item.upgrade_speed_1", 1, 0), Migrate.ore("ingotAnyPlastic", 4)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.upgrade_speed_2"), 1.0F, 50), Migrate.chance(Migrate.stack("hbm:item.upgrade_speed_1"), 1.0F, 50))));
		this.replace(new GenericRecipe("precass.upgrade_speed_iii").setup(400, 25000).inputItems(Migrate.comp("hbm:item.circuit", 8, 26), Migrate.comp("hbm:item.circuit", 16, 2), Migrate.comp("hbm:item.upgrade_speed_2", 1, 0), Migrate.ore("ingotRubber", 4)).inputFluids(Migrate.fluid("SOLVENT", 500)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.upgrade_speed_3"), 1.0F, 25), Migrate.chance(Migrate.stack("hbm:item.upgrade_speed_2"), 1.0F, 75))));
		this.replace(new GenericRecipe("precass.upgrade_effect_ii").setup(300, 10000).inputItems(Migrate.comp("hbm:item.circuit", 8, 6), Migrate.comp("hbm:item.circuit", 4, 2), Migrate.comp("hbm:item.upgrade_effect_1", 1, 0), Migrate.ore("ingotAnyPlastic", 4)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.upgrade_effect_2"), 1.0F, 50), Migrate.chance(Migrate.stack("hbm:item.upgrade_effect_1"), 1.0F, 50))));
		this.replace(new GenericRecipe("precass.upgrade_effect_iii").setup(400, 25000).inputItems(Migrate.comp("hbm:item.circuit", 8, 26), Migrate.comp("hbm:item.circuit", 16, 2), Migrate.comp("hbm:item.upgrade_effect_2", 1, 0), Migrate.ore("ingotRubber", 4)).inputFluids(Migrate.fluid("SOLVENT", 500)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.upgrade_effect_3"), 1.0F, 25), Migrate.chance(Migrate.stack("hbm:item.upgrade_effect_2"), 1.0F, 75))));
		this.replace(new GenericRecipe("precass.upgrade_power_ii").setup(300, 10000).inputItems(Migrate.comp("hbm:item.circuit", 8, 6), Migrate.comp("hbm:item.circuit", 4, 2), Migrate.comp("hbm:item.upgrade_power_1", 1, 0), Migrate.ore("ingotAnyPlastic", 4)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.upgrade_power_2"), 1.0F, 50), Migrate.chance(Migrate.stack("hbm:item.upgrade_power_1"), 1.0F, 50))));
	}


	private void registerMigratedRecipes2() {
		this.replace(new GenericRecipe("precass.upgrade_power_iii").setup(400, 25000).inputItems(Migrate.comp("hbm:item.circuit", 8, 26), Migrate.comp("hbm:item.circuit", 16, 2), Migrate.comp("hbm:item.upgrade_power_2", 1, 0), Migrate.ore("ingotRubber", 4)).inputFluids(Migrate.fluid("SOLVENT", 500)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.upgrade_power_3"), 1.0F, 25), Migrate.chance(Migrate.stack("hbm:item.upgrade_power_2"), 1.0F, 75))));
		this.replace(new GenericRecipe("precass.upgrade_fortune_ii").setup(300, 10000).inputItems(Migrate.comp("hbm:item.circuit", 8, 6), Migrate.comp("hbm:item.circuit", 4, 2), Migrate.comp("hbm:item.upgrade_fortune_1", 1, 0), Migrate.ore("ingotAnyPlastic", 4)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.upgrade_fortune_2"), 1.0F, 50), Migrate.chance(Migrate.stack("hbm:item.upgrade_fortune_1"), 1.0F, 50))));
		this.replace(new GenericRecipe("precass.upgrade_fortune_iii").setup(400, 25000).inputItems(Migrate.comp("hbm:item.circuit", 8, 26), Migrate.comp("hbm:item.circuit", 16, 2), Migrate.comp("hbm:item.upgrade_fortune_2", 1, 0), Migrate.ore("ingotRubber", 4)).inputFluids(Migrate.fluid("SOLVENT", 500)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.upgrade_fortune_3"), 1.0F, 25), Migrate.chance(Migrate.stack("hbm:item.upgrade_fortune_2"), 1.0F, 75))));
		this.replace(new GenericRecipe("precass.upgrade_ab_ii").setup(300, 10000).inputItems(Migrate.comp("hbm:item.circuit", 8, 6), Migrate.comp("hbm:item.circuit", 4, 2), Migrate.comp("hbm:item.upgrade_afterburn_1", 1, 0), Migrate.ore("ingotAnyPlastic", 4)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.upgrade_afterburn_2"), 1.0F, 50), Migrate.chance(Migrate.stack("hbm:item.upgrade_afterburn_1"), 1.0F, 50))));
		this.replace(new GenericRecipe("precass.upgrade_ab_iii").setup(400, 25000).inputItems(Migrate.comp("hbm:item.circuit", 8, 26), Migrate.comp("hbm:item.circuit", 16, 2), Migrate.comp("hbm:item.upgrade_afterburn_2", 1, 0), Migrate.ore("ingotRubber", 4)).inputFluids(Migrate.fluid("SOLVENT", 500)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.upgrade_afterburn_3"), 1.0F, 25), Migrate.chance(Migrate.stack("hbm:item.upgrade_afterburn_2"), 1.0F, 75))));
		this.replace(new GenericRecipe("precass.upgrade_overdive_i").setup(200, 1000).inputItems(Migrate.comp("hbm:item.upgrade_speed_3", 1, 0), Migrate.comp("hbm:item.upgrade_effect_3", 1, 0), Migrate.ore("ingotSaturnite", 16), Migrate.ore("ingotAnyHardPlastic", 16), Migrate.comp("hbm:item.circuit", 16, 10)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.upgrade_overdrive_1"), 1.0F, 50), Migrate.chance(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.upgrade_overdrive_1\",itemMeta:0}"), 1.0F, 50))));
		this.replace(new GenericRecipe("precass.upgrade_overdive_i.recycle").setup(200, 1000).inputItems(Migrate.nbt("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.upgrade_overdrive_1\",itemMeta:0}")).outputItems(Migrate.chance(Migrate.stack("hbm:item.upgrade_speed_3"), 0.9F), Migrate.chance(Migrate.stack("hbm:item.upgrade_effect_3"), 0.9F)).setNameWrapper("precass.recycle").setIcon(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.upgrade_overdrive_1\",itemMeta:0}")));
		this.replace(new GenericRecipe("precass.upgrade_overdive_ii").setup(600, 5000).inputItems(Migrate.comp("hbm:item.upgrade_overdrive_1", 1, 0), Migrate.comp("hbm:item.upgrade_speed_3", 1, 0), Migrate.comp("hbm:item.upgrade_effect_3", 1, 0), Migrate.ore("ingotSaturnite", 16), Migrate.comp("hbm:item.ingot_cft", 8, 0), Migrate.comp("hbm:item.circuit", 16, 11)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.upgrade_overdrive_2"), 1.0F, 50), Migrate.chance(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.upgrade_overdrive_2\",itemMeta:0}"), 1.0F, 50))));
		this.replace(new GenericRecipe("precass.upgrade_overdive_ii.recycle").setup(600, 5000).inputItems(Migrate.nbt("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.upgrade_overdrive_2\",itemMeta:0}")).outputItems(Migrate.chance(Migrate.stack("hbm:item.upgrade_overdrive_1"), 1.0F), Migrate.chance(Migrate.stack("hbm:item.upgrade_speed_3"), 0.8F), Migrate.chance(Migrate.stack("hbm:item.upgrade_effect_3"), 0.8F)).setNameWrapper("precass.recycle").setIcon(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.upgrade_overdrive_2\",itemMeta:0}")));
		this.replace(new GenericRecipe("precass.upgrade_overdive_iii").setup(1200, 100000).inputItems(Migrate.comp("hbm:item.upgrade_overdrive_2", 1, 0), Migrate.comp("hbm:item.upgrade_speed_3", 1, 0), Migrate.comp("hbm:item.upgrade_effect_3", 1, 0), Migrate.ore("ingotAnyBismoidBronze", 16), Migrate.comp("hbm:item.ingot_cft", 16, 0), Migrate.comp("hbm:item.circuit", 16, 12)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.upgrade_overdrive_3"), 1.0F, 25), Migrate.chance(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.upgrade_overdrive_3\",itemMeta:0}"), 1.0F, 75))));
		this.replace(new GenericRecipe("precass.upgrade_overdive_iii.recycle").setup(1200, 100000).inputItems(Migrate.nbt("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.upgrade_overdrive_3\",itemMeta:0}")).outputItems(Migrate.chance(Migrate.stack("hbm:item.upgrade_overdrive_2"), 1.0F), Migrate.chance(Migrate.stack("hbm:item.upgrade_speed_3"), 0.7F), Migrate.chance(Migrate.stack("hbm:item.upgrade_effect_3"), 0.7F)).setNameWrapper("precass.recycle").setIcon(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.upgrade_overdrive_3\",itemMeta:0}")));
		this.replace(new GenericRecipe("precass.crystalcircuit").setup(600, 20000).inputItems(Migrate.comp("hbm:item.circuit", 8, 19), Migrate.comp("hbm:item.circuit", 16, 2), Migrate.comp("hbm:item.ingot_cft", 4, 0), Migrate.comp("hbm:item.circuit", 16, 3), Migrate.ore("wireDenseBSCCO", 4)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.orbital_assembly"), 1.0F, 25), Migrate.chance(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.orbital_assembly\",itemMeta:0}"), 1.0F, 75))));
		this.replace(new GenericRecipe("precass.crystalcircuit.recycle").setup(600, 20000).inputItems(Migrate.nbt("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.orbital_assembly\",itemMeta:0}")).outputItems(Migrate.chance(Migrate.stack("hbm:item.circuit", 8, 19)), Migrate.chance(Migrate.stack("hbm:item.circuit", 16, 2)), Migrate.chance(Migrate.stack("hbm:item.ingot_cft", 4)), Migrate.chance(Migrate.stack("hbm:item.circuit", 16, 3)), Migrate.chance(Migrate.stack("hbm:item.wire_dense", 4, 48))).setNameWrapper("precass.recycle").setIcon(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.orbital_assembly\",itemMeta:0}")));
	}

	
	public void addFirstUpgrade(Item lower, Item higher, String name) {
		
		registerPair(new GenericRecipe(name).setup(300, 10_000)
				.inputItems(new ComparableStack(ModItems.circuit, 8, EnumCircuitType.CHIP),
						new ComparableStack(ModItems.circuit, 4, EnumCircuitType.CAPACITOR_TANTALIUM),
						new ComparableStack(lower), new OreDictStack(ANY_PLASTIC.ingot(), 4)),
				new ItemStack(higher), 50, 75); // upgrades are now actually valuable
	}
	
	public void addSecondUpgrade(Item lower, Item higher, String name) {
		
		registerPair(new GenericRecipe(name).setup(400, 25_000)
				.inputItems(new ComparableStack(ModItems.circuit, 16, EnumCircuitType.CHIP),
						new ComparableStack(ModItems.circuit, 16, EnumCircuitType.CAPACITOR_TANTALIUM),
						new ComparableStack(lower), new OreDictStack(RUBBER.ingot(), 4))
				.inputFluids(new FluidStack(Fluids.SOLVENT, 500)),
				new ItemStack(higher), 25, 75); // admittedly this one's just me being a dick
	}
	
	/** Registers a generic pair of faulty product and recycling of broken items. */
	public void registerPair(GenericRecipe recipe, ItemStack output, int chance, int reclaim) {
		recipe.outputItems(new ChanceOutputMulti(
				new ChanceOutput(output, chance),
				new ChanceOutput(BrokenItem.make(output), 100 - chance)
				));
		
		this.register(recipe);
		
		float fReclaim = reclaim / 100F;
		
		IOutput[] recycle = new IOutput[recipe.inputItem.length];
		for(int i = 0; i < recycle.length; i++) {
			ItemStack stack = recipe.inputItem[i].extractForNEI().get(0).copy();
			recycle[i] = new ChanceOutput(stack, fReclaim);
		}
		
		FluidStack[] fluid = recipe.inputFluid != null ? new FluidStack[1] : null;
		if(fluid != null) {
			fluid[0] = new FluidStack(recipe.inputFluid[0].type, (int) Math.round(recipe.inputFluid[0].fill * fReclaim));
		}
		
		this.register(new GenericRecipe(recipe.getInternalName() + ".recycle").setup(recipe.duration, recipe.power).setNameWrapper("precass.recycle")
				.setIcon(BrokenItem.make(output))
				.inputItems(new NBTStack(BrokenItem.make(output)))
				.outputItems(recycle)
				.outputFluids(fluid));
	}
}
