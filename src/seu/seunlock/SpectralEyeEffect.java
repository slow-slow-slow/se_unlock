package seu.seunlock;

import mods.flammpfeil.slashblade.capability.slashblade.CapabilitySlashBlade;
import mods.flammpfeil.slashblade.capability.slashblade.ISlashBladeState;
import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/**
 * 幽灵之眼：只要快捷栏（物品栏最前面 9 格）里有任意一把带这个 SE 的拔刀剑，
 * 就给玩家刷新 40 tick 的幽灵视觉。不用拿在手里，也不看背包其它格子。
 * 视觉效果沿用幽灵之眼护符的那套：60 格内生物发光、按类别染轮廓色。
 */
public class SpectralEyeEffect extends SpecialEffect {
    public static final ResourceLocation ID = new ResourceLocation(SeUnlock.MODID, "spectral_eye");
    private static final int EFFECT_REFRESH_TICKS = 40;
    private static final int HOTBAR_SLOTS = 9;

    public SpectralEyeEffect() {
        super(30, true, true);
    }

    @Override
    public Component getDescription() {
        MutableComponent root = Component.m_237113_("幽灵之眼").m_130940_(ChatFormatting.AQUA);
        return root.m_7220_(Component.m_237113_("：放在快捷栏里时，周围60格内的生物会透出发光的轮廓；被动生物绿色，敌对生物红色，其余蓝色。").m_130940_(ChatFormatting.AQUA));
    }

    private static boolean hasSpectralEyeInHotbar(ServerPlayer player) {
        if (!SpecialEffect.isEffective(ID, player.f_36078_)) return false;
        Inventory inv = player.m_150109_();
        for (int i = 0; i < HOTBAR_SLOTS; i++) {
            ItemStack stack = inv.m_8020_(i);
            if (stack.m_41619_()) continue;
            ISlashBladeState state = stack.getCapability(CapabilitySlashBlade.BLADESTATE).orElse(null);
            if (state != null && state.hasSpecialEffect(ID)) return true;
        }
        return false;
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (!(event.player instanceof ServerPlayer player)) return;
        if (!player.m_6084_()) return;
        if (hasSpectralEyeInHotbar(player)) {
            player.m_7292_(new MobEffectInstance(SeUnlock.SPECTRAL_VISION.get(), EFFECT_REFRESH_TICKS, 0, false, false, true));
        }
    }
}
