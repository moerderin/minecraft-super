package com.projectinfinity.ae2statusui.client;

import appeng.api.stacks.AEKey;
import com.projectinfinity.ae2statusui.net.Net;
import com.projectinfinity.ae2statusui.net.TreeReply;
import com.projectinfinity.ae2statusui.net.TreeRequest;
import org.jetbrains.annotations.Nullable;

/** The one open crafting tree: which item, and what the server said about it. */
public final class TreeState {
    private static final long REFRESH_MS = 5_000;

    @Nullable
    private static TreeState open;

    public final int containerId;
    public final int cpuSerial;
    public final AEKey root;
    @Nullable
    public TreeReply reply;
    public final long openedMs;
    private long askedMs;

    private TreeState(int containerId, int cpuSerial, AEKey root, long nowMs) {
        this.containerId = containerId;
        this.cpuSerial = cpuSerial;
        this.root = root;
        this.openedMs = nowMs;
    }

    static TreeState open(int containerId, int cpuSerial, AEKey root, long nowMs) {
        open = new TreeState(containerId, cpuSerial, root, nowMs);
        open.refresh(nowMs);
        return open;
    }

    static void close() {
        open = null;
    }

    /** Asks again now and then: a new job may have started on the CPU. */
    void refresh(long nowMs) {
        if (nowMs - askedMs >= REFRESH_MS) {
            askedMs = nowMs;
            Net.CHANNEL.sendToServer(new TreeRequest(containerId, root));
        }
    }

    public static void accept(TreeReply reply) {
        if (open != null && open.containerId == reply.containerId() && open.root.equals(reply.root())) {
            open.reply = reply;
        }
    }
}
