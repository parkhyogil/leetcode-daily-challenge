class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] pref = new int[n];
        int[] suff = new int[n];

        pref[0] = suff[n - 1] = 1;
        pref[1] = suff[n - 2] = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                pref[i] = pref[i - 1] + 1;
            } else {
                pref[i] = 2;
            }

            int j = n - 1 - i;

            if (nums[j] - nums[j + 1] == nums[j + 1] - nums[j + 2]) {
                suff[j] = suff[j + 1] + 1;
            } else {
                suff[j] = 2;
            }
        }

        int result = Math.max(suff[1], pref[n - 2]) + 1;

        for (int i = 1; i < n - 1; i++) {
            result = Math.max(result, Math.max(suff[i + 1], pref[i - 1]) + 1);

            if (Math.abs(nums[i + 1] - nums[i - 1]) % 2 == 1) {
                continue;
            }

            int d = (nums[i + 1] - nums[i - 1]) / 2;

            boolean l = i == 1 || nums[i - 1] - nums[i - 2] == d;
            boolean r = i == n - 2 || nums[i + 2] - nums[i + 1] == d;

            if (l && r) {
                result = Math.max(result, pref[i - 1] + suff[i + 1] + 1);
            } else if (l) {
                result = Math.max(result, pref[i - 1] + 2);
            } else if (r) {
                result = Math.max(result, suff[i + 1] + 2);
            }
        }

        return result;
    }
}
