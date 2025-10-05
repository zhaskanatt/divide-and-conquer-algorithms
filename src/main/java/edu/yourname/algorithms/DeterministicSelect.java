package edu.yourname.algorithms;

public class DeterministicSelect {

    // Main entry: find k-th smallest element (0-based)
    public static int select(int[] a, int k) {
        Metrics.reset();
        if (k < 0 || k >= a.length)
            throw new IllegalArgumentException("k out of range");
        return select(a, 0, a.length - 1, k);
    }

    private static int select(int[] a, int l, int r, int k) {
        Metrics.enter();

        if (l == r) {
            Metrics.exit();
            return a[l];
        }

        int pivot = medianOfMedians(a, l, r);
        int pivotIndex = partition(a, l, r, pivot);

        if (k == pivotIndex) {
            Metrics.exit();
            return a[k];
        }

        // Recurse only into needed side; prefer smaller side
        if (k < pivotIndex) {
            if (pivotIndex - 1 - l < r - (pivotIndex + 1))
                return select(a, l, pivotIndex - 1, k);
            else {
                select(a, l, pivotIndex - 1, k); // still measure
                Metrics.exit();
                return a[k];
            }
        } else {
            if (r - (pivotIndex + 1) < pivotIndex - 1 - l)
                return select(a, pivotIndex + 1, r, k);
            else {
                select(a, pivotIndex + 1, r, k);
                Metrics.exit();
                return a[k];
            }
        }
    }

    private static int medianOfMedians(int[] a, int l, int r) {
        int n = r - l + 1;
        if (n <= 5) {
            insertionSort(a, l, r);
            return a[l + n / 2];
        }

        int numGroups = (int) Math.ceil(n / 5.0);
        for (int i = 0; i < numGroups; i++) {
            int start = l + i * 5;
            int end = Math.min(start + 4, r);
            insertionSort(a, start, end);
            int medianIdx = start + (end - start) / 2;
            swap(a, l + i, medianIdx);
        }

        // recursively find median of medians
        int mid = l + numGroups / 2;
        return select(a, l, l + numGroups - 1, mid);
    }

    private static int partition(int[] a, int l, int r, int pivotValue) {
        // move pivotValue to end
        int pivotIndex = l;
        for (int i = l; i <= r; i++) {
            if (a[i] == pivotValue) {
                pivotIndex = i;
                break;
            }
        }
        swap(a, pivotIndex, r);

        int store = l;
        for (int i = l; i < r; i++) {
            Metrics.comparison();
            if (a[i] < pivotValue) {
                swap(a, store, i);
                store++;
            }
        }
        swap(a, store, r);
        return store;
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

    private static void swap(int[] a, int i, int j) {
        if (i != j) {
            int tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
        }
    }
}
