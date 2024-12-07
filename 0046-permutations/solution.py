class Solution:

    def helper(self,s,pres,res):
        if len(s)==0:
            res.append(list(map(int,pres)))
            return
        for i in range(len(s)):
            cur=s[i]
            news = s[0:i]+s[i+1:]
            self.helper(news,pres+[cur],res)

    def permute(self, nums: List[int]) -> List[List[int]]:
        res=[]
        self.helper(nums,[],res)
        return res