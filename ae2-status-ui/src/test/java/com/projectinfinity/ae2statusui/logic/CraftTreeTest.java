package com.projectinfinity.ae2statusui.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class CraftTreeTest {
    private static final long LONG_AGO = 0;
    private static final long NOW = 10 * Stall.HISTORY_MS;

    private static Row<String> row(String key, long active, long pending, long changedMs) {
        Row<String> r = new Row<>(1, key, changedMs);
        r.active = active;
        r.pending = pending;
        return r;
    }

    private static Recipe<String> recipe(String out, String... in) {
        return new Recipe<>(List.of(out), Arrays.stream(in).map(List::of).toList());
    }

    private static CraftTree.Node<String> find(List<CraftTree.Node<String>> nodes, String key) {
        return nodes.stream().filter(n -> n.key().equals(key)).findFirst().orElseThrow();
    }

    @Test
    void blamesTheDeepestItemNotTheOnesWaitingOnIt() {
        var nodes = CraftTree.build("machine", List.of(recipe("machine", "gear"), recipe("gear", "ingot")),
                List.of(row("machine", 0, 1, LONG_AGO), row("gear", 0, 4, LONG_AGO), row("ingot", 16, 0, LONG_AGO)), NOW);
        assertEquals(List.of("ingot"), CraftTree.culprits(nodes));
        assertEquals(CraftTree.Mark.STUCK_BELOW, find(nodes, "machine").mark());
        assertEquals(2, find(nodes, "ingot").depth());
    }

    @Test
    void readyButNotPushedIsTheCulprit() {
        var nodes = CraftTree.build("gear", List.of(recipe("gear", "ingot")), List.of(row("gear", 0, 4, LONG_AGO)), NOW);
        assertEquals(List.of("gear"), CraftTree.culprits(nodes));
        assertNull(find(nodes, "ingot").row());
    }

    @Test
    void movingIngredientsAreNotStuck() {
        var nodes = CraftTree.build("gear", List.of(recipe("gear", "ingot")),
                List.of(row("gear", 0, 4, LONG_AGO), row("ingot", 3, 0, NOW - 1000)), NOW);
        assertTrue(CraftTree.culprits(nodes).isEmpty());
    }

    @Test
    void loopsEnd() {
        var nodes = CraftTree.build("a", List.of(recipe("a", "b"), recipe("b", "a")),
                List.of(row("a", 0, 1, LONG_AGO), row("b", 1, 0, LONG_AGO)), NOW);
        assertEquals(3, nodes.size());
        assertTrue(nodes.get(2).repeated());
        assertEquals(List.of("b"), CraftTree.culprits(nodes));
    }

    @Test
    void sharedIngredientKeepsBothBranchesMarked() {
        var nodes = CraftTree.build("top", List.of(recipe("top", "l", "r"), recipe("l", "x"), recipe("r", "x"),
                recipe("x", "ore")), List.of(row("x", 0, 1, LONG_AGO), row("ore", 5, 0, LONG_AGO)), NOW);
        assertEquals(CraftTree.Mark.STUCK_BELOW, find(nodes, "l").mark());
        assertEquals(CraftTree.Mark.STUCK_BELOW, find(nodes, "r").mark());
        assertEquals(List.of("ore"), CraftTree.culprits(nodes));
    }

    @Test
    void picksTheSubstituteTheJobUses() {
        var any = new Recipe<>(List.of("chest"), List.of(List.of("oak", "birch")));
        var nodes = CraftTree.build("chest", List.of(any), List.of(row("birch", 1, 0, LONG_AGO)), NOW);
        assertEquals("birch", nodes.get(1).key());
    }

    @Test
    void walkReturnsOnlyRecipesUnderTheItemNearestFirst() {
        var far = recipe("ingot", "ore");
        var near = recipe("gear", "ingot");
        var other = recipe("glass", "sand");
        assertEquals(List.of(near, far), RecipeWalk.under("gear", List.of(far, other, near)));
    }
}
