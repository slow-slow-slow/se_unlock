package seu.seunlock.client;

import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import seu.seunlock.PaletteNetwork;

public class PaletteScreen extends Screen {
    private EditBox input;

    public PaletteScreen() {
        super(Component.m_237115_("次元调色盘"));
    }

    @Override
    protected void m_7856_() {
        this.input = new EditBox(this.f_96547_, this.f_96543_ / 2 - 100, this.f_96544_ / 2 - 20, 200, 20, Component.m_237115_("R G B"));
        this.m_142416_(this.input);
        this.input.m_93692_(true);
        this.m_142416_(Button.m_253074_(Component.m_237115_("确定"), b -> this.apply())
            .m_252987_(this.f_96543_ / 2 - 50, this.f_96544_ / 2 + 10, 100, 20)
            .m_253136_());
    }

    private void apply() {
        String text = this.input.m_94155_().trim();
        int rgb = parseColor(text);
        if (rgb < 0) {
            this.input.m_94144_("格式不对，试试 255 128 0 或 #FF8000");
            return;
        }
        PaletteNetwork.sendColor(rgb);
        Minecraft mc = Minecraft.m_91087_();
        if (mc != null) {
            mc.m_91152_(null);
        }
    }

    private static int parseColor(String text) {
        try {
            String t = text.replace('#', ' ').replace(',', ' ').trim();
            String[] parts = t.split("\\s+");
            if (parts.length == 1) {
                String hex = parts[0];
                if (hex.length() == 6) return Integer.parseInt(hex, 16);
                return -1;
            }
            if (parts.length == 3) {
                int r = Integer.parseInt(parts[0]), g = Integer.parseInt(parts[1]), b = Integer.parseInt(parts[2]);
                if (r < 0 || r > 255 || g < 0 || g > 255 || b < 0 || b > 255) return -1;
                return (r << 16) | (g << 8) | b;
            }
        } catch (Exception e) {
            return -1;
        }
        return -1;
    }

    @Override
    public void m_88315_(GuiGraphics gg, int mx, int my, float pt) {
        super.m_88315_(gg, mx, my, pt);
        gg.m_280653_(this.f_96547_, this.f_96539_, this.f_96543_ / 2, this.f_96544_ / 2 - 40, 0xFFFFFF);
    }

    @Override
    public boolean m_7043_() {
        return true;
    }
}
