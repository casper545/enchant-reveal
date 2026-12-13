package com.example.enchantreveal.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.MerchantScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Flags "we are currently drawing the villager trade screen" for the
 * whole duration of its render call, so the GuiGraphics mixin only
 * acts there and nowhere else (chests, normal inventory, etc).
 */
@Mixin(MerchantScreen.class)
public abstract class MerchantScreenMixin {

    @Inject(method = "render(Lnet/minecraft/client/gui/GuiGraphics;IIF)V", at = @At("HEAD"))
    private void enchantreveal$startFlag(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        EnchantRevealState.active = true;
    }

    @Inject(method = "render(Lnet/minecraft/client/gui/GuiGraphics;IIF)V", at = @At("TAIL"))
    private void enchantreveal$endFlag(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        EnchantRevealState.active = false;
    }
}
