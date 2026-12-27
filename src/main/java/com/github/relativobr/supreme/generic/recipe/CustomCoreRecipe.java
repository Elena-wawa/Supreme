package com.github.relativobr.supreme.generic.recipe;

import io.github.thebusybiscuit.slimefun5.api.items.SlimefunItemStack;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

@Data
@AllArgsConstructor
@NoArgsConstructor
public final class CustomCoreRecipe {

  private SlimefunItemStack material;
  private String name;

  // index 0,1,2
  private ItemStack mainItem;
  // index 3,4,5
  private ItemStack secondItem;
  // index 6,7,8
  private ItemStack lastItem;

  // --- ItemStack constructors (accepts SlimefunItemStack or vanilla ItemStack) ---

  public CustomCoreRecipe(SlimefunItemStack material, ItemStack mainItem) {
    this(material, mainItem, mainItem, mainItem);
  }

  public CustomCoreRecipe(SlimefunItemStack material, ItemStack mainItem, ItemStack secondItem) {
    this(material, mainItem, secondItem, mainItem);
  }

  public CustomCoreRecipe(SlimefunItemStack material, ItemStack mainItem, ItemStack secondItem,
      ItemStack lastItem) {
    this.material = material;
    this.name = material.getItemId();
    this.mainItem = mainItem;
    this.secondItem = secondItem;
    this.lastItem = lastItem;
  }

  // --- Material constructors (keeps backward compatibility) ---

  public CustomCoreRecipe(SlimefunItemStack material, Material mainItem) {
    this(material, new ItemStack(mainItem));
  }

  public CustomCoreRecipe(SlimefunItemStack material, Material mainItem, Material secondItem) {
    this(material, new ItemStack(mainItem), new ItemStack(secondItem));
  }

  public CustomCoreRecipe(SlimefunItemStack material, Material mainItem, Material secondItem,
      Material lastItem) {
    this(material, new ItemStack(mainItem), new ItemStack(secondItem), new ItemStack(lastItem));
  }

  public static ItemStack[] getRecipe(CustomCoreRecipe customCoreRecipe) {
    ItemStack main = asMaxStack(customCoreRecipe.getMainItem());
    ItemStack second = asMaxStack(customCoreRecipe.getSecondItem());
    ItemStack last = asMaxStack(customCoreRecipe.getLastItem());

    return new ItemStack[]{
        main.clone(), main.clone(), main.clone(),
        second.clone(), second.clone(), second.clone(),
        last.clone(), last.clone(), last.clone()
    };
  }

  private static ItemStack asMaxStack(ItemStack item) {
    ItemStack copy = item.clone();
    copy.setAmount(copy.getMaxStackSize());
    return copy;
  }

  public static SlimefunItemStack getOutput(CustomCoreRecipe customCoreRecipe) {
    return new SlimefunItemStack(customCoreRecipe.getMaterial(), 1);
  }

}
