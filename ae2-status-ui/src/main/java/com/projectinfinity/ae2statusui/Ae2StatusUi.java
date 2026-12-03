package com.projectinfinity.ae2statusui;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;

@Mod(Ae2StatusUi.MOD_ID)
public class Ae2StatusUi {
    public static final String MOD_ID = "ae2statusui";

    public Ae2StatusUi() {
        // Client-only: all behaviour is registered by ClientSetup (Dist.CLIENT event subscribers).
    }
}
