package com.teachyou.ars_maleficarum.blocks;

import com.teachyou.ars_maleficarum.ArsMaleficarum;
import com.teachyou.ars_maleficarum.blocks.custom.crops.HerbCropBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {


    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ArsMaleficarum.MOD_ID);

    public static final DeferredBlock<Block> SAGE_CROP;
    public static final DeferredBlock<Block> MARIGOLD_CROP;


    static {
        SAGE_CROP = BLOCKS.register("sage_crop",
                () -> new HerbCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT).noOcclusion().noCollission(), HerbCropBlock.CropType.SAGE));

        MARIGOLD_CROP = BLOCKS.register("marigold_crop",
                () -> new HerbCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT).noOcclusion().noCollission(), HerbCropBlock.CropType.MARIGOLD));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }

}
