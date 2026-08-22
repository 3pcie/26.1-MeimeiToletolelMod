package net.suranika.meimeitoletolemod.init.client;

import net.suranika.meimeitoletolemod.client.renderer.ExampleEntityRenderer;
import net.suranika.meimeitoletolemod.init.ModEntityTypes;
import net.suranika.meimeitoletolemod.services.ServicesClient;

public final class ModEntityRenderers {
    private ModEntityRenderers() {
    }

    public static void load() {
        ServicesClient.CLIENT_REGISTRY.registerEntityRenderer(ModEntityTypes.EXAMPLE_ENTITY.get(), ExampleEntityRenderer::new);
    }
}
