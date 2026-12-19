package com.compat.neoforgehammer.hammer;

import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Source of hammer recipes and hammer-tool knowledge. The core mod ships only an empty
 * fallback; when Modern Industrialization is loaded the optional adapter in
 * {@code compat.mi} provides MI's {@code forge_hammer} recipes.
 */
public interface HammerRecipeSource {

    /** All recipes currently known to this source, in no particular order. Never null. */
    List<HammerRecipe> getAllRecipes(Level level);

    /** Finds one recipe by id, or {@code null} when absent. */
    HammerRecipe findById(Level level, ResourceLocation recipeId);

    /** Whether the stack is a valid hammer tool for the tool slot. */
    boolean isHammerTool(ItemStack stack);

    /** Graceful fallback used when Modern Industrialization is absent or its adapter failed to load. */
    HammerRecipeSource EMPTY = new HammerRecipeSource() {
        @Override
        public List<HammerRecipe> getAllRecipes(Level level) {
            return List.of();
        }

        @Override
        public HammerRecipe findById(Level level, ResourceLocation recipeId) {
            return null;
        }

        @Override
        public boolean isHammerTool(ItemStack stack) {
            return false;
        }
    };
}
