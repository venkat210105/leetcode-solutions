class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> k = new ArrayList<>();
        fun(k,0,0,n*2,"");
        return k;
    }
    void fun(List<String> k,int l,int r,int n,String s)
    {
        if(l==n/2 && r==n/2)
        {
            k.add(s);
        }
        if(l<n/2)
        {
            fun(k,l+1,r,n,s+"(");
        }
        if(r<n/2 && r<l)
        {
            fun(k,l,r+1,n,s+")");

        }
    }
}