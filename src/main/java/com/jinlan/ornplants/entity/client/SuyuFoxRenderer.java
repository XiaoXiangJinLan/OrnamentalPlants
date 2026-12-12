package com.jinlan.ornplants.entity.client;

import com.jinlan.ornplants.OrnPlants;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

public class SuyuFoxRenderer extends ZiyingFoxRenderer {
    private static final Identifier SUYU_FOX_TEXTURE = tex("suyu_fox");
    private static final Identifier SUYU_FOX_SLEEP_TEXTURE = tex("suyu_fox_sleep");
    private static final Identifier SUYU_FOX_TAME_TEXTURE = tex("suyu_fox_tame");
    private static final Identifier SUYU_FOX_TAME_SLEEP_TEXTURE = tex("suyu_fox_tame_sleep");
    private static final Identifier BABY_SUYU_FOX_TEXTURE = tex("suyu_fox_baby");
    private static final Identifier BABY_SUYU_FOX_SLEEP_TEXTURE = tex("suyu_fox_sleep_baby");
    private static final Identifier BABY_SUYU_FOX_TAME_TEXTURE = tex("suyu_fox_tame_baby");
    private static final Identifier BABY_SUYU_FOX_TAME_SLEEP_TEXTURE = tex("suyu_fox_tame_sleep_baby");

    private static Identifier tex(String name) {
        return Identifier.fromNamespaceAndPath(OrnPlants.MODID, "textures/entity/suyu_fox/" + name + ".png");
    }
    public SuyuFoxRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public Identifier getTextureLocation(ZiyingFoxRenderState state) {
        if (state.isBaby) {
            return state.isTame
                    ? (state.isSleeping ? BABY_SUYU_FOX_TAME_SLEEP_TEXTURE : BABY_SUYU_FOX_TAME_TEXTURE)
                    : (state.isSleeping ? BABY_SUYU_FOX_SLEEP_TEXTURE : BABY_SUYU_FOX_TEXTURE);
        }
        return state.isTame
                ? (state.isSleeping ? SUYU_FOX_TAME_SLEEP_TEXTURE : SUYU_FOX_TAME_TEXTURE)
                : (state.isSleeping ? SUYU_FOX_SLEEP_TEXTURE : SUYU_FOX_TEXTURE);
    }

    @Override
    protected Identifier getEyesTexture(ZiyingFoxRenderState state) {
        if (state.isBaby) {
            return state.isTame
                    ? tex("suyu_fox_tame_baby_eyes")
                    : tex("suyu_fox_baby_eyes");
        }
        return state.isTame
                ? tex("suyu_fox_tame_eyes")
                : tex("suyu_fox_eyes");
    }
}
