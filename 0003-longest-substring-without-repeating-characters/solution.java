class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        int i = 0, max = 0;

        for (int j = 0; j < s.length(); j++) {
            char c = s.charAt(j);

            if (map.containsKey(c) && map.get(c) >= i) {
                i = map.get(c) + 1;
            }

            map.put(c, j);
            max = Math.max(max, j - i + 1);
        }

        return max;
    }
}
