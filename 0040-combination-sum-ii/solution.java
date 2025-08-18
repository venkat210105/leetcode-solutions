class Solution {
    public List<List<Integer>> combinationSum2(int[] a, int t) {
        List<List<Integer>> l = new ArrayList<>();
        Arrays.sort(a);
        
        List<Integer> k = new ArrayList<>();
        fun(l,k,a,t,0);
        return l;
    }
    void fun(List<List<Integer>> l,List<Integer> k , int[] a,int t,int i)
    {

        if(t==0)
        {
            l.add(new ArrayList<>(k));
            return ;
        }

        if(i==a.length)
        return;
        
        for(int ii=i;ii<a.length;ii++)
        {
            if (ii > i && a[ii] == a[ii-1]) continue;
            if (t - a[ii] < 0) break;
            k.add(a[ii]);
        fun(l,k,a,t-a[ii],ii+1);
        k.remove(k.size() - 1);
        
        }
        
        
    }
}