package com.teachyou.ars_maleficarum.datagen;

import com.teachyou.ars_maleficarum.ArsMaleficarum;
import com.teachyou.ars_maleficarum.blocks.ModBlocks;
import com.teachyou.ars_maleficarum.blocks.custom.crops.HerbCropBlock;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModBlockStateProvider extends net.neoforged.neoforge.client.model.generators.BlockStateProvider {

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, ArsMaleficarum.MOD_ID, exFileHelper);
    }

    //Регистрация даты для данных блоков
    @Override
    protected void registerStatesAndModels() {

        makeSageCrop();
        makeMarigoldCrop();
    }

    //Регистрация модельной и текстурной даты для шалфея (по стадиям)
    private void makeSageCrop() {
        getVariantBuilder(ModBlocks.SAGE_CROP.get())
                .forAllStates(state -> ConfiguredModel.builder()
                        .modelFile(new ModelFile.UncheckedModelFile(modLoc("block/sage_stage" + state.getValue(HerbCropBlock.AGE))))
                        .build()
                );
    }


    private void makeMarigoldCrop() {
        getVariantBuilder(ModBlocks.MARIGOLD_CROP.get())
                .forAllStates(state -> ConfiguredModel.builder()
                        .modelFile(new ModelFile.UncheckedModelFile(modLoc("block/marigold_stage" + state.getValue(HerbCropBlock.AGE))))
                        .build()
                );
    }

}