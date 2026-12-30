package seu.seunlock;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;

public class RainbowItem extends Item {
    public RainbowItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
        return enchantment == Enchantments.f_44982_
            || enchantment == Enchantments.f_44968_
            || enchantment == Enchantments.f_44963_
            || enchantment == Enchantments.f_44962_
            || enchantment == Enchantments.f_44965_
            || enchantment == Enchantments.f_44978_
            || enchantment == Enchantments.f_44979_
            || super.canApplyAtEnchantingTable(stack, enchantment);
    }
}
