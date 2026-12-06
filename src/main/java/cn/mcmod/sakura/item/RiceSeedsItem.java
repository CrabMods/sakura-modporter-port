package cn.mcmod.sakura.item;

import cn.mcmod.sakura.SakuraMod;
import cn.mcmod.sakura.block.BlockRegistry;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.FarmlandBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.component.DataComponents;


public class RiceSeedsItem extends BlockItem {

    public RiceSeedsItem(net.minecraft.resources.Identifier modporterConstructionId) {
        super(BlockRegistry.RICE_CROP_ROOT.get(), SakuraMod.defaultItemProperties().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterConstructionId)).useItemDescriptionPrefix());
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        InteractionResult result = this.place(new BlockPlaceContext(context));
        if ((com.modporter.generated.sakura.v2612.world.LegacyInteractionResults.of(result) == com.modporter.generated.sakura.v2612.world.LegacyInteractionResults.Legacy.FAIL)) {
            Player player = context.getPlayer();
            BlockState targetState = context.getLevel().getBlockState(context.getClickedPos());
            if (player != null && context.getClickedFace().equals(Direction.UP)
                    && (targetState.is(BlockTags.DIRT) || targetState.getBlock() instanceof FarmlandBlock)) {
                player.sendOverlayMessage(
                        Component.translatable(SakuraMod.MODID + "." + "block.rice.invalid_placement"));
            }
        }
        return !result.consumesAction() && this.components().has(DataComponents.FOOD)
                ? this.use(context.getLevel(), context.getPlayer(), context.getHand())
                : result;
    }
}
