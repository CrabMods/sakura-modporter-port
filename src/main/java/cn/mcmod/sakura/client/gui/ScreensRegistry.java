package cn.mcmod.sakura.client.gui;

import cn.mcmod.sakura.SakuraMod;
import cn.mcmod.sakura.container.ContainerRegistry;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;


public class ScreensRegistry {
    public static void screenRegistry(final RegisterMenuScreensEvent event) {
            event.register(ContainerRegistry.STONE_MORTAR.get(), StoneMortarScreen::new);
            event.register(ContainerRegistry.COOKING_POT.get(), CookingPotScreen::new);
            event.register(ContainerRegistry.FERMENTER.get(), FermenterScreen::new);
            event.register(ContainerRegistry.DISTILLER.get(), DistillerScreen::new);
    }
}
