package com.example.enchantreveal.mixin;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

/**
 * Draws the enchantment name(s) right on top of an enchanted book's icon,
 * but only while EnchantRevealState.active is true (i.e. only inside the
 * villager trading screen). Everywhere else this does nothing, so chests,
 * your own inventory screen, etc. still need a hover like normal.
 */
@Mixin(GuiGraphics.class)
public abstract class GuiGraphicsMixin {

    @Inject(
        method = "renderItemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V",
        at = @At("TAIL"))
    private void enchantreveal$showEnchant(Font font, ItemStack stack, int x, int y, String text, CallbackInfo ci) {
        if (!EnchantRevealState.active) return;
        if (stack.isEmpty()) return;

        ItemEnchantments stored = stack.get(DataComponents.STORED_ENCHANTMENTS);
        if (stored == null || stored.isEmpty()) return;

        List<Component> names = new ArrayList<>();
        for (Holder<Enchantment> holder : stored.keySet()) {
            names.add(Enchantment.getFullname(holder, stored.getLevel(holder)));
        }
        if (names.isEmpty()) return;

        GuiGraphics self = (GuiGraphics) (Object) this;
        self.pose().pushPose();
        self.pose().translate(x - 2, y - 10, 300);
        self.pose().scale(0.5F, 0.5F, 1.0F);
        int lineY = 0;
        for (Component name : names) {
            self.drawString(font, name, 0, lineY, 0xFFFFFF, true);
            lineY += 9;
        }
        self.pose().popPose();
    }
}
