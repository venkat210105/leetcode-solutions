class Solution:
    def subsets(self, nums: List[int]) -> List[List[int]]:
        l=[]
        n=len(nums)
        for i in range(2**n):
            s=[]
            for j in range(n):
                if (i>>j)&1!=0:
                    s.append(nums[j])
            l.append(s)
        return l