class Solution {
    public int mySqrt(int x) {
        if (x == 0) {
            return 0;
        }
        
        int left = 1;
        int right = x;
        int result = 0;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            // To avoid integer overflow, compare mid with x/mid instead of mid*mid with x
            if (mid <= x / mid) {
                left = mid + 1;
                result = mid; // Update result when mid <= x/mid
            } else {
                right = mid - 1;
            }
        }
        
        return result;
    }
}
