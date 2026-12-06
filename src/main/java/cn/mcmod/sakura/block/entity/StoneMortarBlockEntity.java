package cn.mcmod.sakura.block.entity;

import java.util.Optional;
import javax.annotation.Nullable;
import cn.mcmod.sakura.container.StoneMortarContainer;
import cn.mcmod.sakura.inventory.StoneMortarItemHandler;
import cn.mcmod.sakura.recipes.RecipeTypeRegistry;
import cn.mcmod.sakura.recipes.StoneMortarRecipe;
import cn.mcmod_mmf.mmlib.block.entity.SyncedBlockEntity;
import cn.mcmod_mmf.mmlib.utils.LevelUtils;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.capabilities.Capabilities;
import com.modporter.generated.sakura.compat.LazyOptional;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.wrapper.RecipeWrapper;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import com.modporter.generated.sakura.compat.LazyOptional;



public class StoneMortarBlockEntity extends SyncedBlockEntity implements MenuProvider {

    private final ItemStackHandler inventory;

    private final LazyOptional<IItemHandler> inputHandler;

    private final LazyOptional<IItemHandler> outputHandler;

    protected final ContainerData tileData;

    private final Object2IntOpenHashMap<Identifier> experienceTracker;

    private int recipeTime;

    private int recipeTimeTotal;

    private Identifier lastRecipeID;

    private boolean checkNewRecipe;

    public StoneMortarBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegistry.STONE_MORTAR.get(), pos, state);
        this.inventory = createHandler();
        this.inputHandler = LazyOptional.of(() -> new StoneMortarItemHandler(inventory, Direction.UP));
        this.outputHandler = LazyOptional.of(() -> new StoneMortarItemHandler(inventory, Direction.DOWN));
        this.tileData = createIntArray();
        this.experienceTracker = new Object2IntOpenHashMap<>();
        this.checkNewRecipe = true;
    }

    public static void workingTick(Level level, BlockPos pos, BlockState state, StoneMortarBlockEntity blockEntity) {
        boolean didInventoryChange = false;
        if (blockEntity.hasInput()) {
            Optional<StoneMortarRecipe> recipe = blockEntity.getMatchingRecipe(new RecipeWrapper(blockEntity.inventory), level);
            if (recipe.isPresent() && blockEntity.canWork(recipe.get(), level)) {
                didInventoryChange = blockEntity.processRecipe(recipe.get(), level);
            } else {
                blockEntity.recipeTime = 0;
            }
        } else if (blockEntity.recipeTime > 0) {
            blockEntity.recipeTime = 0;
        }
        if (didInventoryChange) {
            blockEntity.inventoryChanged();
        }
    }

    private boolean hasInput() {
        for (int i = 0; i < 4; ++i) {
            if (!inventory.getStackInSlot(i).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    private Optional<StoneMortarRecipe> getMatchingRecipe(RecipeWrapper inventoryWrapper, Level level) {
        if (level == null) {
            return Optional.empty();
        }
        if (lastRecipeID != null) {
            RecipeHolder<?> recipe = com.modporter.generated.sakura.v2612.recipes.LegacyRecipeLookup.of(level).getAllRecipesFor(RecipeTypeRegistry.STONE_MORTAR_RECIPE_TYPE.get()).stream().filter(now -> now.id().identifier().equals(lastRecipeID)).findFirst().get();
            if (recipe.value() instanceof StoneMortarRecipe stoneMortarRecipe) {
                if (stoneMortarRecipe.matches(inventoryWrapper, level)) {
                    return Optional.of(stoneMortarRecipe);
                }
            }
        }
        if (checkNewRecipe) {
            Optional<RecipeHolder<StoneMortarRecipe>> recipe = com.modporter.generated.sakura.v2612.recipes.LegacyRecipeLookup.of(level).getRecipeFor(RecipeTypeRegistry.STONE_MORTAR_RECIPE_TYPE.get(), inventoryWrapper, level);
            if (recipe.isPresent()) {
                lastRecipeID = recipe.get().id().identifier();
                return recipe.map(RecipeHolder::value);
            }
        }
        checkNewRecipe = false;
        return Optional.empty();
    }

    protected boolean canWork(StoneMortarRecipe recipe, Level level) {
        if (hasInput()) {
            boolean check_extra = false;
            ItemStack resultStack = recipe.getResultItem(level.registryAccess());
            if (resultStack.isEmpty()) {
                return false;
            } else {
                ItemStack outStack = inventory.getStackInSlot(4);
                if (outStack.isEmpty()) {
                    check_extra = true;
                } else if (!ItemStack.isSameItem(outStack, resultStack)) {
                    return false;
                } else {
                    check_extra = outStack.getCount() + resultStack.getCount() <= modporterLegacyMaxStackSize(resultStack);
                }
                ItemStack resultExtraStack = recipe.getResultItemList().size() > 1 ? recipe.getResultItemList().get(1) : ItemStack.EMPTY;
                if (resultExtraStack.isEmpty()) {
                    return check_extra;
                } else if (check_extra) {
                    ItemStack extraStack = inventory.getStackInSlot(5);
                    if (extraStack.isEmpty()) {
                        return true;
                    } else if (!ItemStack.isSameItem(extraStack, resultExtraStack)) {
                        return false;
                    } else {
                        return extraStack.getCount() + resultExtraStack.getCount() <= modporterLegacyMaxStackSize(resultExtraStack);
                    }
                } else {
                    return false;
                }
            }
        } else {
            return false;
        }
    }

    private boolean processRecipe(StoneMortarRecipe recipe, Level level) {
        if (level == null) {
            return false;
        }
        ++recipeTime;
        recipeTimeTotal = recipe.getRecipeTime();
        if (recipeTime < recipeTimeTotal) {
            return false;
        }
        recipeTime = 0;
        ItemStack resultStack = recipe.getResultItem(level.registryAccess());
        ItemStack outStack = inventory.getStackInSlot(4);
        ItemStack extraStack = inventory.getStackInSlot(5);
        ItemStack resultExtraStack = recipe.getResultItemList().size() > 1 ? recipe.getResultItemList().get(1) : ItemStack.EMPTY;
        if (outStack.isEmpty()) {
            inventory.setStackInSlot(4, resultStack.copy());
        } else if (ItemStack.isSameItem(outStack, resultStack)) {
            outStack.grow(resultStack.getCount());
        }
        if (!resultExtraStack.isEmpty()) {
            if (extraStack.isEmpty()) {
                inventory.setStackInSlot(5, resultExtraStack.copy());
            } else if (ItemStack.isSameItem(extraStack, resultExtraStack)) {
                extraStack.grow(resultExtraStack.getCount());
            }
        }
        trackRecipeExperience(lastRecipeID);
        for (int i = 0; i < 4; ++i) {
            ItemStack slotStack = inventory.getStackInSlot(i);
            if ((slotStack.getCraftingRemainder() != null)) {
                double x = worldPosition.getX() + 0.5;
                double y = worldPosition.getY() + 0.7;
                double z = worldPosition.getZ() + 0.5;
                LevelUtils.spawnItemEntity(level, java.util.Optional.ofNullable(inventory.getStackInSlot(i).getCraftingRemainder()).map(net.minecraft.world.item.ItemStackTemplate::create).orElse(net.minecraft.world.item.ItemStack.EMPTY), x, y, z, 0F, 0.25F, 0F);
            }
            if (!slotStack.isEmpty()) {
                slotStack.shrink(1);
            }
        }
        return true;
    }

    public void trackRecipeExperience(@Nullable Identifier recipeId) {
        if (recipeId != null) {
            experienceTracker.addTo(recipeId, 1);
        }
    }

    public void clearUsedRecipes(Player player) {
        grantStoredRecipeExperience(player.level(), player.position());
        experienceTracker.clear();
    }

    public void grantStoredRecipeExperience(Level world, Vec3 pos) {
        for (Object2IntMap.Entry<Identifier> entry : experienceTracker.object2IntEntrySet()) {
            com.modporter.generated.sakura.v2612.recipes.LegacyRecipeLookup.of(world).byKey(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.RECIPE, entry.getKey())).ifPresent(recipe -> LevelUtils.splitAndSpawnExperience(world, pos, entry.getIntValue(), ((StoneMortarRecipe) recipe.value()).getExperience()));
        }
    }


    public ItemStackHandler getInventory() {
        return inventory;
    }

    public NonNullList<ItemStack> getDroppableInventory() {
        NonNullList<ItemStack> drops = NonNullList.create();
        for (int i = 0; i < 6; ++i) {
            drops.add(inventory.getStackInSlot(i));
        }
        return drops;
    }

    @Override
    public void setRemoved() {
        super.setRemoved();
        inputHandler.invalidate();
        outputHandler.invalidate();
    }

    @Override
    protected void loadAdditional(net.minecraft.world.level.storage.ValueInput input) {
    CompoundTag compound = com.modporter.generated.sakura.v2612.storage.LegacyValueIO.tag(input);
    HolderLookup.Provider registries = com.modporter.generated.sakura.v2612.storage.LegacyValueIO.registries(input);
    super.loadAdditional(input);
        com.modporter.generated.sakura.v2612.transfer.LegacyItemStackHandler.deserializeNBT(inventory, registries, compound.getCompoundOrEmpty("Inventory"));
        recipeTime = compound.getIntOr("RecipeTime", 0);
        recipeTimeTotal = compound.getIntOr("RecipeTimeTotal", 0);
        CompoundTag compoundRecipes = compound.getCompoundOrEmpty("RecipesUsed");
        for (String key : compoundRecipes.keySet()) {
            experienceTracker.put(Identifier.parse(key), compoundRecipes.getIntOr(key, 0));
        }
    }

    @Override
    public void saveAdditional(net.minecraft.world.level.storage.ValueOutput output) {
    CompoundTag compound = new CompoundTag();
    HolderLookup.Provider registries = com.modporter.generated.sakura.v2612.storage.LegacyValueIO.registries(output);
    com.modporter.generated.sakura.v2612.storage.LegacyValueIO.save(compound, registries, super::saveAdditional);
        compound.putInt("RecipeTime", recipeTime);
        compound.putInt("RecipeTimeTotal", recipeTimeTotal);
        compound.put("Inventory", com.modporter.generated.sakura.v2612.transfer.LegacyItemStackHandler.serializeNBT(inventory, registries));
        CompoundTag compoundRecipes = new CompoundTag();
        experienceTracker.forEach((recipeId, craftedAmount) -> compoundRecipes.putInt(recipeId.toString(), craftedAmount));
        compound.put("RecipesUsed", compoundRecipes);
        output.store(compound);
    }

    private CompoundTag writeItems(CompoundTag compound, HolderLookup.Provider registries) {
        com.modporter.generated.sakura.v2612.storage.LegacyValueIO.save(compound, registries, super::saveAdditional);
        compound.put("Inventory", com.modporter.generated.sakura.v2612.transfer.LegacyItemStackHandler.serializeNBT(inventory, registries));
        return compound;
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return writeItems(new CompoundTag(), registries);
    }

    private ItemStackHandler createHandler() {
        return new com.modporter.generated.sakura.v2612.transfer.LegacyItemStackHandler(6) {

            @Override
            protected void onCommittedContentsChanged(int slot) {
                if (slot >= 0 && slot < 4) {
                    checkNewRecipe = true;
                }
                inventoryChanged();
            }
        };
    }

    private ContainerData createIntArray() {
        return new ContainerData() {

            @Override
            public int get(int index) {
                switch(index) {
                    case 0:
                        return StoneMortarBlockEntity.this.recipeTime;
                    case 1:
                        return StoneMortarBlockEntity.this.recipeTimeTotal;
                    default:
                        return 0;
                }
            }

            @Override
            public void set(int index, int value) {
                switch(index) {
                    case 0:
                        StoneMortarBlockEntity.this.recipeTime = value;
                        break;
                    case 1:
                        StoneMortarBlockEntity.this.recipeTimeTotal = value;
                        break;
                }
            }

            @Override
            public int getCount() {
                return 2;
            }
        };
    }

    @Override
    public AbstractContainerMenu createMenu(int id, Inventory player, Player entity) {
        return new StoneMortarContainer(id, player, this, tileData);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("container.sakura.stone_mortar");
    }

    public int getRotation() {
        if (net.neoforged.fml.loading.FMLLoader.getCurrent().getDist() != net.neoforged.api.distmarker.Dist.CLIENT) {
            throw new java.lang.NoSuchMethodError("Client-only method: cn.mcmod.sakura.block.entity.StoneMortarBlockEntity.getRotation()");
        }
        return ModporterClientOnly.modporterClientGetRotation(this);
    }


    public static void registerCapabilities(RegisterCapabilitiesEvent event) {

        event.registerBlockEntity(
                net.neoforged.neoforge.capabilities.Capabilities.Item.BLOCK,
                BlockEntityRegistry.STONE_MORTAR.get(),
                (StoneMortarBlockEntity blockEntity, net.minecraft.core.Direction side) -> com.modporter.generated.sakura.v2612.transfer.LegacyItemHandler.nativeOf((side == null || side.equals(Direction.UP) ? blockEntity.inputHandler.orElse(null) : blockEntity.outputHandler.orElse(null))));
    }

    private static int modporterLegacyMaxStackSize(net.minecraft.world.item.ItemStack stack) {
        return stack.isEmpty() ? 64 : stack.getMaxStackSize();
    }
    
    private static final class ModporterClientOnly {
    
    static int modporterClientGetRotation(StoneMortarBlockEntity modporterSelf) {
        return modporterSelf.recipeTime != 0 ? 360 * modporterSelf.recipeTime / modporterSelf.recipeTimeTotal : 0;
    }
    }
}
