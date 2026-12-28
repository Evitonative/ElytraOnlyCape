package de.evitonative.elytra_only_cape.neoforge;

import de.evitonative.elytra_only_cape.ElytraOnlyCape;
import de.evitonative.elytra_only_cape.config.ConfigScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = ElytraOnlyCape.MOD_ID, dist = Dist.CLIENT)
public final class ElytraOnlyCapeNeoforge {
    public ElytraOnlyCapeNeoforge(ModContainer container) {
        container.registerExtensionPoint(
                IConfigScreenFactory.class,
                (_, parent) -> ConfigScreen.createConfigScreen(parent)
        );

        ElytraOnlyCape.init();
    }
}

