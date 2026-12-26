class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] b = new boolean[101];

        for (int x : bulbs) {
            b[x] = !b[x];
        }

        List<Integer> result = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            if (b[i]) {
                result.add(i);
            }
        }

        return result;
    }
}
