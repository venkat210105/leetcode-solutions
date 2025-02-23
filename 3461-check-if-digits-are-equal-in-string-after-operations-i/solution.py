class Solution:
    def hasSameDigits(self, s: str) -> bool:
        k=list(map(int,s))
        if len(k)<2:
            return False
        while(len(k)>2):
            t=[]
            for i in range(len(k)-1):
                t.append((k[i]+k[i+1])%10)
            k=t
        return k[0]==k[1]