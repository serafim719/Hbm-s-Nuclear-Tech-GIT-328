package com.hbm.handler.nei;

import com.hbm.blocks.ModBlocks;
import com.hbm.inventory.recipes.VacuumCircuitRecipes;

public class VacuumCircuitHandler extends NEIGenericRecipeHandler {

	public VacuumCircuitHandler() {
		super(ModBlocks.machine_vacuum_circuit.getLocalizedName(), VacuumCircuitRecipes.INSTANCE, ModBlocks.machine_vacuum_circuit);
	}

	@Override public String getRecipeID() { return "ntmVacuumCircuit"; }
}
