class Solution {
    public int minimumBuckets(String hamsters) {
        int result = 0;

        char[] arr = hamsters.toCharArray();
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            if (arr[i] != 'H' || (i > 0 && arr[i - 1] == 'f')) {
                continue;
            }

            if ((i == 0 || arr[i - 1] == 'H') && (i == n - 1 || arr[i + 1] == 'H')) {
                return -1;
            }

            if (i < n - 1 && arr[i + 1] == '.') {
                arr[i + 1] = 'f';
            }
            result++;
        }

        return result;
    }
}
