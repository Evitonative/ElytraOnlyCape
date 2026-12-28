package de.evitonative.elytra_only_cape.config;

import de.evitonative.elytra_only_cape.SharedHelpers;
import net.minecraft.ChatFormatting;
import net.minecraft.SharedConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.NoticeWithLinkScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.net.URI;

public class ConfigScreen {
    public static Screen createConfigScreen(Screen parent) {
        if (SharedHelpers.yaclLoaded()) return YaclScreenBuilder.createScreen(parent);

        Minecraft minecraft = Minecraft.getInstance();
        String minecraftVersion = SharedConstants.getCurrentVersion().name();

        final String stringBuilder = "https://modrinth.com/mod/yacl/versions" +
                "?version=" + minecraftVersion +
                "&g=" + minecraftVersion +
                "&loader=fabric&l=fabric#download";

        return new NoticeWithLinkScreen(
                Component
                        .translatable("elytra_only_cape.yacl_missing.title")
                        .withStyle(ChatFormatting.BOLD, ChatFormatting.RED),
                Component
                        .translatable("elytra_only_cape.yacl_missing.description")
                        .withStyle(ChatFormatting.RED),
                URI.create(stringBuilder),
                () -> minecraft.gui.setScreen(parent)
        );
    }
}
