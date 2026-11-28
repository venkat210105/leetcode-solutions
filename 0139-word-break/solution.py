class Solution:
    def wordBreak(self, s: str, wordDict: list[str]) -> bool:
        dp = [-1] * (len(s) + 1)
        i=0
        
            
        def check(i):
            if(i==len(s)):
                    return True
            if(dp[i]!=-1):
                    return dp[i]
            for word in wordDict:
                if(s.startswith(word, i)):
                    if(check(i+len(word))):
                        dp[i]=True
                        return True
            dp[i]=False
            return dp[i]
        return check(0)