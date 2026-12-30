package seu.seunlock.client;

import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.List;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import seu.seunlock.SeUnlock;
import seu.seunlock.YutoriNatsuEffect;

@Mod.EventBusSubscriber(modid = SeUnlock.MODID, value = Dist.CLIENT)
public class YutoriNatsuRender {
    private static final ResourceLocation TEXTURE = new ResourceLocation(SeUnlock.MODID, "textures/render/yutori_natsu.png");
    private static final float RADIUS = 2.2F;
    private static final float CENTER_Y = 1.55F;
    private static final float BEHIND_DIST = 1.5F;

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_CUTOUT_BLOCKS) return;
        Minecraft mc = Minecraft.m_91087_();
        if (mc.f_91073_ == null) return;
        boolean firstPerson = mc.f_91066_.m_92176_().m_90612_();
        List<? extends Player> players = mc.f_91073_.m_6907_();

        boolean any = false;
        for (Player player : players) {
            if (firstPerson && player == mc.f_91074_) continue;
            if (!SeUnlock.hasActiveSe(player, YutoriNatsuEffect.ID)) continue;
            if (player.m_5833_() || player.m_20145_()) continue;
            any = true;
            break;
        }
        if (!any) return;

        Camera camera = event.getCamera();
        Vec3 camPos = camera.m_90583_();
        Vector3f look = camera.m_253058_();
        Vector3f up = camera.m_253028_();
        Vector3f left = camera.m_252775_();
        float rightX = -left.x();
        float rightY = -left.y();
        float rightZ = -left.z();
        float partialTick = event.getPartialTick();

        RenderType type = YutoriRenderTypes.get(TEXTURE);
        MultiBufferSource.BufferSource buffers = mc.m_91269_().m_110104_();
        VertexConsumer vc = buffers.m_6299_(type);
        Matrix4f mat = new Matrix4f();
        Matrix3f nmat = new Matrix3f();

        for (Player player : players) {
            if (firstPerson && player == mc.f_91074_) continue;
            if (!SeUnlock.hasActiveSe(player, YutoriNatsuEffect.ID)) continue;
            if (player.m_5833_() || player.m_20145_()) continue;

            double px = Mth.m_14139_(partialTick, player.f_19790_, player.m_20185_());
            double py = Mth.m_14139_(partialTick, player.f_19791_, player.m_20186_());
            double pz = Mth.m_14139_(partialTick, player.f_19792_, player.m_20189_());
            float yaw = Mth.m_14179_(partialTick, player.f_19859_, player.m_146908_());
            double yawRad = Math.toRadians(yaw);
            px += Math.sin(yawRad) * BEHIND_DIST;
            pz -= Math.cos(yawRad) * BEHIND_DIST;
            float dx = (float) (px - camPos.f_82479_);
            float dy = (float) (py + CENTER_Y - camPos.f_82480_);
            float dz = (float) (pz - camPos.f_82481_);
            float vx = dx * rightX + dy * rightY + dz * rightZ;
            float vy = dx * up.x() + dy * up.y() + dz * up.z();
            float vz = -(dx * look.x() + dy * look.y() + dz * look.z());
            float cx = vx;
            float cy = vy;
            float cz = vz;
            int light = mc.m_91290_().m_114394_(player, partialTick);

            vertex(vc, mat, nmat, cx, cy, cz, -RADIUS, -RADIUS, 0.0F, 1.0F, light);
            vertex(vc, mat, nmat, cx, cy, cz, RADIUS, -RADIUS, 1.0F, 1.0F, light);
            vertex(vc, mat, nmat, cx, cy, cz, RADIUS, RADIUS, 1.0F, 0.0F, light);
            vertex(vc, mat, nmat, cx, cy, cz, -RADIUS, RADIUS, 0.0F, 0.0F, light);
        }
        buffers.m_109912_(type);
    }

    private static void vertex(VertexConsumer vc, Matrix4f mat, Matrix3f nmat,
                               float cx, float cy, float cz, float ox, float oy, float u, float v, int light) {
        vc.m_252986_(mat, cx + ox, cy + oy, cz)
            .m_6122_(255, 255, 255, 255)
            .m_7421_(u, v)
            .m_86008_(OverlayTexture.f_118083_)
            .m_85969_(light)
            .m_252939_(nmat, 0.0F, 0.0F, 1.0F)
            .m_5752_();
    }
}
