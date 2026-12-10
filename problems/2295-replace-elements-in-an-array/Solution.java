class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }

        for (int[] o : operations) {
            int a = o[0];
            int b = o[1];

            map.put(b, map.get(a));
            map.remove(a);
        }

        int[] result = new int[n];

        for (int key : map.keySet()) {
            result[map.get(key)] = key;
        }

        return result;
    }
}
