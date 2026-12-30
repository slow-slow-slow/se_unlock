package seu.seunlock;

import mods.flammpfeil.slashblade.capability.slashblade.CapabilitySlashBlade;
import mods.flammpfeil.slashblade.capability.slashblade.ISlashBladeState;
import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class FlightEffect extends SpecialEffect {
    public static final ResourceLocation ID = new ResourceLocation(SeUnlock.MODID, "flight");
    private static final String TAG_GRANTED = "se_unlock_flight_granted";

    public FlightEffect() {
        super(30, true, true);
    }

    @Override
    public Component getDescription() {
        MutableComponent root = Component.m_237113_("飞行").m_130940_(ChatFormatting.AQUA);
        return root.m_7220_(Component.m_237113_("：只要背包里带着有飞行 SE 的刀，就可以飞行。").m_130940_(ChatFormatting.AQUA));
    }

    private static boolean hasFlightSe(ServerPlayer player) {
        if (!SpecialEffect.isEffective(ID, player.f_36078_)) return false;
        Inventory inv = player.m_150109_();
        for (int i = 0; i < inv.m_6643_(); i++) {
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
        CompoundTag data = player.getPersistentData();
        Abilities ab = player.m_150110_();
        boolean active = player.m_6084_() && hasFlightSe(player);

        if (active) {
            if (!ab.f_35936_ && !player.m_7500_()) {
                ab.f_35936_ = true;
                data.m_128379_(TAG_GRANTED, true);
                player.m_6885_();
            }
            return;
        }

        if (data.m_128471_(TAG_GRANTED)) {
            data.m_128473_(TAG_GRANTED);
            if (ab.f_35936_ && !player.m_7500_() && !player.m_5833_()) {
                ab.f_35936_ = false;
                ab.f_35935_ = false;
                player.m_6885_();
            }
        }
    }
}
