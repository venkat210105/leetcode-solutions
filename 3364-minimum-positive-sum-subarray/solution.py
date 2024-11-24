from typing import List

class Solution:
    def minimumSumSubarray(self, nums: List[int], l: int, r: int) -> int:
        def findminsum(length):
            nonlocal min_sum
            cur_sum = sum(nums[:length])
            if cur_sum > 0:
                min_sum = min(min_sum, cur_sum)
            for i in range(length, len(nums)):
                cur_sum += nums[i] - nums[i - length]
                if cur_sum > 0:
                    min_sum = min(min_sum, cur_sum)

        min_sum = float('inf')
        for length in range(l, r + 1):
            findminsum(length)
        
        return min_sum if min_sum != float('inf') else -1