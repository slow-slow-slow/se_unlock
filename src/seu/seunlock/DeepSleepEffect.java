package seu.seunlock;

import java.util.ArrayList;
import java.util.List;
import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class DeepSleepEffect extends SpecialEffect {
    public static final ResourceLocation ID = new ResourceLocation(SeUnlock.MODID, "deepsleep");
    private static final double RANGE = 100.0;
    private static final int RESTORE_DELAY = 20;
    private static final String TAG_UNTIL = "se_unlock_deepsleep_until";
    private static final String TAG_PREV = "se_unlock_deepsleep_prev";

    public DeepSleepEffect() {
        super(30, true, true);
    }

    @Override
    public Component getDescription() {
        MutableComponent root = Component.m_237113_("deepsleep").m_130940_(ChatFormatting.DARK_AQUA);
        return root.m_7220_(Component.m_237113_("：周围100格内的生物会陷入沉睡、失去AI；不再持剑1秒后恢复。").m_130940_(ChatFormatting.AQUA));
    }

    @SubscribeEvent
    public static void onLevelTick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (!(event.level instanceof ServerLevel level)) return;
        long now = level.m_46467_();

        List<ServerPlayer> holders = null;
        for (ServerPlayer player : level.m_6907_()) {
            if (player.m_6084_() && SeUnlock.hasActiveSe(player, ID)) {
                if (holders == null) holders = new ArrayList<>();
                holders.add(player);
            }
        }

        double rangeSq = RANGE * RANGE;
        for (Entity e : level.m_8583_()) {
            if (!(e instanceof Mob mob)) continue;
            CompoundTag data = mob.getPersistentData();
            boolean tagged = data.m_128441_(TAG_UNTIL);
            if (tagged && now >= data.m_128454_(TAG_UNTIL)) {
                if (data.m_128454_(TAG_PREV) == 0L) mob.m_21557_(false);
                data.m_128473_(TAG_UNTIL);
                data.m_128473_(TAG_PREV);
                tagged = false;
            }
            if (holders == null || !mob.m_6084_()) continue;

            boolean inRange = false;
            for (ServerPlayer player : holders) {
                double dx = mob.m_20185_() - player.m_20185_();
                double dy = mob.m_20186_() - player.m_20186_();
                double dz = mob.m_20189_() - player.m_20189_();
                if (dx * dx + dy * dy + dz * dz <= rangeSq) {
                    inRange = true;
                    break;
                }
            }
            if (!inRange) continue;

            if (!tagged) {
                data.m_128356_(TAG_PREV, mob.m_21525_() ? 1L : 0L);
            }
            data.m_128356_(TAG_UNTIL, now + RESTORE_DELAY);
            if (!mob.m_21525_()) mob.m_21557_(true);
        }
    }
}
