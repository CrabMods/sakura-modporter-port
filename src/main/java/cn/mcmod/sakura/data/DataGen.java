package cn.mcmod.sakura.data;

import cn.mcmod.sakura.SakuraMod;
import cn.mcmod.sakura.data.client.SakuraBlockStateProvider;
import cn.mcmod.sakura.data.client.SakuraItemModelProvider;
import cn.mcmod.sakura.data.compat.SakuraTFCFoodCompatProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.server.packs.resources.ResourceManager;
import net.neoforged.neoforge.data.event.GatherDataEvent.Client;
import net.neoforged.fml.common.Mod;
import java.util.concurrent.CompletableFuture;
public class DataGen {
    public static void dataGen(Client event) {
        DataGenerator dataGenerator = event.getGenerator();
        ResourceManager existingFileHelper = event.getResourceManager(net.minecraft.server.packs.PackType.CLIENT_RESOURCES);
        PackOutput packOutput = dataGenerator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> provider = event.getLookupProvider();
        dataGenerator.addProvider(true,new SakuraBlockStateProvider(packOutput, SakuraMod.MODID, existingFileHelper));
        dataGenerator.addProvider(true,new SakuraItemModelProvider(packOutput, SakuraMod.MODID, existingFileHelper));
        SakuraBlockTagsProvider block_tag = new SakuraBlockTagsProvider(packOutput, provider, SakuraMod.MODID, existingFileHelper);
        dataGenerator.addProvider(true,block_tag);
        dataGenerator.addProvider(true,new SakuraItemTagsProvider(packOutput, provider, block_tag, SakuraMod.MODID, existingFileHelper));
        dataGenerator.addProvider(true,new SakuraFluidTagsProvider(packOutput, provider, SakuraMod.MODID, existingFileHelper));
        dataGenerator.addProvider(true,new SakuraBiomeTagProvider(packOutput, provider, SakuraMod.MODID, existingFileHelper));
        dataGenerator.addProvider(true,cn.mcmod.sakura.data.SakuraRecipeProvider.modporterRunner(packOutput, provider));
        dataGenerator.addProvider(true,new SakuraLootTableProvider(packOutput, provider));
        dataGenerator.addProvider(true,new SakuraFeatureProvider(packOutput, provider));
//        dataGenerator.addProvider(event.includeServer(),new SakuraLootModifierProvider(packOutput, SakuraMod.MODID));
        dataGenerator.addProvider(true,new SakuraTFCFoodCompatProvider(packOutput, existingFileHelper));
    }
}
