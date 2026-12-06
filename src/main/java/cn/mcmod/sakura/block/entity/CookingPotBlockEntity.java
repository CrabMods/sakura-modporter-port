package cn.mcmod.sakura.block.entity;

import java.util.List;
import java.util.Optional;
import javax.annotation.Nullable;
import cn.mcmod.sakura.block.BlockRegistry;
import cn.mcmod.sakura.block.machines.CookingPotBlock;
import cn.mcmod.sakura.container.CookingPotContainer;
import cn.mcmod.sakura.inventory.CookingPotItemHandler;
import cn.mcmod.sakura.recipes.CookingPotRecipe;
import cn.mcmod.sakura.recipes.RecipeTypeRegistry;
import cn.mcmod_mmf.mmlib.block.entity.HeatableBlockEntity;
import cn.mcmod_mmf.mmlib.block.entity.SyncedBlockEntity;
import cn.mcmod.sakura.base.FluidIngredient;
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
import net.neoforged.neoforge.capabilities.Capabilities;
import com.modporter.generated.sakura.compat.LazyOptional;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction;
import com.modporter.generated.sakura.v2612.transfer.LegacyFluidTank;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.wrapper.RecipeWrapper;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.minecraft.core.HolderLookup;
import com.modporter.generated.sakura.compat.LazyOptional;




public class CookingPotBlockEntity extends SyncedBlockEntity implements MenuProvider, HeatableBlockEntity {

    public static final int TANK_CAPACITY = 2000;

    private final ItemStackHandler inventory;

    private LazyOptional<IItemHandler> inputHandler;

    private LazyOptional<IItemHandler> outputHandler;

    private LazyOptional<LegacyFluidTank> fluidTank;

    protected final ContainerData tileData;

    private final Object2IntOpenHashMap<Identifier> experienceTracker;

    private int recipeTime;

    private int recipeTimeTotal;

    private Identifier lastRecipeID;

    private boolean checkNewRecipe;

    @SuppressWarnings("this-escape")
    public CookingPotBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegistry.COOKING_POT.get(), pos, state);
        this.inventory = createHandler();
        this.inputHandler = LazyOptional.of(() -> new CookingPotItemHandler(inventory, Direction.UP));
        this.outputHandler = LazyOptional.of(() -> new CookingPotItemHandler(inventory, Direction.DOWN));
        this.tileData = createIntArray();
        this.fluidTank = LazyOptional.of(this::createFluidHandler);
        this.experienceTracker = new Object2IntOpenHashMap<>();
        this.checkNewRecipe = true;
    }

    public static void workingTick(Level level, BlockPos pos, BlockState state, CookingPotBlockEntity blockEntity) {
        boolean didInventoryChange = false;
        if (blockEntity.isHeated(level, pos) && blockEntity.hasInput()) {
            Optional<CookingPotRecipe> recipe = blockEntity.getMatchingRecipe(new RecipeWrapper(blockEntity.inventory));
            if (recipe.isPresent() && blockEntity.canWork(recipe.get(), level)) {
                didInventoryChange = blockEntity.processRecipe(recipe.get(), level);
            } else {
                blockEntity.recipeTime = 0;
            }
        } else if (blockEntity.recipeTime > 0) {
            if (state.is(BlockRegistry.COOKING_POT.get()))
                state.setValue(CookingPotBlock.OPEN, true);
            blockEntity.recipeTime = 0;
        }
        if (didInventoryChange) {
            blockEntity.inventoryChanged();
        }
    }

    private boolean hasInput() {
        for (int i = 0; i < 9; ++i) {
            if (!inventory.getStackInSlot(i).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    private Optional<CookingPotRecipe> getMatchingRecipe(RecipeWrapper inventoryWrapper) {
        if (level == null) {
            return Optional.empty();
        }
        if (lastRecipeID != null) {
            RecipeHolder<?> recipe = com.modporter.generated.sakura.v2612.recipes.LegacyRecipeLookup.of(level).getAllRecipesFor(RecipeTypeRegistry.COOKING_RECIPE_TYPE.get()).stream().filter(now -> now.id().identifier().equals(lastRecipeID)).findFirst().get();
            if (recipe.value() instanceof CookingPotRecipe cookingRecipe) {
                if (cookingRecipe.matchesWithFluid(this.fluidTank.orElse(new LegacyFluidTank(0)).getFluid(), inventoryWrapper, level)) {
                    return Optional.of(cookingRecipe);
                }
            }
        }
        if (checkNewRecipe) {
            List<RecipeHolder<CookingPotRecipe>> recipes = com.modporter.generated.sakura.v2612.recipes.LegacyRecipeLookup.of(level).getRecipesFor(RecipeTypeRegistry.COOKING_RECIPE_TYPE.get(), inventoryWrapper, level, ( modporterRecipe,  modporterRegistries) -> modporterRecipe.value().getResultItem(modporterRegistries));
            for (RecipeHolder<CookingPotRecipe> holder : recipes) {
                CookingPotRecipe recipe = holder.value();
                if (recipe.matchesWithFluid(this.fluidTank.orElse(new LegacyFluidTank(0)).getFluid(), inventoryWrapper, level)) {
                    lastRecipeID = holder.id().identifier();
                    return Optional.of(recipe);
                }
            }
        }
        checkNewRecipe = false;
        return Optional.empty();
    }

    protected boolean canWork(CookingPotRecipe recipe, Level level) {
        if (hasInput()) {
            ItemStack resultStack = recipe.getResultItem(level.registryAccess());
            if (resultStack.isEmpty()) {
                return false;
            } else {
                ItemStack outputStack = inventory.getStackInSlot(9);
                if (outputStack.isEmpty()) {
                    return true;
                } else if (!ItemStack.isSameItem(outputStack, resultStack)) {
                    return false;
                } else if (outputStack.getCount() + resultStack.getCount() <= inventory.getSlotLimit(9)) {
                    return true;
                } else {
                    return outputStack.getCount() + resultStack.getCount() <= modporterLegacyMaxStackSize(resultStack);
                }
            }
        } else {
            return false;
        }
    }

    private boolean processRecipe(CookingPotRecipe recipe, Level level) {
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
        ItemStack outStack = inventory.getStackInSlot(9);
        if (outStack.isEmpty()) {
            inventory.setStackInSlot(9, resultStack.copy());
        } else if (ItemStack.isSameItem(outStack, resultStack)) {
            outStack.grow(resultStack.getCount());
        }
        if (recipe.getRequiredFluid() != FluidIngredient.EMPTY)
            this.fluidTank.orElse(new LegacyFluidTank(0)).drain(recipe.getRequiredFluid().getRequiredAmount(), FluidAction.EXECUTE);
        trackRecipeExperience(lastRecipeID);
        for (int i = 0; i < 9; ++i) {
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
            com.modporter.generated.sakura.v2612.recipes.LegacyRecipeLookup.of(world).byKey(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.RECIPE, entry.getKey())).ifPresent(recipe -> LevelUtils.splitAndSpawnExperience(world, pos, entry.getIntValue(), ((CookingPotRecipe) recipe.value()).getExperience()));
        }
    }


    public ItemStackHandler getInventory() {
        return inventory;
    }

    public NonNullList<ItemStack> getDroppableInventory() {
        NonNullList<ItemStack> drops = NonNullList.create();
        for (int i = 0; i < 10; ++i) {
            drops.add(inventory.getStackInSlot(i));
        }
        return drops;
    }

    @Override
    public void setRemoved() {
        super.setRemoved();
        inputHandler.invalidate();
        outputHandler.invalidate();
        fluidTank.invalidate();
    }

    @Override
    protected void loadAdditional(net.minecraft.world.level.storage.ValueInput input) {
    CompoundTag compound = com.modporter.generated.sakura.v2612.storage.LegacyValueIO.tag(input);
    HolderLookup.Provider registries = com.modporter.generated.sakura.v2612.storage.LegacyValueIO.registries(input);
    super.loadAdditional(input);
        com.modporter.generated.sakura.v2612.transfer.LegacyItemStackHandler.deserializeNBT(inventory, registries, compound.getCompoundOrEmpty("Inventory"));
        recipeTime = compound.getIntOr("RecipeTime", 0);
        recipeTimeTotal = compound.getIntOr("RecipeTimeTotal", 0);
        fluidTank.ifPresent(fluid -> com.modporter.generated.sakura.v2612.storage.LegacyValueIO.read(fluid, registries, compound.getCompoundOrEmpty("FluidTank")));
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
        CompoundTag nbt = new CompoundTag();
        compound.putInt("RecipeTime", recipeTime);
        compound.putInt("RecipeTimeTotal", recipeTimeTotal);
        compound.put("Inventory", com.modporter.generated.sakura.v2612.transfer.LegacyItemStackHandler.serializeNBT(inventory, registries));
        fluidTank.ifPresent(fluid -> compound.put("FluidTank", com.modporter.generated.sakura.v2612.storage.LegacyValueIO.write(fluid, registries, nbt)));
        CompoundTag compoundRecipes = new CompoundTag();
        experienceTracker.forEach((recipeId, craftedAmount) -> compoundRecipes.putInt(recipeId.toString(), craftedAmount));
        compound.put("RecipesUsed", compoundRecipes);
        output.store(compound);
    }

    private ItemStackHandler createHandler() {
        return new com.modporter.generated.sakura.v2612.transfer.LegacyItemStackHandler(10) {

            @Override
            protected void onCommittedContentsChanged(int slot) {
                if (slot >= 0 && slot < 9) {
                    checkNewRecipe = true;
                }
                inventoryChanged();
            }
        };
    }

    private LegacyFluidTank createFluidHandler() {
        return new LegacyFluidTank(TANK_CAPACITY) {

            @Override
            public void onCommittedContentsChanged() {
                checkNewRecipe = true;
                inventoryChanged();
                super.onCommittedContentsChanged();
            }

            @Override
            public boolean isFluidValid(FluidStack stack) {
                return !stack.getFluidType().isLighterThanAir();
            }
        };
    }

    private ContainerData createIntArray() {
        return new ContainerData() {

            @Override
            public int get(int index) {
                switch(index) {
                    case 0:
                        return CookingPotBlockEntity.this.recipeTime;
                    case 1:
                        return CookingPotBlockEntity.this.recipeTimeTotal;
                    default:
                        return 0;
                }
            }

            @Override
            public void set(int index, int value) {
                switch(index) {
                    case 0:
                        CookingPotBlockEntity.this.recipeTime = value;
                        break;
                    case 1:
                        CookingPotBlockEntity.this.recipeTimeTotal = value;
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
        return new CookingPotContainer(id, player, this, this.tileData);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("container.sakura.cooking_pot");
    }

    public boolean isHeated() {
        if (level == null) {
            return false;
        }
        return this.isHeated(level, worldPosition);
    }

    public LazyOptional<LegacyFluidTank> getFluidTank() {
        return fluidTank;
    }

    @Override
    public void inventoryChanged() {
        super.inventoryChanged();
    }

        public void invalidateCaps() {
        super.invalidateCapabilities();
        inputHandler.invalidate();
        outputHandler.invalidate();
        fluidTank.invalidate();
    }

    @Override
    public void clearRemoved() {
        super.clearRemoved();
        inputHandler = LazyOptional.of(() -> new CookingPotItemHandler(inventory, Direction.UP));
        outputHandler = LazyOptional.of(() -> new CookingPotItemHandler(inventory, Direction.DOWN));
        fluidTank = LazyOptional.of(this::createFluidHandler);
    }


    public static void registerCapabilities(RegisterCapabilitiesEvent event) {

        event.registerBlockEntity(
                net.neoforged.neoforge.capabilities.Capabilities.Item.BLOCK,
                BlockEntityRegistry.COOKING_POT.get(),
                (CookingPotBlockEntity blockEntity, net.minecraft.core.Direction side) -> com.modporter.generated.sakura.v2612.transfer.LegacyItemHandler.nativeOf((!blockEntity.isRemoved()) ? (side == null || side.equals(Direction.UP) ? blockEntity.inputHandler.orElse(null) : blockEntity.outputHandler.orElse(null)) : null));

        event.registerBlockEntity(
                net.neoforged.neoforge.capabilities.Capabilities.Fluid.BLOCK,
                BlockEntityRegistry.COOKING_POT.get(),
                (CookingPotBlockEntity blockEntity, net.minecraft.core.Direction side) -> com.modporter.generated.sakura.v2612.transfer.LegacyFluidHandler.nativeOf((!blockEntity.isRemoved()) ? blockEntity.fluidTank.orElse(null) : null));
    }

    private static int modporterLegacyMaxStackSize(net.minecraft.world.item.ItemStack stack) {
        return stack.isEmpty() ? 64 : stack.getMaxStackSize();
    }
}
