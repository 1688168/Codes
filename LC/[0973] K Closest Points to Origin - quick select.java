import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

class Solution {
    public int[][] kClosest(int[][] points, int k) {
        quickSelect(points, 0, points.length - 1, k - 1);
        return Arrays.copyOf(points, k);
    }

    private void quickSelect(int[][] points, int st, int ed, int target) {
        if (st >= ed) {
            return;
        }

        int pivotIndex = ThreadLocalRandom.current().nextInt(st, ed + 1);
        long pivot = distanceSquared(points[pivotIndex]);

        int ii = st, jj = st, kk = ed;

        while (jj <= kk) {
            long distance = distanceSquared(points[jj]);

            if (distance > pivot) {
                swap(points, jj, kk);
                kk--;
            } else if (distance == pivot) {
                jj++;
            } else {
                swap(points, ii, jj);
                ii++;
                jj++;
            }
        }

        // [st, ii)     distances < pivot
        // [ii, jj)     distances == pivot
        // [jj, ed + 1) distances > pivot

        if (target < ii) {
            quickSelect(points, st, ii - 1, target);
        } else if (target >= jj) {
            quickSelect(points, jj, ed, target);
        }
        // Otherwise, target is inside the equal partition: done.
    }

    private long distanceSquared(int[] point) {
        return (long) point[0] * point[0]
             + (long) point[1] * point[1];
    }

    private void swap(int[][] points, int i, int j) {
        int[] temp = points[i];
        points[i] = points[j];
        points[j] = temp;
    }
}