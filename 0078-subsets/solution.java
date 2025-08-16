class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> l = new ArrayList<>();
        List<Integer> m = new ArrayList<>();
        fun(l,nums,0,m);
        return l;
    }
    void fun(List<List<Integer>> l,int nums[],int i,List<Integer> m)
    {
        if(i>=nums.length)
        {
            l.add(new ArrayList<>(m));
            return;
        }
        
        fun(l,nums,i+1,m);
        m.add(nums[i]);
        fun(l,nums,i+1,m);
        m.remove(m.size()-1);

    }
}