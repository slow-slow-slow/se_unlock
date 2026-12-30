package seu.seunlock;

import mods.flammpfeil.slashblade.entity.EntityAbstractSummonedSword;
import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ThrownTrident;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/**
 * 强追踪：让本来直着飞的 SA 剑气 / 幻影剑，以及在副手放着此刀、主手拿弓时射出的箭，
 * 带一点追踪。追踪强度照 Eidolon Repraised 的「大天使之视」戒指：
 * 只找弹体附近 12 格内最近的活物，每 tick 做
 *     motion = (motion + normalize(目标中心 - 弹体位置)) * 0.75
 * 不是瞬间掰直，而是轻轻把弹道往目标带；每次重新挑最近的，不记死目标。
 *
 * 实体第一次被看到处于「符合条件」的状态时，在它的 Forge 持久数据里盖上
 * TAG_HOMING；之后每 tick（服务端 LevelTick END）只要还在飞就按上面那式带一下，
 * 不再要求还握着刀/弓——盖过章就一直带到命中、落地或过期。
 * 彩虹飞刀（RainbowKnifeEntity / RainbowHomingKnifeEntity）本来每 tick 自己改速度，
 * 不在这里重复掰。
 */
public class StrongTrackingEffect extends SpecialEffect {
    public static final ResourceLocation ID = new ResourceLocation(SeUnlock.MODID, "strong_tracking");
    /** 和「大天使之视」一样的 12 格（以弹体包围盒向外扩 12）。 */
    private static final double SEARCH_RANGE = 12.0;
    /** 大天使之视的阻尼/牵引系数：新速度 = (旧速度 + 朝目标单位向量) * 0.75。 */
    private static final double STEER_DAMP = 0.75;
    private static final String TAG_HOMING = "se_unlock_strong_tracking";

    public StrongTrackingEffect() {
        super(30, true, true);
    }

    @Override
    public Component getDescription() {
        MutableComponent root = Component.m_237113_("强追踪").m_130940_(ChatFormatting.AQUA);
        return root.m_7220_(Component.m_237113_("：你的SA剑气和幻影剑会被附近的敌人轻轻带弯；把带此SE的刀放在副手、主手拿弓时，射出的箭也会被带着追踪。").m_130940_(ChatFormatting.AQUA));
    }

    private static boolean isSelfGuidedKnife(Entity entity) {
        return entity instanceof RainbowKnifeEntity || entity instanceof RainbowHomingKnifeEntity;
    }

    private static LivingEntity findTarget(ServerLevel level, Entity projectile, Entity owner) {
        AABB area = projectile.m_20191_().m_82400_(SEARCH_RANGE);
        LivingEntity best = null;
        double bestSq = Double.MAX_VALUE;
        for (LivingEntity living : level.m_6443_(LivingEntity.class, area,
                l -> l.m_6084_() && !l.m_5833_() && l != owner && (owner == null || !l.m_7307_(owner)))) {
            double d = living.m_20280_(projectile);
            if (d < bestSq) {
                bestSq = d;
                best = living;
            }
        }
        return best;
    }

    private static void steer(Entity projectile, LivingEntity target) {
        Vec3 aim = new Vec3(target.m_20185_(), target.m_20186_() + target.m_20192_() * 0.5, target.m_20189_());
        Vec3 to = aim.m_82546_(projectile.m_20182_());
        if (to.m_82553_() < 1.0E-4) return;
        // 大天使之视原式：(当前速度 + 朝目标的单位方向) * 0.75
        Vec3 newMotion = projectile.m_20184_().m_82549_(to.m_82541_()).m_82490_(STEER_DAMP);
        projectile.m_20256_(newMotion);
    }

    @SubscribeEvent
    public static void onLevelTick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (!(event.level instanceof ServerLevel level)) return;

        for (Entity projectile : level.m_8583_()) {
            if (!projectile.m_6084_()) continue;
            boolean sword = projectile instanceof EntityAbstractSummonedSword && !isSelfGuidedKnife(projectile);
            boolean arrow = projectile instanceof AbstractArrow && !(projectile instanceof ThrownTrident);
            if (!sword && !arrow) continue;

            Entity owner = arrow
                ? ((AbstractArrow) projectile).m_19749_()
                : ((EntityAbstractSummonedSword) projectile).getShooter();
            CompoundTag data = projectile.getPersistentData();
            boolean tagged = data.m_128471_(TAG_HOMING);

            if (!tagged) {
                if (!(owner instanceof ServerPlayer player) || !player.m_6084_()) continue;
                if (!SeUnlock.hasActiveSe(player, ID)) continue;
                // 箭：必须主手正拿着弓（或弩）——刀在另一只手的副手，SeUnlock.hasActiveSe 会认。
                if (arrow && !(player.m_21205_().m_41720_() instanceof ProjectileWeaponItem)) continue;
                // 还在刀鞘旁绕圈的召剑（骑在主人身上）或已经插地的不盖章。
                if (projectile.m_20159_() || projectile.m_20096_()) continue;
                data.m_128379_(TAG_HOMING, true);
                tagged = true;
            }
            if (!tagged) continue;

            // 大天使之视的 mixin 也是 onHit 后放手、onGround 时不再带；绕圈的召剑不动。
            if (sword && ((EntityAbstractSummonedSword) projectile).getHitEntity() != null) continue;
            if (projectile.m_20159_() || projectile.m_20096_()) continue;

            LivingEntity target = findTarget(level, projectile, owner);
            if (target != null) steer(projectile, target);
        }
    }
}
