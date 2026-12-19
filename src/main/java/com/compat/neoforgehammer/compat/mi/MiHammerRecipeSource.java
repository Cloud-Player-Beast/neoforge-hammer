package com.compat.neoforgehammer.compat.mi;

import aztech.modern_industrialization.MIRegistries;
import aztech.modern_industrialization.blocks.forgehammer.ForgeHammerRecipe;
import aztech.modern_industrialization.items.ForgeTool;
import com.compat.neoforgehammer.hammer.HammerRecipe;
import com.compat.neoforgehammer.hammer.HammerRecipeSource;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;

/**
 * Optional Modern Industrialization adapter — the ONLY class in this mod that imports aztech.*.
 * Loaded reflectively by {@link com.compat.neoforgehammer.hammer.HammerRecipeSources} only when
 * MI is present. Maps MI's {@code forge_hammer} recipes onto the engine-independent DTO.
 */
public final class MiHammerRecipeSource implements HammerRecipeSource {

    private MiHammerRecipeSource() {
    }

    /** Entry point invoked reflectively; only reached after the ModList guard. */
    public static HammerRecipeSource create() {
        return new MiHammerRecipeSource();
    }

    private static HammerRecipe fromHolder(RecipeHolder<ForgeHammerRecipe> holder) {
        ForgeHammerRecipe recipe = holder.value();
        return new HammerRecipe(holder.id(), recipe.ingredient(), recipe.count(), recipe.result(), recipe.hammerDamage());
    }

    @Override
    public List<HammerRecipe> getAllRecipes(Level level) {
        List<HammerRecipe> recipes = new ArrayList<>();
        for (RecipeHolder<ForgeHammerRecipe> holder : level.getRecipeManager().getAllRecipesFor(MIRegistries.FORGE_HAMMER_RECIPE_TYPE.get())) {
            recipes.add(fromHolder(holder));
        }
        return recipes;
    }

    @Override
    public HammerRecipe findById(Level level, ResourceLocation recipeId) {
        for (RecipeHolder<ForgeHammerRecipe> holder : level.getRecipeManager().getAllRecipesFor(MIRegistries.FORGE_HAMMER_RECIPE_TYPE.get())) {
            if (holder.id().equals(recipeId)) {
                return fromHolder(holder);
            }
        }
        return null;
    }

    @Override
    public boolean isHammerTool(ItemStack stack) {
        return stack.is(ForgeTool.TAG);
    }
}
