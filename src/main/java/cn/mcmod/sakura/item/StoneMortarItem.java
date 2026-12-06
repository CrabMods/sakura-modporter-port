package cn.mcmod.sakura.item;

import java.util.function.Consumer;

import javax.annotation.Nonnull;

import com.mojang.blaze3d.vertex.PoseStack;

import cn.mcmod.sakura.SakuraMod;
import cn.mcmod.sakura.block.BlockRegistry;
import cn.mcmod.sakura.block.entity.BlockEntityRegistry;
import cn.mcmod.sakura.block.entity.StoneMortarBlockEntity;
import net.minecraft.client.Minecraft;
import com.modporter.generated.sakura.v2612.client.render.LegacyItemStackRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

public class StoneMortarItem extends BlockItem {

	public StoneMortarItem(net.minecraft.resources.Identifier modporterConstructionId) {
		super(BlockRegistry.STONE_MORTAR.get(), SakuraMod.defaultItemProperties().overrideDescription(BlockRegistry.STONE_MORTAR.get().getDescriptionId()).setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterConstructionId)));
	}

	@SuppressWarnings("removal")
public void initializeClient(Consumer<IClientItemExtensions> consumer) {
		consumer.accept(new com.modporter.generated.sakura.v2612.client.render.LegacyClientItemExtensions() {
			LegacyItemStackRenderer myRenderer;

			@Override
			public LegacyItemStackRenderer getCustomRenderer() {
				if (Minecraft.getInstance().getEntityRenderDispatcher() != null && myRenderer == null) {
					myRenderer = new LegacyItemStackRenderer(
							Minecraft.getInstance().getBlockEntityRenderDispatcher(),
							Minecraft.getInstance().getEntityModels()) {
						private StoneMortarBlockEntity blockEntity;

						@Override
						public void renderByItem(@Nonnull ItemStack stack, @Nonnull ItemDisplayContext transformType,
								@Nonnull PoseStack matrix, @Nonnull MultiBufferSource buffer, int x, int y) {
							if (blockEntity == null) {
								blockEntity = BlockEntityRegistry.STONE_MORTAR.get().create(BlockPos.ZERO,
										BlockRegistry.STONE_MORTAR.get().defaultBlockState());
							}
							com.modporter.generated.sakura.v2612.client.render.LegacyItemStackRenderer.renderBlockEntity(blockEntity, matrix, buffer, x, y);
						}
					};
				}

				return myRenderer;
			}
		});
	}
}
