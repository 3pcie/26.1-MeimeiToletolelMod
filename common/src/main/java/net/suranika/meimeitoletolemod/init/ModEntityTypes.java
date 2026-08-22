package net.suranika.meimeitoletolemod.init;

import net.suranika.meimeitoletolemod.entities.ExampleEntity;
import net.suranika.meimeitoletolemod.services.Services;
import net.suranika.meimeitoletolemod.services.util.RegistryHandle;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntityTypes {
    public static void load() {
    }

    public static final RegistryHandle<EntityType<ExampleEntity>> EXAMPLE_ENTITY =
            Services.REGISTRY.registerEntityType("example_entity",
                    EntityType.Builder.of(ExampleEntity::new, MobCategory.CREATURE)
                            .sized(1f, 1.5f)
                            .eyeHeight(1.0625f));
}
