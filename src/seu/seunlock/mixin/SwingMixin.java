package seu.seunlock.mixin;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import seu.seunlock.RainbowKnifeEffect;
import seu.seunlock.RainbowKnifeRainEffect;
import seu.seunlock.RainbowSwordEffect;

@Mixin(LivingEntity.class)
public abstract class SwingMixin {
    @Inject(method = "m_6674_", at = @At("HEAD"), remap = false)
    private void seUnlock$onSwing(InteractionHand hand, CallbackInfo ci) {
        if (!((Object) this instanceof ServerPlayer)) return;
        RainbowSwordEffect.onSwing((LivingEntity) (Object) this, hand);
        RainbowKnifeEffect.onSwing((LivingEntity) (Object) this, hand);
        RainbowKnifeRainEffect.onSwing((LivingEntity) (Object) this, hand);
    }
}
