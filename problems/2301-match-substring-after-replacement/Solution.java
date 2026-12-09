class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();

        boolean[][] o = new boolean[128][128];

        for (char[] map : mappings) {
            o[map[0]][map[1]] = true;
        }

        for (int i = 0; i + m <= n; i++) {
            boolean match = true;

            for (int j = 0; j < m; j++) {
                int x = sub.charAt(j);
                int y = s.charAt(i + j);

                if (x != y) {
                    if (!o[x][y]) {
                        match = false;
                        break;
                    }
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}
