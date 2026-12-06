package cn.mcmod.sakura.item;

import java.util.Map;
import java.util.function.Supplier;

import cn.mcmod.sakura.SakuraMod;
import cn.mcmod.sakura.block.BlockRegistry;
import cn.mcmod.sakura.item.enums.SakuraNormalItemSet;
import cn.mcmod_mmf.mmlib.item.ItemFoodSeeds;
import cn.mcmod_mmf.mmlib.item.info.FoodInfo;
import cn.mcmod_mmf.mmlib.registry.ItemRegistryUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
public class ItemRegistry {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, SakuraMod.MODID);

    public static final DeferredHolder<Item, Item> RICE_SEEDS = register("rice_seeds",  modporterRegistrationId -> new RiceSeedsItem(modporterRegistrationId));

    public static final DeferredHolder<Item, Item> ONION_SEEDS = register("onion_seeds",
             modporterRegistrationId1 -> seed(modporterRegistrationId1, BlockRegistry.ONION_CROP.get()));
    public static final DeferredHolder<Item, Item> RADISH_SEEDS = register("radish_seeds",
             modporterRegistrationId3 -> seed(modporterRegistrationId3, BlockRegistry.RADISH_CROP.get()));
    public static final DeferredHolder<Item, Item> CABBAGE_SEEDS = register("cabbage_seeds",
             modporterRegistrationId4 -> seed(modporterRegistrationId4, BlockRegistry.CABBAGE_CROP.get()));
    public static final DeferredHolder<Item, Item> RAPESEEDS = register("rapeseeds",
             modporterRegistrationId5 -> seed(modporterRegistrationId5, BlockRegistry.RAPESEED_CROP.get()));
    public static final DeferredHolder<Item, Item> RED_BEAN = register("red_bean",
             modporterRegistrationId6 -> seed(modporterRegistrationId6, BlockRegistry.REDBEAN_CROP.get()));
    public static final DeferredHolder<Item, Item> SOYBEAN = register("soybean",
             modporterRegistrationId7 -> seed(modporterRegistrationId7, BlockRegistry.SOYBEAN_CROP.get()));
    public static final DeferredHolder<Item, Item> BUCKWHEAT = register("buckwheat",
             modporterRegistrationId8 -> seed(modporterRegistrationId8, BlockRegistry.BUCKWHEAT_CROP.get()));

    public static final DeferredHolder<Item, Item> EGGPLANT_SEEDS = register("eggplant_seeds",
             modporterRegistrationId9 -> seed(modporterRegistrationId9, BlockRegistry.EGGPLANT_CROP.get()));
    public static final DeferredHolder<Item, Item> TOMATO_SEEDS = register("tomato_seeds",
             modporterRegistrationId10 -> seed(modporterRegistrationId10, BlockRegistry.TOMATO_CROP.get()));

    public static final DeferredHolder<Item, ItemFoodSeeds> TARO = register("taro",
             modporterRegistrationId11 -> seed(modporterRegistrationId11, BlockRegistry.TARO_CROP.get(),
                    FoodInfo.builder().name("taro").amountAndCalories(2, 0.2F).water(0F).nutrients(2F, 2F, 0F, 0F, 0F)
                            .decayModifier(2F).heatCapacity(1F).cookingTemp(480F).build()));

    public static final Map<SakuraNormalItemSet, DeferredHolder<Item, Item>> MATERIALS = ItemRegistryUtil
            .mapOfKeys(SakuraNormalItemSet.class, material -> register(material.getName(),  modporterRegistrationId14 -> ItemRegistry.normalItem(modporterRegistrationId14)));
    
    public static final DeferredHolder<Item, Item> IRON_FISH_KNIFE = register("knife_fish",  modporterRegistrationId15->new KnifeItem(ToolMaterial.IRON, 1F, -2.0F, SakuraMod.defaultItemProperties().stacksTo(1).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId15)).useItemDescriptionPrefix()));
    public static final DeferredHolder<Item, Item> IRON_NOODLE_KNIFE = register("knife_noodle",  modporterRegistrationId16->new KnifeItem(ToolMaterial.IRON, 2F, -3.0F, SakuraMod.defaultItemProperties().stacksTo(1).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId16)).useItemDescriptionPrefix()));
    
    private static Item normalItem(net.minecraft.resources.Identifier modporterRegistrationId13) {
        return new Item(SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId13)).useItemDescriptionPrefix());
    }

    private static BlockItem seed(net.minecraft.resources.Identifier modporterRegistrationId2, Block block) {
        return new BlockItem(block, SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId2)).useItemDescriptionPrefix());
    }

    private static ItemFoodSeeds seed(net.minecraft.resources.Identifier modporterRegistrationId12, Block block, FoodInfo info) {
        return new ItemFoodSeeds(block, SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId12)).useItemDescriptionPrefix(), info);
    }
@SuppressWarnings("unchecked")
private static <V extends Item> DeferredHolder<Item, V> register(String name, java.util.function.Function<net.minecraft.resources.Identifier, V> item) {
        return (DeferredHolder<Item, V>) (DeferredHolder<?, ?>) ITEMS.register(name, item);
    }
}
