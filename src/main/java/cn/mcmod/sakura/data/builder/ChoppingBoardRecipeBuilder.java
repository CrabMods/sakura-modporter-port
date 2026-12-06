package cn.mcmod.sakura.data.builder;

import java.util.function.Consumer;

import javax.annotation.Nullable;

import com.google.gson.JsonObject;

import cn.mcmod.sakura.recipes.ChoppingRecipe;
import cn.mcmod.sakura.recipes.RecipeTypeRegistry;
import cn.mcmod.sakura.base.ChanceResult;
import net.minecraft.core.NonNullList;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;

public class ChoppingBoardRecipeBuilder {
    private Ingredient item = com.modporter.generated.sakura.v2612.recipes.LegacyEmptyIngredient.EMPTY;
    private Ingredient tool = com.modporter.generated.sakura.v2612.recipes.LegacyEmptyIngredient.EMPTY;
    private final ItemStack result;
    private final NonNullList<ChanceResult> byproduces = NonNullList.create();
    private final float experience;
    private final int recipeTime;

    private ChoppingBoardRecipeBuilder(net.minecraft.core.HolderLookup.Provider modporterRegistries, ItemLike resultItem, int count, float exp, int time) {
        this.result = com.modporter.generated.sakura.v2612.datagen.LegacyDatagenDefaults.stack(modporterRegistries, resultItem.asItem(), count);
        this.experience = exp;
        this.recipeTime = time;
    }

    public static ChoppingBoardRecipeBuilder chop(net.minecraft.core.HolderLookup.Provider modporterItems, ItemLike resultItem) {
        return new ChoppingBoardRecipeBuilder(modporterItems, resultItem, 1, 1F, 1);
    }

    public static ChoppingBoardRecipeBuilder chop(net.minecraft.core.HolderLookup.Provider modporterItems, ItemLike resultItem, int count) {
        return new ChoppingBoardRecipeBuilder(modporterItems, resultItem, count, 1F, 1);
    }

    public static ChoppingBoardRecipeBuilder chop(net.minecraft.core.HolderLookup.Provider modporterItems, ItemLike resultItem, float exp, int time) {
        return new ChoppingBoardRecipeBuilder(modporterItems, resultItem, 1, exp, time);
    }

    public static ChoppingBoardRecipeBuilder chop(net.minecraft.core.HolderLookup.Provider modporterItems, ItemLike resultItem, int count, float exp, int time) {
        return new ChoppingBoardRecipeBuilder(modporterItems, resultItem, count, exp, time);
    }

    public ChoppingBoardRecipeBuilder requires(net.minecraft.core.HolderGetter<net.minecraft.world.item.Item> modporterItems, TagKey<Item> tag) {
        return this.requires(Ingredient.of(modporterItems.getOrThrow(tag)));
    }

    public ChoppingBoardRecipeBuilder requires(ItemLike item) {
        return this.requires(Ingredient.of(item));
    }

    public ChoppingBoardRecipeBuilder requires(Ingredient ingre) {
        if(com.modporter.generated.sakura.v2612.recipes.LegacyEmptyIngredient.isEmpty(this.item))
            this.item = ingre;
        return this;
    }
    
    public ChoppingBoardRecipeBuilder requiresTool(net.minecraft.core.HolderGetter<net.minecraft.world.item.Item> modporterItems, TagKey<Item> tag) {
        return this.requiresTool(Ingredient.of(modporterItems.getOrThrow(tag)));
    }

    public ChoppingBoardRecipeBuilder requiresTool(ItemLike item) {
        return this.requiresTool(Ingredient.of(item));
    }

    public ChoppingBoardRecipeBuilder requiresTool(Ingredient ingre) {
        if(com.modporter.generated.sakura.v2612.recipes.LegacyEmptyIngredient.isEmpty(this.tool))
            this.tool = ingre;
        return this;
    }

    public ChoppingBoardRecipeBuilder addByproduce(net.minecraft.core.HolderLookup.Provider modporterItems, ItemLike result) {
        return this.addByproduce(modporterItems, result, 1);
    }

    public ChoppingBoardRecipeBuilder addByproduce(net.minecraft.core.HolderLookup.Provider modporterItems, ItemLike result, int count) {
        this.byproduces.add(new ChanceResult(com.modporter.generated.sakura.v2612.datagen.LegacyDatagenDefaults.stack(modporterItems, result.asItem(), count), 1));
        return this;
    }
    
    public ChoppingBoardRecipeBuilder addByproduceWithChance(net.minecraft.core.HolderLookup.Provider modporterItems, ItemLike result, float chance) {
        return this.addByproduce(modporterItems, result, 1, chance);
    }

    public ChoppingBoardRecipeBuilder addByproduce(net.minecraft.core.HolderLookup.Provider modporterItems, ItemLike result, int count, float chance) {
        this.byproduces.add(new ChanceResult(com.modporter.generated.sakura.v2612.datagen.LegacyDatagenDefaults.stack(modporterItems, result.asItem(), count), chance));
        return this;
    }

    public void save(RecipeOutput consumer, Identifier id) {
        ChoppingBoardRecipeBuilder.Result result = new ChoppingBoardRecipeBuilder.Result(id, this.item, this.tool, this.result, this.byproduces, this.experience,
                this.recipeTime);
        consumer.accept(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.RECIPE, result.getId()), result.recipe, null);
    }

    public static class Result {

        private final Identifier id;
        private final ChoppingRecipe recipe = new ChoppingRecipe();

        public Result(Identifier id, Ingredient input, Ingredient tool, ItemStack result, NonNullList<ChanceResult> byproduces, float exp, int time) {
            this.id = id;
            recipe.input = input;
            recipe.tool = tool;
            recipe.output = result;
            recipe.extraOutput = byproduces;
            recipe.experience = exp;
            recipe.recipeTime = time;
        }

        public void serializeRecipeData(JsonObject json) {
            JsonObject recipeJson = com.modporter.generated.sakura.v2612.recipes.LegacyRecipeBindings.<cn.mcmod.sakura.base.AbstractRecipeSerializer<cn.mcmod.sakura.recipes.ChoppingRecipe>>source(RecipeTypeRegistry.CHOPPING_RECIPE_SERIALIZER.get()).toJson(recipe);
            json.add("ingredient", recipeJson.get("ingredient"));
            json.add("tool", recipeJson.get("tool"));
            json.add("result", recipeJson.get("result"));
            json.add("byproducts", recipeJson.get("byproducts"));
            json.add("experience", recipeJson.get("experience"));
            json.add("recipeTime", recipeJson.get("recipeTime"));
        }

        public RecipeSerializer<?> getType() {
            return RecipeTypeRegistry.CHOPPING_RECIPE_SERIALIZER.get();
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
