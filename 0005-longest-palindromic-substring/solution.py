class Solution:
    def longestPalindrome(self, s: str) -> str:
        if len(s)==1:
            return s
        k=s[0]
        def check(s,l,r):
            nonlocal k
            c=''
            while l>=0 and r<len(s) and s[l]==s[r]:
                c=s[l:r+1]
                if len(k)<len(c):
                    k=c
                l=l-1
                r=r+1
        for i in range(0,len(s)):
                check(s,i-1,i+1)
                check(s,i,i+1)
        return k  