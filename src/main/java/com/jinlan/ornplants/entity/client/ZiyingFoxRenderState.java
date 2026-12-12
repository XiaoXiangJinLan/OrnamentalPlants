package com.jinlan.ornplants.entity.client;

import net.minecraft.client.renderer.entity.state.FoxRenderState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class ZiyingFoxRenderState extends FoxRenderState {
    public boolean isTame;
}