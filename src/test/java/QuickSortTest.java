package edu.yourname.algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.Random;

public class QuickSortTest {

    @Test
    public void testSmallArray() {
        int[] arr = {4, 1, 3, 2};
        int[] copy = arr.clone();
        Arrays.sort(copy);
        QuickSort.sort(arr);
        assertArrayEquals(copy, arr);
    }

    @Test
    public void testRandomLargeArray() {
        Random rnd = new Random(42);
        int[] arr = rnd.ints(10000, -100000, 100000).toArray();
        int[] copy = arr.clone();
        Arrays.sort(copy);
        QuickSort.sort(arr);
        assertArrayEquals(copy, arr);
        assertTrue(Metrics.maxDepth <= 2 * (int)(Math.log(arr.length) / Math.log(2)) + 2,
                "Depth too large for randomized pivot");
    }

    @Test
    public void testDuplicates() {
        int[] arr = {5, 5, 5, 5, 5};
        QuickSort.sort(arr);
        assertArrayEquals(new int[]{5, 5, 5, 5, 5}, arr);
    }
}
