package cn.mcmod.sakura.block.entity;

import cn.mcmod.sakura.container.DistillerContainer;
import cn.mcmod.sakura.inventory.FermenterItemHandler;
import cn.mcmod.sakura.recipes.DistillerRecipe;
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
import javax.annotation.Nullable;
import java.util.List;
import java.util.Optional;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.minecraft.core.HolderLookup;
import com.modporter.generated.sakura.compat.LazyOptional;




public class DistillerBlockEntity extends SyncedBlockEntity implements MenuProvider, HeatableBlockEntity {

    public static final int TANK_CAPACITY = 4000;

    private final ItemStackHandler inventory;

    private LazyOptional<IItemHandler> inputHandler;

    private LazyOptional<IItemHandler> outputHandler;

    private LazyOptional<LegacyFluidTank> inputfluidTank;

    private LazyOptional<LegacyFluidTank> outputfluidTank;

    protected final ContainerData tileData;

    private final Object2IntOpenHashMap<Identifier> experienceTracker;

    private int recipeTime;

    private int recipeTimeTotal;

    private Identifier lastRecipeID;

    private boolean checkNewRecipe;

    @SuppressWarnings("this-escape")
    public DistillerBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegistry.DISTILLER.get(), pos, state);
        this.inventory = createHandler();
        this.inputHandler = LazyOptional.of(() -> new FermenterItemHandler(inventory, Direction.UP));
        this.outputHandler = LazyOptional.of(() -> new FermenterItemHandler(inventory, Direction.DOWN));
        this.tileData = createIntArray();
        this.inputfluidTank = LazyOptional.of(this::createInputFluidHandler);
        this.outputfluidTank = LazyOptional.of(this::createFluidHandler);
        this.experienceTracker = new Object2IntOpenHashMap<>();
        this.checkNewRecipe = true;
    }

    public static void workingTick(Level level, BlockPos pos, BlockState state, DistillerBlockEntity blockEntity) {
        boolean didInventoryChange = false;
        if (blockEntity.isHeated(level, pos) && blockEntity.hasInput()) {
            Optional<DistillerRecipe> recipe = blockEntity.getMatchingRecipe(new RecipeWrapper(blockEntity.inventory));
            if (recipe.isPresent() && blockEntity.canWork(recipe.get())) {
                didInventoryChange = blockEntity.processRecipe(recipe.get());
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
        if (this.inputfluidTank.isPresent()) {
            return !this.inputfluidTank.orElse(new LegacyFluidTank(0)).isEmpty();
        }
        for (int i = 0; i < 3; ++i) {
            if (!inventory.getStackInSlot(i).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    private Optional<DistillerRecipe> getMatchingRecipe(RecipeWrapper inventoryWrapper) {
        if (level == null) {
            return Optional.empty();
        }
        if (lastRecipeID != null) {
            RecipeHolder<?> recipe = com.modporter.generated.sakura.v2612.recipes.LegacyRecipeLookup.of(level).getAllRecipesFor(RecipeTypeRegistry.DISTILLER_RECIPE_TYPE.get()).stream().filter(now -> now.id().identifier().equals(lastRecipeID)).findFirst().get();
            if (recipe.value() instanceof DistillerRecipe cookingRecipe) {
                if (cookingRecipe.matchesWithFluid(this.inputfluidTank.orElse(new LegacyFluidTank(0)).getFluid(), inventoryWrapper, level)) {
                    return Optional.of(cookingRecipe);
                }
            }
        }
        if (checkNewRecipe) {
            List<RecipeHolder<DistillerRecipe>> recipes = com.modporter.generated.sakura.v2612.recipes.LegacyRecipeLookup.of(level).getRecipesFor(RecipeTypeRegistry.DISTILLER_RECIPE_TYPE.get(), inventoryWrapper, level, ( modporterRecipe,  modporterRegistries) -> modporterRecipe.value().getResultItem(modporterRegistries));
            for (RecipeHolder<DistillerRecipe> holder : recipes) {
                DistillerRecipe recipe = holder.value();
                if (recipe.matchesWithFluid(this.inputfluidTank.orElse(new LegacyFluidTank(0)).getFluid(), inventoryWrapper, level)) {
                    lastRecipeID = holder.id().identifier();
                    return Optional.of(recipe);
                }
            }
        }
        checkNewRecipe = false;
        return Optional.empty();
    }

    protected boolean canWork(DistillerRecipe recipe) {
        if (hasInput()) {
            NonNullList<ItemStack> resultStacks = recipe.getResultItemList();
            boolean fluid_flag = !(recipe.getResultFluid().isEmpty());
            if (this.outputfluidTank.isPresent()) {
                LegacyFluidTank outTank = this.outputfluidTank.orElse(null);
                fluid_flag = outTank.isEmpty() || recipe.getResultFluid().isEmpty() || (FluidStack.isSameFluidSameComponents(outTank.getFluid(), recipe.getResultFluid()) && outTank.getSpace() >= recipe.getResultFluid().getAmount());
            }
            boolean flag = true;
            for (int i = 3; i < resultStacks.size() + 3; i++) {
                if (!flag)
                    break;
                ItemStack resultStack = resultStacks.get(i - 3);
                ItemStack outputStack = inventory.getStackInSlot(i);
                if (outputStack.isEmpty()) {
                    flag = true;
                } else if (!ItemStack.isSameItem(outputStack, resultStack)) {
                    flag = false;
                } else if (outputStack.getCount() + resultStack.getCount() <= inventory.getSlotLimit(i)) {
                    flag = true;
                } else {
                    flag = outputStack.getCount() + resultStack.getCount() <= modporterLegacyMaxStackSize(resultStack);
                }
            }
            return fluid_flag && flag;
        }
        return false;
    }

    private boolean processRecipe(DistillerRecipe recipe) {
        if (level == null) {
            return false;
        }
        ++recipeTime;
        recipeTimeTotal = recipe.getRecipeTime();
        if (recipeTime < recipeTimeTotal) {
            return false;
        }
        recipeTime = 0;
        NonNullList<ItemStack> resultStacks = recipe.getResultItemList();
        for (int i = 3; i < resultStacks.size() + 3; i++) {
            ItemStack outStack = inventory.getStackInSlot(i);
            if (outStack.isEmpty()) {
                inventory.setStackInSlot(i, resultStacks.get(i - 3).copy());
            } else if (ItemStack.isSameItem(outStack, resultStacks.get(i - 3))) {
                outStack.grow(resultStacks.get(i - 3).getCount());
            }
        }
        if (recipe.getRequiredFluid() != FluidIngredient.EMPTY)
            this.inputfluidTank.orElse(new LegacyFluidTank(0)).drain(recipe.getRequiredFluid().getRequiredAmount(), FluidAction.EXECUTE);
        if (!recipe.getResultFluid().isEmpty())
            this.outputfluidTank.orElse(new LegacyFluidTank(0)).fill(recipe.getResultFluid(), FluidAction.EXECUTE);
        trackRecipeExperience(lastRecipeID);
        for (int i = 0; i < 3; ++i) {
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
            com.modporter.generated.sakura.v2612.recipes.LegacyRecipeLookup.of(world).byKey(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.RECIPE, entry.getKey())).ifPresent(recipe -> LevelUtils.splitAndSpawnExperience(world, pos, entry.getIntValue(), ((DistillerRecipe) recipe.value()).getExperience()));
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
        inputfluidTank.invalidate();
        outputfluidTank.invalidate();
    }

    @Override
    protected void loadAdditional(net.minecraft.world.level.storage.ValueInput input) {
    CompoundTag compound = com.modporter.generated.sakura.v2612.storage.LegacyValueIO.tag(input);
    HolderLookup.Provider registries = com.modporter.generated.sakura.v2612.storage.LegacyValueIO.registries(input);
    super.loadAdditional(input);
        com.modporter.generated.sakura.v2612.transfer.LegacyItemStackHandler.deserializeNBT(inventory, registries, compound.getCompoundOrEmpty("Inventory"));
        recipeTime = compound.getIntOr("RecipeTime", 0);
        recipeTimeTotal = compound.getIntOr("RecipeTimeTotal", 0);
        inputfluidTank.ifPresent(fluid -> com.modporter.generated.sakura.v2612.storage.LegacyValueIO.read(fluid, registries, compound.getCompoundOrEmpty("InputFluidTank")));
        outputfluidTank.ifPresent(fluid -> com.modporter.generated.sakura.v2612.storage.LegacyValueIO.read(fluid, registries, compound.getCompoundOrEmpty("OutputFluidTank")));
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
        inputfluidTank.ifPresent(fluid -> compound.put("InputFluidTank", com.modporter.generated.sakura.v2612.storage.LegacyValueIO.write(fluid, registries, nbt)));
        CompoundTag nbt2 = new CompoundTag();
        outputfluidTank.ifPresent(fluid -> compound.put("OutputFluidTank", com.modporter.generated.sakura.v2612.storage.LegacyValueIO.write(fluid, registries, nbt2)));
        CompoundTag compoundRecipes = new CompoundTag();
        experienceTracker.forEach((recipeId, craftedAmount) -> compoundRecipes.putInt(recipeId.toString(), craftedAmount));
        compound.put("RecipesUsed", compoundRecipes);
        output.store(compound);
    }

    private ItemStackHandler createHandler() {
        return new com.modporter.generated.sakura.v2612.transfer.LegacyItemStackHandler(6) {

            @Override
            protected void onCommittedContentsChanged(int slot) {
                if (slot >= 0 && slot < 3) {
                    checkNewRecipe = true;
                }
                inventoryChanged();
            }
        };
    }

    private LegacyFluidTank createInputFluidHandler() {
        return new LegacyFluidTank(TANK_CAPACITY) {

            @Override
            protected void onCommittedContentsChanged() {
                inventoryChanged();
                checkNewRecipe = true;
                super.onCommittedContentsChanged();
            }

            @Override
            public boolean isFluidValid(FluidStack stack) {
                return !stack.getFluidType().isLighterThanAir();
            }
        };
    }

    private LegacyFluidTank createFluidHandler() {
        return new LegacyFluidTank(TANK_CAPACITY) {

            @Override
            protected void onCommittedContentsChanged() {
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
                        return DistillerBlockEntity.this.recipeTime;
                    case 1:
                        return DistillerBlockEntity.this.recipeTimeTotal;
                    default:
                        return 0;
                }
            }

            @Override
            public void set(int index, int value) {
                switch(index) {
                    case 0:
                        DistillerBlockEntity.this.recipeTime = value;
                        break;
                    case 1:
                        DistillerBlockEntity.this.recipeTimeTotal = value;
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
        return new DistillerContainer(id, player, this, this.tileData);
    }

    public boolean isHeated() {
        if (level == null) {
            return false;
        }
        return this.isHeated(level, worldPosition);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("container.sakura.distiller");
    }

    public LazyOptional<LegacyFluidTank> getInputFluidTank() {
        return inputfluidTank;
    }

    public LazyOptional<LegacyFluidTank> getOutputFluidTank() {
        return outputfluidTank;
    }

        public void invalidateCaps() {
        super.invalidateCapabilities();
        inputHandler.invalidate();
        outputHandler.invalidate();
        inputfluidTank.invalidate();
        outputfluidTank.invalidate();
    }

    @Override
    public void clearRemoved() {
        super.clearRemoved();
        inputHandler = LazyOptional.of(() -> new FermenterItemHandler(inventory, Direction.UP));
        outputHandler = LazyOptional.of(() -> new FermenterItemHandler(inventory, Direction.DOWN));
        inputfluidTank = LazyOptional.of(this::createInputFluidHandler);
        outputfluidTank = LazyOptional.of(this::createFluidHandler);
    }


    public static void registerCapabilities(RegisterCapabilitiesEvent event) {

        event.registerBlockEntity(
                net.neoforged.neoforge.capabilities.Capabilities.Item.BLOCK,
                BlockEntityRegistry.DISTILLER.get(),
                (DistillerBlockEntity blockEntity, net.minecraft.core.Direction side) -> com.modporter.generated.sakura.v2612.transfer.LegacyItemHandler.nativeOf((!blockEntity.isRemoved()) ? (side == null || side.equals(Direction.UP) ? blockEntity.inputHandler.orElse(null) : blockEntity.outputHandler.orElse(null)) : null));

        event.registerBlockEntity(
                net.neoforged.neoforge.capabilities.Capabilities.Fluid.BLOCK,
                BlockEntityRegistry.DISTILLER.get(),
                (DistillerBlockEntity blockEntity, net.minecraft.core.Direction side) -> com.modporter.generated.sakura.v2612.transfer.LegacyFluidHandler.nativeOf((!blockEntity.isRemoved()) ? blockEntity.inputfluidTank.orElse(null) : null));
    }

    private static int modporterLegacyMaxStackSize(net.minecraft.world.item.ItemStack stack) {
        return stack.isEmpty() ? 64 : stack.getMaxStackSize();
    }
}
