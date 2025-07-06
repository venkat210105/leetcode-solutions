class Solution {
    public int firstUniqChar(String s) {
        int[] freq = new int[26];

        // First pass: count frequencies
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Second pass: find first unique
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i) - 'a'] == 1)
                return i;
        }

        return -1;
    }
}
