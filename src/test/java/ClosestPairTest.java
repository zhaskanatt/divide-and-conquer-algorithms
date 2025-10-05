package edu.yourname.algorithms;

import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

public class ClosestPairTest {

    @Test
    public void testSmallSet() {
        ClosestPair.Point[] pts = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(3, 4),
                new ClosestPair.Point(1, 1),
                new ClosestPair.Point(2, 2)
        };
        ClosestPair.Result res = ClosestPair.find(pts);
        assertEquals(Math.sqrt(2), res.dist, 1e-9);
    }

    @Test
    public void testRandomSets() {
        Random rnd = new Random(42);
        for (int t = 0; t < 100; t++) {
            int n = rnd.nextInt(200) + 2;
            ClosestPair.Point[] pts = new ClosestPair.Point[n];
            for (int i = 0; i < n; i++)
                pts[i] = new ClosestPair.Point(rnd.nextDouble() * 1000, rnd.nextDouble() * 1000);

            ClosestPair.Result fast = ClosestPair.find(pts);
            ClosestPair.Result slow = bruteForce(pts);

            assertEquals(slow.dist, fast.dist, 1e-9, "Mismatch on trial " + t);
        }
    }

    @Test
    public void testDepthReasonable() {
        ClosestPair.Point[] pts = new ClosestPair.Point[1024];
        Random rnd = new Random(1);
        for (int i = 0; i < pts.length; i++)
            pts[i] = new ClosestPair.Point(rnd.nextDouble(), rnd.nextDouble());
        ClosestPair.find(pts);
        assertTrue(Metrics.maxDepth <= 2 * (int)(Math.log(pts.length) / Math.log(2)) + 10);
    }

    private static ClosestPair.Result bruteForce(ClosestPair.Point[] pts) {
        double min = Double.POSITIVE_INFINITY;
        ClosestPair.Point p1 = null, p2 = null;
        for (int i = 0; i < pts.length; i++)
            for (int j = i + 1; j < pts.length; j++) {
                double d = Math.hypot(pts[i].x - pts[j].x, pts[i].y - pts[j].y);
                if (d < min) { min = d; p1 = pts[i]; p2 = pts[j]; }
            }
        return new ClosestPair.Result(p1, p2, min);
    }
}
