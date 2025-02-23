class Solution:
    def maxSubArray(self, l: List[int]) -> int:
        n=len(l)
        mc=float('-inf')
        c=0
        for i in range(n):
            c+=l[i]
            mc=max(mc,c)
            if c<0:
                c=0
        return mc