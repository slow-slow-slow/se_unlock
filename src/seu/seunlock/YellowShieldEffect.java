package seu.seunlock;

import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class YellowShieldEffect extends SpecialEffect {
    public static final ResourceLocation ID = new ResourceLocation(SeUnlock.MODID, "yellow_shield");

    public YellowShieldEffect() {
        super(30, true, true);
    }

    @Override
    public Component getDescription() {
        MutableComponent root = Component.m_237113_("黄盾").m_130940_(ChatFormatting.YELLOW);
        return root.m_7220_(Component.m_237113_("：你造成伤害的1%会化作黄心，黄心最多不超过生命上限。").m_130940_(ChatFormatting.AQUA));
    }

    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent event) {
        Entity attacker = event.getSource().m_7639_();
        if (!(attacker instanceof ServerPlayer player)) return;
        if (player.m_9236_().m_5776_()) return;
        if (!SeUnlock.hasActiveSe(player, ID)) return;
        float dealt = event.getAmount();
        if (dealt <= 0.0f) return;
        float cap = player.m_21233_();
        float cur = player.m_6103_();
        if (cur >= cap) return;
        float gain = dealt * 0.01f;
        player.m_7911_(Math.min(cap, cur + gain));
    }
}
