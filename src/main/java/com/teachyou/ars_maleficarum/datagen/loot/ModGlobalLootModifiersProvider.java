package com.teachyou.ars_maleficarum.datagen.loot;

import com.teachyou.ars_maleficarum.ArsMaleficarum;
import com.teachyou.ars_maleficarum.items.ModItems;
import com.teachyou.ars_maleficarum.loot.AddItemModifier;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;

import java.util.concurrent.CompletableFuture;

public class ModGlobalLootModifiersProvider extends GlobalLootModifierProvider {
    public ModGlobalLootModifiersProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, ArsMaleficarum.MOD_ID);
    }

    @Override
    protected void start() {
        add(
                "sage_seeds_from_short_grass",
                new AddItemModifier(
                        new LootItemCondition[]{
                                LootTableIdCondition.builder(ResourceLocation.withDefaultNamespace("blocks/short_grass")).build()
                        },
                        ModItems.SAGE_SEED.get(),
                        0.1F
                )
        );

        add(
                "sage_seeds_from_tall_grass",
                new AddItemModifier(
                        new LootItemCondition[]{
                                LootTableIdCondition.builder(ResourceLocation.withDefaultNamespace("blocks/tall_grass")).build()
                        },
                        ModItems.SAGE_SEED.get(),
                        0.1F
                )
        );

        add(
                "marigold_seeds_from_short_grass",
                new AddItemModifier(
                        new LootItemCondition[]{
                                LootTableIdCondition.builder(ResourceLocation.withDefaultNamespace("blocks/short_grass")).build()
                        },
                        ModItems.SAGE_SEED.get(),
                        0.1F
                )
        );

        add(
                "marigold_seeds_from_tall_grass",
                new AddItemModifier(
                        new LootItemCondition[]{
                                LootTableIdCondition.builder(ResourceLocation.withDefaultNamespace("blocks/tall_grass")).build()
                        },
                        ModItems.SAGE_SEED.get(),
                        0.1F
                )
        );
    }
}