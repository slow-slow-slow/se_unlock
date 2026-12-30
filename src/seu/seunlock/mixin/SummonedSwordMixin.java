package seu.seunlock.mixin;

import mods.flammpfeil.slashblade.entity.EntityAbstractSummonedSword;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import seu.seunlock.SeUnlock;

@Mixin(EntityAbstractSummonedSword.class)
public abstract class SummonedSwordMixin {
    @Redirect(method = "m_5790_",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;m_6469_(Lnet/minecraft/world/damagesource/DamageSource;F)Z"),
        remap = false)
    private boolean seUnlock$addPlayerDamage(Entity target, DamageSource source, float amount) {
        EntityAbstractSummonedSword self = (EntityAbstractSummonedSword) (Object) this;
        net.minecraft.nbt.CompoundTag data = self.getPersistentData();
        if (data.m_128441_(SeUnlock.TAG_BONUS_DMG)) {
            double bonus = data.m_128459_(SeUnlock.TAG_BONUS_DMG);
            if (bonus > 0.0) {
                amount += (float) bonus;
            }
        }
        return target.m_6469_(source, amount);
    }
}
