class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int c=0;
        int gl=g.length;
        int sl=s.length;
        int i=0;
        int j=0;
        while(i<gl && j<sl)
        {
            if(g[i]<=s[j])
            {
                c++;
                i++;
                j++;
            }
            else{
                j++;
            }
        }
        return c;
    }
}