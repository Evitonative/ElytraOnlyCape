package de.evitonative.elytra_only_cape;

import de.evitonative.elytra_only_cape.config.ActiveEnvironment;
import de.evitonative.elytra_only_cape.config.FallbackMode;
import de.evitonative.elytra_only_cape.config.ModConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class CapeToggleHelper {
    public static void updateCapeVisibility(Player player) {
        if (player == null) return;
        ItemStack chestItem = player.getItemBySlot(EquipmentSlot.CHEST);
        boolean elytraIsEquipped = chestItem.is(Items.ELYTRA);
        updateCapeVisibility(elytraIsEquipped);
    }

    public static void updateCapeVisibility(boolean elytraIsEquipped) {
        if (fallbackHandling()) return;

        boolean targetCapeVisibility = elytraIsEquipped ^ ModConfig.instance.invertBehaviour;
        updateCapeVisibilityUnchecked(targetCapeVisibility);
    }

    public static void updateCapeVisibilityUnchecked(boolean newVisibility) {
        Minecraft.getInstance().execute(() -> {
            Minecraft minecraft = Minecraft.getInstance();
            Options options = minecraft.options;

            boolean previousCapeVisibility = options.isModelPartEnabled(PlayerModelPart.CAPE);

            if (previousCapeVisibility == newVisibility) return;

            options.setModelPart(PlayerModelPart.CAPE, newVisibility);
            options.broadcastOptions();
            ElytraOnlyCape.LOGGER.info("Changed cape visibility to {}", newVisibility);
        });
    }

    /// @return false if the cape should be enabled by the normal logic, if true the fallback cape was enabled if required
    public static boolean fallbackHandling() {
        if (isModActiveInEnvironment()) return false;

        FallbackMode fallbackMode = ModConfig.instance.fallbackMode;
        if (fallbackMode == FallbackMode.KEEP) return true;

        boolean showCape = fallbackMode == FallbackMode.SHOW;
        CapeToggleHelper.updateCapeVisibilityUnchecked(showCape);
        return true;
    }

    public static boolean isModActiveInEnvironment() {
        ActiveEnvironment env = ModConfig.instance.modActiveEnvironment;

        Minecraft minecraft = Minecraft.getInstance();

        boolean isInMenu = minecraft.player == null;
        if (isInMenu) return false;

        if (env == null) env = ActiveEnvironment.ANY;
        return switch (env) {
            case NONE -> false;
            case SINGLEPLAYER -> {
                IntegratedServer singleplayerServer = minecraft.getSingleplayerServer();
                yield singleplayerServer != null && !singleplayerServer.isPublished();
            }
            case LAN_HOST -> isPublishedSingleplayer(minecraft);
            case LAN -> {
                if (isPublishedSingleplayer(minecraft)) yield true;
                ServerData currentServer = minecraft.getCurrentServer();
                yield currentServer != null && currentServer.isLan();
            }
            case ANY -> {
                if (minecraft.getSingleplayerServer() != null) yield true;

                ServerData currentServer = minecraft.getCurrentServer();
                if (currentServer == null) yield false;

                if (ModConfig.instance.whitelistRealms && currentServer.isRealm()) yield true;

                String currentIp = currentServer.ip.toLowerCase();
                if (ModConfig.instance.serverBlacklist.stream().anyMatch(ip -> ip.toLowerCase().equals(currentIp))) yield false;

                if (!ModConfig.instance.serverWhitelistEnabled) yield true;
                yield ModConfig.instance.serverWhitelist.stream().anyMatch(ip -> ip.toLowerCase().equals(currentIp));
            }
        };
    }

    private static boolean isPublishedSingleplayer(Minecraft minecraft) {
        IntegratedServer singleplayerServer = minecraft.getSingleplayerServer();
        return singleplayerServer != null && singleplayerServer.isPublished();
    }
}
