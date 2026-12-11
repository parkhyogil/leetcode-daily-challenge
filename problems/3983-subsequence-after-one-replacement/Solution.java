class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] suff = new int[m + 1];

        for (int j = m - 1, i = n - 1; j >= 0; j--) {
            if (i >= 0 && s.charAt(i) == t.charAt(j)) {
                i--;
            }
            suff[j] = n - i - 1;
        }

        for (int i = 0, j = 0; j < m; j++) {
            if (i + 1 + suff[j + 1] == n) {
                return true;
            }

            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }

            if (i + suff[j + 1] == n) {
                return true;
            }
        }

        return false;
    }
}
