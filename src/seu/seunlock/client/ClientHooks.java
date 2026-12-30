package seu.seunlock.client;

import net.minecraft.client.Minecraft;

public class ClientHooks {
    public static void openPaletteScreen() {
        Minecraft mc = Minecraft.m_91087_();
        if (mc != null) mc.m_91152_(new PaletteScreen());
    }

    public static void openManualScreen() {
        Minecraft mc = Minecraft.m_91087_();
        if (mc != null) mc.m_91152_(new ManualScreen());
    }
}
