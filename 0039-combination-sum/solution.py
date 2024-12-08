class Solution:
    def combinationSum(self, candidates: List[int], target: int) -> List[List[int]]:
        c=candidates
        res=[]
        def fun(c,s,pres,target):
            if sum(pres)==target:
                res.append(pres)
                return
            if sum(pres)>target:
                return
            for i in range(s,len(c)):
                cur=c[i]
                fun(c,i,pres+[cur],target)
        fun(c,0,[],target)
        return res