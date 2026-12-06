// SPDX-License-Identifier: Apache-2.0
package com.modporter.generated.sakura.v2612.mixin;

import net.minecraft.core.component.PatchedDataComponentMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PatchedDataComponentMap.class)
public abstract class LegacyRecipeComponentMapCopies {
    @Inject(method = "copy", at = @At("RETURN"))
    private void modporter$trackRecipeCopy(CallbackInfoReturnable<PatchedDataComponentMap> callback) {
        var copy = callback.getReturnValue();
        var prototype = ((com.modporter.generated.sakura.v2612.mixin.LegacyRecipeComponentMapAccess) (Object) copy).modporter$recipePrototype();
        if (prototype instanceof com.modporter.generated.sakura.v2612.recipes.LegacyRecipeStacks.DeferredPrototype pending) pending.track(copy);
    }
}
