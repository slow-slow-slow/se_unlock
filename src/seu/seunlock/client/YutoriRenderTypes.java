package seu.seunlock.client;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

public abstract class YutoriRenderTypes extends RenderStateShard {
    private static RenderType cachedType;
    private static ResourceLocation cachedTexture;

    private YutoriRenderTypes(String name, Runnable setup, Runnable clear) {
        super(name, setup, clear);
    }

    public static RenderType get(ResourceLocation texture) {
        if (cachedType == null || !texture.equals(cachedTexture)) {
            cachedTexture = texture;
            cachedType = RenderType.m_173215_(
                "se_unlock_yutori_natsu",
                DefaultVertexFormat.f_85812_,
                VertexFormat.Mode.QUADS,
                256,
                true,
                true,
                RenderType.CompositeState.m_110628_()
                    .m_173292_(f_173066_)
                    .m_173290_(new TextureStateShard(texture, false, false))
                    .m_110685_(f_110139_)
                    .m_110663_(f_110111_)
                    .m_110661_(f_110110_)
                    .m_110671_(f_110152_)
                    .m_110677_(f_110154_)
                    .m_110687_(f_110115_)
                    .m_110691_(true)
            );
        }
        return cachedType;
    }
}
