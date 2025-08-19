class Solution {
    public String longestCommonPrefix(String[] a) {
        int n=Integer.MAX_VALUE;
        int f=0;
        StringBuffer s = new StringBuffer();
        if(a.length==1)
        {
            return a[0];
        }
        for(int i=0;i<a.length;i++)
        {
            if(a[i].length()<n)
            {
                n=a[i].length();
            }
        }
        for(int j=0;j<n;j++)
        {
            f=0;
            for(int i=0;i<a.length-1;i++)
            {
                if(a[i].charAt(j)==(a[i+1].charAt(j)))
                {
                    f++;
                }
                else{
                    f=0;
                    break;
                }
                if(f==a.length-1)
                {
                    s.append(a[i].charAt(j));
                }
            }
            
            if(f==0)
            break;
        }
        return s.toString();
    }
}