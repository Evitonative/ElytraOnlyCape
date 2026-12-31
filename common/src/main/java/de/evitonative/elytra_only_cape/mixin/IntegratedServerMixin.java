package de.evitonative.elytra_only_cape.mixin;

import de.evitonative.elytra_only_cape.CapeToggleHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(IntegratedServer.class)
public class IntegratedServerMixin {
    @Inject(method = "publishServer(Lnet/minecraft/server/MinecraftServer$MultiplayerScope;I)Z", at = @At("RETURN"))
    private void onPublishServer(final MinecraftServer.MultiplayerScope scope, final int port, final CallbackInfoReturnable<Boolean> cir) {
        elytra_only_cape$onPublishChanged(cir);
    }

    @Inject(method = "unpublishServer", at = @At("RETURN"))
    private void onUnpublishServer(final CallbackInfoReturnable<Boolean> cir) {
        elytra_only_cape$onPublishChanged(cir);
    }

    @Unique
    private void elytra_only_cape$onPublishChanged(final CallbackInfoReturnable<Boolean> cir) {
        if (!Boolean.TRUE.equals(cir.getReturnValue())) return;

        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        CapeToggleHelper.updateCapeVisibility(player);
    }
}
