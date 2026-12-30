package seu.seunlock;

import java.util.ArrayList;
import java.util.List;
import mods.flammpfeil.slashblade.capability.slashblade.CapabilitySlashBlade;
import mods.flammpfeil.slashblade.capability.slashblade.ISlashBladeState;
import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceLocation;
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

public class RainbowKnifeEffect extends SpecialEffect {
    public static final ResourceLocation ID = new ResourceLocation(SeUnlock.MODID, "rainbow_knife");
    private static final double RANGE = 60.0;
    private static final String TAG_BORN = "se_unlock_rainbow_born";

    public RainbowKnifeEffect() {
        super(30, true, true);
    }

    @Override
    public Component getDescription() {
        String name = "？？？";
        MutableComponent root = Component.m_237119_();
        for (int i = 0; i < name.length(); i++) {
            float t = name.length() == 1 ? 0.0f : (float) i / (float) (name.length() - 1);
            int rgb = java.awt.Color.HSBtoRGB(t * 0.78f, 0.62f, 1.0f) & 0xFFFFFF;
            root = root.m_7220_(Component.m_237113_(name.substring(i, i + 1))
                .m_130938_(st -> st.m_131148_(TextColor.m_131266_(rgb))));
        }
        return root;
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
        List<Entity> targets = new ArrayList<>();
        double rangeSq = RANGE * RANGE;
        for (Entity e : nearby) {
            double dx = e.m_20185_() - px;
            double dy = e.m_20186_() - py;
            double dz = e.m_20189_() - pz;
            if (dx * dx + dy * dy + dz * dz <= rangeSq) targets.add(e);
        }
        if (targets.isEmpty()) return;

        RandomSource rand = player.m_217043_();
        double dmg = Math.max(2.0, state.getBaseAttackModifier());
        MobEffectInstance strength = player.m_21124_(MobEffects.f_19600_);
        if (strength != null) {
            dmg *= 1.0 + 0.3 * (strength.m_19564_() + 1);
        }
        double playerDmg = player.m_21133_(Attributes.f_22281_);
        long now = level.m_46467_();
        int n = targets.size();
        for (int i = 0; i < n; i++) {
            Entity t = targets.get(i);
            RainbowKnifeEntity knife = new RainbowKnifeEntity(SeUnlock.RAINBOW_KNIFE_ENTITY.get(), level);
            double ang = Math.PI * 2.0 * i / n;
            Vec3 from = new Vec3(
                px + Math.cos(ang) * RainbowKnifeEntity.ORBIT_RADIUS,
                py + RainbowKnifeEntity.ORBIT_HEIGHT,
                pz + Math.sin(ang) * RainbowKnifeEntity.ORBIT_RADIUS);
            knife.m_146884_(from);
            knife.m_5602_(player);
            knife.setShooter(player);
            knife.setKnifeTarget(t);
            knife.setOrbitDeg((int) Math.round(Math.toDegrees(ang)) % 360);
            knife.getPersistentData().m_128356_(TAG_BORN, now);
            knife.setColor(0xFF000000 | rand.m_188503_(0x1000000));
            knife.setDamage(dmg);
            knife.getPersistentData().m_128347_(SeUnlock.TAG_BONUS_DMG, playerDmg);
            knife.setNoClip(true);
            level.m_7967_(knife);
        }
    }
}
