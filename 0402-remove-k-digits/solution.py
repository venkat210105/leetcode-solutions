class Solution:
    def removeKdigits(self, num: str, k: int) -> str:
        s=""
        if k==1 and len(num)==1:
            return str(0)
        for i in range(len(num)):
            while len(s)!=0 and s[-1]>num[i]:
                s=s[:-1]
                k-=1
                if k==0:
                    return str(0) if (s+num[i:]).lstrip("0")=="" else (s+num[i:]).lstrip("0")
            s+=num[i]
        if k!=0:
            s=s[:len(s)-k]
        return str(0) if s.lstrip("0")=="" else s.lstrip("0")