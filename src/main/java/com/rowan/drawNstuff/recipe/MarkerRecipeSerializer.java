package com.rowan.drawNstuff.recipe;


import com.rowan.drawNstuff.recipe.custom.RecolorMarkerRecipe;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;

public class MarkerRecipeSerializer extends SimpleCraftingRecipeSerializer<RecolorMarkerRecipe> {

    public MarkerRecipeSerializer() {
        super(RecolorMarkerRecipe::new);
    }
}