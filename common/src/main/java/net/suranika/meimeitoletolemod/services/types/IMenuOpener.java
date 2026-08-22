package net.suranika.meimeitoletolemod.services.types;

import net.suranika.meimeitoletolemod.entities.ExampleEntity;
import net.minecraft.world.entity.player.Player;

import java.util.OptionalInt;

public interface IMenuOpener {
    OptionalInt createMenuProviderForExampleEntity(Player player, ExampleEntity entity, int entityId);
}
