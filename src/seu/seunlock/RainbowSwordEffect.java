package seu.seunlock;

import java.util.ArrayList;
import java.util.List;
import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.capability.slashblade.CapabilitySlashBlade;
import mods.flammpfeil.slashblade.capability.slashblade.ISlashBladeState;
import mods.flammpfeil.slashblade.entity.EntityAbstractSummonedSword;
import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class RainbowSwordEffect extends SpecialEffect {
    public static final ResourceLocation ID = new ResourceLocation(SeUnlock.MODID, "rainbow_sword");
    private static final double RANGE = 60.0;
    private static final double SPAWN_RADIUS = 3.0;
    private static final String TAG_BORN = "se_unlock_rainbow_born";
    private static final int LIFE_TICKS = 100;

    public RainbowSwordEffect() {
        super(30, true, true);
    }

    @Override
    public Component getDescription() {
        String name = "彩虹剑";
        MutableComponent root = Component.m_237119_();
        for (int i = 0; i < name.length(); i++) {
            float t = name.length() == 1 ? 0.0f : (float) i / (float) (name.length() - 1);
            int rgb = java.awt.Color.HSBtoRGB(t * 0.78f, 0.62f, 1.0f) & 0xFFFFFF;
            root = root.m_7220_(Component.m_237113_(name.substring(i, i + 1))
                .m_130938_(st -> st.m_131148_(TextColor.m_131266_(rgb))));
        }
        return root.m_7220_(Component.m_237113_("：挥刀时，周围60格内每个生物身旁各凝出一把随机颜色的幻影剑，刺向它。").m_130940_(ChatFormatting.AQUA));
    }

    public static void onSwing(LivingEntity entity, InteractionHand hand) {
        if (!(entity instanceof ServerPlayer player)) return;
        ItemStack stack = player.m_21120_(hand);
        if (stack.m_41619_()) return;
        ISlashBladeState state = stack.getCapability(CapabilitySlashBlade.BLADESTATE).orElse(null);
        if (state == null || !state.hasSpecialEffect(ID)) return;
        if (!SpecialEffect.isEffective(ID, player.f_36078_)) return;

        Level level = player.m_9236_();
        if (level.m_5776_()) return;

        double px = player.m_20185_(), py = player.m_20186_(), pz = player.m_20189_();
        AABB area = new AABB(px - RANGE, py - RANGE, pz - RANGE, px + RANGE, py + RANGE, pz + RANGE);
        List<Entity> nearby = level.m_6249_(player, area, e -> e instanceof LivingEntity && e.m_6084_());

        RandomSource rand = player.m_217043_();
        double dmg = Math.max(2.0, state.getBaseAttackModifier());
        MobEffectInstance strength = player.m_21124_(MobEffects.f_19600_);
        if (strength != null) {
            dmg *= 1.0 + 0.3 * (strength.m_19564_() + 1);
        }
        double playerDmg = player.m_21133_(Attributes.f_22281_);
        double rangeSq = RANGE * RANGE;
        long now = level.m_46467_();

        for (Entity e : nearby) {
            double tx = e.m_20185_(), ty = e.m_20186_(), tz = e.m_20189_();
            double ddx = tx - px, ddy = ty - py, ddz = tz - pz;
            if (ddx * ddx + ddy * ddy + ddz * ddz > rangeSq) continue;

            double theta = rand.m_188500_() * Math.PI * 2.0;
            double u = rand.m_188500_() * 2.0 - 1.0;
            double s = Math.sqrt(Math.max(0.0, 1.0 - u * u));
            double r = 1.2 + rand.m_188500_() * (SPAWN_RADIUS - 1.2);

            Vec3 center = new Vec3(tx, ty + e.m_20192_() * 0.5, tz);
            Vec3 from = center.m_82520_(s * Math.cos(theta) * r, u * r, s * Math.sin(theta) * r);

            EntityAbstractSummonedSword sword = new EntityAbstractSummonedSword(SlashBlade.RegistryEvents.SummonedSword, level);
            sword.m_146884_(from);
            sword.m_5602_(player);
            sword.setShooter(player);
            sword.getPersistentData().m_128356_(TAG_BORN, now);
            sword.setColor(0xFF000000 | rand.m_188503_(0x1000000));
            sword.setDamage(dmg);
            sword.getPersistentData().m_128347_(SeUnlock.TAG_BONUS_DMG, playerDmg);
            Vec3 dir = center.m_82546_(from).m_82541_();
            sword.m_6686_(dir.f_82479_, dir.f_82480_, dir.f_82481_, 2.2f, 0.0f);
            level.m_7967_(sword);
        }
    }

    @SubscribeEvent
    public static void onLevelTick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (!(event.level instanceof ServerLevel level)) return;
        long now = level.m_46467_();
        List<Entity> expired = null;
        for (Entity e : level.m_8583_()) {
            if (!(e instanceof EntityAbstractSummonedSword)) continue;
            CompoundTag data = e.getPersistentData();
            if (!data.m_128441_(TAG_BORN)) continue;
            if (now - data.m_128454_(TAG_BORN) >= LIFE_TICKS) {
                if (expired == null) expired = new ArrayList<>();
                expired.add(e);
            }
        }
        if (expired != null) {
            for (Entity e : expired) {
                e.m_146870_();
            }
        }
    }
}
