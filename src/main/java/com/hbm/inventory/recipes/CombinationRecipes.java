package com.hbm.inventory.recipes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map.Entry;

import static com.hbm.inventory.OreDictManager.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonWriter;
import com.hbm.inventory.FluidStack;
import com.hbm.inventory.OreDictManager.DictFrame;
import com.hbm.inventory.RecipesCommon.AStack;
import com.hbm.inventory.RecipesCommon.ComparableStack;
import com.hbm.inventory.RecipesCommon.OreDictStack;
import com.hbm.inventory.fluid.Fluids;
import com.hbm.inventory.recipes.loader.SerializableRecipe;
import com.hbm.items.ItemEnums;
import com.hbm.items.ItemEnums.EnumAshType;
import com.hbm.items.ItemEnums.EnumBriquetteType;
import com.hbm.items.ItemEnums.EnumCokeType;
import com.hbm.items.ItemEnums.EnumTarType;
import com.hbm.items.ModItems;
import com.hbm.items.machine.ItemFluidIcon;
import com.hbm.items.special.ItemBedrockOreNew;
import com.hbm.items.special.ItemBedrockOreNew.BedrockOreGrade;
import com.hbm.items.special.ItemBedrockOreNew.CelestialBedrockOre;
import com.hbm.items.special.ItemBedrockOreNew.CelestialBedrockOreType;
import com.hbm.util.Tuple.Pair;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class CombinationRecipes extends SerializableRecipe {

	public static HashMap<Object, Pair<ItemStack, FluidStack>> recipes = new HashMap();
	/** Secondary fluid output, keyed by the same ingredient key as {@link #recipes}. */
	public static HashMap<Object, FluidStack> secondaryFluids = new HashMap();

	@Override
	public void registerDefaults() {
		recipes.put(COAL.gem(),		new Pair(DictFrame.fromOne(ModItems.coke, EnumCokeType.COAL), new FluidStack(Fluids.COALCREOSOTE, 100)));
		recipes.put(COAL.dust(),	new Pair(DictFrame.fromOne(ModItems.coke, EnumCokeType.COAL), new FluidStack(Fluids.COALCREOSOTE, 100)));
		recipes.put(new ComparableStack(DictFrame.fromOne(ModItems.briquette, EnumBriquetteType.COAL)), new Pair(DictFrame.fromOne(ModItems.coke, EnumCokeType.COAL), new FluidStack(Fluids.COALCREOSOTE, 150)));

		recipes.put(LIGNITE.gem(),										new Pair(DictFrame.fromOne(ModItems.coke, EnumCokeType.LIGNITE), new FluidStack(Fluids.COALCREOSOTE, 50)));
		recipes.put(LIGNITE.dust(),										new Pair(DictFrame.fromOne(ModItems.coke, EnumCokeType.LIGNITE), new FluidStack(Fluids.COALCREOSOTE, 50)));
		recipes.put(new ComparableStack(DictFrame.fromOne(ModItems.briquette, EnumBriquetteType.LIGNITE)), new Pair(DictFrame.fromOne(ModItems.coke, EnumCokeType.LIGNITE), new FluidStack(Fluids.COALCREOSOTE, 100)));

		recipes.put(CHLOROCALCITE.dust(),						new Pair(new ItemStack(ModItems.powder_calcium), new FluidStack(Fluids.CHLORINE, 250)));
		recipes.put(MOLYSITE.dust(),							new Pair(new ItemStack(Items.iron_ingot), new FluidStack(Fluids.CHLORINE, 250)));
		recipes.put(CINNABAR.crystal(),							new Pair(new ItemStack(ModItems.sulfur), new FluidStack(Fluids.MERCURY, 100)));
		recipes.put(new ComparableStack(Items.glowstone_dust),	new Pair(new ItemStack(ModItems.sulfur), new FluidStack(Fluids.CHLORINE, 100)));
		recipes.put(SODALITE.gem(),								new Pair(new ItemStack(ModItems.powder_sodium), new FluidStack(Fluids.CHLORINE, 100)));
		recipes.put(new ComparableStack(DictFrame.fromOne(ModItems.chunk_ore, ItemEnums.EnumChunkType.CRYOLITE)), new Pair(new ItemStack(ModItems.powder_aluminium, 1), new FluidStack(Fluids.LYE, 150)));
		recipes.put(NA.dust(),									new Pair(null, new FluidStack(Fluids.SODIUM, 100)));
		recipes.put(LIMESTONE.dust(),							new Pair(new ItemStack(ModItems.powder_calcium), new FluidStack(Fluids.CARBONDIOXIDE, 50)));

		recipes.put(KEY_LOG,		new Pair(new ItemStack(Items.coal, 1 ,1),							new FluidStack(Fluids.WOODOIL, 250)));
		recipes.put(KEY_SAPLING,	new Pair(DictFrame.fromOne(ModItems.powder_ash, EnumAshType.WOOD),	new FluidStack(Fluids.WOODOIL, 50)));
		recipes.put(new ComparableStack(DictFrame.fromOne(ModItems.briquette, EnumBriquetteType.WOOD)), new Pair(new ItemStack(Items.coal, 1 ,1),	new FluidStack(Fluids.WOODOIL, 500)));

		recipes.put(new ComparableStack(DictFrame.fromOne(ModItems.oil_tar, EnumTarType.CRUDE)),	new Pair(DictFrame.fromOne(ModItems.coke, EnumCokeType.PETROLEUM), null));
		recipes.put(new ComparableStack(DictFrame.fromOne(ModItems.oil_tar, EnumTarType.CRACK)),	new Pair(DictFrame.fromOne(ModItems.coke, EnumCokeType.PETROLEUM), null));
		recipes.put(new ComparableStack(DictFrame.fromOne(ModItems.oil_tar, EnumTarType.COAL)),		new Pair(DictFrame.fromOne(ModItems.coke, EnumCokeType.COAL), null));
		recipes.put(new ComparableStack(DictFrame.fromOne(ModItems.oil_tar, EnumTarType.WOOD)),		new Pair(DictFrame.fromOne(ModItems.coke, EnumCokeType.COAL), null));
		recipes.put(new ComparableStack(Items.reeds), new Pair(new ItemStack(Items.sugar, 2), new FluidStack(Fluids.ETHANOL, 50)));
		recipes.put(new ComparableStack(Blocks.clay), new Pair(new ItemStack(Blocks.brick_block, 1), null));

		for(CelestialBedrockOreType type : CelestialBedrockOre.getAllTypes()) {
			recipes.put(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.BASE, type)), new Pair(ItemBedrockOreNew.make(BedrockOreGrade.BASE_ROASTED, type), new FluidStack(Fluids.VITRIOL, 50)));
			recipes.put(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY, type)), new Pair(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_ROASTED, type), new FluidStack(Fluids.VITRIOL, 50)));
			recipes.put(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.SULFURIC_BYPRODUCT, type)), new Pair(ItemBedrockOreNew.make(BedrockOreGrade.SULFURIC_ROASTED, type), new FluidStack(Fluids.VITRIOL, 50)));
			recipes.put(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.SOLVENT_BYPRODUCT, type)), new Pair(ItemBedrockOreNew.make(BedrockOreGrade.SOLVENT_ROASTED, type), new FluidStack(Fluids.VITRIOL, 50)));
			recipes.put(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.RAD_BYPRODUCT, type)), new Pair(ItemBedrockOreNew.make(BedrockOreGrade.RAD_ROASTED, type), new FluidStack(Fluids.VITRIOL, 50)));
		}



		// NTNH Recipes
		recipes.put(new ComparableStack(Items.coal, 1, 1), new Pair(new ItemStack(Items.coal), new FluidStack(Fluids.GAS_COKER, 25)));
	
		registerMigratedRecipes1();
	}

	private void registerMigratedRecipes1() {
		addRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 821), Migrate.stack("hbm:item.bedrock_ore", 1, 1077), Migrate.fluid("POLYTHYLENE", 50), null);
		addRecipe("gemSodalite", Migrate.stack("hbm:item.powder_sodium"), Migrate.fluid("CHLORINE", 50), null);
		addRecipe("dustMolysite", Migrate.stack("minecraft:iron_ingot"), Migrate.fluid("CHLORINE", 150), null);
		addRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 53), Migrate.stack("hbm:item.bedrock_ore", 1, 309), Migrate.fluid("POLYTHYLENE", 50), null);
		addRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 3637), Migrate.stack("hbm:item.bedrock_ore", 1, 3893), Migrate.fluid("POLYTHYLENE", 50), null);
		addRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 4661), Migrate.stack("hbm:item.bedrock_ore", 1, 4917), Migrate.fluid("POLYTHYLENE", 50), null);
		addRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 5685), Migrate.stack("hbm:item.bedrock_ore", 1, 5941), Migrate.fluid("POLYTHYLENE", 50), null);
		addRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 3620), Migrate.stack("hbm:item.bedrock_ore", 1, 3876), Migrate.fluid("SAS3", 5), null);
		addRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 4644), Migrate.stack("hbm:item.bedrock_ore", 1, 4900), Migrate.fluid("SAS3", 5), null);
		addRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 5668), Migrate.stack("hbm:item.bedrock_ore", 1, 5924), Migrate.fluid("SAS3", 5), null);
		addRecipe(Migrate.comp("minecraft:glowstone_dust", 1, 0), Migrate.stack("hbm:item.sulfur"), Migrate.fluid("CHLORINE", 50), null);
		addRecipe(Migrate.comp("hbm:item.chunk_ore", 1, 2), Migrate.stack("hbm:item.powder_aluminium"), Migrate.fluid("LYE", 500), null);
	}


	public static void addRecipe(Object key, ItemStack output, FluidStack fluid, FluidStack fluid2) {
		recipes.put(key, new Pair(output, fluid));
		if(fluid2 != null) secondaryFluids.put(key, fluid2);
		else secondaryFluids.remove(key);
	}

	public static Object getRecipeKey(ItemStack stack) {

		if(stack == null || stack.getItem() == null)
			return null;

		ComparableStack comp = new ComparableStack(stack.getItem(), 1, stack.getItemDamage());

		if(recipes.containsKey(comp)) return comp;

		for(String key : comp.getDictKeys()) {
			if(recipes.containsKey(key)) return key;
		}

		return null;
	}

	public static Pair<ItemStack, FluidStack> getOutput(ItemStack stack) {

		Object key = getRecipeKey(stack);
		if(key == null) return null;

		Pair<ItemStack, FluidStack> out = recipes.get(key);
		return new Pair(out.getKey() == null ? null : out.getKey().copy(), out.getValue());
	}

	public static FluidStack getOutputFluid2(ItemStack stack) {
		Object key = getRecipeKey(stack);
		return key == null ? null : secondaryFluids.get(key);
	}

	public static HashMap getRecipes() {

		HashMap<Object, Object[]> recipes = new HashMap<Object, Object[]>();

		for(Entry<Object, Pair<ItemStack, FluidStack>> entry : CombinationRecipes.recipes.entrySet()) {
			Object key = entry.getKey();
			Pair<ItemStack, FluidStack> val = entry.getValue();
			FluidStack fluid2 = secondaryFluids.get(key);
			Object o = key instanceof String ? new OreDictStack((String) key) : key;

			ArrayList<ItemStack> outs = new ArrayList<ItemStack>();
			if(val.getKey() != null) outs.add(val.getKey());
			if(val.getValue() != null) outs.add(ItemFluidIcon.make(val.getValue()));
			if(fluid2 != null) outs.add(ItemFluidIcon.make(fluid2));

			if(!outs.isEmpty()) {
				recipes.put(o, outs.toArray(new ItemStack[outs.size()]));
			}
		}

		return recipes;
	}

	@Override
	public String getFileName() {
		return "hbmCombination.json";
	}

	@Override
	public Object getRecipeObject() {
		return recipes;
	}

	@Override
	public void readRecipe(JsonElement recipe) {
		JsonObject obj = (JsonObject) recipe;
		AStack in = this.readAStack(obj.get("input").getAsJsonArray());
		FluidStack fluid = null;
		FluidStack fluid2 = null;
		ItemStack out = null;

		if(obj.has("fluid")) fluid = this.readFluidStack(obj.get("fluid").getAsJsonArray());
		if(obj.has("fluid2")) fluid2 = this.readFluidStack(obj.get("fluid2").getAsJsonArray());
		if(obj.has("output")) out = this.readItemStack(obj.get("output").getAsJsonArray());

		if(in instanceof ComparableStack) {
			addRecipe(((ComparableStack) in).makeSingular(), out, fluid, fluid2);
		} else if(in instanceof OreDictStack) {
			addRecipe(((OreDictStack) in).name, out, fluid, fluid2);
		}
	}

	@Override
	public void writeRecipe(Object recipe, JsonWriter writer) throws IOException {
		Entry<Object, Pair> rec = (Entry<Object, Pair>) recipe;
		Object in = rec.getKey();
		Pair<ItemStack, FluidStack> Pair = rec.getValue();
		ItemStack output = Pair.key;
		FluidStack fluid = Pair.value;
		FluidStack fluid2 = secondaryFluids.get(in);

		writer.name("input");
		if(in instanceof String) {
			this.writeAStack(new OreDictStack((String) in), writer);
		} else if(in instanceof ComparableStack) {
			this.writeAStack((ComparableStack) in, writer);
		}
		if(output != null) {
			writer.name("output");
			this.writeItemStack(output, writer);
		}
		if(fluid != null) {
			writer.name("fluid");
			this.writeFluidStack(fluid, writer);
		}
		if(fluid2 != null) {
			writer.name("fluid2");
			this.writeFluidStack(fluid2, writer);
		}
	}

	@Override
	public void deleteRecipes() {
		recipes.clear();
		secondaryFluids.clear();
	}
}
