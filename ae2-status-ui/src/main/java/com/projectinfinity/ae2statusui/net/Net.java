package com.projectinfinity.ae2statusui.net;

import com.projectinfinity.ae2statusui.Ae2StatusUi;
import com.projectinfinity.ae2statusui.client.TreeState;
import com.projectinfinity.ae2statusui.server.ServerTree;
import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

/**
 * The optional link between client and server. Both sides accept every remote version, including none at all,
 * so this mod never gets anyone refused: players without it, with an old client-only version, or joining a
 * server without it all connect as before.
 */
public final class Net {
    private static final String PROTOCOL = "1";
    private static final long MIN_REQUEST_GAP_MS = 200;
    private static final Map<ServerPlayer, Long> LAST_REQUEST = new WeakHashMap<>();

    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(Ae2StatusUi.MOD_ID, "main"), () -> PROTOCOL, remote -> true, remote -> true);

    private Net() {
    }

    public static void register() {
        CHANNEL.registerMessage(0, TreeRequest.class, TreeRequest::write, TreeRequest::read, (msg, ctx) -> {
            ctx.get().enqueueWork(() -> {
                ServerPlayer player = ctx.get().getSender();
                if (player == null) {
                    return;
                }
                long now = System.currentTimeMillis();
                Long last = LAST_REQUEST.get(player);
                if (last != null && now - last < MIN_REQUEST_GAP_MS) {
                    return;
                }
                LAST_REQUEST.put(player, now);
                TreeReply reply = ServerTree.answer(player, msg.containerId(), msg.root());
                if (reply != null) {
                    CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), reply);
                }
            });
            ctx.get().setPacketHandled(true);
        }, Optional.of(NetworkDirection.PLAY_TO_SERVER));
        CHANNEL.registerMessage(1, TreeReply.class, TreeReply::write, TreeReply::read, (msg, ctx) -> {
            ctx.get().enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> TreeState.accept(msg)));
            ctx.get().setPacketHandled(true);
        }, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
    }

    /** True if the server we are connected to has a version of this mod that can send trees. */
    @OnlyIn(Dist.CLIENT)
    public static boolean serverHasTree() {
        ClientPacketListener connection = Minecraft.getInstance().getConnection();
        return connection != null && CHANNEL.isRemotePresent(connection.getConnection());
    }
}
