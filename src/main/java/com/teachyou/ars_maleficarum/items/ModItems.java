package com.teachyou.ars_maleficarum.items;

import com.teachyou.ars_maleficarum.ArsMaleficarum;
import com.teachyou.ars_maleficarum.blocks.ModBlocks;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ArsMaleficarum.MOD_ID);

    public static final DeferredItem<Item> SAGE_FLOWER;
    public static final DeferredItem<Item> SAGE_LEAF;
    public static final DeferredItem<ItemNameBlockItem> SAGE_SEED;
    public static final DeferredItem<Item> MARIGOLD_FLOWER;
    public static final DeferredItem<ItemNameBlockItem> MARIGOLD_SEED;


    static {
        SAGE_FLOWER = ITEMS.registerSimpleItem("sage_flower");
        SAGE_LEAF = ITEMS.registerSimpleItem("sage_leaf");
        SAGE_SEED =  ITEMS.registerItem("sage_seeds", properties -> new ItemNameBlockItem(ModBlocks.SAGE_CROP.get(), properties));
        MARIGOLD_FLOWER = ITEMS.registerSimpleItem("marigold_flower");
        MARIGOLD_SEED =  ITEMS.registerItem("marigold_seeds", properties -> new ItemNameBlockItem(ModBlocks.MARIGOLD_CROP.get(), properties));
    }


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
