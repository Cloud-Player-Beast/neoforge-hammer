package com.compat.neoforgehammer.hammer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class NeoForgeHammerMenu extends AbstractContainerMenu {
   public static final int SLOT_INPUT = 0;
   public static final int SLOT_TOOL = 1;
   public static final int SLOT_OUTPUT = 2;
   private final ContainerData data;
   private final Container container;
   private final Level level;
   private final Player player;
   private long lastSoundTime = 0L;
   private final List<HammerRecipe> availableRecipes;
   private final DataSlot selectedRecipe;
   private ItemStack inputStackCache = ItemStack.EMPTY;
   private ItemStack toolStackCache = ItemStack.EMPTY;
   public final Slot input;
   public final Slot tool;
   public final Slot output;

   public NeoForgeHammerMenu(int containerId, Inventory playerInventory, FriendlyByteBuf dataContainer) {
      this(containerId, playerInventory, new SimpleContainer(3), new SimpleContainerData(3));
   }

   public NeoForgeHammerMenu(int containerId, Inventory playerInventory, Container container, ContainerData containerData) {
      super((MenuType)HammerRegistry.MENU.get(), containerId);
      this.container = container;
      this.data = containerData;
      this.level = playerInventory.player.level();
      this.player = playerInventory.player;
      this.availableRecipes = new ArrayList<>();
      this.selectedRecipe = DataSlot.standalone();
      this.selectedRecipe.set(this.data.get(0));
      this.addPlayerInventory(playerInventory);
      this.addPlayerHotbar(playerInventory);
      this.input = this.addSlot(new Slot(container, 0, 34, 33) {
         public void setChanged() {
            super.setChanged();
            NeoForgeHammerMenu.this.slotsChanged(this.container);
         }
      });
      this.tool = this.addSlot(new Slot(container, 1, 8, 33) {
         public void setChanged() {
            super.setChanged();
            NeoForgeHammerMenu.this.slotsChanged(this.container);
         }

         public boolean mayPlace(ItemStack stack) {
            return HammerRecipeSources.get().isHammerTool(stack);
         }
      });
      this.output = this.addSlot(
         new Slot(container, 2, 143, 33) {
            private int removeCount = 0;

            public boolean mayPlace(ItemStack stack) {
               return false;
            }

            public ItemStack remove(int amount) {
               ItemStack stack = super.remove(amount);
               this.removeCount = this.removeCount + stack.getCount();
               return stack;
            }

            protected void onQuickCraft(ItemStack stack, int amount) {
               this.removeCount += amount;
               this.checkTakeAchievements(stack);
            }

            protected void onSwapCraft(int numItemsCrafted) {
               this.removeCount += numItemsCrafted;
            }

            protected void checkTakeAchievements(ItemStack stack) {
               if (this.removeCount > 0) {
                  stack.onCraftedBy(NeoForgeHammerMenu.this.level, NeoForgeHammerMenu.this.player, this.removeCount);
                  this.removeCount = 0;
               }
            }

            public void onTake(Player player, ItemStack stack) {
               this.checkTakeAchievements(stack);
               NeoForgeHammerMenu.this.onCraft();
               if (NeoForgeHammerMenu.this.lastSoundTime < NeoForgeHammerMenu.this.level.getGameTime()) {
                  NeoForgeHammerMenu.this.level
                     .playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.SMITHING_TABLE_USE, SoundSource.BLOCKS, 1.0F, 1.0F);
                  NeoForgeHammerMenu.this.lastSoundTime = NeoForgeHammerMenu.this.level.getGameTime();
               }
            }
         }
      );
      this.addDataSlot(this.selectedRecipe);
      this.addDataSlots(containerData);
   }

   private void addPlayerInventory(Inventory playerInventory) {
      for (int y = 0; y < 3; y++) {
         for (int x = 0; x < 9; x++) {
            this.addSlot(new Slot(playerInventory, x + y * 9 + 9, 8 + x * 18, 84 + y * 18));
         }
      }
   }

   private void addPlayerHotbar(Inventory playerInventory) {
      for (int x = 0; x < 9; x++) {
         this.addSlot(new Slot(playerInventory, x, 8 + x * 18, 142));
      }
   }

   public int getAvailableRecipeCount() {
      return this.availableRecipes.size();
   }

   public List<HammerRecipe> getAvailableRecipes() {
      return this.availableRecipes;
   }

   public int getSelectedRecipe() {
      this.selectedRecipe.set(this.data.get(0));
      return this.selectedRecipe.get();
   }

   public void setSelectedRecipe(int id) {
      this.selectedRecipe.set(id);
      this.data.set(0, id);
   }

   private boolean isInBounds(int id) {
      return id >= 0 && id < this.availableRecipes.size();
   }

   private static boolean containsOutput(List<ItemStack> outputs, ItemStack candidate) {
      for (ItemStack output : outputs) {
         if (ItemStack.isSameItemSameComponents(output, candidate)) {
            return true;
         }
      }
      return false;
   }

   public void slotsChanged(Container container) {
      if (!ItemStack.matches(this.inputStackCache, this.input.getItem()) || !ItemStack.matches(this.toolStackCache, this.tool.getItem())) {
         this.updateStatus();
      }

      super.slotsChanged(container);
   }

   public void updateStatus() {
      this.inputStackCache = this.input.getItem().copy();
      this.toolStackCache = this.tool.getItem().copy();
      ResourceLocation oldRecipeId = this.isInBounds(this.selectedRecipe.get())
         ? this.availableRecipes.get(this.selectedRecipe.get()).id()
         : null;
      this.availableRecipes.clear();
      this.setSelectedRecipe(-1);
      this.output.set(ItemStack.EMPTY);
      if (!this.input.getItem().isEmpty()) {
         List<ItemStack> outputs = new ArrayList<>();
         ArrayList<HammerRecipe> recipes = new ArrayList<>(HammerRecipeSources.get().getAllRecipes(this.level));
         recipes.sort(Comparator.comparingInt(recipe -> -recipe.hammerDamage()));

         for (HammerRecipe recipe : recipes) {
            if (recipe.ingredient().test(this.input.getItem()) && recipe.count() <= this.input.getItem().getCount()) {
               ItemStack output = recipe.result();
               if (recipe.hammerDamage() != 0 && !this.tool.getItem().isEmpty()) {
                  outputs.add(output);
                  this.availableRecipes.add(recipe);
               } else if (recipe.hammerDamage() == 0 && !containsOutput(outputs, output)) {
                  outputs.add(output);
                  this.availableRecipes.add(recipe);
               }
            }
         }

         this.availableRecipes.sort(Comparator.comparing(HammerRecipe::id));

         if (oldRecipeId != null) {
            for (int i = 0; i < this.availableRecipes.size(); i++) {
               if (oldRecipeId.equals(this.availableRecipes.get(i).id())) {
                  this.setSelectedRecipe(i);
                  break;
               }
            }
         }

         this.populateResult();
      }
   }

   void populateResult() {
      if (!this.availableRecipes.isEmpty() && this.isInBounds(this.selectedRecipe.get())) {
         HammerRecipe current = this.availableRecipes.get(this.getSelectedRecipe());
         if (current.hammerDamage() != 0
            && (this.tool.getItem().isEmpty() || this.tool.getItem().getDamageValue() >= this.tool.getItem().getMaxDamage())) {
            this.output.set(ItemStack.EMPTY);
         } else {
            this.output.set(current.result().copy());
         }
      } else {
         this.output.set(ItemStack.EMPTY);
      }

      this.broadcastChanges();
   }

   public boolean clickMenuButton(Player player, int id) {
      this.forceUpdate();
      if (this.isInBounds(id)) {
         this.setSelectedRecipe(id);
         this.populateResult();
      }

      return true;
   }

   private void onCraft() {
      if (!this.isInBounds(this.getSelectedRecipe())) {
         this.forceUpdate();
      }

      HammerRecipe current = this.availableRecipes.get(this.selectedRecipe.get());
      this.input.getItem().shrink(current.count());
      if (!this.tool.getItem().isEmpty()) {
         if (!this.level.isClientSide()) {
            this.tool
               .getItem()
               .hurtAndBreak(
                  current.hammerDamage(),
                  (ServerLevel)this.level,
                  (ServerPlayer)this.player,
                  item -> this.tool.set(ItemStack.EMPTY)
               );
         }

         if (this.tool.getItem().getDamageValue() >= this.tool.getItem().getMaxDamage()) {
            this.tool.set(ItemStack.EMPTY);
            this.level.playSound(null, this.player.getX(), this.player.getY(), this.player.getZ(), SoundEvents.ITEM_BREAK, SoundSource.BLOCKS, 1.0F, 1.0F);
         }
      } else if (current.hammerDamage() > 0) {
         throw new IllegalStateException("Forge Hammer Exception : Tool crafting without a tool");
      }

      this.updateStatus();
   }

   public boolean canTakeItemForPickAll(ItemStack stack, Slot slot) {
      return slot.container != this.output.container && super.canTakeItemForPickAll(stack, slot);
   }

   public ItemStack quickMoveStack(Player player, int index) {
      ItemStack itemStack = ItemStack.EMPTY;
      Slot slot = (Slot)this.slots.get(index);
      if (slot.hasItem()) {
         ItemStack itemStack2 = slot.getItem();
         Item item = itemStack2.getItem();
         itemStack = itemStack2.copy();
         if (index == 38) {
            item.onCraftedBy(itemStack2, player.level(), player);
            if (!this.moveItemStackTo(itemStack2, 0, 36, true)) {
               return ItemStack.EMPTY;
            }

            slot.onQuickCraft(itemStack2, itemStack);
         } else if (index != 37 && index != 36) {
            if (index < 36 && !this.moveItemStackTo(itemStack2, 36, 38, true)) {
               if (index >= 27) {
                  return ItemStack.EMPTY;
               }

               if (!this.moveItemStackTo(itemStack2, 27, 36, false)) {
                  return ItemStack.EMPTY;
               }
            }
         } else if (!this.moveItemStackTo(itemStack2, 0, 36, false)) {
            return ItemStack.EMPTY;
         }

         if (itemStack2.isEmpty()) {
            slot.set(ItemStack.EMPTY);
         }

         slot.setChanged();
         if (itemStack2.getCount() == itemStack.getCount()) {
            return ItemStack.EMPTY;
         }

         slot.onTake(player, itemStack2);
         this.broadcastChanges();
      }

      return itemStack;
   }

   public boolean stillValid(Player player) {
      return this.container.stillValid(player);
   }

   public void removed(Player player) {
      super.removed(player);
      this.setSelectedRecipe(this.selectedRecipe.get());
   }

   public void moveRecipe(ResourceLocation recipeId, int fillAction, int amount) {
      this.quickMoveStack(this.player, 36);
      this.quickMoveStack(this.player, 37);
      HammerRecipe recipe = HammerRecipeSources.get().findById(this.level, recipeId);
      if (recipe != null) {
         for (boolean firstPass = true; amount > 0; firstPass = false) {
            boolean didSomething = false;
            if (recipe.ingredient().test(this.input.getItem())) {
               int targetAmount = firstPass ? recipe.count() : this.input.getItem().getCount() + recipe.count();
               int delta = targetAmount - this.input.getItem().getCount();
               if (delta < 0) {
                  this.player.getInventory().placeItemBackInInventory(this.input.remove(-delta));
                  didSomething = true;
               } else {
                  int toPull = delta;

                  for (int i = 0; i < 36; i++) {
                     Slot slot = (Slot)this.slots.get(i);
                     if (ItemStack.isSameItemSameComponents(slot.getItem(), this.input.getItem())) {
                        int toMove = Math.min(toPull, this.input.getMaxStackSize(this.input.getItem()) - this.input.getItem().getCount());
                        if (toMove > 0) {
                           ItemStack removed = slot.remove(toMove);
                           this.input.getItem().grow(removed.getCount());
                           this.input.setChanged();
                           toPull -= removed.getCount();
                           didSomething = true;
                        }
                     }
                  }
               }
            } else {
               ItemStack oldInput = this.input.remove(this.input.getItem().getCount());
               this.player.getInventory().placeItemBackInInventory(oldInput);
               ItemStack matchingStack = ItemStack.EMPTY;

               for (int ix = 0; ix < 36 && matchingStack.isEmpty(); ix++) {
                  Slot slot = (Slot)this.slots.get(ix);
                  if (recipe.ingredient().test(slot.getItem())) {
                     matchingStack = slot.getItem().copy();
                  }
               }

               if (matchingStack.isEmpty()) {
                  return;
               }

               int toPull = recipe.count();
               this.input.set(matchingStack.copy());
               this.input.getItem().setCount(0);

               for (int ixx = 0; ixx < 36; ixx++) {
                  Slot slot = (Slot)this.slots.get(ixx);
                  if (ItemStack.isSameItemSameComponents(slot.getItem(), matchingStack)) {
                     int toMove = Math.min(toPull, this.input.getMaxStackSize(this.input.getItem()) - this.input.getItem().getCount());
                     if (toMove > 0) {
                        ItemStack removed = slot.remove(toMove);
                        this.input.getItem().grow(removed.getCount());
                        this.input.setChanged();
                        toPull -= removed.getCount();
                        didSomething = true;
                     }
                  }
               }
            }

            if (recipe.hammerDamage() > 0 && !this.tool.hasItem()) {
               for (int ixxx = 0; ixxx < 36; ixxx++) {
                  Slot slot = (Slot)this.slots.get(ixxx);
                  if (HammerRecipeSources.get().isHammerTool(slot.getItem())) {
                     this.tool.set(slot.remove(1));
                     didSomething = true;
                     break;
                  }
               }
            }

            int recipeIndex = -1;

            for (int ixxxx = 0; ixxxx < this.availableRecipes.size(); ixxxx++) {
               if (this.availableRecipes.get(ixxxx).id().equals(recipeId)) {
                  recipeIndex = ixxxx;
                  break;
               }
            }

            if (recipeIndex == -1) {
               return;
            }

            if (this.getSelectedRecipe() != recipeIndex) {
               this.setSelectedRecipe(recipeIndex);
               didSomething = true;
            }

            this.populateResult();
            ItemStack oldOutput = this.output.getItem().copy();
            switch (fillAction) {
               case 1:
                  this.clicked(this.output.index, 0, ClickType.PICKUP, this.player);
                  break;
               case 2:
                  this.clicked(this.output.index, 0, ClickType.QUICK_MOVE, this.player);
            }

            if (!ItemStack.matches(oldOutput, this.output.getItem())) {
               didSomething = true;
            }

            amount--;
            if (!didSomething && !firstPass) {
               break;
            }
         }
      }
   }

   private void forceUpdate() {
      int cachedSelection = this.getSelectedRecipe();
      this.updateStatus();
      this.setSelectedRecipe(cachedSelection);
   }
}
