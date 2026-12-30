package seu.seunlock;

import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class DeathWardEffect extends SpecialEffect {
    public static final ResourceLocation ID = new ResourceLocation(SeUnlock.MODID, "death_ward");
    private static final String TAG_COOLDOWN = "se_unlock_death_ward_cd";
    private static final int COOLDOWN_TICKS = 1200;

    public DeathWardEffect() {
        super(30, true, true);
    }

    @Override
    public Component getDescription() {
        MutableComponent root = Component.m_237113_("死亡庇佑").m_130940_(ChatFormatting.LIGHT_PURPLE);
        return root.m_7220_(Component.m_237113_("：受到致命伤害时免死并复活一次，冷却60秒。").m_130940_(ChatFormatting.AQUA));
    }

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (player.m_9236_().m_5776_()) return;
        if (!SeUnlock.hasActiveSe(player, ID)) return;
        long now = player.m_9236_().m_46467_();
        CompoundTag data = player.getPersistentData();
        long readyAt = data.m_128454_(TAG_COOLDOWN);
        if (now < readyAt) return;

        data.m_128356_(TAG_COOLDOWN, now + COOLDOWN_TICKS);
        event.setCanceled(true);
        player.m_21153_(Math.max(1.0f, player.m_21233_()));
        player.m_5661_(Component.m_237113_("死亡庇佑触发，60秒后可再次复活").m_130940_(ChatFormatting.LIGHT_PURPLE), true);
    }
}
