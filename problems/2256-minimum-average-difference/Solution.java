class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long[] p = new long[n + 1];

        for (int i = 0; i < n; i++) {
            p[i + 1] = p[i] + nums[i];
        }

        long min = Integer.MAX_VALUE;
        int result = -1;

        for (int i = 0; i < n - 1; i++) {
            long a = Math.abs(p[i + 1] / (i + 1) - (p[n] - p[i + 1]) / (n - i - 1));

            if (a < min) {
                min = a;
                result = i;
            }
        }

        if (p[n] / n < min) {
            result = n - 1;
        }

        return result;
    }
}
