package seu.seunlock;

import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.p3pp3rf1y.sophisticatedbackpacks.api.CapabilityBackpackWrapper;
import net.p3pp3rf1y.sophisticatedbackpacks.util.PlayerInventoryProvider;

public class BackpackCompat {
    public static ItemStack insertIntoWornBackpack(Player player, ItemStack stack) {
        AtomicReference<ItemStack> remaining = new AtomicReference<>(stack);
        PlayerInventoryProvider.get().runOnBackpacks(player, (backpack, handlerName, identifier, slot) ->
            backpack.getCapability(CapabilityBackpackWrapper.getCapabilityInstance()).map(wrapper -> {
                ItemStack rest = wrapper.getInventoryForInputOutput().insertItem(remaining.get().m_41777_(), false);
                remaining.set(rest);
                return rest.m_41619_();
            }).orElse(false), false);
        return remaining.get();
    }
}
