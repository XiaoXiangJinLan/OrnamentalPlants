package com.jinlan.ornplants.entity.client;

import com.jinlan.ornplants.OrnPlants;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.context.ContextKey;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class SuyuFoxEyesLayer extends ZiyingFoxEyesLayer {
    public static final ContextKey<Identifier> SUYU_FOX_EYES_TEXTURE = new ContextKey<>(
            Identifier.fromNamespaceAndPath(OrnPlants.MODID, "suyu_fox_eyes_texture"));

    public SuyuFoxEyesLayer(SuyuFoxRenderer parent) {
        super(parent);
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int lightCoords,
                       ZiyingFoxRenderState state, float yRot, float xRot) {
        Identifier eyesTexture = state.getRenderData(SUYU_FOX_EYES_TEXTURE);
        if (eyesTexture == null) {
            return;
        }
        collector.submitModel(this.getParentModel(), state, poseStack,
                RenderTypes.eyes(eyesTexture),
                lightCoords, OverlayTexture.NO_OVERLAY, 0, null);
    }
}
