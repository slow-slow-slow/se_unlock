package seu.seunlock;

import mods.flammpfeil.slashblade.entity.EntityAbstractSummonedSword;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class RainbowKnifeEntity extends EntityAbstractSummonedSword {
    private static final EntityDataAccessor<Integer> TARGET_ID = SynchedEntityData.m_135353_(RainbowKnifeEntity.class, EntityDataSerializers.f_135028_);
    private static final EntityDataAccessor<Integer> ORBIT_DEG = SynchedEntityData.m_135353_(RainbowKnifeEntity.class, EntityDataSerializers.f_135028_);
    public static final int ORBIT_TICKS = 12;
    public static final double ORBIT_RADIUS = 2.2;
    public static final double ORBIT_HEIGHT = 1.1;
    private static final double MIN_SPEED = 1.8;
    private static final double MAX_SPEED = 4.5;
    private static final double RETARGET_RANGE = 32.0;
    private long seUnlock$nextSearchTick = 0L;

    public RainbowKnifeEntity(EntityType<? extends RainbowKnifeEntity> type, Level level) {
        super(type, level);
    }

    @Override
    protected void m_8097_() {
        super.m_8097_();
        this.m_20088_().m_135372_(TARGET_ID, -1);
        this.m_20088_().m_135372_(ORBIT_DEG, 0);
    }

    public void setKnifeTarget(Entity target) {
        this.m_20088_().m_135381_(TARGET_ID, target == null ? -1 : target.m_19879_());
    }

    public Entity getKnifeTarget() {
        int id = this.m_20088_().m_135370_(TARGET_ID);
        return id < 0 ? null : this.m_9236_().m_6815_(id);
    }

    public void setOrbitDeg(int deg) {
        this.m_20088_().m_135381_(ORBIT_DEG, deg);
    }

    public int getOrbitDeg() {
        return this.m_20088_().m_135370_(ORBIT_DEG);
    }

    @Override
    public void m_8119_() {
        if (!this.m_9236_().m_5776_() && this.f_19797_ >= ORBIT_TICKS) {
            Entity t = this.getKnifeTarget();
            if (t == null || !t.m_6084_()) {
                long now = this.m_9236_().m_46467_();
                if (now >= this.seUnlock$nextSearchTick) {
                    Entity next = this.findNextTarget();
                    if (next != null) {
                        this.setKnifeTarget(next);
                        this.seUnlock$nextSearchTick = now;
                    } else {
                        this.seUnlock$nextSearchTick = now + 10L;
                    }
                }
            }
        }

        Entity owner = this.m_19749_();
        if (owner != null && owner.m_6084_() && this.f_19797_ < ORBIT_TICKS) {
            double step = Math.PI * 2.0 / ORBIT_TICKS;
            double ang = Math.toRadians(this.getOrbitDeg()) + (this.f_19797_ + 1) * step;
            double cx = owner.m_20185_() + Math.cos(ang) * ORBIT_RADIUS;
            double cy = owner.m_20186_() + ORBIT_HEIGHT + Math.sin((this.f_19797_ + 1) * 0.7) * 0.25;
            double cz = owner.m_20189_() + Math.sin(ang) * ORBIT_RADIUS;
            this.m_20256_(new Vec3(cx, cy, cz).m_82546_(this.m_20182_()));
        } else {
            Entity target = this.getKnifeTarget();
            if (target instanceof LivingEntity living && living.m_6084_()) {
                Vec3 aim = new Vec3(living.m_20185_(), living.m_20186_() + living.m_20192_() * 0.5, living.m_20189_());
                Vec3 dir = aim.m_82546_(this.m_20182_());
                if (dir.m_82553_() > 1.0E-4) {
                    double speed = Math.min(MAX_SPEED, MIN_SPEED + Math.max(0, this.f_19797_ - ORBIT_TICKS) * 0.25);
                    this.m_20256_(dir.m_82541_().m_82490_(speed));
                }
            }
        }
        super.m_8119_();
    }

    private Entity findNextTarget() {
        AABB area = this.m_20191_().m_82400_(RETARGET_RANGE);
        LivingEntity best = null;
        double bestSq = Double.MAX_VALUE;
        for (Entity e : this.m_9236_().m_6249_(this, area, x -> x instanceof LivingEntity && x.m_6084_() && x != this.m_19749_())) {
            double d = e.m_20280_(this);
            if (d < bestSq) {
                bestSq = d;
                best = (LivingEntity) e;
            }
        }
        return best;
    }
}
