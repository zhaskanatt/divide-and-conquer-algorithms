package edu.yourname.algorithms;

import java.util.Arrays;
import java.util.Comparator;

public class ClosestPair {

    public static class Point {
        public final double x, y;
        public Point(double x, double y) { this.x = x; this.y = y; }
    }

    public static class Result {
        public final Point p1, p2;
        public final double dist;
        public Result(Point p1, Point p2, double dist) {
            this.p1 = p1; this.p2 = p2; this.dist = dist;
        }
    }

    public static Result find(Point[] pts) {
        Metrics.reset();
        if (pts.length < 2)
            throw new IllegalArgumentException("At least two points required");

        Point[] sortedByX = pts.clone();
        Arrays.sort(sortedByX, Comparator.comparingDouble(p -> p.x));
        Point[] aux = new Point[pts.length];

        Result res = closest(sortedByX, aux, 0, pts.length - 1);
        return res;
    }

    private static Result closest(Point[] px, Point[] aux, int l, int r) {
        Metrics.enter();
        if (r - l <= 3) {
            Result best = bruteForce(px, l, r);
            Arrays.sort(px, l, r + 1, Comparator.comparingDouble(p -> p.y));
            Metrics.exit();
            return best;
        }

        int mid = (l + r) / 2;
        double midX = px[mid].x;

        Result left = closest(px, aux, l, mid);
        Result right = closest(px, aux, mid + 1, r);

        Result best = left.dist < right.dist ? left : right;
        double delta = best.dist;

        // merge by Y into aux
        mergeByY(px, aux, l, mid, r);

        // build strip
        int m = 0;
        for (int i = l; i <= r; i++)
            if (Math.abs(px[i].x - midX) < delta)
                aux[m++] = px[i];

        // check at most next 7 points
        for (int i = 0; i < m; i++) {
            for (int j = i + 1; j < m && (aux[j].y - aux[i].y) < delta; j++) {
                double d = dist(aux[i], aux[j]);
                Metrics.comparison();
                if (d < best.dist) {
                    best = new Result(aux[i], aux[j], d);
                    delta = d;
                }
            }
        }
        Metrics.exit();
        return best;
    }

    private static void mergeByY(Point[] px, Point[] aux, int l, int mid, int r) {
        int i = l, j = mid + 1, k = 0;
        while (i <= mid && j <= r) {
            if (px[i].y <= px[j].y) aux[k++] = px[i++];
            else aux[k++] = px[j++];
        }
        while (i <= mid) aux[k++] = px[i++];
        while (j <= r) aux[k++] = px[j++];
        System.arraycopy(aux, 0, px, l, r - l + 1);
    }

    private static Result bruteForce(Point[] a, int l, int r) {
        double min = Double.POSITIVE_INFINITY;
        Point p1 = null, p2 = null;
        for (int i = l; i <= r; i++)
            for (int j = i + 1; j <= r; j++) {
                double d = dist(a[i], a[j]);
                Metrics.comparison();
                if (d < min) {
                    min = d;
                    p1 = a[i];
                    p2 = a[j];
                }
            }
        return new Result(p1, p2, min);
    }

    private static double dist(Point a, Point b) {
        double dx = a.x - b.x, dy = a.y - b.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
