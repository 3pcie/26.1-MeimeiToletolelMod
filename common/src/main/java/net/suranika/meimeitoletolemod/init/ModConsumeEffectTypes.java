package net.suranika.meimeitoletolemod.init;

import net.suranika.meimeitoletolemod.consume_effects.SpawnEntityConsumeEffect;
import net.suranika.meimeitoletolemod.services.Services;
import net.suranika.meimeitoletolemod.services.util.RegistryHandle;
import net.minecraft.world.item.consume_effects.ConsumeEffect;

public final class ModConsumeEffectTypes {
    private ModConsumeEffectTypes() {
    }

    public static final RegistryHandle<ConsumeEffect.Type<SpawnEntityConsumeEffect<?>>> SPAWN_ENTITY =
            Services.REGISTRY.registerConsumeEffectType(
                    "spawn_entity",
                    SpawnEntityConsumeEffect.MAP_CODEC,
                    SpawnEntityConsumeEffect.STREAM_CODEC
            );

    public static void load() {
    }
}
