package net.suranika.meimeitoletolemod.init.client;

import net.suranika.meimeitoletolemod.client.model.ExampleEntityModel;
import net.suranika.meimeitoletolemod.services.ServicesClient;

public final class ModModelLayers {
    private ModModelLayers() {
    }

    public static void load() {
        ServicesClient.CLIENT_REGISTRY.registerModelLayer(ExampleEntityModel.LAYER_LOCATION, ExampleEntityModel::createBodyLayer);
    }
}
