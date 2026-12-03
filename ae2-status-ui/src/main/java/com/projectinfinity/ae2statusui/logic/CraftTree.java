package com.projectinfinity.ae2statusui.logic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The ingredient tree under one item of a job, joined with the live job rows. Pure data.
 * An item that appears several times is only expanded the first time, which also ends recipe loops.
 */
public final class CraftTree {
    public static final int MAX_NODES = 400;

    public enum Mark {
        /** Nothing to report. */
        NONE,
        /** This is where it stops: out in a machine with no return, or ready to push and not being pushed. */
        STUCK_HERE,
        /** Something further down this branch is stuck. */
        STUCK_BELOW
    }

    /**
     * One line of the tree, in display order.
     *
     * @param row      the job's row for this item, or null if the job no longer tracks it
     * @param repeated the item is expanded higher up, so its ingredients are not listed again
     */
    public record Node<K>(K key, Row<K> row, int depth, boolean repeated, Mark mark) {
    }

    private static final class Builder<K> {
        final K key;
        final Row<K> row;
        final boolean repeated;
        final List<Builder<K>> children = new ArrayList<>();
        Mark mark = Mark.NONE;

        Builder(K key, Row<K> row, boolean repeated) {
            this.key = key;
            this.row = row;
            this.repeated = repeated;
        }
    }

    private CraftTree() {
    }

    public static <K> List<Node<K>> build(K root, List<Recipe<K>> recipes, List<Row<K>> rows, long nowMs) {
        Map<K, Row<K>> byKey = new HashMap<>();
        for (Row<K> r : rows) {
            byKey.merge(r.key, r, (a, b) -> a.finished ? b : a);
        }
        Map<K, List<Recipe<K>>> byOutput = RecipeWalk.byOutput(recipes);
        Set<K> expanded = new HashSet<>();
        int[] count = {1};
        Builder<K> top = new Builder<>(root, byKey.get(root), false);
        expand(top, byOutput, byKey, expanded, count);
        mark(top, nowMs, new HashMap<>());
        List<Node<K>> out = new ArrayList<>();
        flatten(top, 0, out);
        return out;
    }

    private static <K> void expand(Builder<K> node, Map<K, List<Recipe<K>>> byOutput, Map<K, Row<K>> rows,
                                   Set<K> expanded, int[] count) {
        expanded.add(node.key);
        Set<K> ingredients = new LinkedHashSet<>();
        for (Recipe<K> recipe : byOutput.getOrDefault(node.key, List.of())) {
            for (List<K> slot : recipe.inputs()) {
                if (slot.isEmpty()) {
                    continue;
                }
                boolean any = false;
                for (K alternative : slot) {
                    if (rows.containsKey(alternative)) {
                        ingredients.add(alternative);
                        any = true;
                    }
                }
                if (!any) {
                    ingredients.add(slot.get(0));
                }
            }
        }
        for (K key : ingredients) {
            if (count[0] >= MAX_NODES) {
                return;
            }
            count[0]++;
            boolean repeated = expanded.contains(key) && byOutput.containsKey(key);
            Builder<K> child = new Builder<>(key, rows.get(key), repeated);
            node.children.add(child);
            if (!repeated) {
                expand(child, byOutput, rows, expanded, count);
            }
        }
    }

    private static <K> boolean waiting(Row<K> r) {
        return r != null && !r.finished && (r.active > 0 || r.pending > 0);
    }

    /** What a subtree holds (something still waiting, something stuck) and how its top line is marked. */
    private record Below(boolean waiting, boolean stuck, Mark mark) {
    }

    private static <K> Below mark(Builder<K> node, long nowMs, Map<K, Below> done) {
        if (node.repeated) {
            // Its ingredients are listed (and were judged) higher up: repeat that verdict.
            Below earlier = done.get(node.key);
            if (earlier != null) {
                node.mark = earlier.mark();
                return earlier;
            }
            // A loop back to an item that is still being walked. Whether it is merely waiting is decided there.
            boolean out = waiting(node.row) && Stall.classify(node.row, nowMs) == Stall.Status.OUT_IN_MACHINE;
            node.mark = out ? Mark.STUCK_HERE : Mark.NONE;
            return new Below(waiting(node.row), out, node.mark);
        }
        boolean waitingBelow = false;
        boolean stuckBelow = false;
        for (Builder<K> child : node.children) {
            Below b = mark(child, nowMs, done);
            waitingBelow |= b.waiting();
            stuckBelow |= b.stuck();
        }
        boolean stuckHere = false;
        if (waiting(node.row)) {
            Stall.Status status = Stall.classify(node.row, nowMs);
            stuckHere = status == Stall.Status.OUT_IN_MACHINE
                    || status == Stall.Status.WAITING_TO_PUSH && !waitingBelow;
        }
        node.mark = stuckHere ? Mark.STUCK_HERE : stuckBelow ? Mark.STUCK_BELOW : Mark.NONE;
        Below result = new Below(waitingBelow || waiting(node.row), stuckHere || stuckBelow, node.mark);
        done.put(node.key, result);
        return result;
    }

    private static <K> void flatten(Builder<K> node, int depth, List<Node<K>> out) {
        out.add(new Node<>(node.key, node.row, depth, node.repeated, node.mark));
        for (Builder<K> child : node.children) {
            flatten(child, depth + 1, out);
        }
    }

    /** The items where the branch actually stops, each once. */
    public static <K> List<K> culprits(List<Node<K>> nodes) {
        List<K> out = new ArrayList<>();
        for (Node<K> n : nodes) {
            if (n.mark() == Mark.STUCK_HERE && !out.contains(n.key())) {
                out.add(n.key());
            }
        }
        return out;
    }
}
