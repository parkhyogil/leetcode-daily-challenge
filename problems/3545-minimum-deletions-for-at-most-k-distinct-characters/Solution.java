class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];   
        int count = 0;     

        for (char c : s.toCharArray()) {
            if (freq[c - 'a'] == 0) {
                count++;
            }
            freq[c - 'a']++;
        }

        if (count <= k) {
            return 0;
        }

        Arrays.sort(freq);
        int result = 0;

        for (int i = 0; i < count - k; i++) {
            result += freq[26 - count + i];
        }

        return result;
    }
}
