from typing import List

class Solution:
    def check(self, nums: List[int]) -> bool:
        n = len(nums)
        drop_index = -1
        
        for i in range(n):
            if nums[i] > nums[(i + 1) % n]:
                if drop_index != -1:
                    return False
                drop_index = (i + 1) % n
        
        if drop_index == -1:
            c = 0
        else:
            c = drop_index
        
        l = []
        s = n
        while n > 0:
            l.append(nums[c])
            c = (c + 1) % s
            n -= 1
        
        print(l)
        
        for i in range(s - 1):
            if l[i] > l[i + 1]:
                return False
        return True
