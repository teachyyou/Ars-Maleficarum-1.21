package com.teachyou.ars_maleficarum.datagen.loot;

import com.teachyou.ars_maleficarum.blocks.ModBlocks;
import com.teachyou.ars_maleficarum.blocks.custom.crops.HerbCropBlock;
import com.teachyou.ars_maleficarum.items.ModItems;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class ModBlockLootTables extends BlockLootSubProvider {

    private final HolderLookup.Provider registries;

    public ModBlockLootTables(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
        this.registries = registries;
    }

    private Holder<Enchantment> fortune() {
        return registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE);
    }

    @Override
    protected void generate() {
        generateSageCropDrop();
        generateMarigoldCropDrop();
    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream()
                .map(block -> (Block) block.get())
                .toList();
    }

    protected void generateSageCropDrop() {
        LootItemCondition.Builder fullyGrownCondition = LootItemBlockStatePropertyCondition
                .hasBlockStateProperties(ModBlocks.SAGE_CROP.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(HerbCropBlock.AGE, 3));

        add(
                ModBlocks.SAGE_CROP.get(),
                createCropDropsWithExtraItem(
                        ModBlocks.SAGE_CROP.get(),
                        ModItems.SAGE_FLOWER.get(),
                        ModItems.SAGE_LEAF.get(),
                        ModItems.SAGE_SEED.get(),
                        fullyGrownCondition,
                        0.53247F,
                        3
                )
        );
    }

    protected void generateMarigoldCropDrop() {
        LootItemCondition.Builder fullyGrownCondition = LootItemBlockStatePropertyCondition
                .hasBlockStateProperties(ModBlocks.MARIGOLD_CROP.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(HerbCropBlock.AGE, 3));

        add(
                ModBlocks.MARIGOLD_CROP.get(),
                createCropDrops(
                        ModBlocks.MARIGOLD_CROP.get(),
                        ModItems.MARIGOLD_FLOWER.get(),
                        ModItems.MARIGOLD_SEED.get(),
                        fullyGrownCondition
                )
        );
    }

    protected LootTable.Builder createSimpleCropDrop(
            Block cropBlock,
            Item grownCropItem,
            Item seedItem,
            LootItemCondition.Builder grownCropCondition
    ) {
        return applyExplosionDecay(
                cropBlock,
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(grownCropItem)
                                        .when(grownCropCondition)
                                        .otherwise(LootItem.lootTableItem(seedItem))))
        );
    }

    protected LootTable.Builder createSimpleDrop(Block block, Item item) {
        return applyExplosionDecay(
                block,
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(item)))
        );
    }

    protected LootTable.Builder createCropDropsWithExtraItem(
            Block cropBlock,
            Item grownCropItem,
            Item extraCropItem,
            Item seedItem,
            LootItemCondition.Builder grownCropCondition,
            float fortuneSeedProbability,
            int extraSeedRolls
    ) {
        return applyExplosionDecay(
                cropBlock,
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(grownCropItem)
                                        .when(grownCropCondition)
                                        .otherwise(LootItem.lootTableItem(seedItem))))
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(extraCropItem)
                                        .when(grownCropCondition)
                                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(0, 1)))))
                        .withPool(LootPool.lootPool()
                                .when(grownCropCondition)
                                .add(LootItem.lootTableItem(seedItem)
                                        .apply(ApplyBonusCount.addBonusBinomialDistributionCount(
                                                fortune(),
                                                fortuneSeedProbability,
                                                extraSeedRolls
                                        ))))
        );
    }

    protected LootTable.Builder createCropDropsWithRareExtraItem(
            Block cropBlock,
            Item grownCropItem,
            Item rareCropItem,
            Item seedItem,
            LootItemCondition.Builder grownCropCondition,
            float rareItemChance,
            float fortuneSeedProbability,
            int extraSeedRolls
    ) {
        return applyExplosionDecay(
                cropBlock,
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(grownCropItem)
                                        .when(grownCropCondition)
                                        .otherwise(LootItem.lootTableItem(seedItem))))
                        .withPool(LootPool.lootPool()
                                .when(grownCropCondition)
                                .add(LootItem.lootTableItem(rareCropItem)
                                        .when(LootItemRandomChanceCondition.randomChance(rareItemChance))))
                        .withPool(LootPool.lootPool()
                                .when(grownCropCondition)
                                .add(LootItem.lootTableItem(seedItem)
                                        .apply(ApplyBonusCount.addBonusBinomialDistributionCount(
                                                fortune(),
                                                fortuneSeedProbability,
                                                extraSeedRolls
                                        ))))
        );
    }
}