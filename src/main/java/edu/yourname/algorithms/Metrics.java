package edu.yourname.algorithms;

public final class Metrics {
    public static long comparisons = 0;
    public static long allocations = 0;
    public static int depth = 0;
    public static int maxDepth = 0;

    private Metrics() {}

    public static void reset() {
        comparisons = allocations = 0;
        depth = maxDepth = 0;
    }

    public static void comparison() { comparisons++; }

    public static void alloc() { allocations++; }

    public static void enter() {
        depth++;
        if (depth > maxDepth) maxDepth = depth;
    }

    public static void exit() { depth--; }
}
