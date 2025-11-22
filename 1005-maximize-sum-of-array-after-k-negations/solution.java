class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        
        int minAbs = Integer.MAX_VALUE;
        int sum = 0;
        
        // Step 1: Flip negatives
        for (int i = 0; i < nums.length; i++) {
            // Track smallest absolute value
            minAbs = Math.min(minAbs, Math.abs(nums[i]));

            if (nums[i] < 0 && k > 0) {
                nums[i] = -nums[i];
                k--;
            }

            // Track again after flip
            minAbs = Math.min(minAbs, Math.abs(nums[i]));
        }

        // Step 2: If k is odd, subtract 2*minAbs once
        // (equivalent to flipping the smallest absolute value)
        for (int num : nums) sum += num;
        
        if ((k & 1) == 1) {
            sum -= 2 * minAbs;
        }

        return sum;
    }
}
