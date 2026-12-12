class Solution {
    public long maxProduct(int[] nums) {
        int m0 = 0;
        int m1 = 0;

        for (int x : nums) {
            x = Math.abs(x);

            if (x > m0) {
                m1 = m0;
                m0 = x;
            } else if (x > m1) {
                m1 = x;
            }
        }

        return (long) m0 * m1 * 100000;
    }
}
