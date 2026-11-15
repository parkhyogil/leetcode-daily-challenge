class Solution {
    public int numOfSubarrays(int[] arr) {
        int[] f = new int[2];
        f[0]++;

        int sum = 0;
        long result = 0;

        for (int x : arr) {
            sum += x;

            result += sum % 2 == 0 ? f[1] : f[0];

            f[sum % 2]++;
        }

        return (int) (result % 1000000007);
    }
}
