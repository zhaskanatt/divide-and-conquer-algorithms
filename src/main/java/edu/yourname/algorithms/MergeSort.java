package edu.yourname.algorithms;

public class MergeSort {
    private static final int CUTOFF = 16; // insertion sort threshold

    public static void sort(int[] a) {
        int[] buf = new int[a.length];
        Metrics.alloc();
        sort(a, buf, 0, a.length - 1);
    }

    private static void sort(int[] a, int[] buf, int l, int r) {
        Metrics.enter();
        if (r - l <= CUTOFF) {
            insertionSort(a, l, r);
            Metrics.exit();
            return;
        }

        int mid = (l + r) >>> 1;
        sort(a, buf, l, mid);
        sort(a, buf, mid + 1, r);
        merge(a, buf, l, mid, r);
        Metrics.exit();
    }

    private static void merge(int[] a, int[] buf, int l, int mid, int r) {
        System.arraycopy(a, l, buf, l, r - l + 1);
        int i = l, j = mid + 1, k = l;
        while (i <= mid && j <= r) {
            Metrics.comparison();
            if (buf[i] <= buf[j]) a[k++] = buf[i++];
            else a[k++] = buf[j++];
        }
        while (i <= mid) a[k++] = buf[i++];
        while (j <= r) a[k++] = buf[j++];
    }

    private static void insertionSort(int[] a, int l, int r) {
        for (int i = l + 1; i <= r; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= l && a[j] > key) {
                Metrics.comparison();
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }
}
