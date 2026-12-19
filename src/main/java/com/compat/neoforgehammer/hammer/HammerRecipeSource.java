package com.compat.neoforgehammer.hammer;

import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Source of hammer recipes and hammer-tool knowledge. Modern Industrialization (2.5+) is a hard
 * prerequisite; the implementation in {@code compat.mi} provides MI's {@code forge_hammer}
 * recipes and there is no fallback implementation.
 */
public interface HammerRecipeSource {

    /** All recipes currently known to this source, in no particular order. Never null. */
    List<HammerRecipe> getAllRecipes(Level level);

    /** Finds one recipe by id, or {@code null} when absent. */
    HammerRecipe findById(Level level, ResourceLocation recipeId);

    /** Whether the stack is a valid hammer tool for the tool slot. */
    boolean isHammerTool(ItemStack stack);
}
