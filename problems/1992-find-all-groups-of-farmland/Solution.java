class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> list = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 0) {
                    continue;
                }

                int r2 = i;
                int c2 = j;

                while (r2 < m && land[r2][j] == 1) {
                    r2++;
                }

                while (c2 < n && land[i][c2] == 1) {
                    c2++;
                }

                list.add(new int[] {i, j, r2 - 1, c2 - 1});

                for (int r = i; r < r2; r++) {
                    for (int c = j; c < c2; c++) {
                        land[r][c] = 0;
                    }
                }
            }
        }

        int[][] result = new int[list.size()][];

        for (int i = 0; i < result.length; i++) {
            result[i] = list.get(i);
        }

        return result;
    }
}
