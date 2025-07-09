class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> d = new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            int c=target-nums[i];
            if(d.containsKey(c))
            return new int[]{d.get(c),i};
            d.put(nums[i],i);
        }
        return new int[]{-1, -1};
    }
     
}