package seu.seunlock.client;

import mods.flammpfeil.slashblade.client.renderer.entity.SummonedSwordRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import seu.seunlock.SeUnlock;

@Mod.EventBusSubscriber(modid = SeUnlock.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(SeUnlock.RAINBOW_KNIFE_ENTITY.get(), ctx -> new SummonedSwordRenderer<seu.seunlock.RainbowKnifeEntity>(ctx));
        event.registerEntityRenderer(SeUnlock.RAINBOW_HOMING_KNIFE_ENTITY.get(), ctx -> new RainbowHomingKnifeRenderer<seu.seunlock.RainbowHomingKnifeEntity>(ctx));
    }
}
