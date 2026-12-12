package com.jinlan.ornplants.entity.client;

import com.jinlan.ornplants.OrnPlants;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.animal.fox.FoxModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.context.ContextKey;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class ZiyingFoxEyesLayer extends RenderLayer<ZiyingFoxRenderState, FoxModel> {
    public static final ContextKey<Identifier> ZIYING_FOX_EYES_TEXTURE = new ContextKey<>(
            Identifier.fromNamespaceAndPath(OrnPlants.MODID, "ziying_fox_eyes_texture"));

    public ZiyingFoxEyesLayer(RenderLayerParent<ZiyingFoxRenderState, FoxModel> parent) {
        super(parent);
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int lightCoords,
                       ZiyingFoxRenderState state, float yRot, float xRot) {
        Identifier eyesTexture = state.getRenderData(ZIYING_FOX_EYES_TEXTURE);
        if (eyesTexture == null) {
            return;
        }
        collector.submitModel(this.getParentModel(), state, poseStack,
                RenderTypes.eyes(eyesTexture),
                lightCoords, OverlayTexture.NO_OVERLAY, 0, null);
    }
}
