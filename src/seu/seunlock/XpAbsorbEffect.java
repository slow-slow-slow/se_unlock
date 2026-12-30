package seu.seunlock;

import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingExperienceDropEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class XpAbsorbEffect extends SpecialEffect {
    public static final ResourceLocation ID = new ResourceLocation(SeUnlock.MODID, "xp_absorb");
    private static final double RANGE = 60.0;

    public XpAbsorbEffect() {
        super(30, true, true);
    }

    @Override
    public Component getDescription() {
        MutableComponent root = Component.m_237113_("经验吸取").m_130940_(ChatFormatting.GREEN);
        return root.m_7220_(Component.m_237113_("：获得的经验值直接结算到你身上，不再变成经验球。").m_130940_(ChatFormatting.AQUA));
    }

    @SubscribeEvent
    public static void onExperienceDrop(LivingExperienceDropEvent event) {
        Player attacker = event.getAttackingPlayer();
        if (!(attacker instanceof ServerPlayer player)) return;
        if (player.m_9236_().m_5776_()) return;
        if (!SeUnlock.hasActiveSe(player, ID)) return;
        int amount = event.getDroppedExperience();
        if (amount <= 0) return;
        event.setDroppedExperience(0);
        player.m_6756_(amount);
    }

    @SubscribeEvent
    public static void onEntityJoin(EntityJoinLevelEvent event) {
        if (!(event.getEntity() instanceof ExperienceOrb orb)) return;
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        if (event.loadedFromDisk()) return;
        int amount = orb.m_20801_();
        if (amount <= 0) return;

        ServerPlayer target = null;
        double best = RANGE * RANGE;
        for (ServerPlayer player : level.m_6907_()) {
            double dist = player.m_20275_(orb.m_20185_(), orb.m_20186_(), orb.m_20189_());
            if (dist <= best && SeUnlock.hasActiveSe(player, ID)) {
                best = dist;
                target = player;
            }
        }
        if (target == null) return;

        event.setCanceled(true);
        orb.m_146870_();
        target.m_6756_(amount);
    }
}
