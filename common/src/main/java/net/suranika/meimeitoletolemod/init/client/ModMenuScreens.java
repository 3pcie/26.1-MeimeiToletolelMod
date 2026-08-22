package net.suranika.meimeitoletolemod.init.client;

import net.suranika.meimeitoletolemod.client.screen.ExampleEntityScreen;
import net.suranika.meimeitoletolemod.init.ModMenuTypes;
import net.suranika.meimeitoletolemod.services.ServicesClient;

public final class ModMenuScreens {
    private ModMenuScreens() {
    }

    public static void load() {
        ServicesClient.CLIENT_REGISTRY.registerMenuScreen(ModMenuTypes.EXAMPLE_MENU_TYPE.get(), ExampleEntityScreen::new);
    }
}
