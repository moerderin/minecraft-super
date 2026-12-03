package com.projectinfinity.ae2statusui.logic;

import java.util.List;

/** Everything we remember about one job: its row model, header numbers and CPU-level progress tracking. */
public final class JobRecord<K> {
    public final JobId<K> id; // null for jobs whose identity is unknown (e.g. the CPU block screen)
    public final JobModel<K> model = new JobModel<>();

    // Header numbers from the last status packet.
    public long elapsedNanos;
    public long remainingItems;
    public long startItems;
    public long receivedAtMs;
    public long lastPacketMs;

    // CPU-level progress tracking (from the CPU list, available for every CPU).
    public float lastProgress = -1f;
    public long progressChangeMs;
    public long lastSeenMs;
    /** Last time the history handed this record out (for pruning only). */
    public long lastTouchedMs;

    JobRecord(JobId<K> id, long nowMs) {
        this.id = id;
        this.progressChangeMs = nowMs;
        this.lastSeenMs = nowMs;
        this.lastTouchedMs = nowMs;
        this.sightingStartMs = nowMs;
        this.receivedAtMs = nowMs;
    }

    public static <K> JobRecord<K> anonymous(long nowMs) {
        return new JobRecord<>(null, nowMs);
    }

    public void applyStatus(boolean full, long elapsedNanos, long remaining, long start,
                            List<JobModel.Update<K>> updates, long nowMs) {
        model.apply(full, remaining, updates, nowMs);
        this.elapsedNanos = elapsedNanos;
        this.remainingItems = remaining;
        this.startItems = start;
        this.receivedAtMs = nowMs;
        this.lastPacketMs = nowMs;
    }

    /** Start of the current continuous sighting (screen open); changes older than this are lower bounds. */
    public long sightingStartMs;
    public long lastElapsedNanos = -1;
    /** A gap longer than this between sightings starts a new sighting. */
    public static final long SIGHTING_GAP_MS = 5_000;
    /** Job age may not go backwards by more than this within one job. */
    private static final long ELAPSED_SLACK_NANOS = 3_000_000_000L;

    public void observeProgress(float progress, long nowMs) {
        observeProgress(progress, -1, nowMs);
    }

    /**
     * Called with the CPU list's progress and job age (elapsedTimeNanos). Only a real change moves the change
     * time (wall clock). If the job age went backwards it cannot be the same job: start over.
     */
    public void observeProgress(float progress, long elapsedNanos, long nowMs) {
        if (nowMs - lastSeenMs > SIGHTING_GAP_MS) {
            sightingStartMs = nowMs; // screen was closed in between: older changes are lower bounds
        }
        lastSeenMs = nowMs;
        if (elapsedNanos >= 0) {
            if (lastElapsedNanos >= 0 && elapsedNanos + ELAPSED_SLACK_NANOS < lastElapsedNanos) {
                lastProgress = -1f;
            }
            lastElapsedNanos = elapsedNanos;
        }
        if (Math.abs(progress - lastProgress) > 1e-6f) {
            lastProgress = progress;
            progressChangeMs = nowMs;
        }
    }

    /** True when the change time predates this sighting: the real time since the change is at least that. */
    public boolean isLowerBound(long changeMs) {
        return changeMs <= sightingStartMs;
    }
}
