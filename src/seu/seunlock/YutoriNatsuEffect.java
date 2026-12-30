package seu.seunlock;

import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceLocation;

public class YutoriNatsuEffect extends SpecialEffect {
    public static final ResourceLocation ID = new ResourceLocation(SeUnlock.MODID, "yutori_natsu");

    public YutoriNatsuEffect() {
        super(30, true, true);
    }

    @Override
    public Component getDescription() {
        MutableComponent root = Component.m_237113_("柚鸟夏").m_130938_(st -> st.m_131148_(TextColor.m_131266_(0xFF9EC4)));
        return root.m_7220_(Component.m_237113_("：持刀时，背后会浮现柚鸟夏的圆形画像。").m_130940_(ChatFormatting.AQUA));
    }
}
