package com.teachyou.ars_maleficarum.datagen;

import com.teachyou.ars_maleficarum.ArsMaleficarum;
import com.teachyou.ars_maleficarum.items.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ArsMaleficarum.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.SAGE_FLOWER.get());
        basicItem(ModItems.SAGE_LEAF.get());
        basicItem(ModItems.SAGE_SEED.get());
        basicItem(ModItems.MARIGOLD_FLOWER.get());
        basicItem(ModItems.MARIGOLD_SEED.get());
    }
}