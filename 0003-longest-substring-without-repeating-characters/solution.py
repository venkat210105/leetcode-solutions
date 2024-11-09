class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        d=dict()
        ml=0
        st=0
        for i in range(len(s)):
            if s[i] in d and d[s[i]]>=st:
                st=d[s[i]]+1
            d[s[i]]=i
            ml=max(ml,i-st+1)
        return ml