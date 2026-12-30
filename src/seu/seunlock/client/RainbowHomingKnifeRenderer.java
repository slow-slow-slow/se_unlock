package seu.seunlock.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import mods.flammpfeil.slashblade.client.renderer.model.BladeModelManager;
import mods.flammpfeil.slashblade.client.renderer.model.obj.WavefrontObject;
import mods.flammpfeil.slashblade.client.renderer.util.BladeRenderState;
import mods.flammpfeil.slashblade.client.renderer.util.MSAutoCloser;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import seu.seunlock.RainbowHomingKnifeEntity;

@OnlyIn(Dist.CLIENT)
public class RainbowHomingKnifeRenderer<T extends RainbowHomingKnifeEntity> extends EntityRenderer<T> {
    public RainbowHomingKnifeRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation m_5478_(T entity) {
        return entity.getTextureLoc();
    }

    @Override
    public void m_7392_(T entity, float entityYaw, float partialTicks, PoseStack matrixStack, MultiBufferSource bufferIn, int packedLightIn) {
        try (MSAutoCloser msac = MSAutoCloser.pushMatrix(matrixStack)) {
            matrixStack.m_252781_(Axis.f_252436_.m_252977_(Mth.m_14189_(partialTicks, entity.f_19859_, entity.m_146908_()) - 90.0f));
            matrixStack.m_252781_(Axis.f_252403_.m_252977_(Mth.m_14189_(partialTicks, entity.f_19860_, entity.m_146909_())));
            matrixStack.m_252781_(Axis.f_252529_.m_252977_(entity.getRoll()));
            float scale = 0.0075f;
            matrixStack.m_85841_(scale, scale, scale);
            float spin = (entity.f_19797_ + partialTicks) * 60.0f;
            matrixStack.m_252781_(Axis.f_252436_.m_252977_(90.0f + spin));
            WavefrontObject model = BladeModelManager.getInstance().getModel(entity.getModelLoc());
            BladeRenderState.setCol(entity.getColor(), false);
            BladeRenderState.renderOverridedLuminous(ItemStack.f_41583_, model, "ss", this.m_5478_(entity), matrixStack, bufferIn, packedLightIn);
        }
    }
}
