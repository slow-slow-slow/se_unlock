package seu.seunlock;

import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class FadingCandleEffect extends SpecialEffect {
    public static final ResourceLocation ID = new ResourceLocation(SeUnlock.MODID, "fading_candle");

    public FadingCandleEffect() {
        super(30, true, true);
    }

    @Override
    public Component getDescription() {
        MutableComponent root = Component.m_237113_("残烛").m_130938_(st -> st.m_131148_(TextColor.m_131266_(0xE0E0E0)));
        return root.m_7220_(Component.m_237113_("：生命值只能维持在1点。").m_130940_(ChatFormatting.AQUA));
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (!(event.player instanceof ServerPlayer player)) return;
        if (!SeUnlock.hasActiveSe(player, ID)) return;
        if (player.m_21223_() > 1.0f) {
            player.m_21153_(1.0f);
        }
    }
}
