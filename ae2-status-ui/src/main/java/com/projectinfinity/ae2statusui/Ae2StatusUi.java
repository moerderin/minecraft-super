package com.projectinfinity.ae2statusui;

import com.projectinfinity.ae2statusui.net.Net;
import net.minecraftforge.fml.common.Mod;

@Mod(Ae2StatusUi.MOD_ID)
public class Ae2StatusUi {
    public static final String MOD_ID = "ae2statusui";

    public Ae2StatusUi() {
        // The screen lives on the client (Dist.CLIENT event subscribers in ClientEvents). The network channel is
        // registered on both sides; a server with this mod can additionally tell clients the crafting tree.
        Net.register();
    }
}
