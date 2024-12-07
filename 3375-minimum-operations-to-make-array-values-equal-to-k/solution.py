from typing import List

class Solution:
    def minOperations(self, nums: List[int], k: int) -> int:
        s=set(nums)
        l=list(s)
        l.sort()
        if min(l)<k:
            return -1
        else:
            if min(l)==k:
                return len(l)-1
            else:
                return len(l)
