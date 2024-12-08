class Solution:
    def combinationSum(self, candidates: List[int], target: int) -> List[List[int]]:
        c=candidates
        t=target
        res=[]
        def fun(s,pres,cs):
            if cs==t:
                res.append(pres)
                return
            if cs>t:
                return
            for i in range(s,len(c)):
                cur=c[i]
                fun(i,pres+[cur],cs+cur)
        fun(0,[],0)
        return res