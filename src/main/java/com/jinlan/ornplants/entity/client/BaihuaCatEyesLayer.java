package com.jinlan.ornplants.entity.client;

import com.jinlan.ornplants.OrnPlants;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.animal.feline.AbstractFelineModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.entity.state.CatRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.context.ContextKey;

public class BaihuaCatEyesLayer extends EyesLayer<CatRenderState, AbstractFelineModel<CatRenderState>> {
    public static final ContextKey<Identifier> EYES_TEXTURE = new ContextKey<>(
            Identifier.fromNamespaceAndPath(OrnPlants.MODID, "baihua_cat_eyes_texture"));

    private static final RenderType BAIHUA_CAT_EYES = RenderTypes.eyes(
            Identifier.fromNamespaceAndPath(OrnPlants.MODID, "textures/entity/baihua_cat/baihua_cat_eyes.png"));

    public BaihuaCatEyesLayer(RenderLayerParent<CatRenderState, AbstractFelineModel<CatRenderState>> parent) {
        super(parent);
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int lightCoords,
                       CatRenderState state, float yRot, float xRot) {
        Identifier eyesTexture = state.getRenderData(EYES_TEXTURE);
        if (eyesTexture == null) {
            return;
        }

        collector.submitModel(this.getParentModel(), state, poseStack, RenderTypes.eyes(eyesTexture),
                lightCoords, OverlayTexture.NO_OVERLAY, 0, null);
    }

    @Override
    public RenderType renderType() {
        return BAIHUA_CAT_EYES;
    }
}