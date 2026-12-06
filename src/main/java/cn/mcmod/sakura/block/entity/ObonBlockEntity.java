package cn.mcmod.sakura.block.entity;

import cn.mcmod_mmf.mmlib.block.entity.SyncedBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import com.modporter.generated.sakura.compat.LazyOptional;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.minecraft.core.HolderLookup;
import com.modporter.generated.sakura.compat.LazyOptional;




public class ObonBlockEntity extends SyncedBlockEntity {

    private final ItemStackHandler inventory;

    private final LazyOptional<IItemHandler> inputHandler;

    public ObonBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegistry.OBON.get(), pos, state);
        inventory = createHandler();
        inputHandler = LazyOptional.of(() -> inventory);
    }

    @Override
    protected void loadAdditional(net.minecraft.world.level.storage.ValueInput input) {
    CompoundTag compound = com.modporter.generated.sakura.v2612.storage.LegacyValueIO.tag(input);
    HolderLookup.Provider registries = com.modporter.generated.sakura.v2612.storage.LegacyValueIO.registries(input);
    super.loadAdditional(input);
        com.modporter.generated.sakura.v2612.transfer.LegacyItemStackHandler.deserializeNBT(inventory, registries, compound.getCompoundOrEmpty("Inventory"));
    }

    @Override
    public void saveAdditional(net.minecraft.world.level.storage.ValueOutput output) {
    CompoundTag compound = new CompoundTag();
    HolderLookup.Provider registries = com.modporter.generated.sakura.v2612.storage.LegacyValueIO.registries(output);
    com.modporter.generated.sakura.v2612.storage.LegacyValueIO.save(compound, registries, super::saveAdditional);
        compound.put("Inventory", com.modporter.generated.sakura.v2612.transfer.LegacyItemStackHandler.serializeNBT(inventory, registries));
        output.store(compound);
    }

    public boolean addItem(ItemStack itemStack) {
        if (isEmpty() && !itemStack.isEmpty()) {
            inventory.setStackInSlot(0, itemStack.split(1));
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
                BlockEntityRegistry.OBON.get(),
                (ObonBlockEntity blockEntity, net.minecraft.core.Direction side) -> com.modporter.generated.sakura.v2612.transfer.LegacyItemHandler.nativeOf(blockEntity.inputHandler.orElse(null)));
    }
}
