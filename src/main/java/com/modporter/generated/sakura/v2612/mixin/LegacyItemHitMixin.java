// SPDX-License-Identifier: Apache-2.0
package com.modporter.generated.sakura.v2612.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Restores the old true/stat branch only for an identity-matched migrated Item callback. */
@Mixin(ItemStack.class)
public abstract class LegacyItemHitMixin {
    @WrapMethod(method = "hurtEnemy(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/LivingEntity;)Z")
    private boolean modporter_itemHit_frame(LivingEntity mob, LivingEntity attacker, Operation<Boolean> original) {
        ItemStack stack = (ItemStack) (Object) this;
        com.modporter.generated.sakura.v2612.items.LegacyItemHitFrames.Frame frame = com.modporter.generated.sakura.v2612.items.LegacyItemHitFrames.open(stack, stack.getItem());
        try {
            return original.call(mob, attacker);
        } finally {
            com.modporter.generated.sakura.v2612.items.LegacyItemHitFrames.close(frame);
        }
    }

    @ModifyExpressionValue(method = "hurtEnemy(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/LivingEntity;)Z",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;has(Lnet/minecraft/core/component/DataComponentType;)Z"),
        require = 1)
    private boolean modporter_itemHit_result(boolean original) {
        return original || com.modporter.generated.sakura.v2612.items.LegacyItemHitFrames.active((ItemStack) (Object) this);
    }
}
