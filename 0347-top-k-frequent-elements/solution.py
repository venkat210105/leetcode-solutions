class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        d=dict()
        l=[]
        for i in nums:
            if i not in d:
                d[i]=1
            else:
                d[i]+=1
        dd = dict(sorted(d.items(), key=lambda item: item[1], reverse=True))
        l = list(dd.keys())[:k]


        return l