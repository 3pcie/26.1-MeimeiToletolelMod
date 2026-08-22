package net.suranika.meimeitoletolemod;


import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.suranika.meimeitoletolemod.datagen.*;

public final class MeimeiToletoleModDatagen {
    private MeimeiToletoleModDatagen() {
    }

    public static void onGatherClientData(GatherDataEvent.Client event) {
        event.createProvider(TutorialModModelProvider::new);
        event.createProvider(TutorialModEnglishLanguageProvider::new);
        event.createProvider(TutorialModBlockTagProvider::new);
        event.createProvider(TutorialModItemTagProvider::new);
        event.createProvider(TutorialModLootTableProvider::new);
        event.createProvider(TutorialModEquipmentAssetProvider::new);
        event.createProvider(TutorialModRecipeProvider.Runner::new);
        event.createProvider(TutorialModWorldgenProvider::new);
    }
}
