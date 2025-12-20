class Solution {
    public int longestOnes(int[] nums, int k) {
        int i = 0;
        int j = 0;
        int z = 0;
        int ml = 0;
        int l = 0;

        while (j < nums.length) {

            if (nums[j] == 0) {
                z++;
            }

            if (z <= k) {
                l = j - i + 1;
            } else {
                if (nums[i] == 0) {
                    z--;
                }
                i++;
            }

            ml = Math.max(l, ml);
            j++;
        }

        return ml;
    }
}
