class Solution {
    public int maxDepth(String s) {
        char ch[] = s.toCharArray();
        int c=0,mc=0;
        for(char c1:ch)
        {
            if(c1=='(')
            {
                c++;
            }
            if(c1==')')
            {
                c--;
            }
            mc=Math.max(c,mc);
        }
        mc=Math.max(c,mc);
        return mc;
    }
}