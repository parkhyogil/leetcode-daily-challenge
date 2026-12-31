class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length + 1;

        boolean[] x = new boolean[n + 1];

        for (int[] e : edges) {
            if (x[e[0]]) {
                return e[0];
            }

            if (x[e[1]]) {
                return e[1];
            }

            x[e[0]] = true;
            x[e[1]] = true;
        }

        return -1;
    }
}
