class Solution {
    public String resultingString(String s) {
        int n = s.length();

        int i = -1;
        char[] arr = new char[n];

        for (char c : s.toCharArray()) {
            if (i > -1 && (Math.abs(c - arr[i]) == 1 || Math.abs(c - arr[i]) == 25)) {
                i--;
            } else {
                arr[++i] = c;
            }
        }

        return String.valueOf(arr, 0, i + 1);
    }
}
