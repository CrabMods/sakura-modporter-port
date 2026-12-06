package cn.mcmod.sakura.data.builder;

import java.util.function.Consumer;

import javax.annotation.Nullable;

import com.google.gson.JsonObject;

import cn.mcmod.sakura.recipes.FermenterRecipe;
import cn.mcmod.sakura.recipes.RecipeTypeRegistry;
import cn.mcmod.sakura.base.FluidIngredient;
import net.minecraft.core.NonNullList;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.fluids.FluidStack;

public class FermenterRecipeBuilder {
    private final NonNullList<Ingredient> ingredients = NonNullList.create();
    private final NonNullList<ItemStack> result = NonNullList.create();
    private final FluidIngredient fluid;
    private final FluidStack result_fluid;
    private final float experience;
    private final int recipeTime;

    private FermenterRecipeBuilder(net.minecraft.core.HolderLookup.Provider modporterRegistries, FluidIngredient fluid, ItemLike resultItem, int count, FluidStack result_fluid, float exp, int time) {
        this.result.add(com.modporter.generated.sakura.v2612.datagen.LegacyDatagenDefaults.stack(modporterRegistries, resultItem.asItem(), count));
        this.fluid = fluid;
        this.result_fluid = result_fluid;
        this.experience = exp;
        this.recipeTime = time;
    }
    
    private FermenterRecipeBuilder(FluidIngredient fluid, FluidStack result_fluid, float exp, int time) {
        this.fluid = fluid;
        this.result_fluid = result_fluid;
        this.experience = exp;
        this.recipeTime = time;
    }
    
    public static FermenterRecipeBuilder fermenting(FluidIngredient fluid, FluidStack result_fluid, float exp, int time) {
        return new FermenterRecipeBuilder(fluid, result_fluid, exp, time);
    }
    
    public static FermenterRecipeBuilder fermenting(FluidIngredient fluid, FluidStack result_fluid) {
        return new FermenterRecipeBuilder(fluid, result_fluid, 0F, 800);
    }

    public static FermenterRecipeBuilder fermenting(net.minecraft.core.HolderLookup.Provider modporterItems, FluidIngredient fluid, ItemLike resultItem, FluidStack result_fluid) {
        return new FermenterRecipeBuilder(modporterItems, fluid, resultItem, 1, result_fluid, 0F, 800);
    }

    public static FermenterRecipeBuilder fermenting(net.minecraft.core.HolderLookup.Provider modporterItems, FluidIngredient fluid, ItemLike resultItem, int count, FluidStack result_fluid) {
        return new FermenterRecipeBuilder(modporterItems, fluid, resultItem, count, result_fluid, 0F, 800);
    }

    public static FermenterRecipeBuilder fermenting(net.minecraft.core.HolderLookup.Provider modporterItems, FluidIngredient fluid, ItemLike resultItem, FluidStack result_fluid, float exp, int time) {
        return new FermenterRecipeBuilder(modporterItems, fluid, resultItem, 1, result_fluid, exp, time);
    }

    public static FermenterRecipeBuilder fermenting(net.minecraft.core.HolderLookup.Provider modporterItems, FluidIngredient fluid, ItemLike resultItem, int count, FluidStack result_fluid, float exp,
            int time) {
        return new FermenterRecipeBuilder(modporterItems, fluid, resultItem, count, result_fluid, exp, time);
    }

    public FermenterRecipeBuilder requires(net.minecraft.core.HolderGetter<net.minecraft.world.item.Item> modporterItems, TagKey<Item> tag) {
        return this.requires(Ingredient.of(modporterItems.getOrThrow(tag)));
    }

    public FermenterRecipeBuilder requires(ItemLike item) {
        return this.requires(item, 1);
    }

    public FermenterRecipeBuilder requires(ItemLike item, int count) {
        for (int i = 0; i < count; ++i) {
            this.requires(Ingredient.of(item));
        }
        return this;
    }

    public FermenterRecipeBuilder requires(Ingredient ingre) {
        return this.requires(ingre, 1);
    }

    public FermenterRecipeBuilder requires(Ingredient ingre, int count) {
        for (int i = 0; i < count; ++i) {
            this.ingredients.add(ingre);
        }
        return this;
    }
    
    public FermenterRecipeBuilder addResult(net.minecraft.core.HolderLookup.Provider modporterItems, ItemLike result) {
        return this.addResult(modporterItems, result, 1);
    }

    public FermenterRecipeBuilder addResult(net.minecraft.core.HolderLookup.Provider modporterItems, ItemLike result, int count) {
        this.result.add(com.modporter.generated.sakura.v2612.datagen.LegacyDatagenDefaults.stack(modporterItems, result.asItem(), count));
        return this;
    }

    public void save(RecipeOutput consumer, Identifier id) {
        FermenterRecipeBuilder.Result result = new FermenterRecipeBuilder.Result(id, this.fluid, this.result, this.ingredients,
                result_fluid, this.experience, this.recipeTime);
        consumer.accept(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.RECIPE, result.getId()), result.recipe, null);
    }


    public static class Result {
        private final Identifier id;
        private final FermenterRecipe recipe = new FermenterRecipe();

        public Result(Identifier id, FluidIngredient fluid, NonNullList<ItemStack> result, NonNullList<Ingredient> ingredients
                , FluidStack result_fluid, float exp, int time) {
            this.id = id;
            recipe.outputItems = result;
            recipe.inputFluid = fluid;
            recipe.inputItems = ingredients;
            recipe.outputFluid = result_fluid;
            recipe.experience = exp;
            recipe.recipeTime = time;
        }

        public void serializeRecipeData(JsonObject json) {
            JsonObject recipeJson = com.modporter.generated.sakura.v2612.recipes.LegacyRecipeBindings.<cn.mcmod.sakura.base.AbstractRecipeSerializer<cn.mcmod.sakura.recipes.FermenterRecipe>>source(RecipeTypeRegistry.FERMENTER_RECIPE_SERIALIZER.get()).toJson(recipe);
            json.add("ingredients", recipeJson.get("ingredients"));
            json.add("fluid", recipeJson.get("fluid"));
            json.add("results", recipeJson.get("results"));
            json.add("result_fluid", recipeJson.get("result_fluid"));
            json.add("experience", recipeJson.get("experience"));
            json.add("recipeTime", recipeJson.get("recipeTime"));
        }

        public RecipeSerializer<?> getType() {
            return RecipeTypeRegistry.FERMENTER_RECIPE_SERIALIZER.get();
        }

        public Identifier getId() {
            return this.id;
        }

        @Nullable
        public JsonObject serializeAdvancement() {
            return null;
        }

        @Nullable
        public Identifier getAdvancementId() {
            return null;
        }
    }

}
