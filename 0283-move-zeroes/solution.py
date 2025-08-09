from typing import List

class Solution:
    def moveZeroes(self, nums: List[int]) -> None:
        i = 0
        j = 1
        n = len(nums)
        
        while i < n and j < n:
            # Move i forward until it points to zero
            while i < n and nums[i] != 0:
                i += 1
            # j always ahead of i
            j = max(j, i + 1)
            # Move j forward until it points to a non-zero
            while j < n and nums[j] == 0:
                j += 1
            
            # If valid positions, swap zero at i with non-zero at j
            if i < n and j < n and nums[i] == 0 and nums[j] != 0:
                nums[i], nums[j] = nums[j], nums[i]
                i += 1
                j += 1
            else:
                break
