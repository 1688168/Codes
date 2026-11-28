import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ThreadLocalRandom;

class Solution {
    private static class DistPoint {
        long distance;
        int[] point;

        DistPoint(int[] point) {
            this.distance = (long) point[0] * point[0]
                          + (long) point[1] * point[1];
            this.point = point;
        }
    }

    public int[][] kClosest(int[][] points, int k) {
        ArrayList<DistPoint> distPoints = new ArrayList<>();

        for (int[] point : points) {
            distPoints.add(new DistPoint(point));
        }

        long kth = quickSelect(
            distPoints, 0, distPoints.size() - 1, k - 1
        );

        ArrayList<int[]> result = new ArrayList<>();
        ArrayList<int[]> ties = new ArrayList<>();

        // Collect closer points and boundary ties in one pass.
        for (DistPoint entry : distPoints) {
            if (entry.distance < kth) {
                result.add(entry.point);
            } else if (entry.distance == kth) {
                ties.add(entry.point);
            }
        }

        int needed = k - result.size();
        result.addAll(ties.subList(0, needed));

        return result.toArray(new int[0][]);
    }

    private long quickSelect(
        ArrayList<DistPoint> distPoints,
        int st,
        int ed,
        int target
    ) {
        if (st == ed) {
            return distPoints.get(st).distance;
        }

        int pivotIndex = ThreadLocalRandom.current().nextInt(st, ed + 1);
        long pivot = distPoints.get(pivotIndex).distance;

        int ii = st, jj = st, kk = ed;

        while (jj <= kk) {
            long distance = distPoints.get(jj).distance;

            if (distance > pivot) {
                Collections.swap(distPoints, jj, kk);
                kk--;
            } else if (distance == pivot) {
                jj++;
            } else {
                Collections.swap(distPoints, ii, jj);
                ii++;
                jj++;
            }
        }

        // [st, ii)     distances < pivot
        // [ii, jj)     distances == pivot
        // [jj, ed + 1) distances > pivot

        if (target < ii) {
            return quickSelect(distPoints, st, ii - 1, target);
        } else if (target < jj) {
            return pivot;
        } else {
            return quickSelect(distPoints, jj, ed, target);
        }
    }
}