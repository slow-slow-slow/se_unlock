package seu.seunlock;

import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.food.FoodData;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class SaturationEffect extends SpecialEffect {
    public static final ResourceLocation ID = new ResourceLocation(SeUnlock.MODID, "saturation");

    public SaturationEffect() {
        super(30, true, true);
    }

    @Override
    public Component getDescription() {
        MutableComponent root = Component.m_237113_("饱和").m_130940_(ChatFormatting.GOLD);
        return root.m_7220_(Component.m_237113_("：持刀时饱食度与饱和度始终保持满值。").m_130940_(ChatFormatting.AQUA));
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (!(event.player instanceof ServerPlayer player)) return;
        if (!SeUnlock.hasActiveSe(player, ID)) return;
        FoodData food = player.m_36324_();
        if (food.m_38702_() < 20) food.m_38705_(20);
        if (food.m_38722_() < 20.0f) food.m_38717_(20.0f);
        if (food.m_150380_() != 0.0f) food.m_150378_(0.0f);
    }
}
