package cn.mcmod.sakura.block.entity;

import java.util.List;
import java.util.Optional;
import javax.annotation.Nullable;
import cn.mcmod.sakura.block.machines.ChoppingBoardBlock;
import cn.mcmod.sakura.recipes.ChoppingRecipe;
import cn.mcmod.sakura.recipes.RecipeTypeRegistry;
import cn.mcmod_mmf.mmlib.block.entity.SyncedBlockEntity;
import cn.mcmod_mmf.mmlib.utils.LevelUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.capabilities.Capabilities;
import com.modporter.generated.sakura.compat.LazyOptional;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.wrapper.RecipeWrapper;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import com.modporter.generated.sakura.compat.LazyOptional;





public class ChoppingBoardBlockEntity extends SyncedBlockEntity {

    private final ItemStackHandler inventory;

    private final LazyOptional<IItemHandler> inputHandler;

    private Identifier lastRecipeID;

    private int recipeTime;

    private int recipeTimeTotal;

    public ChoppingBoardBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegistry.CHOPPING_BOARD.get(), pos, state);
        inventory = createHandler();
        inputHandler = LazyOptional.of(() -> inventory);
    }

    @Override
    protected void loadAdditional(net.minecraft.world.level.storage.ValueInput input) {
    CompoundTag compound = com.modporter.generated.sakura.v2612.storage.LegacyValueIO.tag(input);
    HolderLookup.Provider registries = com.modporter.generated.sakura.v2612.storage.LegacyValueIO.registries(input);
    super.loadAdditional(input);
        com.modporter.generated.sakura.v2612.transfer.LegacyItemStackHandler.deserializeNBT(inventory, registries, compound.getCompoundOrEmpty("Inventory"));
        recipeTime = compound.getIntOr("RecipeTime", 0);
        recipeTimeTotal = compound.getIntOr("RecipeTimeTotal", 0);
    }

    @Override
    public void saveAdditional(net.minecraft.world.level.storage.ValueOutput output) {
    CompoundTag compound = new CompoundTag();
    HolderLookup.Provider registries = com.modporter.generated.sakura.v2612.storage.LegacyValueIO.registries(output);
    com.modporter.generated.sakura.v2612.storage.LegacyValueIO.save(compound, registries, super::saveAdditional);
        compound.put("Inventory", com.modporter.generated.sakura.v2612.transfer.LegacyItemStackHandler.serializeNBT(inventory, registries));
        compound.putInt("RecipeTime", this.recipeTime);
        compound.putInt("RecipeTimeTotal", this.recipeTimeTotal);
        output.store(compound);
    }

    public int getRecipeTime() {
        return recipeTime;
    }

    public boolean processStoredItemUsingTool(ItemStack toolStack, @Nullable Player player) {
        if (level == null)
            return false;
        Optional<ChoppingRecipe> matchingRecipe = getMatchingRecipe(new RecipeWrapper(inventory), toolStack, player);
        matchingRecipe.ifPresent(recipe -> {
            this.recipeTimeTotal = recipe.getRecipeTime();
            List<ItemStack> results = recipe.rollByproducts(level.getRandom(), player.registryAccess().lookup(net.minecraft.core.registries.Registries.ENCHANTMENT)
                    .flatMap(registry -> registry.get(Enchantments.FORTUNE))
                    .map(holder -> net.minecraft.world.item.enchantment.EnchantmentHelper.getItemEnchantmentLevel(holder, toolStack))
                    .orElse(0));
            for (ItemStack resultStack : results) {
                Direction direction = getBlockState().getValue(ChoppingBoardBlock.FACING).getCounterClockWise();
                LevelUtils.spawnItemEntity(level, resultStack.copy(), worldPosition.getX() + 0.5 + (direction.getStepX() * 0.2), worldPosition.getY() + 0.2, worldPosition.getZ() + 0.5 + (direction.getStepZ() * 0.2), direction.getStepX() * 0.2F, 0.0F, direction.getStepZ() * 0.2F);
            }
            if (player != null) {
                toolStack.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
            } else {
                                toolStack.setDamageValue(toolStack.getDamageValue() + 1);

                    if (toolStack.getDamageValue() >= toolStack.getMaxDamage()) {
                            toolStack.setCount(0);
                    }
            }
            playProcessingSound(toolStack, getStoredItem());
            if (this.recipeTime < recipeTimeTotal - 1) {
                this.recipeTime++;
            } else {
                if (!setResult(recipe))
                    removeItem();
            }
        });
        return matchingRecipe.isPresent();
    }

    private Optional<ChoppingRecipe> getMatchingRecipe(RecipeWrapper recipeWrapper, ItemStack toolStack, @Nullable Player player) {
        if (level == null)
            return Optional.empty();
        if (lastRecipeID != null) {
            RecipeHolder<?> recipe = com.modporter.generated.sakura.v2612.recipes.LegacyRecipeLookup.of(level).getAllRecipesFor(RecipeTypeRegistry.CHOPPING_RECIPE_TYPE.get()).stream().filter(now -> now.id().identifier().equals(lastRecipeID)).findFirst().get();
            if (recipe.value() instanceof ChoppingRecipe choppingRecipe && choppingRecipe.matches(recipeWrapper, level) && (choppingRecipe).getTool().test(toolStack)) {
                return Optional.of((ChoppingRecipe) recipe.value());
            }
        }
        List<RecipeHolder<ChoppingRecipe>> recipeList = com.modporter.generated.sakura.v2612.recipes.LegacyRecipeLookup.of(level).getRecipesFor(RecipeTypeRegistry.CHOPPING_RECIPE_TYPE.get(), recipeWrapper, level, ( modporterRecipe,  modporterRegistries) -> modporterRecipe.value().getResultItem(modporterRegistries));
        if (recipeList.isEmpty()) {
            if (player != null)
                player.sendOverlayMessage(Component.translatable("sakura.block.chopping_board.invalid_item"));
            return Optional.empty();
        }
        Optional<ChoppingRecipe> recipe = recipeList.stream()
                .map(RecipeHolder::value).filter(cuttingRecipe -> cuttingRecipe.getTool().test(toolStack)).findFirst();
        if (!recipe.isPresent()) {
            if (player != null)
                player.sendOverlayMessage(Component.translatable("sakura.block.chopping_board.invalid_tool"));
            return Optional.empty();
        }
        lastRecipeID = recipeList.stream()
                .filter(h -> h.value() == recipe.get()).findFirst()
                .map( modporterRecipe -> modporterRecipe.id().identifier()).orElse(null);
        return recipe;
    }

    public void playProcessingSound(ItemStack tool, ItemStack boardItem) {
        if (tool.is(Tags.Items.TOOLS_SHEAR)) {
            playSound(SoundEvents.SHEEP_SHEAR, 1.0F, 1.0F);
        } else if (boardItem.getItem() instanceof BlockItem blockItem) {
            Block block = blockItem.getBlock();
            SoundType soundType = block.defaultBlockState().getSoundType();
            playSound(soundType.getBreakSound(), 1.0F, 0.8F);
        } else {
            playSound(SoundEvents.WOOD_HIT, 1.0F, 0.8F);
        }
    }

    public void playSound(SoundEvent sound, float volume, float pitch) {
        if (level != null)
            level.playSound(null, worldPosition.getX() + 0.5F, worldPosition.getY() + 0.5F, worldPosition.getZ() + 0.5F, sound, SoundSource.BLOCKS, volume, pitch);
    }

    public boolean addItem(ItemStack itemStack) {
        if (isEmpty() && !itemStack.isEmpty()) {
            inventory.setStackInSlot(0, itemStack.split(1));
            inventoryChanged();
            return true;
        }
        return false;
    }

    public boolean setResult(ChoppingRecipe recipe) {
        ItemStack resultItem = recipe.getResultItem(null);
        if (!resultItem.isEmpty()) {
            if (resultItem.getCount() > 1) {
                for (int i = 1; i < resultItem.getCount(); i++) {
                    Direction direction = getBlockState().getValue(ChoppingBoardBlock.FACING).getCounterClockWise();
                    LevelUtils.spawnItemEntity(level, resultItem.copy().split(1), worldPosition.getX() + 0.5 + (direction.getStepX() * 0.2), worldPosition.getY() + 0.2, worldPosition.getZ() + 0.5 + (direction.getStepZ() * 0.2), direction.getStepX() * 0.2F, 0.0F, direction.getStepZ() * 0.2F);
                }
            }
            inventory.setStackInSlot(0, resultItem.copy().split(1));
            inventoryChanged();
            return true;
        }
        return false;
    }

    public ItemStack removeItem() {
        if (!isEmpty()) {
            ItemStack item = getStoredItem().split(1);
            inventoryChanged();
            return item;
        }
        return ItemStack.EMPTY;
    }

    public IItemHandler getInventory() {
        return inventory;
    }

    public ItemStack getStoredItem() {
        return inventory.getStackInSlot(0);
    }

    public boolean isEmpty() {
        return inventory.getStackInSlot(0).isEmpty();
    }


    @Override
    protected void inventoryChanged() {
        this.recipeTime = 0;
        super.inventoryChanged();
    }

    @Override
    public void setRemoved() {
        super.setRemoved();
        inputHandler.invalidate();
    }

    private ItemStackHandler createHandler() {
        return new com.modporter.generated.sakura.v2612.transfer.LegacyItemStackHandler() {

            @Override
            public int getSlotLimit(int slot) {
                return 1;
            }

            @Override
            protected void onCommittedContentsChanged(int slot) {
                inventoryChanged();
            }
        };
    }


    public static void registerCapabilities(RegisterCapabilitiesEvent event) {

        event.registerBlockEntity(
                net.neoforged.neoforge.capabilities.Capabilities.Item.BLOCK,
                BlockEntityRegistry.CHOPPING_BOARD.get(),
                (ChoppingBoardBlockEntity blockEntity, net.minecraft.core.Direction side) -> com.modporter.generated.sakura.v2612.transfer.LegacyItemHandler.nativeOf(blockEntity.inputHandler.orElse(null)));
    }
}
