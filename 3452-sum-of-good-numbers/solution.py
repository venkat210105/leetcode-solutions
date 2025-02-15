from typing import List

class Solution:
    def sumOfGoodNumbers(self, nums: List[int], k: int) -> int:
        n = len(nums)
        total = 0
        
        for i in range(n):
            le = True 
            re = True  
            
            if i - k >= 0 and nums[i] <= nums[i - k]:
                le = False
            if i + k < n and nums[i] <= nums[i + k]:
                re = False
            
            if le and re:
                total += nums[i]
                print(nums[i])  
        
        return total
