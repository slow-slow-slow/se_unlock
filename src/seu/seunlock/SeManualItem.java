package seu.seunlock;

import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;

/** SE 合成手册：右键在游戏里翻开，左边目录、右边看该 SE 的效果和配方。 */
public class SeManualItem extends Item {
    public SeManualItem() {
        super(new Item.Properties().m_41487_(1));
    }

    @Override
    public InteractionResultHolder<ItemStack> m_7203_(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.m_21120_(hand);
        if (level.f_46443_) {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> seu.seunlock.client.ClientHooks.openManualScreen());
        }
        return InteractionResultHolder.m_19092_(stack, level.f_46443_);
    }

    @Override
    public void m_7373_(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.m_237113_("右键翻开：各种 SE 的配方和拿法都在里面"));
        tooltip.add(Component.m_237113_("左边点名字，右边看做法"));
    }
}
