class Solution {
    public long appealSum(String s) {
        int n = s.length();

        long result = 0;

        long[] dp = new long[n + 1];

        int[] last = new int[26];
        Arrays.fill(last, -1);

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);

            int j = last[c - 'a'];

            dp[i + 1] = dp[i] + (i + 1) - (j + 1);

            result += dp[i + 1];

            last[c - 'a'] = i;
        }

        return result;
    }
}
