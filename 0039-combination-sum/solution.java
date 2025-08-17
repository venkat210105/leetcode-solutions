class Solution {
    public List<List<Integer>> combinationSum(int[] a, int t) {
        List<List<Integer>> l = new ArrayList<>();
        List<Integer> k = new ArrayList<>();
        return fun(l,k,a,t,0);
    }
    List<List<Integer>> fun(List<List<Integer>> l,List<Integer> k,int[] a,int t,int i)
    {
        if(i<a.length)
        {
            if(t==0)
        {
            l.add(new ArrayList<>(k));
            return l;
        }
        if(t>0)
        {
            k.add(a[i]);
            fun(l,k,a,t-a[i],i);
            k.remove(k.size()-1);
        }
        fun(l,k,a,t,i+1);
        }
        return l;
    }
}