package com.teachyou.ars_maleficarum.creativetabs;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.teachyou.ars_maleficarum.ArsMaleficarum.MOD_ID;
import static com.teachyou.ars_maleficarum.items.ModItems.*;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN_TAB =
            CREATIVE_MODE_TABS.register("main_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativetab.ars_maleficarum.main_tab"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> SAGE_FLOWER.get().getDefaultInstance())
                    .displayItems((parameters, output) -> addMainTabItems(output))
                    .build());

    private static void addMainTabItems(CreativeModeTab.Output output) {
        output.accept(SAGE_FLOWER.get());
        output.accept(SAGE_LEAF.get());
        output.accept(SAGE_SEED.get());
        output.accept(MARIGOLD_FLOWER.get());
        output.accept(MARIGOLD_SEED.get());
    }

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}