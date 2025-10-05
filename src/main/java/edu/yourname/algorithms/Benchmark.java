package edu.yourname.algorithms;

import java.util.Random;
import java.util.Arrays;

public class Benchmark {

    private static final int[] SIZES = {10, 100, 500, 1000, 5000};

    public static void main(String[] args) {
        System.out.printf("%-15s %-10s %-15s %-15s %-15s%n",
                "Algorithm", "N", "Comparisons", "MaxDepth", "Time(ms)");
        System.out.println("-------------------------------------------------------------------");

        testSorting("MergeSort", SIZES);
        testSorting("QuickSort", SIZES);
        testSelect("Select", SIZES);
        testClosest("ClosestPair", SIZES);
    }

    private static void testSorting(String algo, int[] sizes) {
        Random rnd = new Random(42);
        for (int n : sizes) {
            int[] a = rnd.ints(n, 0, 100000).toArray();
            Metrics.reset();
            long start = System.currentTimeMillis();
            if (algo.equals("MergeSort"))
                MergeSort.sort(a);
            else if (algo.equals("QuickSort"))
                QuickSort.sort(a);
            long time = System.currentTimeMillis() - start;
            System.out.printf("%-15s %-10d %-15d %-15d %-15d%n",
                    algo, n, Metrics.comparisons, Metrics.maxDepth, time);
        }
    }

    private static void testSelect(String algo, int[] sizes) {
        Random rnd = new Random(24);
        for (int n : sizes) {
            int[] a = rnd.ints(n, 0, 100000).toArray();
            int k = n / 2; // median
            Metrics.reset();
            long start = System.currentTimeMillis();
            int median = DeterministicSelect.select(a.clone(), 0, n - 1, k);
            long time = System.currentTimeMillis() - start;
            System.out.printf("%-15s %-10d %-15d %-15d %-15d%n",
                    algo, n, Metrics.comparisons, Metrics.maxDepth, time);
        }
    }

    private static void testClosest(String algo, int[] sizes) {
        Random rnd = new Random(33);
        for (int n : sizes) {
            ClosestPair.Point[] pts = new ClosestPair.Point[n];
            for (int i = 0; i < n; i++)
                pts[i] = new ClosestPair.Point(rnd.nextDouble() * 1000, rnd.nextDouble() * 1000);
            Metrics.reset();
            long start = System.currentTimeMillis();
            ClosestPair.Result res = ClosestPair.find(pts);
            long time = System.currentTimeMillis() - start;
            System.out.printf("%-15s %-10d %-15d %-15d %-15d%n",
                    algo, n, Metrics.comparisons, Metrics.maxDepth, time);
        }
    }
}
