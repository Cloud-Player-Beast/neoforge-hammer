package com.compat.neoforgehammer.client;

import com.compat.neoforgehammer.NeoForgeHammerMod;
import com.compat.neoforgehammer.hammer.HammerRecipe;
import com.compat.neoforgehammer.hammer.NeoForgeHammerMenu;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

/**
 * Hammer GUI. Decoupled from Modern Industrialization: icons are drawn with vanilla
 * {@link GuiGraphics} calls and the 256x256 sheet (176x166 panel + recipe-slot strips at
 * y=166/184/202) is bundled at {@code assets/neoforge_hammer/textures/gui/hammer.png}.
 * That sheet is copied from Modern Industrialization's MIT-licensed
 * {@code assets/modern_industrialization/textures/gui/container/forge_hammer.png}
 * (see THIRD_PARTY_NOTICES).
 */
public class NeoForgeHammerScreen extends AbstractContainerScreen<NeoForgeHammerMenu> {
   public static final ResourceLocation HAMMER_GUI =
      ResourceLocation.fromNamespaceAndPath(NeoForgeHammerMod.MODID, "textures/gui/hammer.png");
   private static final int RECIPE_X = 61;
   private static final int RECIPE_Y = 14;
   private final NeoForgeHammerMenu handler;

   public NeoForgeHammerScreen(NeoForgeHammerMenu handler, Inventory playerInventory, Component title) {
      super(handler, playerInventory, title);
      this.handler = handler;
   }

   private void renderRecipeBackground(GuiGraphics guiGraphics, int mouseX, int mouseY, int x, int y) {
      for (int i = 0; i < this.handler.getAvailableRecipeCount(); i++) {
         int k = x + i % 4 * 16;
         int l = i / 4;
         int m = y + l * 18 + 2;
         int n = this.imageHeight;
         if (i == this.handler.getSelectedRecipe()) {
            n += 18;
         } else if (mouseX >= k && mouseY >= m && mouseX < k + 16 && mouseY < m + 18) {
            n += 36;
         }

         guiGraphics.blit(HAMMER_GUI, k, m - 1, 0, n, 16, 18);
      }
   }

   private void renderRecipeIcons(GuiGraphics guiGraphics, int x, int y) {
      for (int i = 0; i < this.handler.getAvailableRecipeCount(); i++) {
         int k = x + i % 4 * 16;
         int l = i / 4;
         int m = y + l * 18 + 2;
         ItemStack result = ((HammerRecipe)this.handler.getAvailableRecipes().get(i)).result();
         guiGraphics.renderItem(result, k, m);
         guiGraphics.renderItemDecorations(this.font, result, k, m);
      }
   }

   protected void renderTooltip(GuiGraphics guiGraphics, int x, int y) {
      super.renderTooltip(guiGraphics, x, y);
      int x1 = this.leftPos + 61;
      int y1 = this.topPos + 14;

      for (int l = 0; l < this.handler.getAvailableRecipeCount(); l++) {
         int n = x1 + l % 4 * 16;
         int o = y1 + l / 4 * 18 + 2;
         if (x >= n && x < n + 16 && y >= o && y < o + 18) {
            guiGraphics.renderTooltip(this.font, this.handler.getAvailableRecipes().get(l).result(), x, y);
         }
      }
   }

   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      int i = this.leftPos + 61;
      int j = this.topPos + 14 + 2;
      int x1 = (int)Math.floor((mouseX - (double)i) / 16.0);
      int y1 = (int)Math.floor((mouseY - (double)j) / 18.0);
      if (x1 >= 0 && x1 <= 3 && y1 >= 0 && y1 <= 2) {
         int id = x1 + y1 * 4;
         if (id < this.handler.getAvailableRecipeCount()) {
            Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_STONECUTTER_SELECT_RECIPE, 1.0F));
            this.minecraft.gameMode.handleInventoryButtonClick(this.handler.containerId, id);
            return true;
         }
      }

      return super.mouseClicked(mouseX, mouseY, button);
   }

   public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float delta) {
      super.render(guiGraphics, mouseX, mouseY, delta);
      this.renderTooltip(guiGraphics, mouseX, mouseY);
   }

   protected void renderBg(GuiGraphics guiGraphics, float delta, int mouseX, int mouseY) {
      RenderSystem.setShader(GameRenderer::getPositionTexShader);
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      guiGraphics.blit(HAMMER_GUI, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight);
      int l = this.leftPos + 61;
      int m = this.topPos + 14;
      this.renderRecipeBackground(guiGraphics, mouseX, mouseY, l, m);
      this.renderRecipeIcons(guiGraphics, l, m);
   }
}
