package com.example.enchantreveal.mixin;

/**
 * Plain (non-mixin) holder for a flag shared between the two mixins:
 * true only while the villager trading screen is actually rendering.
 */
public final class EnchantRevealState {
    public static boolean active = false;
    private EnchantRevealState() {}
}
