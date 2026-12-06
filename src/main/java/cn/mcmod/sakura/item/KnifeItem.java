package cn.mcmod.sakura.item;

import cn.mcmod.sakura.tags.SakuraBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import com.modporter.generated.sakura.v2612.items.LegacyDiggerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class KnifeItem extends LegacyDiggerItem {

    public KnifeItem(ToolMaterial tier, float attackDamageIn, float attackSpeedIn, Properties properties) {
        super(tier, properties.tool(tier, SakuraBlockTags.MINEABLE_WITH_KNIFE, attackDamageIn, attackSpeedIn, 0.0F));
    }
    
    @Override
    public boolean canDestroyBlock(net.minecraft.world.item.ItemStack modporterStack, BlockState state, Level worldIn, BlockPos pos, net.minecraft.world.entity.LivingEntity modporterUser) {
    if (!(modporterUser instanceof net.minecraft.world.entity.player.Player))
        return super.canDestroyBlock(modporterStack, state, worldIn, pos, modporterUser);
    net.minecraft.world.entity.player.Player player = (net.minecraft.world.entity.player.Player) modporterUser;
    return !player.isCreative();
    }

    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
    com.modporter.generated.sakura.v2612.items.LegacyItemHitFrames.activate(stack, this);
    stack.hurtAndBreak(1, attacker, EquipmentSlot.MAINHAND);
        return;
    }

}
