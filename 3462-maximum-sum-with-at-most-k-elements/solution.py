from heapq import heappush, heappop
from typing import List

class Solution:
    def maxSum(self, grid: List[List[int]], limits: List[int], k: int) -> int:
        l1 = []
        
        for i in range(len(grid)):
            grid[i].sort(reverse=True)
            for j in range(min(limits[i], len(grid[i]))):
                heappush(l1, -grid[i][j])
        
        s = 0
        while k > 0 and l1:
            s += -heappop(l1)
            k -= 1
        
        return s
