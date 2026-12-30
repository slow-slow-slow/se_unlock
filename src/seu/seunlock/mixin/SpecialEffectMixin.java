package seu.seunlock.mixin;

import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SpecialEffect.class)
public abstract class SpecialEffectMixin {
    @Inject(method = "isCopiable", at = @At("HEAD"), cancellable = true, remap = false)
    private void seUnlock$isCopiable(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(Boolean.TRUE);
    }

    @Inject(method = "isRemovable", at = @At("HEAD"), cancellable = true, remap = false)
    private void seUnlock$isRemovable(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(Boolean.TRUE);
    }
}
