package seu.seunlock;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ambient.AmbientCreature;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * 幽灵视觉：由快捷栏里带「幽灵之眼」SE 的拔刀剑刷新（见 SpectralEyeEffect）。
 * 每 tick 把周围 60 格内的生物点亮，借助原版 Glowing + 记分板队伍给轮廓上色：
 * 被动生物绿、敌对生物红、其余非玩家（水生/其他）蓝。玩家自己也被点亮，
 * 但不强行塞进任何颜色队伍（沿用原版默认轮廓）。
 * 机制沿用幽灵之眼护符的做法；队伍名用 se_unlock 自己的，
 * 免得和护符的 kb_spec_* 互相收尾。
 */
public class SpectralVisionEffect extends MobEffect {
    private static final int EFFECT_RADIUS = 60;
    private static final String TEAM_PASSIVE = "se_spec_passive";
    private static final String TEAM_HOSTILE = "se_spec_hostile";
    private static final String TEAM_WATER = "se_spec_water";
    private static final MobEffect GLOWING = ForgeRegistries.MOB_EFFECTS.getValue(new ResourceLocation("minecraft", "glowing"));

    public SpectralVisionEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x66E0FF);
    }

    @Override
    public boolean m_6584_(int duration, int amplifier) {
        return true;
    }

    @Override
    public void m_6742_(LivingEntity entity, int amplifier) {
        if (entity.m_9236_().m_5776_()) {
            return;
        }
        MobEffectInstance instance = entity.m_21124_(this);
        if (instance == null || GLOWING == null) {
            return;
        }
        int duration = instance.m_19557_();

        ServerLevel level = (ServerLevel) entity.m_9236_();
        Scoreboard scoreboard = level.m_6188_();
        PlayerTeam passive = getOrCreateTeam(scoreboard, TEAM_PASSIVE, ChatFormatting.GREEN);
        PlayerTeam hostile = getOrCreateTeam(scoreboard, TEAM_HOSTILE, ChatFormatting.RED);
        PlayerTeam water = getOrCreateTeam(scoreboard, TEAM_WATER, ChatFormatting.BLUE);

        AABB area = entity.m_20191_().m_82400_(EFFECT_RADIUS);
        List<LivingEntity> nearby = level.m_6443_(LivingEntity.class, area, target -> true);
        for (LivingEntity target : nearby) {
            if (target instanceof Animal || target instanceof AmbientCreature) {
                scoreboard.m_6546_(target.m_6302_(), passive);
            } else if (target instanceof Monster) {
                scoreboard.m_6546_(target.m_6302_(), hostile);
            } else if (!(target instanceof Player)) {
                scoreboard.m_6546_(target.m_6302_(), water);
            }
            target.m_7292_(new MobEffectInstance(GLOWING, 5, 0, true, true, false));
        }

        // 刀离开快捷栏后效果自然倒数，最后 5 tick 收掉自己的队伍，让轮廓随发光一起消失。
        if (duration <= 5) {
            scoreboard.m_83475_(passive);
            scoreboard.m_83475_(hostile);
            scoreboard.m_83475_(water);
        }
    }

    private static PlayerTeam getOrCreateTeam(Scoreboard scoreboard, String name, ChatFormatting color) {
        // m_83492_ 遇到已存在的队伍会先打一条 WARN 再返回，必须先查 m_83489_，否则每 tick 刷屏。
        PlayerTeam team = scoreboard.m_83489_(name);
        if (team == null) {
            team = scoreboard.m_83492_(name);
        }
        team.m_83351_(color);
        return team;
    }
}
