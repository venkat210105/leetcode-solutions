class Solution:
    def hammingDistance(self, x: int, y: int) -> int:
        s=x^y
        c=0
        while s:
            s=s&(s-1)
            c+=1
        return c
