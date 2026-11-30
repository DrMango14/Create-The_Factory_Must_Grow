/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.worldgen;

import com.drmangotea.tfmg.TFMG;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class TFMGBiomeModifiers {
    public static final ResourceKey<BiomeModifier>
            OIL_DEPOSIT = key("oil_deposit"),
            OIL_WELL = key("oil_well"),
            LEAD_ORE = key("lead_ore"),
            NICKEL_ORE = key("nickel_ore"),
            LITHIUM_ORE = key("lithium_ore"),
            BAUXITE = key("bauxite"),
            GALENA = key("galena"),
            LIGNITE = key("lignite"),
            FIRECLAY = key("fireclay"),
            SULFUR = key("sulfur"),
            NETHER_FIRECLAY = key("nether_fireclay");

    private static ResourceKey<BiomeModifier> key(String name) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, TFMG.asResource(name));
    }

    public static void bootstrap(BootstrapContext<BiomeModifier> ctx) {
        HolderGetter<Biome> biomeLookup = ctx.lookup(Registries.BIOME);
        HolderSet<Biome> isOverworld = biomeLookup.getOrThrow(BiomeTags.IS_OVERWORLD);
        HolderSet<Biome> isNether = biomeLookup.getOrThrow(BiomeTags.IS_NETHER);


        HolderSet<Biome> isDesert = biomeLookup.getOrThrow(BiomeTags.HAS_DESERT_PYRAMID);
        HolderGetter<PlacedFeature> featureLookup = ctx.lookup(Registries.PLACED_FEATURE);

        Holder<PlacedFeature> oilDeposit = featureLookup.getOrThrow(TFMGPlacedFeatures.OIL_DEPOSIT);
        Holder<PlacedFeature> oilWell = featureLookup.getOrThrow(TFMGPlacedFeatures.OIL_WELL);

        Holder<PlacedFeature> leadOre = featureLookup.getOrThrow(TFMGPlacedFeatures.LEAD_ORE);
        Holder<PlacedFeature> nickelOre = featureLookup.getOrThrow(TFMGPlacedFeatures.NICKEL_ORE);
        Holder<PlacedFeature> lithiumOre = featureLookup.getOrThrow(TFMGPlacedFeatures.LITHIUM_ORE);
        Holder<PlacedFeature> bauxite = featureLookup.getOrThrow(TFMGPlacedFeatures.BAUXITE);
        Holder<PlacedFeature> galena = featureLookup.getOrThrow(TFMGPlacedFeatures.GALENA);
        Holder<PlacedFeature> lignite = featureLookup.getOrThrow(TFMGPlacedFeatures.LIGNITE);
        Holder<PlacedFeature> fireclay = featureLookup.getOrThrow(TFMGPlacedFeatures.FIRECLAY);
        Holder<PlacedFeature> sulfur = featureLookup.getOrThrow(TFMGPlacedFeatures.SULFUR);
        Holder<PlacedFeature> netherFireclay = featureLookup.getOrThrow(TFMGPlacedFeatures.NETHER_FIRECLAY);


        ctx.register(OIL_DEPOSIT,addOre(isOverworld, oilDeposit));
        ctx.register(OIL_WELL,addOilWell(isDesert, oilWell));

        ctx.register(LEAD_ORE, addOre(isOverworld, leadOre));
        ctx.register(NICKEL_ORE, addOre(isOverworld, nickelOre));
        ctx.register(LITHIUM_ORE, addOre(isOverworld, lithiumOre));

        ctx.register(BAUXITE, addOre(isOverworld, bauxite));
        ctx.register(GALENA, addOre(isOverworld, galena));
        ctx.register(LIGNITE, addOre(isOverworld, lignite));
        ctx.register(FIRECLAY, addOre(isOverworld, fireclay));

        ctx.register(SULFUR, addOre(isNether, sulfur));
        ctx.register(NETHER_FIRECLAY, addOre(isNether, netherFireclay));
    }

    private static BiomeModifiers.AddFeaturesBiomeModifier addOre(HolderSet<Biome> biomes, Holder<PlacedFeature> feature) {
        return new BiomeModifiers.AddFeaturesBiomeModifier(biomes, HolderSet.direct(feature), GenerationStep.Decoration.UNDERGROUND_ORES);
    }

    private static BiomeModifiers.AddFeaturesBiomeModifier addOilWell(HolderSet<Biome> biomes, Holder<PlacedFeature> feature) {
        return new BiomeModifiers.AddFeaturesBiomeModifier(biomes, HolderSet.direct(feature), GenerationStep.Decoration.FLUID_SPRINGS);
    }

}
