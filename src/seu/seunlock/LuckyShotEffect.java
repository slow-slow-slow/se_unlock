package seu.seunlock;

import java.util.Map;
import mods.flammpfeil.slashblade.capability.slashblade.CapabilitySlashBlade;
import mods.flammpfeil.slashblade.capability.slashblade.ISlashBladeState;
import mods.flammpfeil.slashblade.registry.ComboStateRegistry;
import mods.flammpfeil.slashblade.registry.combo.ComboState;
import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import mods.flammpfeil.slashblade.slasharts.SlashArts;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class LuckyShotEffect extends SpecialEffect {
    public static final ResourceLocation ID = new ResourceLocation(SeUnlock.MODID, "lucky_shot");

    public LuckyShotEffect() {
        super(30, true, true);
    }

    @Override
    public Component getDescription() {
        MutableComponent root = Component.m_237113_("幸运一发").m_130940_(ChatFormatting.GOLD);
        return root.m_7220_(Component.m_237113_("：每次攻击有10%的概率直接发动刀的SA。").m_130940_(ChatFormatting.AQUA));
    }

    @SubscribeEvent
    public static void onLivingAttack(LivingAttackEvent event) {
        if (!(event.getSource().m_7640_() instanceof ServerPlayer player)) return;
        if (player.m_9236_().m_5776_()) return;
        if (!SeUnlock.hasActiveSe(player, ID)) return;
        if (player.m_217043_().m_188501_() >= 0.10F) return;

        ItemStack blade = SeUnlock.getActiveSeStack(player, ID);
        if (blade.m_41619_()) return;
        ISlashBladeState state = blade.getCapability(CapabilitySlashBlade.BLADESTATE).orElse(null);
        if (state == null || state.isBroken() || state.isSealed()) return;
        SlashArts arts = state.getSlashArts();
        if (arts == null) return;
        ResourceLocation result = arts.doArts(SlashArts.ArtsType.Success, player);
        if (result == null || result.equals(ComboStateRegistry.NONE.getId())) return;
        ComboState cs = ComboStateRegistry.REGISTRY.get().getValue(result);
        if (cs == null) return;
        Map.Entry<Integer, ResourceLocation> currentLoc = state.resolvCurrentComboStateTicks(player);
        if (result.equals(currentLoc.getValue())) return;
        ComboState current = ComboStateRegistry.REGISTRY.get().getValue(currentLoc.getValue());
        if (current != null && current.getPriority() <= cs.getPriority()) return;
        state.updateComboSeq(player, result);
    }
}
