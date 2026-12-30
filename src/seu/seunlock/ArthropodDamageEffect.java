package seu.seunlock;

import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobType;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class ArthropodDamageEffect extends SpecialEffect {
    public static final ResourceLocation ID = new ResourceLocation(SeUnlock.MODID, "arthropod_damage");

    public ArthropodDamageEffect() {
        super(30, true, true);
    }

    @Override
    public Component getDescription() {
        MutableComponent root = Component.m_237113_("节肢加伤").m_130940_(ChatFormatting.DARK_GREEN);
        return root.m_7220_(Component.m_237113_("：对节肢生物造成的伤害提高25%。").m_130940_(ChatFormatting.AQUA));
    }

    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent event) {
        Entity attacker = event.getSource().m_7639_();
        if (!(attacker instanceof ServerPlayer player)) return;
        if (player.m_9236_().m_5776_()) return;
        if (!SeUnlock.hasActiveSe(player, ID)) return;
        if (event.getEntity().m_6336_() != MobType.f_21642_) return;
        event.setAmount(event.getAmount() * 1.25f);
    }
}
