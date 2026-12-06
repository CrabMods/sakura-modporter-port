package cn.mcmod.sakura.block.entity;

import cn.mcmod.sakura.SakuraMod;
import cn.mcmod.sakura.block.BlockRegistry;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
public class BlockEntityRegistry {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister
            .create(BuiltInRegistries.BLOCK_ENTITY_TYPE, SakuraMod.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<StoneMortarBlockEntity>> STONE_MORTAR = BLOCK_ENTITIES
            .register("stone_mortar", () -> new BlockEntityType<>(StoneMortarBlockEntity::new, com.google.common.collect.ImmutableSet.<net.minecraft.world.level.block.Block>of(BlockRegistry.STONE_MORTAR.get())));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CookingPotBlockEntity>> COOKING_POT = BLOCK_ENTITIES.register(
            "cooking_pot",
            () -> new BlockEntityType<>(CookingPotBlockEntity::new, com.google.common.collect.ImmutableSet.<net.minecraft.world.level.block.Block>of(BlockRegistry.COOKING_POT.get())));
    
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FermenterBlockEntity>> FERMENTER = BLOCK_ENTITIES.register(
            "fermenter",
            () -> new BlockEntityType<>(FermenterBlockEntity::new, com.google.common.collect.ImmutableSet.<net.minecraft.world.level.block.Block>of(BlockRegistry.FERMENTER.get())));
    
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DistillerBlockEntity>> DISTILLER = BLOCK_ENTITIES.register(
            "distiller",
            () -> new BlockEntityType<>(DistillerBlockEntity::new, com.google.common.collect.ImmutableSet.<net.minecraft.world.level.block.Block>of(BlockRegistry.DISTILLER.get())));
    
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ObonBlockEntity>> OBON = BLOCK_ENTITIES.register(
            "obon",
            () -> new BlockEntityType<>(ObonBlockEntity::new, com.google.common.collect.ImmutableSet.<net.minecraft.world.level.block.Block>of(BlockRegistry.OBON.get())));
    
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ChoppingBoardBlockEntity>> CHOPPING_BOARD = BLOCK_ENTITIES.register(
            "chopping_board",
            () -> new BlockEntityType<>(ChoppingBoardBlockEntity::new, com.google.common.collect.ImmutableSet.<net.minecraft.world.level.block.Block>of(BlockRegistry.CHOPPING_BOARD.get())));
}
