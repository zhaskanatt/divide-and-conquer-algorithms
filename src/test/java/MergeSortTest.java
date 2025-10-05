package edu.yourname.algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class MergeSortTest {
    @Test
    public void testRandomArray() {
        int[] arr = {5, 3, 8, 4, 2};
        int[] copy = arr.clone();
        Arrays.sort(copy);
        MergeSort.sort(arr);
        assertArrayEquals(copy, arr);
    }

    @Test
    public void testAlreadySorted() {
        int[] arr = {1, 2, 3, 4};
        MergeSort.sort(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4}, arr);
    }
}
