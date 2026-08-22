package net.suranika.meimeitoletolemod.init;

import net.suranika.meimeitoletolemod.menus.ExampleEntityMenu;
import net.suranika.meimeitoletolemod.services.Services;
import net.suranika.meimeitoletolemod.services.util.RegistryHandle;
import net.minecraft.world.inventory.MenuType;

public final class ModMenuTypes {
    private ModMenuTypes() {
    }

    public static final RegistryHandle<MenuType<ExampleEntityMenu>> EXAMPLE_MENU_TYPE =
            Services.REGISTRY.registerMenuType("example", ExampleEntityMenu.class);

    public static void load() {
    }
}
