package de.evitonative.elytra_only_cape.fabric;

import de.evitonative.elytra_only_cape.config.ModConfig;
import net.fabricmc.api.ModInitializer;

public class ElytraOnlyCapeFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        ModConfig.load();
    }
}
