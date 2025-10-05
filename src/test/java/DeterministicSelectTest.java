package edu.yourname.algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.Random;

public class DeterministicSelectTest {

    @Test
    public void testBasicCases() {
        int[] arr = {3, 1, 4, 1, 5, 9};
        assertEquals(1, DeterministicSelect.select(arr.clone(), 0));
        assertEquals(3, DeterministicSelect.select(arr.clone(), 2));
        assertEquals(9, DeterministicSelect.select(arr.clone(), 5));
    }

    @Test
    public void testRandomTrials() {
        Random rnd = new Random(123);
        for (int t = 0; t < 100; t++) {
            int n = rnd.nextInt(200) + 1;
            int[] arr = rnd.ints(n, -1000, 1000).toArray();
            int[] sorted = arr.clone();
            Arrays.sort(sorted);

            int k = rnd.nextInt(n);
            int selected = DeterministicSelect.select(arr, k);
            assertEquals(sorted[k], selected, "Mismatch at trial " + t);
        }
    }

    @Test
    public void testDepthIsReasonable() {
        int[] arr = new Random(1).ints(2000, 0, 10000).toArray();
        DeterministicSelect.select(arr, arr.length / 2);
        assertTrue(Metrics.maxDepth <= 2 * (int) (Math.log(arr.length) / Math.log(2)) + 10);
    }
}
