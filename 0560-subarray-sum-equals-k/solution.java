class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int p=0;
        int c=0;
        for(int i=0;i<nums.length;i++)
        {
            p+=nums[i];
            int r=p-k;
            c += map.getOrDefault(r, 0);
            map.put(p, map.getOrDefault(p, 0) + 1);
        }
        return c;
    }
}