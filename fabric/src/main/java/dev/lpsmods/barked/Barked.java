package dev.lpsmods.barked;

import com.mrcrayfish.framework.FrameworkSetup;
import dev.lpsmods.barked.datafixer.FabricLegacyIds;
import net.fabricmc.api.ModInitializer;

public class Barked implements ModInitializer {
    
    @Override
    public void onInitialize() {
        FrameworkSetup.run();
        Bootstrap.init();
        FabricLegacyIds.registerLegacyAliases();
    }
}
