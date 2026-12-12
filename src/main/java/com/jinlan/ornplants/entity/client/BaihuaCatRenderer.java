package com.jinlan.ornplants.entity.client;

import com.jinlan.ornplants.OrnPlants;
import com.jinlan.ornplants.entity.custom.BaihuaCat;
import net.minecraft.client.renderer.entity.CatRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.CatRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.animal.feline.Cat;
import net.minecraft.world.level.LightLayer;

public class BaihuaCatRenderer extends CatRenderer {
    private static final Identifier DEFAULT_TEXTURE = Identifier.fromNamespaceAndPath(
            OrnPlants.MODID, "textures/entity/baihua_cat/baihua_cat.png");

    private static final boolean USE_BABY_TEXTURE = false;

    public BaihuaCatRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.addLayer(new BaihuaCatEyesLayer(this));
    }

    @Override
    public void extractRenderState(Cat entity, CatRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        if (!(entity instanceof BaihuaCat baihuaCat)) {
            return;
        }

        String key = baihuaCat.getTextureKey();
        if (key != null && !key.isEmpty()) {
            String base = "standard".equals(key) ? "baihua_cat" : "baihua_cat_" + key;
            String fileName = base + (state.isBaby && USE_BABY_TEXTURE ? "_baby.png" : ".png");
            state.texture = Identifier.fromNamespaceAndPath(
                    OrnPlants.MODID, "textures/entity/baihua_cat/" + fileName);
        } else {
            state.texture = DEFAULT_TEXTURE;
        }

        long timeOfDay = entity.level().getOverworldClockTime() % 24000;
        boolean night = timeOfDay >= 13000 && timeOfDay <= 22000;
        int light = night
                ? entity.level().getBrightness(LightLayer.BLOCK, entity.blockPosition())
                : entity.level().getRawBrightness(entity.blockPosition(), 0);
        boolean glow = light < 7 && !entity.isSleeping();
        state.setRenderData(BaihuaCatEyesLayer.EYES_TEXTURE,
                glow ? baihuaCat.getEyesTextureLocation() : null);
    }
}
