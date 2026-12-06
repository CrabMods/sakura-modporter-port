package cn.mcmod.sakura.block;

import cn.mcmod.sakura.SakuraMod;
import cn.mcmod.sakura.block.crops.RiceCrop;
import cn.mcmod.sakura.block.crops.RiceCropRoot;
import cn.mcmod.sakura.block.foods.NabeBlock;
import cn.mcmod.sakura.block.foods.TeishokuBlock;
import cn.mcmod.sakura.block.foods.TeishokuFinishedBlock;
import cn.mcmod.sakura.block.machines.ChoppingBoardBlock;
import cn.mcmod.sakura.block.machines.CookingPotBlock;
import cn.mcmod.sakura.block.machines.DistillerBlock;
import cn.mcmod.sakura.block.machines.FermenterBlock;
import cn.mcmod.sakura.block.machines.StoneMortarBlock;
import cn.mcmod.sakura.client.particle.ParticleRegistry;
import cn.mcmod.sakura.item.ItemRegistry;
import cn.mcmod.sakura.level.tree.MapleTreeGrower;
import cn.mcmod.sakura.level.tree.SakuraTreeFeatures;
import cn.mcmod.sakura.level.tree.SakuraTreeGrower;
import cn.mcmod_mmf.mmlib.block.Age3CropBlock;
import cn.mcmod_mmf.mmlib.block.BaseCropBlock;
import cn.mcmod_mmf.mmlib.block.BaseHorizonBlock;
import cn.mcmod_mmf.mmlib.block.FacingSlab;
import cn.mcmod_mmf.mmlib.block.HighCropBlock;
import cn.mcmod_mmf.mmlib.item.info.FoodInfo;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
public class BlockRegistry {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK,
            SakuraMod.MODID);

    public static final DeferredHolder<Block, Block> SAKURA_LEAVES = BLOCKS.register("sakuraleaves",
             modporterRegistrationId -> new SakuraLeavesBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.OAK_LEAVES).strength(0.2F).randomTicks()
                    .sound(SoundType.GRASS).noOcclusion().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId)), ParticleRegistry.SAKURA_LEAF));

    public static final DeferredHolder<Block, Block> MAPLE_LEAVES_RED = BLOCKS.register("mapleleaves_red",
             modporterRegistrationId1 -> new SakuraLeavesBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.OAK_LEAVES).strength(0.2F).randomTicks()
                    .sound(SoundType.GRASS).noOcclusion().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId1)), ParticleRegistry.RED_MAPLE_LEAF));
    public static final DeferredHolder<Block, Block> MAPLE_LEAVES_GREEN = BLOCKS.register("mapleleaves_green",
             modporterRegistrationId2 -> new SakuraLeavesBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.OAK_LEAVES).strength(0.2F).randomTicks()
                    .sound(SoundType.GRASS).noOcclusion().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId2)), ParticleRegistry.GREEN_MAPLE_LEAF));
    public static final DeferredHolder<Block, Block> MAPLE_LEAVES_YELLOW = BLOCKS.register("mapleleaves_yellow",
             modporterRegistrationId3 -> new SakuraLeavesBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.OAK_LEAVES).strength(0.2F).randomTicks()
                    .sound(SoundType.GRASS).noOcclusion().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId3)), ParticleRegistry.YELLOW_MAPLE_LEAF));
    public static final DeferredHolder<Block, Block> MAPLE_LEAVES_ORANGE = BLOCKS.register("mapleleaves_orange",
             modporterRegistrationId4 -> new SakuraLeavesBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.OAK_LEAVES).strength(0.2F).randomTicks()
                    .sound(SoundType.GRASS).noOcclusion().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId4)), ParticleRegistry.ORANGE_MAPLE_LEAF));

    public static final DeferredHolder<Block, RotatedPillarBlock> SAKURA_LOG = BLOCKS.register("sakura_log",
             modporterRegistrationId5 -> log(modporterRegistrationId5, MapColor.WOOD, MapColor.PODZOL));

    public static final DeferredHolder<Block, RotatedPillarBlock> STRIPPED_SAKURA_LOG = BLOCKS.register("stripped_sakura_log",
             modporterRegistrationId7 -> log(modporterRegistrationId7, MapColor.WOOD, MapColor.WOOD));

    public static final DeferredHolder<Block, RotatedPillarBlock> SAKURA_WOOD = BLOCKS.register("sakura_wood",
             modporterRegistrationId8 -> log(modporterRegistrationId8, MapColor.PODZOL, MapColor.PODZOL));

    public static final DeferredHolder<Block, RotatedPillarBlock> STRIPPED_SAKURA_WOOD = BLOCKS
            .register("stripped_sakura_wood",  modporterRegistrationId9 -> log(modporterRegistrationId9, MapColor.WOOD, MapColor.WOOD));

    public static final DeferredHolder<Block, SaplingBlock> SAKURA_SAPLING = BLOCKS.register("sakura_sapling",
             modporterRegistrationId10 -> sapling(modporterRegistrationId10, new SakuraTreeGrower()));

    public static final DeferredHolder<Block, RotatedPillarBlock> MAPLE_LOG = BLOCKS.register("maple_log",
             modporterRegistrationId12 -> new MapleTreeLogBlock(modporterRegistrationId12));

    public static final DeferredHolder<Block, RotatedPillarBlock> MAPLE_SAP_LOG = BLOCKS.register("maple_sap_log",
             modporterRegistrationId13 -> new MapleTreeSapLogBlock(modporterRegistrationId13));

    public static final DeferredHolder<Block, RotatedPillarBlock> STRIPPED_MAPLE_LOG = BLOCKS.register("stripped_maple_log",
             modporterRegistrationId14 -> log(modporterRegistrationId14, MapColor.WOOD, MapColor.WOOD));

    public static final DeferredHolder<Block, RotatedPillarBlock> MAPLE_WOOD = BLOCKS.register("maple_wood",
             modporterRegistrationId15 -> log(modporterRegistrationId15, MapColor.PODZOL, MapColor.PODZOL));

    public static final DeferredHolder<Block, RotatedPillarBlock> STRIPPED_MAPLE_WOOD = BLOCKS.register("stripped_maple_wood",
             modporterRegistrationId16 -> log(modporterRegistrationId16, MapColor.WOOD, MapColor.WOOD));

    public static final DeferredHolder<Block, RotatedPillarBlock> BAMBOO_BLOCK = BLOCKS.register("bamboo_block",
             modporterRegistrationId17 -> new BambooBlock(modporterRegistrationId17));
    public static final DeferredHolder<Block, RotatedPillarBlock> BAMBOO_BLOCK_SUNBURNT = BLOCKS
            .register("bamboo_block_sunburnt",  modporterRegistrationId18 -> simplebambooBlock(modporterRegistrationId18, MapColor.SAND, MapColor.WOOD));
    public static final DeferredHolder<Block, RotatedPillarBlock> BAMBOO_CHARCOAL_BLOCK = BLOCKS.register(
            "bamboo_charcoal_block",  modporterRegistrationId20 -> simplebambooBlock(modporterRegistrationId20, MapColor.COLOR_GRAY, MapColor.COLOR_BLACK));

    public static final DeferredHolder<Block, Block> MAPLE_SAPLING_RED = BLOCKS.register("maple_sapling_red",
             modporterRegistrationId21 -> sapling(modporterRegistrationId21, new MapleTreeGrower(SakuraTreeFeatures.MAPLE_RED_KEY, SakuraTreeFeatures.FANCY_MAPLE_RED_KEY)));
    public static final DeferredHolder<Block, Block> MAPLE_SAPLING_GREEN = BLOCKS.register("maple_sapling_green",
             modporterRegistrationId22 -> sapling(modporterRegistrationId22, new MapleTreeGrower(SakuraTreeFeatures.MAPLE_GREEN_KEY, SakuraTreeFeatures.FANCY_MAPLE_GREEN_KEY)));
    public static final DeferredHolder<Block, Block> MAPLE_SAPLING_YELLOW = BLOCKS.register("maple_sapling_yellow",
             modporterRegistrationId23 -> sapling(modporterRegistrationId23, new MapleTreeGrower(SakuraTreeFeatures.MAPLE_YELLOW_KEY, SakuraTreeFeatures.FANCY_MAPLE_YELLOW_KEY)));
    public static final DeferredHolder<Block, Block> MAPLE_SAPLING_ORANGE = BLOCKS.register("maple_sapling_orange",
             modporterRegistrationId24 -> sapling(modporterRegistrationId24, new MapleTreeGrower(SakuraTreeFeatures.MAPLE_ORANGE_KEY, SakuraTreeFeatures.FANCY_MAPLE_ORANGE_KEY)));

    public static final DeferredHolder<Block, Block> BAMBOO_PLANT = BLOCKS.register("bamboo_plant",  modporterRegistrationId25 -> new BambooPlant(modporterRegistrationId25));
    public static final DeferredHolder<Block, Block> BAMBOOSHOOT = BLOCKS.register("bamboo_shoot",  modporterRegistrationId26 -> new BambooShoot(modporterRegistrationId26));

    public static final DeferredHolder<Block, Block> SAKURA_PLANK = BLOCKS.register("plank_sakura",
             modporterRegistrationId27 -> plank(modporterRegistrationId27, MapColor.WOOD));
    public static final DeferredHolder<Block, Block> MAPLE_PLANK = BLOCKS.register("plank_maple",
             modporterRegistrationId29 -> plank(modporterRegistrationId29, MapColor.SAND));
    public static final DeferredHolder<Block, Block> BAMBOO_PLANK = BLOCKS.register("plank_bamboo",
             modporterRegistrationId30 -> plank(modporterRegistrationId30, MapColor.SAND));
    
    public static final DeferredHolder<Block, Block> STRAW_BLOCK = BLOCKS.register("straw_block",
             modporterRegistrationId31 -> new Block(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.HAY_BLOCK).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId31))));

    public static final DeferredHolder<Block, Block> TATAMI = BLOCKS.register("tatami",
             modporterRegistrationId32 -> new TatamiBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.HAY_BLOCK).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId32))));
    public static final DeferredHolder<Block, Block> TATAMI_WAXED = BLOCKS.register("tatami_waxed",
             modporterRegistrationId33 -> new BaseHorizonBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.HAY_BLOCK).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId33))));
    public static final DeferredHolder<Block, Block> TATAMI_SUNBURNT = BLOCKS.register("tatami_sunburnt",
             modporterRegistrationId34 -> new BaseHorizonBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.HAY_BLOCK).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId34))));
    public static final DeferredHolder<Block, FacingSlab> TATAMI_SLAB = BLOCKS.register("tatami_slab",
             modporterRegistrationId35 -> new TatamiSlabBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.HAY_BLOCK).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId35))));
    public static final DeferredHolder<Block, FacingSlab> TATAMI_SLAB_WAXED = BLOCKS.register("tatami_slab_waxed",
             modporterRegistrationId36 -> new FacingSlab(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.HAY_BLOCK).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId36))));
    public static final DeferredHolder<Block, FacingSlab> TATAMI_SLAB_SUNBURNT = BLOCKS.register("tatami_slab_sunburnt",
             modporterRegistrationId37 -> new FacingSlab(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.HAY_BLOCK).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId37))));

    public static final DeferredHolder<Block, Block> RICE_CROP_ROOT = BLOCKS.register("rice_crop_root",
             modporterRegistrationId38 -> new RiceCropRoot(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.WHEAT).strength(0.2F).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId38))));
    public static final DeferredHolder<Block, Block> RICE_CROP = BLOCKS.register("rice_crop",
             modporterRegistrationId39 -> new RiceCrop(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.WHEAT).strength(0.2F).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId39))));

    public static final DeferredHolder<Block, Block> CABBAGE_CROP = BLOCKS.register("cabbage_crop",
             modporterRegistrationId40 -> new BaseCropBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.CARROTS).strength(0.2F).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId40)), ItemRegistry.CABBAGE_SEEDS));

    public static final DeferredHolder<Block, Block> RADISH_CROP = BLOCKS.register("radish_crop",
             modporterRegistrationId41 -> new Age3CropBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.CARROTS).strength(0.2F).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId41)), ItemRegistry.RADISH_SEEDS));

    public static final DeferredHolder<Block, Block> ONION_CROP = BLOCKS.register("onion_crop",
             modporterRegistrationId42 -> new Age3CropBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.CARROTS).strength(0.2F).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId42)), ItemRegistry.ONION_SEEDS));

    public static final DeferredHolder<Block, Block> REDBEAN_CROP = BLOCKS.register("redbean_crop",
             modporterRegistrationId43 -> new Age3CropBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.WHEAT).strength(0.2F).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId43)), ItemRegistry.RED_BEAN));
    
    public static final DeferredHolder<Block, Block> SOYBEAN_CROP = BLOCKS.register("soybean_crop",
             modporterRegistrationId44 -> new Age3CropBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.WHEAT).strength(0.2F).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId44)), ItemRegistry.SOYBEAN));

    public static final DeferredHolder<Block, Block> RAPESEED_CROP = BLOCKS.register("rapeseed_crop",
             modporterRegistrationId45 -> new BaseCropBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.WHEAT).strength(0.2F).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId45)), ItemRegistry.RAPESEEDS));

    public static final DeferredHolder<Block, Block> BUCKWHEAT_CROP = BLOCKS.register("buckwheat_crop",
             modporterRegistrationId46 -> new BaseCropBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.WHEAT).strength(0.2F).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId46)), ItemRegistry.BUCKWHEAT));

    public static final DeferredHolder<Block, Block> TARO_CROP = BLOCKS.register("taro_crop",
             modporterRegistrationId47 -> new Age3CropBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.WHEAT).strength(0.2F).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId47)), ItemRegistry.TARO));

    public static final DeferredHolder<Block, Block> TOMATO_CROP = BLOCKS.register("tomato_crop",
             modporterRegistrationId48 -> new HighCropBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.CARROTS).strength(0.2F).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId48)), ItemRegistry.TOMATO_SEEDS));

    public static final DeferredHolder<Block, Block> EGGPLANT_CROP = BLOCKS.register("eggplant_crop",
             modporterRegistrationId49 -> new HighCropBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.CARROTS).strength(0.2F).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId49)), ItemRegistry.EGGPLANT_SEEDS));

    public static final DeferredHolder<Block, Block> STONE_MORTAR = BLOCKS.register("stone_mortar",  modporterRegistrationId50 -> new StoneMortarBlock(modporterRegistrationId50));
    public static final DeferredHolder<Block, Block> COOKING_POT = BLOCKS.register("cooking_pot",  modporterRegistrationId51 -> new CookingPotBlock(modporterRegistrationId51));
    public static final DeferredHolder<Block, Block> FERMENTER = BLOCKS.register("fermenter",  modporterRegistrationId52 -> new FermenterBlock(modporterRegistrationId52));
    public static final DeferredHolder<Block, Block> DISTILLER = BLOCKS.register("distiller",  modporterRegistrationId53 -> new DistillerBlock(modporterRegistrationId53));
    public static final DeferredHolder<Block, Block> OBON = BLOCKS.register("obon",  modporterRegistrationId54 -> new ObonBlock(modporterRegistrationId54));
    public static final DeferredHolder<Block, Block> CHOPPING_BOARD = BLOCKS.register("chopping_board",  modporterRegistrationId55 -> new ChoppingBoardBlock(modporterRegistrationId55));
    public static final DeferredHolder<Block, Block> TEISHOUKU_FINISHED = BLOCKS.register("teishoku_finished",  modporterRegistrationId56 -> new TeishokuFinishedBlock(modporterRegistrationId56));
    public static final DeferredHolder<Block, Block> TEISHOUKU_FISH_SALT = BLOCKS.register("teishoku_fish_salt", 
             modporterRegistrationId57->new TeishokuBlock(modporterRegistrationId57, FoodInfo.builder().amountAndCalories(8, 0.8f).build()));
    public static final DeferredHolder<Block, Block> TEISHOUKU_FISH_COOKED = BLOCKS.register("teishoku_fish_cooked", 
             modporterRegistrationId58->new TeishokuBlock(modporterRegistrationId58, FoodInfo.builder().amountAndCalories(8, 0.8f).build()));
    public static final DeferredHolder<Block, Block> TEISHOUKU_FISH_RAW = BLOCKS.register("teishoku_fish_raw", 
             modporterRegistrationId59->new TeishokuBlock(modporterRegistrationId59, FoodInfo.builder().amountAndCalories(6, 0.8f).build()));
    public static final DeferredHolder<Block, Block> TEISHOKO_TAMAGOYAKI = BLOCKS.register("teishoku_tamagoyaki", 
             modporterRegistrationId60->new TeishokuBlock(modporterRegistrationId60, FoodInfo.builder().amountAndCalories(6, 0.8f).build()));
    public static final DeferredHolder<Block, Block> TEISHOKO_YAKINIKU = BLOCKS.register("teishoku_yakiniku", 
             modporterRegistrationId61->new TeishokuBlock(modporterRegistrationId61, FoodInfo.builder().amountAndCalories(10, 0.8f).build()));
    
    public static final DeferredHolder<Block, Block> NABE_SUKIYAKI = BLOCKS.register("nabe_sukiyaki", 
             modporterRegistrationId62->new NabeBlock(modporterRegistrationId62, FoodInfo.builder().amountAndCalories(12, 1f).build()));
    public static final DeferredHolder<Block, Block> NABE_ODEN = BLOCKS.register("nabe_oden", 
             modporterRegistrationId63->new NabeBlock(modporterRegistrationId63, FoodInfo.builder().amountAndCalories(12, 1f).build()));
    
    private static RotatedPillarBlock log(net.minecraft.resources.Identifier modporterRegistrationId6, MapColor top, MapColor bark) {
        return new RotatedPillarBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.OAK_LOG).mapColor( state -> (state.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? top : bark))
                .strength(2.0F).sound(SoundType.WOOD).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId6)));
    }

    private static SaplingBlock sapling(net.minecraft.resources.Identifier modporterRegistrationId11, TreeGrower tree) {
        return new SaplingBlock(tree, com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.SHORT_GRASS).noCollision().randomTicks()
                .instabreak().sound(SoundType.GRASS).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId11)));
    }

    private static RotatedPillarBlock simplebambooBlock(net.minecraft.resources.Identifier modporterRegistrationId19, MapColor top, MapColor bark) {
        return new RotatedPillarBlock(com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.BAMBOO).mapColor(state -> (state.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? top : bark))

                .strength(2.0F).sound(SoundType.BAMBOO).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId19)));
    }

    private static Block plank(net.minecraft.resources.Identifier modporterRegistrationId28, MapColor material_color) {
        return new Block(
                com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.OAK_LOG).mapColor(material_color).strength(2.0F, 3.0F).sound(SoundType.WOOD).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId28)));
    }

}
