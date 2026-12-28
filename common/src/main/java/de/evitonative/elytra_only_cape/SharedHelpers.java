package de.evitonative.elytra_only_cape;

import dev.architectury.injectables.annotations.ExpectPlatform;

import java.nio.file.Path;

public abstract class SharedHelpers {
    @ExpectPlatform
    public static Path getConfigDirectory() {
        throw new AssertionError();
    }

    @ExpectPlatform
    public static boolean yaclLoaded() {
        throw new AssertionError();
    }
}
