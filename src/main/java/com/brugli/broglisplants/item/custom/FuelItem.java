package com.brugli.broglisplants.item.custom;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

public class FuelItem extends BlockItem {
   private int burnTime = 0;

   public FuelItem(Block pBlock, Properties pProperties, int burnTime) {
      super(pBlock, pProperties);
      this.burnTime = burnTime;
   }

   public int getBurnTime(ItemStack itemStack, @Nullable RecipeType<?> recipeType) {
      return this.burnTime;
   }
}
