package cn.mcmod.sakura.block;

import cn.mcmod.sakura.SakuraMod;
import cn.mcmod.sakura.item.StoneMortarItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
public class BlockItemRegistry {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, SakuraMod.MODID);

    public static final DeferredHolder<Item, Item> SAKURA_LEAVES = ITEMS.register("sakuraleaves",
             modporterRegistrationId -> new BlockItem(BlockRegistry.SAKURA_LEAVES.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.SAKURA_LEAVES.get().getDescriptionId())));

    public static final DeferredHolder<Item, Item> MAPLE_LEAVES_RED = ITEMS.register("mapleleaves_red",
             modporterRegistrationId1 -> new BlockItem(BlockRegistry.MAPLE_LEAVES_RED.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId1)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.MAPLE_LEAVES_RED.get().getDescriptionId())));
    public static final DeferredHolder<Item, Item> MAPLE_LEAVES_YELLOW = ITEMS.register("mapleleaves_yellow",
             modporterRegistrationId2 -> new BlockItem(BlockRegistry.MAPLE_LEAVES_YELLOW.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId2)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.MAPLE_LEAVES_YELLOW.get().getDescriptionId())));
    public static final DeferredHolder<Item, Item> MAPLE_LEAVES_ORANGE = ITEMS.register("mapleleaves_orange",
             modporterRegistrationId3 -> new BlockItem(BlockRegistry.MAPLE_LEAVES_ORANGE.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId3)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.MAPLE_LEAVES_ORANGE.get().getDescriptionId())));
    public static final DeferredHolder<Item, Item> MAPLE_LEAVES_GREEN = ITEMS.register("mapleleaves_green",
             modporterRegistrationId4 -> new BlockItem(BlockRegistry.MAPLE_LEAVES_GREEN.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId4)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.MAPLE_LEAVES_GREEN.get().getDescriptionId())));

    public static final DeferredHolder<Item, Item> SAKURA_LOG = ITEMS.register("sakura_log",
             modporterRegistrationId5 -> new BlockItem(BlockRegistry.SAKURA_LOG.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId5)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.SAKURA_LOG.get().getDescriptionId())));

    public static final DeferredHolder<Item, Item> STRIPPED_SAKURA_LOG = ITEMS.register("stripped_sakura_log",
             modporterRegistrationId6 -> new BlockItem(BlockRegistry.STRIPPED_SAKURA_LOG.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId6)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.STRIPPED_SAKURA_LOG.get().getDescriptionId())));

    public static final DeferredHolder<Item, Item> SAKURA_WOOD = ITEMS.register("sakura_wood",
             modporterRegistrationId7 -> new BlockItem(BlockRegistry.SAKURA_WOOD.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId7)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.SAKURA_WOOD.get().getDescriptionId())));
    public static final DeferredHolder<Item, Item> STRIPPED_SAKURA_WOOD = ITEMS.register("stripped_sakura_wood",
             modporterRegistrationId8 -> new BlockItem(BlockRegistry.STRIPPED_SAKURA_WOOD.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId8)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.STRIPPED_SAKURA_WOOD.get().getDescriptionId())));

    public static final DeferredHolder<Item, Item> MAPLE_LOG = ITEMS.register("maple_log",
             modporterRegistrationId9 -> new BlockItem(BlockRegistry.MAPLE_LOG.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId9)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.MAPLE_LOG.get().getDescriptionId())));
    public static final DeferredHolder<Item, Item> STRIPPED_MAPLE_LOG = ITEMS.register("stripped_maple_log",
             modporterRegistrationId10 -> new BlockItem(BlockRegistry.STRIPPED_MAPLE_LOG.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId10)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.STRIPPED_MAPLE_LOG.get().getDescriptionId())));

    public static final DeferredHolder<Item, Item> MAPLE_WOOD = ITEMS.register("maple_wood",
             modporterRegistrationId11 -> new BlockItem(BlockRegistry.MAPLE_WOOD.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId11)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.MAPLE_WOOD.get().getDescriptionId())));
    public static final DeferredHolder<Item, Item> STRIPPED_MAPLE_WOOD = ITEMS.register("stripped_maple_wood",
             modporterRegistrationId12 -> new BlockItem(BlockRegistry.STRIPPED_MAPLE_WOOD.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId12)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.STRIPPED_MAPLE_WOOD.get().getDescriptionId())));

    public static final DeferredHolder<Item, Item> BAMBOO_BLOCK = ITEMS.register("bamboo_block",
             modporterRegistrationId13 -> new BlockItem(BlockRegistry.BAMBOO_BLOCK.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId13)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.BAMBOO_BLOCK.get().getDescriptionId())));
    public static final DeferredHolder<Item, Item> BAMBOO_BLOCK_SUNBURNT = ITEMS.register("bamboo_block_sunburnt",
             modporterRegistrationId14 -> new BlockItem(BlockRegistry.BAMBOO_BLOCK_SUNBURNT.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId14)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.BAMBOO_BLOCK_SUNBURNT.get().getDescriptionId())));
    public static final DeferredHolder<Item, Item> BAMBOO_CHARCOAL_BLOCK = ITEMS.register("bamboo_charcoal_block",
             modporterRegistrationId15 -> new BlockItem(BlockRegistry.BAMBOO_CHARCOAL_BLOCK.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId15)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.BAMBOO_CHARCOAL_BLOCK.get().getDescriptionId())));

    public static final DeferredHolder<Item, Item> SAKURA_PLANK = ITEMS.register("plank_sakura",
             modporterRegistrationId16 -> new BlockItem(BlockRegistry.SAKURA_PLANK.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId16)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.SAKURA_PLANK.get().getDescriptionId())));
    public static final DeferredHolder<Item, Item> MAPLE_PLANK = ITEMS.register("plank_maple",
             modporterRegistrationId17 -> new BlockItem(BlockRegistry.MAPLE_PLANK.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId17)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.MAPLE_PLANK.get().getDescriptionId())));
    public static final DeferredHolder<Item, Item> BAMBOO_PLANK = ITEMS.register("plank_bamboo",
             modporterRegistrationId18 -> new BlockItem(BlockRegistry.BAMBOO_PLANK.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId18)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.BAMBOO_PLANK.get().getDescriptionId())));
    
    public static final DeferredHolder<Item, Item> TATAMI = ITEMS.register("tatami",
             modporterRegistrationId19 -> new BlockItem(BlockRegistry.TATAMI.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId19)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.TATAMI.get().getDescriptionId())));
    public static final DeferredHolder<Item, Item> TATAMI_SLAB = ITEMS.register("tatami_slab",
             modporterRegistrationId20 -> new BlockItem(BlockRegistry.TATAMI_SLAB.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId20)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.TATAMI_SLAB.get().getDescriptionId())));
    
    public static final DeferredHolder<Item, Item> TATAMI_WAXED = ITEMS.register("tatami_waxed",
             modporterRegistrationId21 -> new BlockItem(BlockRegistry.TATAMI_WAXED.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId21)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.TATAMI_WAXED.get().getDescriptionId())));
    public static final DeferredHolder<Item, Item> TATAMI_SLAB_WAXED = ITEMS.register("tatami_slab_waxed",
             modporterRegistrationId22 -> new BlockItem(BlockRegistry.TATAMI_SLAB_WAXED.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId22)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.TATAMI_SLAB_WAXED.get().getDescriptionId())));
    
    public static final DeferredHolder<Item, Item> TATAMI_SUNBURNT = ITEMS.register("tatami_sunburnt",
             modporterRegistrationId23 -> new BlockItem(BlockRegistry.TATAMI_SUNBURNT.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId23)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.TATAMI_SUNBURNT.get().getDescriptionId())));
    public static final DeferredHolder<Item, Item> TATAMI_SLAB_SUNBURNT = ITEMS.register("tatami_slab_sunburnt",
             modporterRegistrationId24 -> new BlockItem(BlockRegistry.TATAMI_SLAB_SUNBURNT.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId24)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.TATAMI_SLAB_SUNBURNT.get().getDescriptionId())));
    
    public static final DeferredHolder<Item, Item> STRAW_BLOCK = ITEMS.register("straw_block",
             modporterRegistrationId25 -> new BlockItem(BlockRegistry.STRAW_BLOCK.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId25)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.STRAW_BLOCK.get().getDescriptionId())));

    public static final DeferredHolder<Item, Item> BAMBOOSHOOT = ITEMS.register("bamboo_shoot",
             modporterRegistrationId26 -> new BlockItem(BlockRegistry.BAMBOOSHOOT.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId26)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.BAMBOOSHOOT.get().getDescriptionId())));

    public static final DeferredHolder<Item, Item> SAKURA_SAPLING = ITEMS.register("sakura_sapling",
             modporterRegistrationId27 -> new BlockItem(BlockRegistry.SAKURA_SAPLING.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId27)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.SAKURA_SAPLING.get().getDescriptionId())));

    public static final DeferredHolder<Item, Item> MAPLE_SAPLING_RED = ITEMS.register("maple_sapling_red",
             modporterRegistrationId28 -> new BlockItem(BlockRegistry.MAPLE_SAPLING_RED.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId28)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.MAPLE_SAPLING_RED.get().getDescriptionId())));
    public static final DeferredHolder<Item, Item> MAPLE_SAPLING_YELLOW = ITEMS.register("maple_sapling_yellow",
             modporterRegistrationId29 -> new BlockItem(BlockRegistry.MAPLE_SAPLING_YELLOW.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId29)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.MAPLE_SAPLING_YELLOW.get().getDescriptionId())));
    public static final DeferredHolder<Item, Item> MAPLE_SAPLING_ORANGE = ITEMS.register("maple_sapling_orange",
             modporterRegistrationId30 -> new BlockItem(BlockRegistry.MAPLE_SAPLING_ORANGE.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId30)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.MAPLE_SAPLING_ORANGE.get().getDescriptionId())));
    public static final DeferredHolder<Item, Item> MAPLE_SAPLING_GREEN = ITEMS.register("maple_sapling_green",
             modporterRegistrationId31 -> new BlockItem(BlockRegistry.MAPLE_SAPLING_GREEN.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId31)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.MAPLE_SAPLING_GREEN.get().getDescriptionId())));

    public static final DeferredHolder<Item, Item> STONE_MORTAR = ITEMS.register("stone_mortar",  modporterRegistrationId32 -> new StoneMortarItem(modporterRegistrationId32));

    public static final DeferredHolder<Item, Item> COOKING_POT = ITEMS.register("cooking_pot",
             modporterRegistrationId33 -> new BlockItem(BlockRegistry.COOKING_POT.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId33)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.COOKING_POT.get().getDescriptionId())));
    
    public static final DeferredHolder<Item, Item> FERMENTER = ITEMS.register("fermenter",
             modporterRegistrationId34 -> new BlockItem(BlockRegistry.FERMENTER.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId34)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.FERMENTER.get().getDescriptionId())));
    
    public static final DeferredHolder<Item, Item> DISTILLER = ITEMS.register("distiller",
             modporterRegistrationId35 -> new BlockItem(BlockRegistry.DISTILLER.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId35)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.DISTILLER.get().getDescriptionId())));
    
    public static final DeferredHolder<Item, Item> OBON = ITEMS.register("obon",
             modporterRegistrationId36 -> new BlockItem(BlockRegistry.OBON.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId36)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.OBON.get().getDescriptionId())));
    
    public static final DeferredHolder<Item, Item> CHOPPING_BOARD = ITEMS.register("chopping_board",
             modporterRegistrationId37 -> new BlockItem(BlockRegistry.CHOPPING_BOARD.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId37)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.CHOPPING_BOARD.get().getDescriptionId())));
    
    public static final DeferredHolder<Item, Item> TEISHOUKU_FISH_RAW = ITEMS.register("teishoku_fish_raw",
             modporterRegistrationId38 -> new BlockItem(BlockRegistry.TEISHOUKU_FISH_RAW.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId38)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.TEISHOUKU_FISH_RAW.get().getDescriptionId())));
    
    public static final DeferredHolder<Item, Item> TEISHOUKU_FISH_COOKED = ITEMS.register("teishoku_fish_cooked",
             modporterRegistrationId39 -> new BlockItem(BlockRegistry.TEISHOUKU_FISH_COOKED.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId39)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.TEISHOUKU_FISH_COOKED.get().getDescriptionId())));
    
    public static final DeferredHolder<Item, Item> TEISHOUKU_FISH_SALT = ITEMS.register("teishoku_fish_salt",
             modporterRegistrationId40 -> new BlockItem(BlockRegistry.TEISHOUKU_FISH_SALT.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId40)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.TEISHOUKU_FISH_SALT.get().getDescriptionId())));
    
    public static final DeferredHolder<Item, Item> TEISHOKO_TAMAGOYAKI = ITEMS.register("teishoku_tamagoyaki",
             modporterRegistrationId41 -> new BlockItem(BlockRegistry.TEISHOKO_TAMAGOYAKI.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId41)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.TEISHOKO_TAMAGOYAKI.get().getDescriptionId())));
    
    public static final DeferredHolder<Item, Item> TEISHOKO_YAKINIKU = ITEMS.register("teishoku_yakiniku",
             modporterRegistrationId42 -> new BlockItem(BlockRegistry.TEISHOKO_YAKINIKU.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId42)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.TEISHOKO_YAKINIKU.get().getDescriptionId())));
    
    public static final DeferredHolder<Item, Item> NABE_SUKIYAKI = ITEMS.register("nabe_sukiyaki",
             modporterRegistrationId43 -> new BlockItem(BlockRegistry.NABE_SUKIYAKI.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId43)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.NABE_SUKIYAKI.get().getDescriptionId())));
    
    public static final DeferredHolder<Item, Item> NABE_ODEN = ITEMS.register("nabe_oden",
             modporterRegistrationId44 -> new BlockItem(BlockRegistry.NABE_ODEN.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId44)).useItemDescriptionPrefix().overrideDescription(BlockRegistry.NABE_ODEN.get().getDescriptionId())));
}
