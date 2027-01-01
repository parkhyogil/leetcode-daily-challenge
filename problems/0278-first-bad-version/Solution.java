/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int lo = 1;
        int hi = n;

        while (lo <= hi) {
            int m = lo + (hi - lo) / 2;

            if (isBadVersion(m)) {
                hi = m - 1;
            } else {
                lo = m + 1;
            }
        }

        return lo;
    }
}
