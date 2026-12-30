package seu.seunlock;

import java.util.Iterator;
import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;

public class LootRecycleEffect extends SpecialEffect {
    public static final ResourceLocation ID = new ResourceLocation(SeUnlock.MODID, "loot_recycle");

    public LootRecycleEffect() {
        super(30, true, true);
    }

    @Override
    public Component getDescription() {
        MutableComponent root = Component.m_237113_("战利品回收").m_130940_(ChatFormatting.GOLD);
        return root.m_7220_(Component.m_237113_("：你击杀生物掉落的物品会直接进入背包；背包满了就掉在脚边。").m_130940_(ChatFormatting.AQUA));
    }

    @SubscribeEvent
    public static void onLivingDrops(LivingDropsEvent event) {
        Entity attacker = event.getSource().m_7639_();
        if (!(attacker instanceof ServerPlayer player)) return;
        if (player.m_9236_().m_5776_()) return;
        if (!SeUnlock.hasActiveSe(player, ID)) return;

        Iterator<ItemEntity> it = event.getDrops().iterator();
        while (it.hasNext()) {
            ItemEntity drop = it.next();
            ItemStack stack = drop.m_32055_();
            if (stack.m_41619_()) continue;
            ItemStack toAdd = stack.m_41777_();
            if (ModList.get().isLoaded("sophisticatedbackpacks")) {
                try {
                    toAdd = BackpackCompat.insertIntoWornBackpack(player, toAdd);
                } catch (Throwable ignored) {
                }
            }
            if (!toAdd.m_41619_()) {
                player.m_36356_(toAdd);
            }
            if (toAdd.m_41619_()) {
                it.remove();
            } else {
                drop.m_32045_(toAdd);
                drop.m_146884_(new Vec3(player.m_20185_(), player.m_20186_(), player.m_20189_()));
            }
        }
    }
}
