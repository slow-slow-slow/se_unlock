package seu.seunlock;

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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class RainbowKnifeRainEffect extends SpecialEffect {
    public static final ResourceLocation ID = new ResourceLocation(SeUnlock.MODID, "rainbow_knife_rain");
    private static final String TAG_BORN = "se_unlock_rainbow_born";

    public RainbowKnifeRainEffect() {
        super(30, true, true);
    }

    @Override
    public Component getDescription() {
        String name = "彩虹飞刀";
        MutableComponent root = Component.m_237119_();
        for (int i = 0; i < name.length(); i++) {
            float t = name.length() == 1 ? 0.0f : (float) i / (float) (name.length() - 1);
            int rgb = java.awt.Color.HSBtoRGB(t * 0.78f, 0.62f, 1.0f) & 0xFFFFFF;
            root = root.m_7220_(Component.m_237113_(name.substring(i, i + 1))
                .m_130938_(st -> st.m_131148_(TextColor.m_131266_(rgb))));
        }
        return root.m_7220_(Component.m_237113_("：挥刀时，身旁凝出一把随机颜色的幻影飞刀，追向60格内的生物。").m_130940_(ChatFormatting.AQUA));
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
        RandomSource rand = player.m_217043_();
        double dmg = Math.max(2.0, state.getBaseAttackModifier());
        MobEffectInstance strength = player.m_21124_(MobEffects.f_19600_);
        if (strength != null) {
            dmg *= 1.0 + 0.3 * (strength.m_19564_() + 1);
        }
        double playerDmg = player.m_21133_(Attributes.f_22281_);
        long now = level.m_46467_();
        Vec3 look = player.m_20154_();
        float eyeHalf = player.m_20192_() * 0.45f;

        int[][] pattern = new int[][]{{1, 1}, {1, 0}, {1, -1}, {-1, 1}, {-1, 0}, {-1, -1}};
        int dirFactor = rand.m_188503_(6);
        double ang = Math.toRadians(-player.m_146908_() + 90.0 * pattern[dirFactor][0]);
        double dx = Math.sin(ang);
        double dy = pattern[dirFactor][1] * 0.5;
        double dz = Math.cos(ang);
        dx -= look.f_82479_;
        dy -= look.f_82480_;
        dz -= look.f_82481_;
        Vec3 from = new Vec3(px + dx, py + eyeHalf + dy, pz + dz);

        RainbowHomingKnifeEntity knife = new RainbowHomingKnifeEntity(SeUnlock.RAINBOW_HOMING_KNIFE_ENTITY.get(), level);
        knife.m_146884_(from);
        knife.m_5602_(player);
        knife.setShooter(player);
        knife.setModelName(SeUnlock.KNIFE_MODEL);
        knife.getPersistentData().m_128356_(TAG_BORN, now);
        knife.setColor(0xFF000000 | rand.m_188503_(0x1000000));
        knife.setDamage(dmg);
        knife.getPersistentData().m_128347_(SeUnlock.TAG_BONUS_DMG, playerDmg);
        float[] rolls = new float[]{210.0f, -180.0f, 150.0f, -30.0f, 0.0f, 30.0f};
        knife.setRoll(rolls[rand.m_188503_(6)]);
        knife.setNoClip(true);
        knife.m_6686_(look.f_82479_, look.f_82480_, look.f_82481_, 0.8f, 0.0f);
        level.m_7967_(knife);
    }
}
