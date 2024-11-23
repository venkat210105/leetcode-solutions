class Solution:
    def canAliceWin(self, n: int) -> bool:
        if n==10:
            return True
        c=1
        n=n-10
        f=9
        while(n>=0):
            n-=f
            f-=1
            c+=1
        if c&1==0:
            return True
        else:
            return False