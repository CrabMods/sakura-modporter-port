package cn.mcmod.sakura.data.client;

import cn.mcmod.sakura.block.BlockItemRegistry;
import cn.mcmod.sakura.block.machines.StoneMortarBlock;
import cn.mcmod.sakura.fluid.BucketItemRegistry;
import cn.mcmod_mmf.mmlib.data.AbstractItemModelProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.server.packs.resources.ResourceManager;

public class SakuraItemModelProvider extends AbstractItemModelProvider {

    public SakuraItemModelProvider(PackOutput packOutput, String modid, ResourceManager existingFileHelper) {
        super(packOutput, modid, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        BlockItemRegistry.ITEMS.getEntries().forEach(item -> {
            if (item.get() instanceof BlockItem) {
                BlockItem blockItem = (BlockItem) item.get();
                if (blockItem.getBlock() instanceof StoneMortarBlock)
                    return;
                if (blockItem.getBlock() instanceof VegetationBlock)
                    itemBlockFlat(() -> blockItem.getBlock());
                else
                    toBlock(() -> blockItem.getBlock());
            } else {
                singleTex(item);
            }
        });
        
        BucketItemRegistry.ITEMS.getEntries().forEach((item)->{
            singleTex(item);
            
        });

    }

}
