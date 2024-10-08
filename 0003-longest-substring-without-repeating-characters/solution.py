class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        c=0
        ml=0
        left=0
        l=list(s)
        d=dict()
        for i in range(len(l)):
            if l[i] in d and d[l[i]]>=left:
                left=d[l[i]]+1
            d[l[i]]=i
            c=i-left+1
            ml=max(ml,c)
        return(ml)