package net.zima.tutorialmod.events;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.zima.tutorialmod.TutorialMod;
import net.zima.tutorialmod.menu.ModMenuTypes;
import net.zima.tutorialmod.screen.ExplosionScreen;

//客户端gui
@EventBusSubscriber(modid = TutorialMod.MOD_ID, value = Dist.CLIENT)
public class ClientModEvents {
    @SubscribeEvent
    public static void RegisterMenuScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenuTypes.EXPLOSION_MENU.get(), ExplosionScreen::new);
    }
}
