package com.compat.neoforgehammer.hammer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

/**
 * Engine-independent view of one hammer recipe. The original implementation used Modern
 * Industrialization's {@code ForgeHammerRecipe} directly; this DTO keeps the core mod free of
 * any compile-time MI types.
 *
 * @param id           recipe id (used for ordering, selection retention and recipe lookup)
 * @param ingredient   vanilla ingredient matched against the input slot
 * @param count        number of input items consumed per craft
 * @param result       output stack (defensively copied)
 * @param hammerDamage durability damage dealt to the hammer tool (0 = needs no tool)
 */
public record HammerRecipe(ResourceLocation id, Ingredient ingredient, int count, ItemStack result, int hammerDamage) {
    public HammerRecipe {
        result = result.copy();
    }
}
