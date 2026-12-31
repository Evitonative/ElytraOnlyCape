package de.evitonative.elytra_only_cape.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import de.evitonative.elytra_only_cape.CapeToggleHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Inventory.class)
public class InventoryMixin {
    @Shadow
    @Final
    public Player player;

    @Inject(
            method = "setItem",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/EntityEquipment;set(Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/world/item/ItemStack;",
                    shift = At.Shift.AFTER
            ))
    private void setItem(final int slot, final ItemStack itemStack, final CallbackInfo ci, @Local(name = "equipmentSlot") EquipmentSlot equipmentSlot) {
        if (equipmentSlot != EquipmentSlot.CHEST) return;

        Player instancePlayer = Minecraft.getInstance().player;
        if (player == null || instancePlayer == null) return;
        if (!player.equals(instancePlayer)) return;

        CapeToggleHelper.updateCapeVisibility(player);
    }
}
