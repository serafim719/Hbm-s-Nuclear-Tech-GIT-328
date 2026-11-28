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
	}
}
