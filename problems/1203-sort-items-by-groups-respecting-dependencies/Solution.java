class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<List<Integer>> a = new ArrayList<>();
        List<List<Integer>> b = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            a.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            b.add(new ArrayList<>());
        }

        int[] ina = new int[n];
        int[] inb = new int[m];

        for (int i = 0; i < n; i++) {
            for (int j : beforeItems.get(i)) {
                a.get(j).add(i);
                ina[i]++;

                if (group[i] != group[j]) {
                    b.get(group[j]).add(group[i]);
                    inb[group[i]]++;
                }
            }
        }

        List<Integer> orderA = topoSort(n, a, ina);
        List<Integer> orderB = topoSort(m, b, inb);

        if (orderA.isEmpty() || orderB.isEmpty()) {
            return new int[0];
        }

        Map<Integer, List<Integer>> ordered = new HashMap<>();
        for (int i : orderA) {
            ordered.computeIfAbsent(group[i], k -> new ArrayList<>()).add(i);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int i : orderB) {
            if (!ordered.containsKey(i)) {
                continue;
            }
            for (int j : ordered.get(i)) {
                result[idx++] = j;
            }
        }

        return result;
    }

    List<Integer> topoSort(int n, List<List<Integer>> graph, int[] indegree) {
        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!q.isEmpty()) {
            int i = q.poll();

            result.add(i);
            for (int j : graph.get(i)) {
                indegree[j]--;
                if (indegree[j] == 0) {
                    q.offer(j);
                }
            }
        }

        return result.size() < n ? new ArrayList<>() : result;
    }
}
