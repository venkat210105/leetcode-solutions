class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i=0;
        int j=0;
        int n=s.length();
        HashMap<Character,Integer> map = new HashMap<>();
        int l=0;
        while(i<=j && j<n)
        {
            char c = s.charAt(j);
            
            if(map.containsKey(c))
            {
                i = Math.max(i, map.get(c) + 1);
                map.put(c,j);
            }
            else
            map.put(c,j);
            l=Math.max(l,j-i+1);
            j++;
        }
        return l;
    }
}