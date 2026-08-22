package net.suranika.meimeitoletolemod.init;

import net.suranika.meimeitoletolemod.entities.ExampleEntity;
import net.suranika.meimeitoletolemod.services.Services;

public final class ModEntityAttributes {
    private ModEntityAttributes() {
    }

    public static void load() {
        Services.ATTRIBUTES.registerEntityAttributes(ModEntityTypes.EXAMPLE_ENTITY, ExampleEntity::createAttributes);
    }
}
