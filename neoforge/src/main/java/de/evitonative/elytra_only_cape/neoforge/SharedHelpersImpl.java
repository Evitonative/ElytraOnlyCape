package de.evitonative.elytra_only_cape.neoforge;

import net.neoforged.fml.loading.FMLLoader;
import net.neoforged.fml.loading.FMLPaths;

import java.nio.file.Path;

@SuppressWarnings("unused")
public abstract class SharedHelpersImpl {
    public static Path getConfigDirectory() {
        return FMLPaths.CONFIGDIR.get();
    }

    public static boolean yaclLoaded() {
        return FMLLoader.getCurrent()
                .getLoadingModList()
                .getModFileById("yet_another_config_lib_v3") != null;
    }
}
