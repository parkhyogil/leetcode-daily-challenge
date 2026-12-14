class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int result = 0;

        int[][] h = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    continue;
                }

                h[i][j] = 1;

                if (j == 0) {
                    continue;
                }

                grid[i][j] += grid[i][j - 1];

                for (int k = 2; i + 1 - k >= 0; k++) {
                    if (grid[i][j] >= k * 2 - 1 && i > 0 && j > 0 && h[i - 1][j - 1] >= k - 1) {
                        h[i][j] = k;
                    } else {
                        break;
                    }
                }

                result += h[i][j] - 1;
            }
        }

        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    continue;
                }

                h[i][j] = 1;

                if (j == 0) {
                    continue;
                }

                for (int k = 2; i + k <= m; k++) {
                    if (grid[i][j] >= k * 2 - 1 && i < m - 1 && j > 0 && h[i + 1][j - 1] >= k - 1) {
                        h[i][j] = k;
                    } else {
                        break;
                    }
                }

                result += h[i][j] - 1;
            }
        }

        return result;
    }
}
