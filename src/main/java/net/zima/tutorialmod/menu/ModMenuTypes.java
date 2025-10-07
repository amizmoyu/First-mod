package net.zima.tutorialmod.menu;

import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.bus.api.IEventBus;
import net.zima.tutorialmod.TutorialMod;
import net.minecraft.world.flag.FeatureFlags;

public class ModMenuTypes {

    private static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(net.minecraft.core.registries.Registries.MENU, TutorialMod.MOD_ID);
    //注册
    public static final DeferredHolder<MenuType<?>, MenuType<ExplosionMenu>> EXPLOSION_MENU =
            MENUS.register("explosion_menu", () ->
                    new MenuType<>(ExplosionMenu::new, FeatureFlags.DEFAULT_FLAGS)
            );

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}
