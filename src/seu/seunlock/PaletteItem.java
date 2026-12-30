package seu.seunlock;

import java.util.List;
import net.minecraft.nbt.CompoundTag;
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

public class PaletteItem extends Item {
    public static final String TAG_COLOR = "Color";
    public static final String TAG_MODE = "CopyMode";

    public PaletteItem() {
        super(new Item.Properties().m_41487_(1));
    }

    @Override
    public InteractionResultHolder<ItemStack> m_7203_(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.m_21120_(hand);
        if (player.m_6144_()) {
            setCopyMode(stack, !isCopyMode(stack));
            player.m_5661_(Component.m_237115_(isCopyMode(stack) ? "次元调色盘已切换到【复制】模式" : "次元调色盘已切换到【染色】模式"), true);
            return InteractionResultHolder.m_19092_(stack, level.f_46443_);
        }
        if (level.f_46443_) {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> seu.seunlock.client.ClientHooks.openPaletteScreen());
        }
        return InteractionResultHolder.m_19092_(stack, level.f_46443_);
    }

    @Override
    public void m_7373_(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        int color = getColor(stack);
        if (color < 0) {
            tooltip.add(Component.m_237115_("未染色 — 右键输入 RGB"));
        } else {
            tooltip.add(Component.m_237115_(String.format("RGB: %d, %d, %d  (#%06X)", (color >> 16) & 255, (color >> 8) & 255, color & 255, color)));
        }
        tooltip.add(Component.m_237115_(isCopyMode(stack) ? "模式：复制（Shift+右键切回染色）" : "模式：染色（Shift+右键切到复制）"));
    }

    public static int getColor(ItemStack stack) {
        CompoundTag tag = stack.m_41783_();
        if (tag == null || !tag.m_128441_(TAG_COLOR)) return -1;
        return tag.m_128451_(TAG_COLOR) & 0xFFFFFF;
    }

    public static void setColor(ItemStack stack, int rgb) {
        stack.m_41784_().m_128405_(TAG_COLOR, rgb & 0xFFFFFF);
    }

    public static boolean isCopyMode(ItemStack stack) {
        CompoundTag tag = stack.m_41783_();
        return tag != null && tag.m_128471_(TAG_MODE);
    }

    public static void setCopyMode(ItemStack stack, boolean on) {
        CompoundTag tag = stack.m_41784_();
        if (on) tag.m_128379_(TAG_MODE, true);
        else tag.m_128473_(TAG_MODE);
    }
}
