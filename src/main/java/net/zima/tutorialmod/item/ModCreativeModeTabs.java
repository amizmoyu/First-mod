package net.zima.tutorialmod.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.zima.tutorialmod.TutorialMod;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TutorialMod.MOD_ID);

    public static final Supplier<CreativeModeTab> EXPLOSION_ITEMS_TAB = CREATIVE_MODE_TAB.register("explosion_items_tab",
            ()-> CreativeModeTab.builder().icon(()-> new ItemStack(ModItems.EXPLOSION_GEM.get()))
                    .title(Component.translatable("creativetab.tutorialmod.explosion_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.EXPLOSION_BOOK);
                        output.accept(ModItems.EXPLOSION_GEM);
                        output.accept(ModItems.EXPLOSION_CORE);

                    }).build());

    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
