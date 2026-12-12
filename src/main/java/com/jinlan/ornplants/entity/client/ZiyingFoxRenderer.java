package com.jinlan.ornplants.entity.client;

import com.jinlan.ornplants.OrnPlants;
import com.jinlan.ornplants.entity.custom.ZiyingFox;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.animal.fox.AdultFoxModel;
import net.minecraft.client.model.animal.fox.BabyFoxModel;
import net.minecraft.client.model.animal.fox.FoxModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.HoldingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.LightLayer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class ZiyingFoxRenderer extends AgeableMobRenderer<ZiyingFox, ZiyingFoxRenderState, FoxModel> {
    private static final Identifier ZIYING_FOX_TEXTURE = tex("ziying_fox");
    private static final Identifier ZIYING_FOX_SLEEP_TEXTURE = tex("ziying_fox_sleep");
    private static final Identifier ZIYING_FOX_TAME_TEXTURE = tex("ziying_fox_tame");
    private static final Identifier ZIYING_FOX_TAME_SLEEP_TEXTURE = tex("ziying_fox_tame_sleep");
    private static final Identifier BABY_ZIYING_FOX_TEXTURE = tex("ziying_fox_baby");
    private static final Identifier BABY_ZIYING_FOX_SLEEP_TEXTURE = tex("ziying_fox_sleep_baby");
    private static final Identifier BABY_ZIYING_FOX_TAME_TEXTURE = tex("ziying_fox_tame_baby");
    private static final Identifier BABY_ZIYING_FOX_TAME_SLEEP_TEXTURE = tex("ziying_fox_tame_sleep_baby");

    private static Identifier tex(String name) {
        return Identifier.fromNamespaceAndPath(OrnPlants.MODID, "textures/entity/ziying_fox/" + name + ".png");
    }

    public ZiyingFoxRenderer(EntityRendererProvider.Context context) {
        super(context,
                new AdultFoxModel(context.bakeLayer(ModelLayers.FOX)),
                new BabyFoxModel(context.bakeLayer(ModelLayers.FOX_BABY)), 0.4F);
        this.addLayer(new ZiyingFoxHeldItemLayer(this));
        this.addLayer(new ZiyingFoxEyesLayer(this));
    }

    @Override
    protected void setupRotations(ZiyingFoxRenderState state, PoseStack poseStack, float bodyRot, float entityScale) {
        super.setupRotations(state, poseStack, bodyRot, entityScale);
        if (state.isPouncing || state.isFaceplanted) {
            poseStack.mulPose(Axis.XP.rotationDegrees(-state.xRot));
        }
    }

    @Override
    public Identifier getTextureLocation(ZiyingFoxRenderState state) {
        if (state.isBaby) {
            return state.isTame
                    ? (state.isSleeping ? BABY_ZIYING_FOX_TAME_SLEEP_TEXTURE : BABY_ZIYING_FOX_TAME_TEXTURE)
                    : (state.isSleeping ? BABY_ZIYING_FOX_SLEEP_TEXTURE : BABY_ZIYING_FOX_TEXTURE);
        }
        return state.isTame
                ? (state.isSleeping ? ZIYING_FOX_TAME_SLEEP_TEXTURE : ZIYING_FOX_TAME_TEXTURE)
                : (state.isSleeping ? ZIYING_FOX_SLEEP_TEXTURE : ZIYING_FOX_TEXTURE);
    }

    @Override
    public ZiyingFoxRenderState createRenderState() { return new ZiyingFoxRenderState(); }

    @Override
    public void extractRenderState(ZiyingFox entity, ZiyingFoxRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        HoldingEntityRenderState.extractHoldingEntityRenderState(entity, state, this.itemModelResolver);
        state.headRollAngle = entity.getHeadRollAngle(partialTicks);
        state.crouchAmount  = entity.getCrouchAmount(partialTicks);
        state.isCrouching   = entity.isCrouching();
        state.isSleeping    = entity.isSleeping();
        state.isSitting     = entity.isSitting();
        state.isFaceplanted = entity.isFaceplanted();
        state.isPouncing    = entity.isPouncing();
        state.isTame        = entity.isTame();

        long timeOfDay = entity.level().getOverworldClockTime() % 24000;
        boolean night = timeOfDay >= 13000 && timeOfDay <= 22000;
        int light = night
                ? entity.level().getBrightness(LightLayer.BLOCK, entity.blockPosition())
                : entity.level().getRawBrightness(entity.blockPosition(), 0);
        boolean glow = light < 7 && !state.isSleeping;
        state.setRenderData(ZiyingFoxEyesLayer.ZIYING_FOX_EYES_TEXTURE,
                glow ? getEyesTexture(state) : null);
    }

    protected Identifier getEyesTexture(ZiyingFoxRenderState state) {
        if (state.isBaby) {
            return state.isTame
                    ? tex("ziying_fox_tame_baby_eyes")
                    : tex("ziying_fox_baby_eyes");
        }
        return state.isTame
                ? tex("ziying_fox_tame_eyes")
                : tex("ziying_fox_eyes");
    }
}