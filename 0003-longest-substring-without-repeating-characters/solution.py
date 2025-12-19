class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        ss=set()
        i=0
        j=0
        l=0
        #if s==" " or len(s)==1:
            #return 1
        while(j<len(s) and i<=j):
            if s[j] not in ss:
                ss.add(s[j])
                j+=1
            else:
                l=max(j-i,l)
                ss.clear()
                i+=1
                j=i
            l=max(j-i,l)
        return l
