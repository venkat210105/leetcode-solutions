class Solution:
    def firstMissingPositive(self, nums: List[int]) -> int:
        set1=set(nums)
        l=list(set1)
        l.sort()
        if not l:
            return 1
        if 1 not in l:
            return 1
        else:
            for i in range(len(l)-1):
                if l[i]<=0:
                    continue
                if ((l[i]+1)!=l[i+1]):
                    return l[i]+1
        return l[-1]+1