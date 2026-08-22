package net.suranika.meimeitoletolemod;

import net.suranika.meimeitoletolemod.init.client.ModEntityRenderers;
import net.suranika.meimeitoletolemod.init.client.ModMenuScreens;
import net.suranika.meimeitoletolemod.init.client.ModModelLayers;

public final class TutorialModClientCommon {
    private static boolean initialized;

    private TutorialModClientCommon() {
    }

    public static void init() {
        if (initialized)
            return;

        initialized = true;

        ModModelLayers.load();
        ModEntityRenderers.load();
        ModMenuScreens.load();
    }
}
