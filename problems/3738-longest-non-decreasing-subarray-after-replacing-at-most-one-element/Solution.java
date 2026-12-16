class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int result = 0;
        int prev = 0;

        int l = 0;

        while (l < n) {
            int r = l + 1;

            while (r < n && nums[r - 1] <= nums[r]) {
                r++;
            }

            int len = r - l;

            result = Math.max(result, len);

            if (r < n || l > 0) {
                result = Math.max(result, len + 1);
            }

            if ((l > 0 && l + 1 < n && nums[l - 1] <= nums[l + 1]) || (l > 1 && nums[l - 2] <= nums[l])) {
                result = Math.max(result, prev + len);
            }

            prev = len;
            l = r;
        }

        return result;
    }
}
