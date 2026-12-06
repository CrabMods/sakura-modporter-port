package cn.mcmod.sakura.fluid;

import cn.mcmod.sakura.SakuraMod;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.minecraft.world.level.block.state.BlockBehaviour;
public class FluidBlockRegistry {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, SakuraMod.MODID);
    public static final DeferredHolder<Block, LiquidBlock> FOOD_OIL_BLOCK = BLOCKS.register("food_oil",  modporterRegistrationId ->
        new LiquidBlock(FluidRegistry.FOOD_OIL.get(), com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.WATER).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId))));

    public static final DeferredHolder<Block, LiquidBlock> DOBUROKU_BLOCK = BLOCKS.register("doburoku",  modporterRegistrationId1 ->
        new LiquidBlock(FluidRegistry.DOBUROKU.get(), com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.WATER).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId1))));
    public static final DeferredHolder<Block, LiquidBlock> SAKE_BLOCK = BLOCKS.register("sake",  modporterRegistrationId2 ->
        new LiquidBlock(FluidRegistry.SAKE.get(), com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.WATER).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId2))));
    public static final DeferredHolder<Block, LiquidBlock> SHOUCHU_BLOCK = BLOCKS.register("shouchu",  modporterRegistrationId3 ->
        new LiquidBlock(FluidRegistry.SHOUCHU.get(), com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.WATER).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId3))));
    
    public static final DeferredHolder<Block, LiquidBlock> BEER_BLOCK = BLOCKS.register("beer",  modporterRegistrationId4 ->
        new LiquidBlock(FluidRegistry.BEER.get(), com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.WATER).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId4))));
    public static final DeferredHolder<Block, LiquidBlock> WHISKEY_BLOCK = BLOCKS.register("whiskey",  modporterRegistrationId5 ->
        new LiquidBlock(FluidRegistry.WHISKEY.get(), com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.WATER).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId5))));
    public static final DeferredHolder<Block, LiquidBlock> RED_WINE_BLOCK = BLOCKS.register("red_wine",  modporterRegistrationId6 ->
        new LiquidBlock(FluidRegistry.RED_WINE.get(), com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.WATER).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId6))));
    public static final DeferredHolder<Block, LiquidBlock> WHITE_WINE_BLOCK = BLOCKS.register("white_wine",  modporterRegistrationId7 ->
        new LiquidBlock(FluidRegistry.WHITE_WINE.get(), com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.WATER).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId7))));
    public static final DeferredHolder<Block, LiquidBlock> BRANDY_BLOCK = BLOCKS.register("brandy",  modporterRegistrationId8 ->
        new LiquidBlock(FluidRegistry.BRANDY.get(), com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.WATER).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId8))));
    public static final DeferredHolder<Block, LiquidBlock> RUM_BLOCK = BLOCKS.register("rum",  modporterRegistrationId9 ->
        new LiquidBlock(FluidRegistry.RUM.get(), com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.WATER).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId9))));
    public static final DeferredHolder<Block, LiquidBlock> CHAMPAGNE_BLOCK = BLOCKS.register("champagne",  modporterRegistrationId10 ->
        new LiquidBlock(FluidRegistry.CHAMPAGNE.get(), com.modporter.generated.sakura.v2612.block.LegacyBlockPropertyCopies.ofFullCopy(Blocks.WATER).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, modporterRegistrationId10))));

}
