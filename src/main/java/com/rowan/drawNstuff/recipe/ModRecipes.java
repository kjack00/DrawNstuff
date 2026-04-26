package com.rowan.drawNstuff.recipe;


import com.rowan.drawNstuff.DrawNStuff;
import com.rowan.drawNstuff.recipe.custom.RecolorMarkerRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, DrawNStuff.MOD_ID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<RecolorMarkerRecipe>> MARKER =
            SERIALIZERS.register("marker", MarkerRecipeSerializer::new);
}