package com.hbm.inventory.recipes;

import com.hbm.inventory.RecipesCommon.ComparableStack;
import com.hbm.inventory.recipes.loader.GenericRecipe;
import com.hbm.inventory.recipes.loader.GenericRecipes;
import com.hbm.items.ModItems;
import com.hbm.items.machine.ItemCircuit.EnumCircuitType;

import net.minecraft.item.ItemStack;

public class VacuumCircuitRecipes extends GenericRecipes<GenericRecipe> {

	public static final VacuumCircuitRecipes INSTANCE = new VacuumCircuitRecipes();

	@Override public int inputItemLimit() { return 9; }
	@Override public int inputFluidLimit() { return 3; }
	@Override public int outputItemLimit() { return 9; }
	@Override public int outputFluidLimit() { return 0; }

	@Override public String getFileName() { return "hbmVacuumCircuit.json"; }
	@Override public GenericRecipe instantiateRecipe(String name) { return new GenericRecipe(name); }

	@Override
	public void registerDefaults() {

		//t0 you can go to the mun when you got all the shit. :)
		register(new GenericRecipe("vacuumcircuit.processt1").setup(200, 250)
				.inputItems(new ComparableStack(ModItems.circuit, 8, EnumCircuitType.CHIP),
						new ComparableStack(ModItems.circuit, 2, EnumCircuitType.PCB),
						new ComparableStack(ModItems.circuit, 4, EnumCircuitType.CAPACITOR))
				.outputItems(new ItemStack(ModItems.circuit, 1, EnumCircuitType.PROCESST1.ordinal())));

		register(new GenericRecipe("vacuumcircuit.processt2").setup(400, 1_000)
				.inputItems(new ComparableStack(ModItems.circuit, 16, EnumCircuitType.GASCHIP),
						new ComparableStack(ModItems.circuit, 4, EnumCircuitType.BASIC),
						new ComparableStack(ModItems.circuit, 32, EnumCircuitType.CAPACITOR))
				.outputItems(new ItemStack(ModItems.circuit, 1, EnumCircuitType.PROCESST2.ordinal())));

		register(new GenericRecipe("vacuumcircuit.processt3").setup(800, 25_000)
				.inputItems(new ComparableStack(ModItems.circuit, 48, EnumCircuitType.GASCHIP),
						new ComparableStack(ModItems.circuit, 16, EnumCircuitType.HFCHIP),
						new ComparableStack(ModItems.circuit, 8, EnumCircuitType.ADVANCED),
						new ComparableStack(ModItems.circuit, 64, EnumCircuitType.CAPACITOR_LANTHANIUM))
				.outputItems(new ItemStack(ModItems.circuit, 1, EnumCircuitType.PROCESST3.ordinal())));
	
		registerMigratedRecipes1();
	}

	private void registerMigratedRecipes1() {
		this.replace(new GenericRecipe("circuit18").setup(600, 1000000).inputItems(Migrate.comp("hbm:item.circuit", 8, 19), Migrate.comp("hbm:item.circuit", 24, 7), Migrate.comp("hbm:item.circuit", 8, 21), Migrate.comp("hbm:item.circuit", 32, 3), Migrate.ore("ingotAnyHardPlastic", 8), Migrate.ore("wireFineLead", 32)).inputFluids(Migrate.fluid("HELIUM4", 4000, 2), Migrate.fluid("FLUORINE", 2000, 2)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 18), 1.0F, 75), Migrate.chance(Migrate.stack("hbm:item.broken_item", 1, 0, "{itemID:\"hbm:item.circuit\",itemMeta:18}"), 1.0F, 25))).setPoolsAllow528("528.NEE"));
		this.replace(new GenericRecipe("water").setup(3600, 1000000).inputItems(Migrate.nbt("hbm:item.maraca", 1, 0, null)).outputItems(Migrate.chance(Migrate.stack("ae2fc:fluid_storage.infinity.water"), 1.0F)));
		this.replace(new GenericRecipe("insert_cmb").setup(36000, 10000000).inputItems(Migrate.ore("plateSextupleCMBSteel", 8), Migrate.comp("hbm:item.insert_xsapi", 1, 0)).inputFluids(Migrate.fluid("COOLANT", 16000, 5), Migrate.fluid("NEON", 16000, 5)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.insert_cmb"), 1.0F, 50), Migrate.chance(Migrate.stack("hbm:item.insert_xsapi"), 1.0F, 49), Migrate.chance(Migrate.stack("hbm:item.parts_legendary", 1, 1), 1.0F, 1))).setPoolsAllow528("528.cmb"));
		this.replace(new GenericRecipe("vacuumcircuit.processt1").setup(400, 2500).inputItems(Migrate.comp("hbm:item.circuit", 4, 10), Migrate.comp("hbm:item.ingot_tcalloy", 1, 0), Migrate.comp("hbm:item.circuit", 12, 9), Migrate.comp("hbm:item.circuit", 32, 1), Migrate.ore("ingotRubber", 16)).inputFluids(Migrate.fluid("PERFLUOROMETHYL_COLD", 4000)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 23), 1.0F, 99), Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 9), 1.0F, 1))).setPoolsAllow528("528.tcalloy"));
		this.replace(new GenericRecipe("vacuumcircuit.processt2").setup(4000, 25000).inputItems(Migrate.comp("hbm:item.circuit", 24, 7), Migrate.comp("hbm:item.circuit", 8, 11), Migrate.comp("hbm:item.circuit", 16, 14), Migrate.comp("hbm:item.circuit", 2, 23), Migrate.ore("ingotAnyHardPlastic", 8)).inputFluids(Migrate.fluid("PERFLUOROMETHYL_COLD", 4000), Migrate.fluid("BROMINE_SOLUTION", 1000)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 24), 1.0F, 99), Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 9), 1.0F, 1))).setPoolsAllow528("528.controller"));
		this.replace(new GenericRecipe("vacuumcircuit.processt3").setup(40000, 250000).inputItems(Migrate.comp("hbm:item.circuit", 16, 21), Migrate.comp("hbm:item.circuit", 3, 24), Migrate.comp("hbm:item.circuit", 12, 12), Migrate.comp("hbm:item.circuit", 24, 28), Migrate.comp("hbm:item.part_generic", 2, 3)).inputFluids(Migrate.fluid("COOLANT", 4000), Migrate.fluid("HYDROGEN", 8000), Migrate.fluid("FLUORINE", 4000)).outputItems(Migrate.multi(Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 25), 1.0F, 99), Migrate.chance(Migrate.stack("hbm:item.circuit", 1, 9), 1.0F, 1))).setPoolsAllow528("528.SEX"));
	}

}
