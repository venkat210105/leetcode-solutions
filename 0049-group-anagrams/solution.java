class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, ArrayList<String>> map = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            char[] c = strs[i].toCharArray();   // fix
            Arrays.sort(c);
            String key = new String(c);         // fix

            map.putIfAbsent(key, new ArrayList<>()); 
            map.get(key).add(strs[i]);          // fix
        }

        return new ArrayList<>(map.values());
    }
}
