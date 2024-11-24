class Solution:
    def shiftDistance(self, s: str, t: str, nextCost: List[int], previousCost: List[int]) -> int:
        tc=0
        for i in range(len(s)):
            if s[i]==t[i]:
                continue
            s_i=ord(s[i])-ord('a')
            t_i=ord(t[i])-ord('a')
            fc=0
            bc=0
            if(s[i]<t[i]):
                f=(t_i-s_i)
                b=(s_i-t_i+26)
            else:
                f=(t_i-s_i+26)
                b=s_i-t_i
            for j in range(f):
                fc+=nextCost[(s_i+j)%26]
            for j in range(b):
                bc+=previousCost[(s_i-j)%26]
            tc+=min(fc,bc)
        return tc