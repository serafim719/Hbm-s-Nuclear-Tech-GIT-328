package com.hbm.inventory.recipes;

import java.util.ArrayList;
import java.util.List;

import com.hbm.inventory.FluidStack;
import com.hbm.inventory.RecipesCommon.AStack;
import com.hbm.inventory.RecipesCommon.ComparableStack;
import com.hbm.inventory.RecipesCommon.NBTStack;
import com.hbm.inventory.RecipesCommon.OreDictStack;
import com.hbm.inventory.fluid.FluidType;
import com.hbm.inventory.fluid.Fluids;
import com.hbm.inventory.material.Mats;
import com.hbm.inventory.material.Mats.MaterialStack;
import com.hbm.inventory.material.NTMMaterial;
import com.hbm.inventory.material.NTMMaterial.SmeltingBehavior;
import com.hbm.inventory.recipes.loader.GenericRecipes.ChanceOutput;
import com.hbm.inventory.recipes.loader.GenericRecipes.ChanceOutputMulti;
import com.hbm.inventory.recipes.loader.GenericRecipes.IOutput;
import com.hbm.items.ModItems;
import com.hbm.util.ItemStackUtil;
import com.hbm.util.Tuple.Pair;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;

/**
 * Helpers used by the migrated default recipe definitions.
 * Building stacks by registry name keeps the old IDs intact even for optional mod items.
 */
public final class Migrate {

	private Migrate() { }

	public static Item item(String name) {
		return (Item) Item.itemRegistry.getObject(name);
	}

	public static ItemStack stack(String name) {
		return stack(name, 1, 0);
	}

	public static ItemStack stack(String name, int count) {
		return stack(name, count, 0);
	}

	public static ItemStack stack(String name, int count, int meta) {
		Item item = item(name);
		if(item == null) return new ItemStack(ModItems.nothing);
		return new ItemStack(item, count, meta);
	}

	public static ItemStack stack(String name, int count, int meta, String nbt) {
		ItemStack stack = stack(name, count, meta);
		if(stack.getItem() != ModItems.nothing && nbt != null && !nbt.isEmpty()) ItemStackUtil.addNBTFromString(stack, nbt);
		return stack;
	}

	public static AStack comp(String name, int count, int meta) {
		return new ComparableStack(item(name), count, meta);
	}

	public static AStack comp(String name) {
		return comp(name, 1, 0);
	}

	public static AStack ore(String dict, int count) {
		return new OreDictStack(dict, count);
	}

	public static AStack ore(String dict) {
		return new OreDictStack(dict, 1);
	}

	public static AStack nbt(String name, int count, int meta, String nbt) {
		NBTBase tag = null;
		try {
			tag = JsonToNBT.func_150315_a(nbt);
		} catch(Exception ex) { }
		return new NBTStack(item(name), count, meta).withNBT(tag instanceof NBTTagCompound ? (NBTTagCompound) tag : null);
	}

	public static FluidType fluidType(String name) {
		FluidType type = Fluids.fromName(name);
		return type == null ? Fluids.NONE : type;
	}

	public static FluidStack fluid(String name, int amount) {
		return fluid(name, amount, 0);
	}

	public static FluidStack fluid(String name, int amount, int pressure) {
		return new FluidStack(fluidType(name), amount, pressure);
	}

	public static MaterialStack material(String name, int amount) {
		NTMMaterial material = Mats.matByName.get(name);
		return new MaterialStack(material, amount);
	}

	public static AStack[] astacks(AStack... stacks) { return stacks; }
	public static ItemStack[] stacks(ItemStack... stacks) { return stacks; }
	public static FluidStack[] fluids(FluidStack... stacks) { return stacks; }
	public static MaterialStack[] materials(MaterialStack... stacks) { return stacks; }

	public static Pair<ItemStack, Float> pair(ItemStack stack, float chance) {
		return new Pair<ItemStack, Float>(stack, chance);
	}

	@SafeVarargs
	public static Pair<ItemStack, Float>[] pairs(Pair<ItemStack, Float>... pairs) { return pairs; }

	public static ChanceOutput chance(ItemStack stack) {
		return new ChanceOutput(stack);
	}

	public static ChanceOutput chance(ItemStack stack, float chance) {
		return new ChanceOutput(stack, chance);
	}

	public static ChanceOutput chance(ItemStack stack, float chance, int weight) {
		return new ChanceOutput(stack, chance, weight);
	}

	public static IOutput multi(ChanceOutput... outputs) {
		return new ChanceOutputMulti(outputs);
	}

	public static ArcFurnaceRecipes.ArcFurnaceRecipe arc(ItemStack solid, MaterialStack... fluid) {
		ArcFurnaceRecipes.ArcFurnaceRecipe recipe = new ArcFurnaceRecipes.ArcFurnaceRecipe();
		if(solid != null) recipe.solid(solid);
		List<MaterialStack> mats = new ArrayList<MaterialStack>();
		for(MaterialStack stack : fluid) {
			if(stack != null && stack.material != null && stack.material.smeltable == SmeltingBehavior.SMELTABLE) mats.add(stack);
		}
		if(!mats.isEmpty()) recipe.fluid(mats.toArray(new MaterialStack[mats.size()]));
		return recipe;
	}
}
