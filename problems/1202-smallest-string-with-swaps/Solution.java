class Solution {
    int[] root, idx;
    int[][] f;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        root = new int[n];
        idx = new int[n];
        f = new int[n][26];

        for (int i = 0; i < n; i++) {
            root[i] = i;
            f[i][s.charAt(i) - 'a']++;
        }

        char[] arr = new char[n];

        for (List<Integer> p : pairs) {
            union(p.get(0), p.get(1));
        }

        for (int i = 0; i < n; i++) {
            int j = findRoot(i);
            if (root[i] != j) {
                continue;
            }

            while (f[j][idx[j]] == 0) {
                idx[j]++;
            }

            arr[i] = (char) ('a' + idx[j]);
            f[j][idx[j]]--;
        }

        return String.valueOf(arr);
    }

    int findRoot(int x) {
        if (root[x] == x) {
            return x;
        }
        return root[x] = findRoot(root[x]);
    }

    void union(int a, int b) {
        a = findRoot(a);
        b = findRoot(b);

        if (a == b) {
            return;
        }

        if (a < b) {
            root[b] = a;
            for (int i = 0; i < 26; i++) {
                f[a][i] += f[b][i];
            }
        } else {
            root[a] = b;
            for (int i = 0; i < 26; i++) {
                f[b][i] += f[a][i];
            }
        }
    }
}
