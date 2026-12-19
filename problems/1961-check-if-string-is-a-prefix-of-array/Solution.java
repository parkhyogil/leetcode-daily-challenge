class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();

        int i = 0;

        for (String word : words) {
            if (i == n) {
                return true;
            }

            for (char c : word.toCharArray()) {
                if (i == n || s.charAt(i) != c) {
                    return false;
                }
                i++;
            }
        }

        return i == n;
    }
}
