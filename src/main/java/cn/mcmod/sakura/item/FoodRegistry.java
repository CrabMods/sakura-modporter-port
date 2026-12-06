package cn.mcmod.sakura.item;

import java.util.Map;
import java.util.function.Supplier;

import cn.mcmod.sakura.SakuraMod;
import cn.mcmod.sakura.item.enums.SakuraCuisineSet;
import cn.mcmod.sakura.item.enums.SakuraFoodSet;
import cn.mcmod_mmf.mmlib.item.ItemFoodBase;
import cn.mcmod_mmf.mmlib.item.info.FoodInfo;
import cn.mcmod_mmf.mmlib.registry.ItemRegistryUtil;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
public class FoodRegistry {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, SakuraMod.MODID);

    public static final Map<SakuraFoodSet, DeferredHolder<Item, ItemFoodBase>> FOODSET = ItemRegistryUtil.mapOfKeys(
            SakuraFoodSet.class, info -> register(info.getFoodInfo().getName(),  modporterRegistrationId -> normalFood(modporterRegistrationId, info.getFoodInfo())));

    public static final Map<SakuraCuisineSet, DeferredHolder<Item, ItemFoodBase>> CUISINES = ItemRegistryUtil.mapOfKeys(
            SakuraCuisineSet.class,
            info -> register(info.getFoodInfo().getName(),  modporterRegistrationId2 -> normalFood(modporterRegistrationId2, info.getFoodInfo(), info.getContainer().get())));

    private static ItemFoodBase normalFood(net.minecraft.resources.Identifier modporterRegistrationId1, FoodInfo info) {
        return new ItemFoodBase(SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId1)).useItemDescriptionPrefix(), info);
    }

    private static ItemFoodBase normalFood(net.minecraft.resources.Identifier modporterRegistrationId3, FoodInfo info, Item container) {
        if(container == null)
            return normalFood(modporterRegistrationId3, info);
        return new ItemFoodBase(SakuraMod.defaultItemProperties().craftRemainder(container).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId3)).useItemDescriptionPrefix(), info);
    }
@SuppressWarnings("unchecked")
private static <V extends Item> DeferredHolder<Item, V> register(String name, java.util.function.Function<net.minecraft.resources.Identifier, V> item) {
        return (DeferredHolder<Item, V>) (DeferredHolder<?, ?>) ITEMS.register(name, item);
    }
}
