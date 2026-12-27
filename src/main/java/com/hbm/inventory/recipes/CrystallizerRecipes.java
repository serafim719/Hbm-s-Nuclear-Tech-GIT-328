package com.hbm.inventory.recipes;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

import static com.hbm.inventory.OreDictManager.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonWriter;
import com.hbm.blocks.ModBlocks;
import com.hbm.blocks.generic.BlockNTMSand.EnumSandType;
import com.hbm.inventory.FluidStack;
import com.hbm.inventory.OreDictManager;
import com.hbm.inventory.OreDictManager.DictFrame;
import com.hbm.inventory.RecipesCommon.AStack;
import com.hbm.inventory.RecipesCommon.ComparableStack;
import com.hbm.inventory.RecipesCommon.OreDictStack;
import com.hbm.inventory.fluid.FluidType;
import com.hbm.inventory.fluid.Fluids;
import com.hbm.inventory.material.MaterialShapes;
import com.hbm.inventory.material.Mats;
import com.hbm.inventory.material.Mats.MaterialStack;
import com.hbm.inventory.recipes.loader.SerializableRecipe;
import com.hbm.items.ItemEnums.EnumAshType;
import com.hbm.items.ItemEnums.EnumChunkType;
import com.hbm.items.ItemEnums.EnumPlantType;
import com.hbm.items.ItemEnums.EnumTarType;
import com.hbm.items.ModItems;
import com.hbm.items.machine.ItemChemicalDye.EnumChemDye;
import com.hbm.items.machine.ItemFluidIcon;
import com.hbm.items.machine.ItemScraps;
import com.hbm.items.special.ItemBedrockOreNew;
import com.hbm.items.special.ItemBedrockOre.EnumBedrockOre;
import com.hbm.items.special.ItemBedrockOreNew.BedrockOreGrade;
import com.hbm.items.special.ItemBedrockOreNew.CelestialBedrockOre;
import com.hbm.items.special.ItemBedrockOreNew.CelestialBedrockOreType;
import com.hbm.items.special.ItemPlasticScrap.ScrapType;
import com.hbm.util.Tuple.Pair;

import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

public class CrystallizerRecipes extends SerializableRecipe {

	private static HashMap<Pair<AStack, FluidType>, CrystallizerRecipe> recipes = new HashMap();
	private static HashMap<AStack, Integer> amounts = new HashMap(); // for use in the partitioner

	@Override
	public void registerDefaults() {

		final int baseTime = 600;
		final int utilityTime = 100;
		final int mixingTime = 20;
		FluidStack sulfur = new FluidStack(Fluids.SULFURIC_ACID, 500);
		FluidStack nitric = new FluidStack(Fluids.NITRIC_ACID, 500);
		FluidStack organic = new FluidStack(Fluids.SOLVENT, 500);
		FluidStack chloric = new FluidStack(Fluids.HCL, 500);
		FluidStack schrabidic = new FluidStack(Fluids.SCHRABIDIC, 1000);
		FluidStack hiperf = new FluidStack(Fluids.RADIOSOLVENT, 500);
		FluidStack technetic = new FluidStack(Fluids.HTCO4, 500);

		registerRecipe(new OreDictStack(COAL.ore()),		new CrystallizerRecipe(ModItems.crystal_coal, baseTime).prod(0.05F));
		registerRecipe(new OreDictStack(IRON.ore()),		new CrystallizerRecipe(ModItems.crystal_iron, baseTime).prod(0.05F));
		registerRecipe(new OreDictStack(GOLD.ore()),		new CrystallizerRecipe(ModItems.crystal_gold, baseTime).prod(0.05F));
		registerRecipe(new OreDictStack(REDSTONE.ore()),	new CrystallizerRecipe(ModItems.crystal_redstone, baseTime).prod(0.05F));
		registerRecipe(new OreDictStack(LAPIS.ore()),		new CrystallizerRecipe(ModItems.crystal_lapis, baseTime).prod(0.05F));
		registerRecipe(new OreDictStack(DIAMOND.ore()),		new CrystallizerRecipe(ModItems.crystal_diamond, baseTime).prod(0.05F));
		registerRecipe(new OreDictStack(U.ore()),			new CrystallizerRecipe(ModItems.crystal_uranium, baseTime).prod(0.05F), sulfur);
		for(String ore : OreDictManager.TH232.all(MaterialShapes.ONLY_ORE)) registerRecipe(new OreDictStack(ore),	new CrystallizerRecipe(ModItems.crystal_thorium, baseTime).prod(0.05F), sulfur);
		registerRecipe(new OreDictStack(PU.ore()),			new CrystallizerRecipe(ModItems.crystal_plutonium, baseTime).prod(0.05F), sulfur);
		registerRecipe(new OreDictStack(TI.ore()),			new CrystallizerRecipe(ModItems.crystal_titanium, baseTime).prod(0.05F), sulfur);
		registerRecipe(new OreDictStack(S.ore()),			new CrystallizerRecipe(ModItems.crystal_sulfur, baseTime).prod(0.05F));
		registerRecipe(new OreDictStack(KNO.ore()),			new CrystallizerRecipe(ModItems.crystal_niter, baseTime).prod(0.05F));
		registerRecipe(new OreDictStack(CU.ore()),			new CrystallizerRecipe(ModItems.crystal_copper, baseTime).prod(0.05F));
		registerRecipe(new OreDictStack(W.ore()),			new CrystallizerRecipe(ModItems.crystal_tungsten, baseTime).prod(0.05F), sulfur);
		registerRecipe(new OreDictStack(AL.ore()),			new CrystallizerRecipe(ModItems.crystal_aluminium, baseTime).prod(0.05F));
		registerRecipe(new OreDictStack(F.ore()),			new CrystallizerRecipe(ModItems.crystal_fluorite, baseTime).prod(0.05F));
		registerRecipe(new OreDictStack(BE.ore()),			new CrystallizerRecipe(ModItems.crystal_beryllium, baseTime).prod(0.05F));
		registerRecipe(new OreDictStack(PB.ore()),			new CrystallizerRecipe(ModItems.crystal_lead, baseTime).prod(0.05F));
		registerRecipe(new OreDictStack(P_RED.ore()),		new CrystallizerRecipe(ModItems.crystal_phosphorus, baseTime).prod(0.05F));
		registerRecipe(new OreDictStack(SA326.ore()),		new CrystallizerRecipe(ModItems.crystal_schrabidium, baseTime).prod(0.05F), sulfur);
		registerRecipe(new OreDictStack(LI.ore()),			new CrystallizerRecipe(ModItems.crystal_lithium, baseTime).prod(0.05F), sulfur);
		registerRecipe(new OreDictStack(CO.ore()),			new CrystallizerRecipe(ModItems.crystal_cobalt, baseTime).prod(0.05F), sulfur);
		//registerRecipe(NI.ore(),		new CrystallizerRecipe(ModItems.crystal_nickel, baseTime).prod(0.05F), nitric);
		registerRecipe(new OreDictStack(ZI.ore()),		new CrystallizerRecipe(ModItems.crystal_zinc, baseTime).prod(0.05F), nitric);

		registerRecipe(new OreDictStack(NB.ore()),		new CrystallizerRecipe(ModItems.crystal_niobium, baseTime).prod(0.05F), sulfur);
		registerRecipe((new ComparableStack(ModBlocks.ore_mineral, 1, OreDictionary.WILDCARD_VALUE)),		new CrystallizerRecipe(ModItems.crystal_mineral, baseTime).prod(0.05F)); //temp

		registerRecipe(new ComparableStack(ModItems.powder_calcium),	new CrystallizerRecipe(new ItemStack(ModItems.powder_cement, 8), utilityTime).prod(0.1F), new FluidStack(Fluids.REDMUD, 75));
		registerRecipe(new OreDictStack(MALACHITE.ingot()),				new CrystallizerRecipe(ItemScraps.create(new MaterialStack(Mats.MAT_COPPER, MaterialShapes.INGOT.q(1))), 300).prod(0.1F), new FluidStack(Fluids.SULFURIC_ACID, 250));

		registerRecipe(new OreDictStack("oreRareEarth"),	new CrystallizerRecipe(ModItems.crystal_rare, baseTime).prod(0.05F), sulfur);
		registerRecipe(new OreDictStack("oreCinnabar"),		new CrystallizerRecipe(ModItems.crystal_cinnebar, baseTime).prod(0.05F));

		registerRecipe(new ComparableStack(ModBlocks.ore_nether_fire),	new CrystallizerRecipe(ModItems.crystal_phosphorus, baseTime).prod(0.05F));
		registerRecipe(new ComparableStack(ModBlocks.ore_tikite),		new CrystallizerRecipe(ModItems.crystal_trixite, baseTime).prod(0.05F), sulfur);
		registerRecipe(new ComparableStack(ModBlocks.gravel_diamond),	new CrystallizerRecipe(ModItems.crystal_diamond, baseTime).prod(0.05F));
		registerRecipe(new ComparableStack(ModItems.crystal_mineral),	new CrystallizerRecipe(ModItems.crystal_diamond, baseTime).prod(0.05F));
		registerRecipe(new OreDictStack(SRN.ingot()),					new CrystallizerRecipe(ModItems.crystal_schraranium, baseTime).prod(0.05F));

		registerRecipe(new OreDictStack(KEY_SAND),				new CrystallizerRecipe(ModItems.ingot_fiberglass, utilityTime).prod(0.15F));
		registerRecipe(new OreDictStack(SI.ingot()),			new CrystallizerRecipe(new ItemStack(Items.quartz, 2), utilityTime).prod(0.1F), new FluidStack(Fluids.OXYGEN, 250));
		registerRecipe(new OreDictStack(REDSTONE.block()),		new CrystallizerRecipe(ModItems.ingot_mercury, baseTime).prod(0.25F));
		registerRecipe(new OreDictStack(CINNABAR.crystal()),	new CrystallizerRecipe(new ItemStack(ModItems.ingot_mercury, 3), baseTime).prod(0.25F));
		registerRecipe(new OreDictStack(BORAX.dust()),			new CrystallizerRecipe(new ItemStack(ModItems.powder_boron_tiny, 3), baseTime).prod(0.25F), sulfur);
		registerRecipe(new OreDictStack(COAL.block()),			new CrystallizerRecipe(ModBlocks.block_graphite, baseTime));

		registerRecipe(new OreDictStack(KEY_COBBLESTONE),									new CrystallizerRecipe(ModBlocks.reinforced_stone, utilityTime));
		registerRecipe(new ComparableStack(ModBlocks.gravel_obsidian),	new CrystallizerRecipe(ModBlocks.brick_obsidian, utilityTime));
		registerRecipe(new ComparableStack(Items.rotten_flesh),			new CrystallizerRecipe(Items.leather, utilityTime).prod(0.25F));
		registerRecipe(new ComparableStack(ModItems.coal_infernal),		new CrystallizerRecipe(ModItems.solid_fuel, utilityTime));
		registerRecipe(new ComparableStack(ModBlocks.stone_gneiss),		new CrystallizerRecipe(ModItems.powder_lithium, utilityTime).prod(0.25F));
		registerRecipe(new ComparableStack(Items.dye, 1, 15),			new CrystallizerRecipe(new ItemStack(Items.slime_ball, 4), mixingTime), new FluidStack(Fluids.SULFURIC_ACID, 250));
		registerRecipe(new ComparableStack(Items.bone),					new CrystallizerRecipe(new ItemStack(Items.slime_ball, 16), mixingTime), new FluidStack(Fluids.SULFURIC_ACID, 1_000));
		registerRecipe(new ComparableStack(DictFrame.fromOne(ModItems.plant_item, EnumPlantType.MUSTARDWILLOW)), new CrystallizerRecipe(new ItemStack(ModItems.powder_cadmium), 100).setReq(10), new FluidStack(Fluids.RADIOSOLVENT, 250));
		registerRecipe(new ComparableStack(ModItems.scrap_oil),			new CrystallizerRecipe(new ItemStack(ModItems.nugget_arsenic), 100).prod(0.3F).setReq(16), new FluidStack(Fluids.RADIOSOLVENT, 100));
		registerRecipe(new ComparableStack(DictFrame.fromOne(ModItems.powder_ash, EnumAshType.FULLERENE)), new CrystallizerRecipe(new ItemStack(ModItems.ingot_cft), baseTime).prod(0.1F).setReq(4), new FluidStack(Fluids.XYLENE, 1_000));

		registerRecipe(new OreDictStack(DIAMOND.dust()), 				new CrystallizerRecipe(Items.diamond, utilityTime));
		registerRecipe(new OreDictStack(EMERALD.dust()), 				new CrystallizerRecipe(Items.emerald, utilityTime));
		registerRecipe(new OreDictStack(LAPIS.dust()),					new CrystallizerRecipe(new ItemStack(Items.dye, 1, 4), utilityTime));
		registerRecipe(new ComparableStack(ModItems.powder_semtex_mix),	new CrystallizerRecipe(ModItems.ingot_semtex, baseTime));
		registerRecipe(new ComparableStack(ModItems.powder_desh_ready),	new CrystallizerRecipe(ModItems.ingot_desh, baseTime));
		registerRecipe(new ComparableStack(ModItems.powder_meteorite),	new CrystallizerRecipe(ModItems.fragment_meteorite, utilityTime));
		registerRecipe(new OreDictStack(CD.dust()),						new CrystallizerRecipe(new ItemStack(ModItems.ingot_rubber, 16), utilityTime), new FluidStack(Fluids.FISHOIL, 4_000));
		registerRecipe(new OreDictStack(LATEX.ingot()),					new CrystallizerRecipe(ModItems.ingot_rubber, mixingTime).prod(0.15F), new FluidStack(Fluids.SOURGAS, 25));
		registerRecipe(new ComparableStack(ModItems.powder_sawdust),	new CrystallizerRecipe(ModItems.cordite, mixingTime).prod(0.25F), new FluidStack(Fluids.NITROGLYCERIN, 250));
		registerRecipe(new ComparableStack(ModBlocks.rebar),			new CrystallizerRecipe(ModBlocks.concrete_rebar, 1), new FluidStack(Fluids.CONCRETE, 1_000));

		registerRecipe(new ComparableStack(ModItems.meteorite_sword_treated),	new CrystallizerRecipe(ModItems.meteorite_sword_etched, baseTime));
		registerRecipe(new ComparableStack(ModItems.powder_impure_osmiridium),	new CrystallizerRecipe(ModItems.crystal_osmiridium, baseTime), new FluidStack(Fluids.SCHRABIDIC, 1_000));
		registerRecipe(new ComparableStack(ModItems.saltleaf),	new CrystallizerRecipe(ModItems.gem_sodalite, baseTime).setReq(5), new FluidStack(Fluids.SCUTTERBLOOD, 1_000));
		registerRecipe(new OreDictStack(MALACHITE.ingot()), new CrystallizerRecipe(ModItems.crystal_copper, baseTime).prod(0.1F), new FluidStack(Fluids.COPPERSULFATE, 350));
		registerRecipe(new ComparableStack(ModItems.nickel_salts),	new CrystallizerRecipe(ModItems.crystal_nickel, baseTime), nitric);
		registerRecipe(new ComparableStack(ModItems.leaf_rubber),	new CrystallizerRecipe(ModItems.ingot_rubber, baseTime).setReq(64), chloric);
		//registerRecipe(new ComparableStack(ModItems.leaf_pet),	new CrystallizerRecipe(ModItems.ingot_pc, baseTime).setReq(32), new FluidStack(Fluids.VINYL, 250));

		for(int i = 0; i < ScrapType.values().length; i++) {
			registerRecipe(new ComparableStack(ModItems.scrap_plastic, 1, i), new CrystallizerRecipe(new ItemStack(ModItems.circuit_star_piece, 1, i), baseTime));
		}


		int oreTime = 200;

		for(EnumBedrockOre ore : EnumBedrockOre.values()) {
			int i = ore.ordinal();
			FluidStack fluidStack = technetic;
			FluidStack hcl = chloric;
		    if (i == 11) {
		    	registerRecipe(new ComparableStack(ModItems.ore_centrifuged, 1, 11),			new CrystallizerRecipe(new ItemStack(ModItems.ore_cleaned, 1, 11), oreTime), fluidStack);
		    	registerRecipe(new ComparableStack(ModItems.ore_separated, 1, 11),			new CrystallizerRecipe(new ItemStack(ModItems.ore_purified, 1, 11), oreTime), hcl);
				registerRecipe(new ComparableStack(ModItems.ore_separated, 1, 11),			new CrystallizerRecipe(new ItemStack(ModItems.ore_nitrated, 1, 11), oreTime), nitric); //theoretically
				registerRecipe(new ComparableStack(ModItems.ore_nitrocrystalline, 1, 11),	new CrystallizerRecipe(new ItemStack(ModItems.ore_deepcleaned, 1, 11), oreTime), organic);
				registerRecipe(new ComparableStack(ModItems.ore_nitrocrystalline, 1, 11),	new CrystallizerRecipe(new ItemStack(ModItems.ore_seared, 1, 11), oreTime), hiperf);
		    } else if(i == 10) {
		    	registerRecipe(new ComparableStack(ModItems.ore_centrifuged, 1, 10),			new CrystallizerRecipe(new ItemStack(ModItems.ore_cleaned, 1, 10), oreTime), fluidStack);
		    	registerRecipe(new ComparableStack(ModItems.ore_separated, 1, 10),			new CrystallizerRecipe(new ItemStack(ModItems.ore_purified, 1, 10), oreTime), hcl);

				registerRecipe(new ComparableStack(ModItems.ore_separated, 1, 9),			new CrystallizerRecipe(new ItemStack(ModItems.ore_nitrated, 1, 9), oreTime), nitric); //theoretically
				registerRecipe(new ComparableStack(ModItems.ore_nitrocrystalline, 1, 9),	new CrystallizerRecipe(new ItemStack(ModItems.ore_deepcleaned, 1, 9), oreTime), organic);
				registerRecipe(new ComparableStack(ModItems.ore_nitrocrystalline, 1, 9),	new CrystallizerRecipe(new ItemStack(ModItems.ore_seared, 1, 9), oreTime), hiperf);
		    } else {
				registerRecipe(new ComparableStack(ModItems.ore_centrifuged, 1, i),			new CrystallizerRecipe(new ItemStack(ModItems.ore_cleaned, 1, i), oreTime));
				registerRecipe(new ComparableStack(ModItems.ore_separated, 1, i),			new CrystallizerRecipe(new ItemStack(ModItems.ore_purified, 1, i), oreTime), sulfur);
				registerRecipe(new ComparableStack(ModItems.ore_separated, 1, i),			new CrystallizerRecipe(new ItemStack(ModItems.ore_nitrated, 1, i), oreTime), nitric);
				registerRecipe(new ComparableStack(ModItems.ore_nitrocrystalline, 1, i),	new CrystallizerRecipe(new ItemStack(ModItems.ore_deepcleaned, 1, i), oreTime), organic);
				registerRecipe(new ComparableStack(ModItems.ore_nitrocrystalline, 1, i),	new CrystallizerRecipe(new ItemStack(ModItems.ore_seared, 1, i), oreTime), hiperf);

			}
		}

		int mineraltime = 300;
		registerRecipe(new ComparableStack(ModItems.mineral_dust),	new CrystallizerRecipe(new ItemStack(ModItems.mineral_fragment, 1, 0), mineraltime));
		registerRecipe(new ComparableStack(ModItems.mineral_dust),	new CrystallizerRecipe(new ItemStack(ModItems.mineral_fragment, 1, 1), mineraltime), nitric);
		registerRecipe(new ComparableStack(ModItems.mineral_dust),	new CrystallizerRecipe(new ItemStack(ModItems.mineral_fragment, 1, 2), mineraltime), sulfur);
		registerRecipe(new ComparableStack(ModItems.mineral_dust),	new CrystallizerRecipe(new ItemStack(ModItems.mineral_fragment, 1, 3), mineraltime), organic);
		registerRecipe(new ComparableStack(ModItems.mineral_dust),	new CrystallizerRecipe(new ItemStack(ModItems.mineral_fragment, 1, 4), mineraltime), chloric);
		registerRecipe(new ComparableStack(ModItems.mineral_dust),	new CrystallizerRecipe(new ItemStack(ModItems.mineral_fragment, 1, 5), mineraltime), schrabidic);

		int bedrock = 200;
		int washing = 100;
		for(CelestialBedrockOreType type : CelestialBedrockOre.getAllTypes()) {
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.BASE, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.BASE_WASHED, type), washing), new FluidStack(Fluids.WATER, 250));
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.BASE_ROASTED, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.BASE_WASHED, type), washing), new FluidStack(Fluids.WATER, 250));

			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_SULFURIC, type), bedrock), new FluidStack(Fluids.SULFURIC_ACID, 250));
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_ROASTED, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_SULFURIC, type), bedrock), new FluidStack(Fluids.SULFURIC_ACID, 250));

			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_SOLVENT, type), bedrock), new FluidStack(Fluids.SOLVENT, 250));
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_ROASTED, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_SOLVENT, type), bedrock), new FluidStack(Fluids.SOLVENT, 250));
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_NOSULFURIC, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_SOLVENT, type), bedrock), new FluidStack(Fluids.SOLVENT, 250));

			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_RAD, type), bedrock), new FluidStack(Fluids.RADIOSOLVENT, 250));
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_ROASTED, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_RAD, type), bedrock), new FluidStack(Fluids.RADIOSOLVENT, 250));
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_NOSULFURIC, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_RAD, type), bedrock), new FluidStack(Fluids.RADIOSOLVENT, 250));
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_NOSOLVENT, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_RAD, type), bedrock), new FluidStack(Fluids.RADIOSOLVENT, 250));

			int sulf = 4;
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.SULFURIC_BYPRODUCT, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.SULFURIC_WASHED, type), washing).setReq(sulf), new FluidStack(Fluids.WATER, 250));
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.SULFURIC_ROASTED, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.SULFURIC_WASHED, type), washing).setReq(sulf), new FluidStack(Fluids.WATER, 250));
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.SULFURIC_ARC, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.SULFURIC_WASHED, type), washing).setReq(sulf), new FluidStack(Fluids.WATER, 250));

			int solv = 4;
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.SOLVENT_BYPRODUCT, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.SOLVENT_WASHED, type), washing).setReq(solv), new FluidStack(Fluids.WATER, 250));
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.SOLVENT_ROASTED, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.SOLVENT_WASHED, type), washing).setReq(solv), new FluidStack(Fluids.WATER, 250));
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.SOLVENT_ARC, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.SOLVENT_WASHED, type), washing).setReq(solv), new FluidStack(Fluids.WATER, 250));

			int rad = 4;
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.RAD_BYPRODUCT, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.RAD_WASHED, type), washing).setReq(rad), new FluidStack(Fluids.WATER, 250));
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.RAD_ROASTED, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.RAD_WASHED, type), washing).setReq(rad), new FluidStack(Fluids.WATER, 250));
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.RAD_ARC, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.RAD_WASHED, type), washing).setReq(rad), new FluidStack(Fluids.WATER, 250));

			FluidStack primary = new FluidStack(Fluids.HYDROGEN, 250);
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_FIRST, type), bedrock), primary);
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_ROASTED, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_FIRST, type), bedrock), primary);
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_SULFURIC, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_FIRST, type), bedrock), primary);
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_NOSULFURIC, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_FIRST, type), bedrock), primary);
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_SOLVENT, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_FIRST, type), bedrock), primary);
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_NOSOLVENT, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_FIRST, type), bedrock), primary);
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_RAD, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_FIRST, type), bedrock), primary);
			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_NORAD, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.PRIMARY_FIRST, type), bedrock), primary);

			registerRecipe(new ComparableStack(ItemBedrockOreNew.make(BedrockOreGrade.CRUMBS, type)), new CrystallizerRecipe(ItemBedrockOreNew.make(BedrockOreGrade.BASE_WASHED, type), bedrock).setReq(64), new FluidStack(Fluids.SLOP, 1000));
		}

		FluidStack[] dyes = new FluidStack[] {new FluidStack(Fluids.WOODOIL, 100), new FluidStack(Fluids.FISHOIL, 100), new FluidStack(Fluids.LIGHTOIL, 100)};
		for(FluidStack dye : dyes) {
			registerRecipe(new OreDictStack(ANY_COAL_COKE.dust()),	new CrystallizerRecipe(DictFrame.fromOne(ModItems.chemical_dye, EnumChemDye.BLACK, 4), mixingTime).prod(0.15F), dye);
			registerRecipe(new OreDictStack(TI.dust()),		new CrystallizerRecipe(DictFrame.fromOne(ModItems.chemical_dye, EnumChemDye.WHITE, 4), mixingTime).prod(0.15F), dye);
			registerRecipe(new OreDictStack(IRON.dust()),	new CrystallizerRecipe(DictFrame.fromOne(ModItems.chemical_dye, EnumChemDye.RED, 4), mixingTime).prod(0.15F), dye);
			registerRecipe(new OreDictStack(W.dust()),		new CrystallizerRecipe(DictFrame.fromOne(ModItems.chemical_dye, EnumChemDye.YELLOW, 4), mixingTime).prod(0.15F), dye);
			registerRecipe(new OreDictStack(CU.dust()),		new CrystallizerRecipe(DictFrame.fromOne(ModItems.chemical_dye, EnumChemDye.GREEN, 4), mixingTime).prod(0.15F), dye);
			registerRecipe(new OreDictStack(CO.dust()),		new CrystallizerRecipe(DictFrame.fromOne(ModItems.chemical_dye, EnumChemDye.BLUE, 4), mixingTime).prod(0.15F), dye);
		}

		registerRecipe(new ComparableStack(DictFrame.fromOne(ModItems.oil_tar, EnumTarType.CRUDE)),		new CrystallizerRecipe(DictFrame.fromOne(ModItems.oil_tar, EnumTarType.WAX), 20),	new FluidStack(Fluids.CHLORINE, 250));
		registerRecipe(new ComparableStack(DictFrame.fromOne(ModItems.oil_tar, EnumTarType.CRACK)),		new CrystallizerRecipe(DictFrame.fromOne(ModItems.oil_tar, EnumTarType.WAX), 20),	new FluidStack(Fluids.CHLORINE, 100));
		registerRecipe(new ComparableStack(DictFrame.fromOne(ModItems.oil_tar, EnumTarType.PARAFFIN)),	new CrystallizerRecipe(DictFrame.fromOne(ModItems.oil_tar, EnumTarType.WAX), 20),	new FluidStack(Fluids.CHLORINE, 100));
		registerRecipe(new ComparableStack(DictFrame.fromOne(ModItems.oil_tar, EnumTarType.WAX)), 		new CrystallizerRecipe(new ItemStack(ModItems.pellet_charged), 200), 				new FluidStack(Fluids.IONGEL, 500));
		registerRecipe(new ComparableStack(DictFrame.fromOne(ModItems.oil_tar, EnumTarType.PARAFFIN)), 	new CrystallizerRecipe(new ItemStack(ModItems.pill_red), 200), 						new FluidStack(Fluids.ESTRADIOL, 250));

		registerRecipe(new OreDictStack(KEY_SAND), new CrystallizerRecipe(Blocks.clay, 20), new FluidStack(Fluids.COLLOID, 1_000));
		registerRecipe(new ComparableStack(ModBlocks.sand_mix, 1, EnumSandType.QUARTZ), new CrystallizerRecipe(new ItemStack(ModItems.ball_dynamite, 16), 20), new FluidStack(Fluids.NITROGLYCERIN, 1_000));
		registerRecipe(new OreDictStack(NETHERQUARTZ.dust()), new CrystallizerRecipe(new ItemStack(ModItems.ball_dynamite, 4), 20), new FluidStack(Fluids.NITROGLYCERIN, 250));



		// NTNH Recipes
		if(Loader.isModLoaded("appliedenergistics2")) {
		registerRecipe(new ComparableStack(Items.quartz, 1, 0), new CrystallizerRecipe(new ItemStack(GameRegistry.findItem("appliedenergistics2", "item.ItemMultiMaterial"), 1), 400).prod(0.0F), new FluidStack(Fluids.SULFURIC_ACID, 300));
		registerRecipe(new ComparableStack(GameRegistry.findItem("appliedenergistics2", "item.ItemMultiMaterial"), 1), new CrystallizerRecipe(new ItemStack(GameRegistry.findItem("appliedenergistics2", "item.ItemMultiMaterial"), 1, 1), 600).prod(0.0F), new FluidStack(Fluids.HYDROGEN, 300));
		registerRecipe(new ComparableStack(GameRegistry.findItem("appliedenergistics2", "item.ItemMultiMaterial"), 1, 1), new CrystallizerRecipe(new ItemStack(GameRegistry.findItem("buddingpolar", "budding_certus_quartz_block"), 1), 2_500).prod(0.0F).setReq(16), new FluidStack(Fluids.HYDROGEN, 300));
		}

		/// COMPAT CERTUS QUARTZ ///
		List<ItemStack> quartz = OreDictionary.getOres("crystalCertusQuartz");
		if(quartz != null && !quartz.isEmpty()) {
			ItemStack qItem = quartz.get(0).copy();
			qItem.stackSize = 12;
			registerRecipe(new OreDictStack("oreCertusQuartz"), new CrystallizerRecipe(qItem, baseTime));
		}

		/// COMPAT WHITE PHOSPHORUS DUST ///
		List<ItemStack> dustWhitePhosphorus = OreDictionary.getOres(P_WHITE.dust());
		if(dustWhitePhosphorus != null && !dustWhitePhosphorus.isEmpty()) {
			registerRecipe(new OreDictStack(P_WHITE.dust()), new CrystallizerRecipe(new ItemStack(ModItems.ingot_phosphorus), utilityTime), new FluidStack(Fluids.AROMATICS, 50));
		}

		/// COMPAT CINNABAR DUST ///
		List<ItemStack> dustCinnabar = OreDictionary.getOres(CINNABAR.dust());
		if(dustCinnabar != null && !dustCinnabar.isEmpty()) {
			registerRecipe(new OreDictStack(CINNABAR.dust()), new CrystallizerRecipe(new ItemStack(ModItems.cinnebar), utilityTime), new FluidStack(Fluids.PEROXIDE, 50));
		}

		registerRecipe(new ComparableStack(ModBlocks.moon_turf), new CrystallizerRecipe(new ItemStack(ModItems.chunk_ore, 1, EnumChunkType.MOONSTONE.ordinal()), 1200).setReq(16));
	
		registerMigratedRecipes1();
		registerMigratedRecipes2();
		registerMigratedRecipes3();
		registerMigratedRecipes4();
		registerMigratedRecipes5();
		registerMigratedRecipes6();
		registerMigratedRecipes7();
		registerMigratedRecipes8();
		registerMigratedRecipes9();
		registerMigratedRecipes10();
		registerMigratedRecipes11();
		registerMigratedRecipes12();
		registerMigratedRecipes13();
		registerMigratedRecipes14();
		registerMigratedRecipes15();
		registerMigratedRecipes16();
		registerMigratedRecipes17();
		registerMigratedRecipes18();
		registerMigratedRecipes19();
		registerMigratedRecipes20();
		registerMigratedRecipes21();
		registerMigratedRecipes22();
		registerMigratedRecipes23();
		registerMigratedRecipes24();
		registerMigratedRecipes25();
		registerMigratedRecipes26();
		registerMigratedRecipes27();
		registerMigratedRecipes28();
		registerMigratedRecipes29();
		registerMigratedRecipes30();
		registerMigratedRecipes31();
		registerMigratedRecipes32();
		registerMigratedRecipes33();
		registerMigratedRecipes34();
		registerMigratedRecipes35();
		registerMigratedRecipes36();
		registerMigratedRecipes37();
		registerMigratedRecipes38();
		registerMigratedRecipes39();
		registerMigratedRecipes40();
		registerMigratedRecipes41();
		registerMigratedRecipes42();
		registerMigratedRecipes43();
		registerMigratedRecipes44();
		registerMigratedRecipes45();
		registerMigratedRecipes46();
		removeObsoleteRecipes();
	}

	private void registerMigratedRecipes1() {
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1807), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1807), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2831), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2097), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2097), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2865), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2589), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2589), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2845), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1315), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1315), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2851), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		registerRecipe(Migrate.comp("appliedenergistics2:item.ItemMultiMaterial", 1, 1), new CrystallizerRecipe(Migrate.stack("buddingpolar:budding_certus_quartz_block"), 2500).setReq(16).prod(0.0F), Migrate.fluid("FLUORINE", 300));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2570), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2570), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2826), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2053), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2053), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2821), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1069), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1069), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2861), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 804), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 804), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2852), 200).setReq(1).prod(0.0F), Migrate.fluid("SAS3", 50));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1845), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1845), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2869), 200).setReq(1).prod(0.0F), Migrate.fluid("POLYTHYLENE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1044), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes2() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1044), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2836), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2305), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2305), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2817), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1586), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1586), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2866), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 785), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 785), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2833), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2072), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2072), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2840), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1050), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1050), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2842), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2337), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2337), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2849), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1309), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1309), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2845), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1580), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1580), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2860), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 779), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 779), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2827), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1542), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes3() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1542), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2822), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2343), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2343), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2855), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2078), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2078), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2846), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1813), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1813), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2837), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2608), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2608), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2864), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1574), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1574), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2854), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1548), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1548), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2828), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1328), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1328), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2864), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1075), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1075), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2867), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2602), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2602), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2858), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 810), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes4() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 810), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2858), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1838), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1838), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2862), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2312), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2312), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2824), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 817), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 817), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2865), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1284), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1284), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2820), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.ore("oreCoal", 1), Migrate.fluidType("PEROXIDE"));
		registerRecipe(Migrate.ore("oreCoal", 1), new CrystallizerRecipe(Migrate.stack("hbm:item.crystal_coal"), 600).setReq(1).prod(0.05000000074505806F), Migrate.fluid("SOLVENT", 500));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1031), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1031), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2823), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2059), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2059), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2827), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2601), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2601), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2857), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1063), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1063), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2855), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1795), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes5() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1795), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2819), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1327), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1327), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2863), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 798), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 798), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2846), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1296), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1296), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2832), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2324), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2324), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2836), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1794), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1794), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2818), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2356), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2356), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2868), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2091), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2091), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2859), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1826), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1826), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2850), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1561), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1561), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2841), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2306), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes6() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2306), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2818), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1844), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1844), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2868), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 786), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 786), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2834), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1043), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1043), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2835), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.ore("oreBeryllium", 1), Migrate.fluidType("PEROXIDE"));
		registerRecipe(Migrate.ore("oreBeryllium", 1), new CrystallizerRecipe(Migrate.stack("hbm:item.crystal_beryllium"), 600).setReq(1).prod(0.05000000074505806F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1833), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1833), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2857), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 797), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 797), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2845), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2317), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2317), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2829), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1062), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1062), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2854), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1051), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1051), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2843), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1568), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes7() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1568), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2848), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1308), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1308), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2844), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2350), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2350), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2862), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2098), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2098), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2866), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.ore("oreUranium", 1), Migrate.fluidType("SULFURIC_ACID"));
		registerRecipe(Migrate.ore("oreUranium", 1), new CrystallizerRecipe(Migrate.stack("hbm:item.crystal_uranium"), 600).setReq(1).prod(0.05000000074505806F), Migrate.fluid("NITRIC_ACID", 500));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1297), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1297), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2833), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1032), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1032), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2824), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1303), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1303), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2839), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1573), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1573), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2853), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.ore("oreZinc", 1), Migrate.fluidType("NITRIC_ACID"));
		registerRecipe(Migrate.ore("oreZinc", 1), new CrystallizerRecipe(Migrate.stack("hbm:item.crystal_zinc"), 600).setReq(1).prod(0.05000000074505806F), Migrate.fluid("SULFURIC_ACID", 500));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1314), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes8() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1314), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2850), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2588), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2588), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2844), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 811), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 811), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2859), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 778), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 778), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2826), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2052), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2052), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2820), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2577), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2577), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2833), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1038), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1038), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2830), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1283), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1283), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2819), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1579), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1579), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2859), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2582), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2582), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2838), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1049), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes9() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1049), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2841), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1076), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1076), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2868), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2571), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2571), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2827), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1831), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1831), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2855), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1045), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1045), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2837), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 773), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 773), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2821), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2319), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2319), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2831), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1555), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1555), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2835), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1820), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1820), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2844), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 780), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 780), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2828), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1310), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes10() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1310), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2846), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 791), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 791), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2839), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1056), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1056), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2848), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1321), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1321), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2857), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1290), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1290), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2826), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2564), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2564), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2820), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2065), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2065), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2833), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1800), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1800), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2824), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2085), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2085), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2853), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2584), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2584), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2840), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1566), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes11() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1566), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2846), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2096), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2096), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2864), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1025), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1025), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2817), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2330), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2330), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2842), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1036), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1036), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2828), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2595), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2595), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2851), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1301), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1301), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2837), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2054), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2054), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2822), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1818), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1818), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2842), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2332), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2332), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2844), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1572), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes12() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1572), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2852), 200).setReq(1).prod(0.0F), Migrate.fluid("SAS3", 50));
		removeRecipe(Migrate.ore("oreGold", 1), Migrate.fluidType("PEROXIDE"));
		registerRecipe(Migrate.ore("oreGold", 1), new CrystallizerRecipe(Migrate.stack("hbm:item.crystal_gold"), 600).setReq(1).prod(0.05000000074505806F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2578), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2578), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2834), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 790), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 790), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2838), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1840), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1840), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2864), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2313), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2313), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2825), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1796), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1796), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2820), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.ore("oreRareEarth", 1), Migrate.fluidType("SULFURIC_ACID"));
		registerRecipe(Migrate.ore("oreRareEarth", 1), new CrystallizerRecipe(Migrate.stack("hbm:item.crystal_rare"), 600).setReq(1).prod(0.05000000074505806F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2310), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2310), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2822), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 812), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 812), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2860), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1077), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes13() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1077), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2869), 200).setReq(1).prod(0.0F), Migrate.fluid("POLYTHYLENE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2575), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2575), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2831), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1329), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1329), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2865), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1288), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1288), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2824), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1575), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1575), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2855), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2089), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2089), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2857), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2348), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2348), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2860), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1033), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1033), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2825), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2061), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2061), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2829), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1055), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1055), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2847), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1553), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes14() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1553), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2833), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1824), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1824), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2848), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2597), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2597), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2853), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2083), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2083), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2851), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.ore("ingotMalachite", 1), Migrate.fluidType("COPPERSULFATE"));
		registerRecipe(Migrate.ore("ingotMalachite", 1), new CrystallizerRecipe(Migrate.stack("hbm:item.crystal_copper"), 600).setReq(1).prod(0.10000000149011612F), Migrate.fluid("COPPERSULFATE", 400));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 768), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 768), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2816), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2067), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2067), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2835), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1320), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1320), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2856), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2354), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2354), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2866), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1802), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1802), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2826), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1537), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes15() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1537), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2817), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2591), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2591), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2847), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1805), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1805), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2829), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 799), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 799), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2847), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2092), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2092), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2860), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1563), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1563), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2843), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1298), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1298), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2834), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2613), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2613), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2869), 200).setReq(1).prod(0.0F), Migrate.fluid("POLYTHYLENE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 777), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 777), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2825), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2304), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2304), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2816), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1559), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes16() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1559), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2839), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2569), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2569), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2825), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2345), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2345), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2857), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2326), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2326), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2838), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1064), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1064), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2856), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1581), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1581), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2861), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2610), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2610), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2866), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1294), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1294), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2830), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2609), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2609), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2865), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1827), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1827), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2851), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:tile.stone_gneiss", 1, 0), Migrate.fluidType("PEROXIDE"));
	}


	private void registerMigratedRecipes17() {
		registerRecipe(Migrate.comp("hbm:tile.stone_gneiss", 1, 0), new CrystallizerRecipe(Migrate.stack("hbm:item.powder_lithium"), 100).setReq(1).prod(0.25F), Migrate.fluid("HCL", 500));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2058), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2058), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2826), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1793), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1793), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2817), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2323), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2323), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2835), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1541), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1541), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2821), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2048), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2048), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2816), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1562), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1562), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2842), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.ore("oreNiobium", 1), Migrate.fluidType("SULFURIC_ACID"));
		registerRecipe(Migrate.ore("oreNiobium", 1), new CrystallizerRecipe(Migrate.stack("hbm:item.crystal_niobium"), 600).setReq(1).prod(0.05000000074505806F), Migrate.fluid("RADIOSOLVENT", 500));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1316), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1316), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2852), 200).setReq(1).prod(0.0F), Migrate.fluid("SAS3", 50));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2357), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2357), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2869), 200).setReq(1).prod(0.0F), Migrate.fluid("POLYTHYLENE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1815), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes18() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1815), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2839), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2080), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2080), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2848), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1307), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1307), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2843), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1042), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1042), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2834), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1837), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1837), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2861), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1540), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1540), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2820), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1550), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1550), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2830), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1285), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1285), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2821), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2600), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2600), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2856), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2070), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2070), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2838), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1073), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes19() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1073), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2865), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2335), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2335), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2847), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1289), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1289), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2825), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1792), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1792), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2816), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2049), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2049), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2817), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2574), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2574), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2830), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2336), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2336), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2848), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1576), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1576), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2856), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1311), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1311), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2847), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2101), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2101), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2869), 200).setReq(1).prod(0.0F), Migrate.fluid("POLYTHYLENE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1024), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes20() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1024), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2816), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 794), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 794), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2842), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2596), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2596), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2852), 200).setReq(1).prod(0.0F), Migrate.fluid("SAS3", 50));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2071), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2071), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2839), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1554), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1554), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2834), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1814), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1814), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2838), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2079), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2079), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2847), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1806), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1806), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2830), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1549), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1549), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2829), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1059), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1059), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2851), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1819), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes21() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1819), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2843), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2344), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2344), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2856), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2093), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2093), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2861), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1828), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1828), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2852), 200).setReq(1).prod(0.0F), Migrate.fluid("SAS3", 50));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1797), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1797), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2821), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2353), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2353), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2865), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 821), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 821), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2869), 200).setReq(1).prod(0.0F), Migrate.fluid("POLYTHYLENE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2057), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2057), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2825), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2587), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2587), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2843), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2322), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2322), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2834), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 816), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes22() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 816), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2864), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1302), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1302), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2838), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2088), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2088), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2856), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1585), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1585), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2865), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1589), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1589), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2869), 200).setReq(1).prod(0.0F), Migrate.fluid("POLYTHYLENE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 803), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 803), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2851), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.ore("oreIron", 1), Migrate.fluidType("PEROXIDE"));
		registerRecipe(Migrate.ore("oreIron", 1), new CrystallizerRecipe(Migrate.stack("hbm:item.crystal_iron"), 600).setReq(1).prod(0.05000000074505806F), Migrate.fluid("SULFURIC_ACID", 500));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2084), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2084), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2852), 200).setReq(1).prod(0.0F), Migrate.fluid("SAS3", 50));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2565), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2565), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2821), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2561), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2561), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2817), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2349), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes23() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2349), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2861), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1567), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1567), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2847), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1324), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1324), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2860), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1037), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1037), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2829), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1536), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1536), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2816), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1801), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1801), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2825), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2331), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2331), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2843), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2066), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2066), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2834), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2583), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2583), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2839), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 772), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 772), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2820), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2605), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes24() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2605), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2861), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2318), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2318), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2830), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2309), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2309), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2821), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1841), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1841), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2865), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1046), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1046), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2838), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1832), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1832), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2856), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.ore("oreSchrabidium", 1), Migrate.fluidType("SULFURIC_ACID"));
		registerRecipe(Migrate.ore("oreSchrabidium", 1), new CrystallizerRecipe(Migrate.stack("hbm:item.crystal_schrabidium"), 600).setReq(1).prod(0.05000000074505806F), Migrate.fluid("RADIOSOLVENT", 500));
		registerRecipe(Migrate.ore("ingotRichMagma", 1), new CrystallizerRecipe(Migrate.stack("hbm:item.powder_caesium"), 600).setReq(9).prod(0.0F), Migrate.fluid("RADIOSOLVENT", 5000));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 781), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 781), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2829), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1810), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1810), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2834), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2340), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2340), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2852), 200).setReq(1).prod(0.0F), Migrate.fluid("SAS3", 50));
	}


	private void registerMigratedRecipes25() {
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1068), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1068), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2860), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1333), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1333), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2869), 200).setReq(1).prod(0.0F), Migrate.fluid("POLYTHYLENE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1280), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1280), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2816), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1545), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1545), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2825), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2075), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2075), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2843), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.scrap_oil", 1, 0), Migrate.fluidType("RADIOSOLVENT"));
		registerRecipe(Migrate.comp("hbm:item.scrap_oil", 1, 0), new CrystallizerRecipe(Migrate.stack("hbm:item.nugget_arsenic"), 100).setReq(16).prod(0.31000001192092896F), Migrate.fluid("SOLVENT", 100));
		registerRecipe(Migrate.comp("hbm:item.powder_ash", 1, 0), new CrystallizerRecipe(Migrate.stack("hbm:item.nugget_arsenic"), 100).setReq(4).prod(0.05000001192092896F), Migrate.fluid("SOLVENT", 100));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1047), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1047), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2839), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 801), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 801), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2849), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1829), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1829), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2853), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1583), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes26() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1583), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2863), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2321), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2321), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2833), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 782), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 782), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2830), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1539), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1539), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2819), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2056), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2056), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2824), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 820), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 820), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2868), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1066), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1066), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2858), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2586), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2586), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2842), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2567), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2567), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2823), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.ore("oreTungsten", 1), Migrate.fluidType("SULFURIC_ACID"));
		registerRecipe(Migrate.ore("oreTungsten", 1), new CrystallizerRecipe(Migrate.stack("hbm:item.crystal_tungsten"), 600).setReq(1).prod(0.05000000074505806F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1558), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes27() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1558), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2838), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2592), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2592), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2848), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2100), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2100), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2868), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1299), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1299), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2835), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1564), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1564), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2844), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1331), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1331), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2867), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2327), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2327), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2839), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2094), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2094), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2862), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 795), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 795), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2843), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1823), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1823), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2847), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1293), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes28() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1293), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2829), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1028), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1028), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2820), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2062), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2062), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2830), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1287), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1287), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2823), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2334), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2334), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2846), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1306), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1306), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2842), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1816), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1816), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2840), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1053), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1053), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2845), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1552), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1552), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2832), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2069), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2069), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2837), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1835), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes29() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1835), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2859), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 807), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 807), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2855), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1570), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1570), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2850), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2580), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2580), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2836), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1305), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1305), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2841), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2315), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2315), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2827), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2599), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2599), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2855), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2050), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2050), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2818), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 788), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 788), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2836), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1072), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1072), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2864), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.ore("oreLead", 1), Migrate.fluidType("PEROXIDE"));
	}


	private void registerMigratedRecipes30() {
		registerRecipe(Migrate.ore("oreLead", 1), new CrystallizerRecipe(Migrate.stack("hbm:item.crystal_lead"), 600).setReq(1).prod(0.05000000074505806F), Migrate.fluid("NITRIC_ACID", 500));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1804), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1804), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2828), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1318), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1318), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2854), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2346), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2346), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2858), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1286), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1286), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2822), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1571), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1571), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2851), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1836), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1836), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2860), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1551), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1551), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2831), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2611), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2611), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2867), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2081), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2081), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2849), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1041), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes31() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1041), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2833), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 776), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 776), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2824), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2314), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2314), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2826), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 808), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 808), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2856), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2579), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2579), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2835), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.nickel_salts", 1, 0), Migrate.fluidType("NITRIC_ACID"));
		registerRecipe(Migrate.comp("hbm:item.nickel_salts", 1, 0), new CrystallizerRecipe(Migrate.stack("hbm:item.crystal_nickel"), 600).setReq(2).prod(0.0F), Migrate.fluid("NITRIC_ACID", 500));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1330), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1330), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2866), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 775), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 775), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2823), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2604), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2604), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2860), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1546), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1546), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2826), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2593), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes32() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2593), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2849), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1054), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1054), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2846), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1319), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1319), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2855), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1811), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1811), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2835), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1281), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1281), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2817), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2328), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2328), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2840), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1292), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1292), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2828), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1557), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1557), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2837), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1822), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1822), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2846), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1040), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1040), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2832), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2339), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes33() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2339), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2851), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 789), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 789), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2837), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2566), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2566), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2822), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1029), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1029), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2821), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2063), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2063), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2831), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1584), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1584), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2864), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2560), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2560), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2816), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1065), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1065), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2857), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1060), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1060), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2852), 200).setReq(1).prod(0.0F), Migrate.fluid("SAS3", 50));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1325), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1325), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2861), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 800), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes34() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 800), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2848), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.ore("orePlutonium", 1), Migrate.fluidType("SULFURIC_ACID"));
		registerRecipe(Migrate.ore("orePlutonium", 1), new CrystallizerRecipe(Migrate.stack("hbm:item.crystal_plutonium"), 600).setReq(1).prod(0.05000000074505806F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1544), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1544), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2824), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1332), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1332), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2868), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2308), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2308), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2820), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 769), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 769), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2817), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1067), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1067), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2859), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2606), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2606), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2862), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2341), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2341), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2853), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1034), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1034), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2826), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1798), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes35() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1798), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2822), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1809), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1809), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2833), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1027), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1027), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2819), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2352), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2352), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2864), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2074), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2074), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2842), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2076), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2076), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2844), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2087), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2087), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2855), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2562), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2562), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2818), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 813), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 813), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2861), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1588), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1588), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2868), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2573), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes36() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2573), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2829), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1323), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1323), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2859), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 802), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 802), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2850), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1312), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1312), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2848), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 771), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 771), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2819), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1577), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1577), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2857), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1842), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1842), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2866), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1058), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1058), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2850), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.ore("oreFluorite", 1), Migrate.fluidType("PEROXIDE"));
		registerRecipe(Migrate.ore("oreFluorite", 1), new CrystallizerRecipe(Migrate.stack("hbm:item.crystal_fluorite"), 600).setReq(1).prod(0.05000000074505806F), Migrate.fluid("SULFURIC_ACID", 500));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1304), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1304), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2840), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1799), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes37() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1799), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2823), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2064), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2064), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2832), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 809), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 809), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2857), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 793), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 793), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2841), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1326), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1326), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2862), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1061), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1061), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2853), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.ore("oreCopper", 1), Migrate.fluidType("PEROXIDE"));
		registerRecipe(Migrate.ore("oreCopper", 1), new CrystallizerRecipe(Migrate.stack("hbm:item.crystal_copper"), 600).setReq(1).prod(0.05000000074505806F), Migrate.fluid("SULFURIC_ACID", 500));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 774), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 774), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2822), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2603), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2603), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2859), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2307), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2307), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2819), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 815), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes38() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 815), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2863), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2316), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2316), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2828), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2581), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2581), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2837), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 806), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 806), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2854), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1547), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1547), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2827), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1282), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1282), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2818), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2338), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2338), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2850), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1039), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1039), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2831), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2099), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2099), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2867), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 784), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 784), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2832), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1569), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes39() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1569), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2849), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1834), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1834), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2858), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1071), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1071), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2863), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2051), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2051), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2819), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 818), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 818), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2866), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1030), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1030), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2822), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1295), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1295), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2831), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 796), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 796), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2844), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 787), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 787), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2835), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2590), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2590), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2846), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1560), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes40() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1560), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2840), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1074), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1074), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2866), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1052), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1052), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2844), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2325), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2325), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2837), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2568), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2568), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2824), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 819), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 819), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2867), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1582), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1582), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2862), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1317), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1317), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2853), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1587), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1587), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2867), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2563), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2563), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2819), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1803), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes41() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1803), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2827), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2090), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2090), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2858), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1300), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1300), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2836), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2585), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2585), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2841), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2060), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2060), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2828), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2068), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2068), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2836), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2082), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2082), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2850), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1538), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1538), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2818), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1825), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1825), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2849), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1035), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1035), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2827), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 783), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes42() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 783), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2831), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2607), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2607), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2863), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1565), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1565), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2845), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2355), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2355), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2867), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2612), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2612), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2868), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1830), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1830), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2854), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2347), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2347), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2859), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1817), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1817), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2841), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2333), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2333), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2845), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1070), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1070), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2862), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1543), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes43() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1543), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2823), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1808), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1808), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2832), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2598), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2598), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2854), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2311), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2311), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2823), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1839), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1839), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2863), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 805), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 805), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2853), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 814), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 814), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2862), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2073), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2073), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2841), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2077), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2077), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2845), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2576), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2576), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2832), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1291), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes44() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1291), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2827), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1026), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1026), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2818), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1812), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1812), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2836), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2055), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2055), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2823), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2095), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2095), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2863), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("appliedenergistics2:item.ItemMultiMaterial", 1, 0), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("appliedenergistics2:item.ItemMultiMaterial", 1, 0), new CrystallizerRecipe(Migrate.stack("appliedenergistics2:item.ItemMultiMaterial", 1, 1), 600).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 300));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2342), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2342), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2854), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2572), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2572), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2828), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1048), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1048), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2840), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1578), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1578), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2858), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1313), Migrate.fluidType("HYDROGEN"));
	}


	private void registerMigratedRecipes45() {
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1313), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2849), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2320), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2320), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2832), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1057), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1057), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2849), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1843), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1843), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2867), 200).setReq(1).prod(0.0F), Migrate.fluid("HCL", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 770), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 770), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2818), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2594), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2594), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2850), 200).setReq(1).prod(0.0F), Migrate.fluid("KMnO4", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1556), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1556), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2836), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2329), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2329), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2841), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		registerRecipe(Migrate.ore("dustIron", 1), new CrystallizerRecipe(Migrate.stack("hbm:item.powder_molysite"), 1000).setReq(2).prod(0.0F), Migrate.fluid("CHLORINE", 500));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1322), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1322), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2858), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1821), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 1821), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2845), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
	}


	private void registerMigratedRecipes46() {
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2086), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2086), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2854), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 792), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 792), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2840), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
		removeRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2351), Migrate.fluidType("HYDROGEN"));
		registerRecipe(Migrate.comp("hbm:item.bedrock_ore", 1, 2351), new CrystallizerRecipe(Migrate.stack("hbm:item.bedrock_ore", 1, 2863), 200).setReq(1).prod(0.0F), Migrate.fluid("FLUORINE", 250));
	}


	public static CrystallizerRecipe getOutput(ItemStack stack, FluidType type) {

		if(stack == null || stack.getItem() == null)
			return null;

		ComparableStack comp = new ComparableStack(stack.getItem(), 1, stack.getItemDamage());
		Pair compKey = new Pair(comp, type);

		if(recipes.containsKey(compKey)) return recipes.get(compKey);

		String[] dictKeys = comp.getDictKeys();

		for(String key : dictKeys) {
			Pair dictKey = new Pair(new OreDictStack(key), type);
			if(recipes.containsKey(dictKey)) return recipes.get(dictKey);
		}

		comp.meta = OreDictionary.WILDCARD_VALUE;
		if(recipes.containsKey(compKey)) return recipes.get(compKey);

		return null;
	}

	public static int getAmount(ItemStack stack) {

		if(stack == null || stack.getItem() == null) return 0;

		ComparableStack comp = new ComparableStack(stack.getItem(), 1, stack.getItemDamage());
		if(amounts.containsKey(comp)) return amounts.get(comp);

		String[] dictKeys = comp.getDictKeys();

		for(String key : dictKeys) {
			OreDictStack od = new OreDictStack(key);
			if(amounts.containsKey(od)) return amounts.get(od);
		}

		comp.meta = OreDictionary.WILDCARD_VALUE;
		if(amounts.containsKey(comp)) return amounts.get(comp);

		return 0;
	}

	public static HashMap getRecipes() {

		HashMap<Object, Object> recipes = new HashMap<Object, Object>();

		for(Entry<Pair<AStack, FluidType>, CrystallizerRecipe> entry : CrystallizerRecipes.recipes.entrySet()) {

			CrystallizerRecipe recipe = entry.getValue();

			Pair<AStack, FluidType> key = entry.getKey();
			Object input = key.getKey();
			FluidType acid = key.getValue();

			if(input instanceof OreDictStack) {
				OreDictStack stack = ((OreDictStack) input).copy(recipe.itemAmount);
				recipes.put(new Object[] {ItemFluidIcon.make(acid, recipe.acidAmount), stack}, recipe.output);
			} else {
				ComparableStack stack = ((ComparableStack) input);
				stack = (ComparableStack) stack.copy(recipe.itemAmount);
				if(stack.item == ModItems.scrap_plastic) continue;
				recipes.put(new Object[] {ItemFluidIcon.make(acid, recipe.acidAmount), stack}, recipe.output);
			}
		}

		return recipes;
	}

	public static void registerRecipe(AStack input, CrystallizerRecipe recipe) {
		registerRecipe(input, recipe, new FluidStack(Fluids.PEROXIDE, 500));
	}

	public static void registerRecipe(AStack input, CrystallizerRecipe recipe, FluidStack stack) {
		recipe.acidAmount = stack.fill;
		recipes.put(new Pair(input, stack.type), recipe);
		amounts.put(input, recipe.itemAmount);
	}

	/** Removes the recipe for the given input and acid type. */
	public static void removeRecipe(AStack input, FluidType fluid) {
		recipes.remove(new Pair(input, fluid));
		for(Pair<AStack, FluidType> key : recipes.keySet()) {
			if(key.getKey().equals(input)) return;
		}
		amounts.remove(input);
	}

	public static class CrystallizerRecipe {
		public int acidAmount;
		public int itemAmount = 1;
		public int duration;
		public float productivity = 0F;
		public ItemStack output;

		public CrystallizerRecipe(Block output, int duration) { this(new ItemStack(output), duration); }
		public CrystallizerRecipe(Item output, int duration) { this(new ItemStack(output), duration); }

		public CrystallizerRecipe setReq(int amount) {
			this.itemAmount = amount;
			return this;
		}

		public CrystallizerRecipe(ItemStack output, int duration) {
			this.output = output;
			this.duration = duration;
			this.acidAmount = 500;
		}

		public CrystallizerRecipe prod(float productivity) {
			this.productivity = productivity;
			return this;
		}
	}

	@Override
	public String getFileName() {
		return "hbmCrystallizer.json";
	}

	@Override
	public Object getRecipeObject() {
		return recipes;
	}

	@Override
	public void readRecipe(JsonElement recipe) {
		JsonObject obj = (JsonObject) recipe;

		ItemStack output = this.readItemStack(obj.get("output").getAsJsonArray());
		AStack input = this.readAStack(obj.get("input").getAsJsonArray());
		FluidStack fluid = this.readFluidStack(obj.get("fluid").getAsJsonArray());
		int duration = obj.get("duration").getAsInt();

		CrystallizerRecipe cRecipe = new CrystallizerRecipe(output, duration).setReq(input.stacksize);
		input.stacksize = 1;
		cRecipe.acidAmount = fluid.fill;
		this.registerRecipe(input, cRecipe, fluid);

		if(obj.has("productivity")) cRecipe.prod(obj.get("productivity").getAsFloat());
	}

	@Override
	public void writeRecipe(Object recipe, JsonWriter writer) throws IOException {
		Entry<Pair, CrystallizerRecipe> rec = (Entry<Pair, CrystallizerRecipe>) recipe;
		CrystallizerRecipe cRecipe = rec.getValue();
		if(cRecipe.output == null || cRecipe.output.getItem() == null) return;
		Pair<AStack, FluidType> pair = rec.getKey();
		AStack input = pair.getKey().copy();
		input.stacksize = cRecipe.itemAmount;
		FluidStack fluid = new FluidStack(pair.value, cRecipe.acidAmount);

		writer.name("duration").value(cRecipe.duration);
		writer.name("fluid");
		this.writeFluidStack(fluid, writer);
		writer.name("input");
		this.writeAStack(input, writer);
		writer.name("output");
		this.writeItemStack(cRecipe.output, writer);
		writer.name("productivity").value(cRecipe.productivity);
	}

	@Override
	public void deleteRecipes() {
		recipes.clear();
		amounts.clear();
	}

	@Override
	public String getComment() {
		return "The acidizer also supports stack size requirements for input items, eg. the cadmium recipe requires 10 willow leaves.";
	}

	private void removeObsoleteRecipes() {
		removeRecipe(Migrate.comp("hbm:item.powder_calcium", 1, 0), Migrate.fluidType("REDMUD"));
	}
}
