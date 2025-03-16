class Solution:
    def maxSum(self, nums: List[int]) -> int:
        s=set()
        for i in nums:
            if i not in s and i>0:
                s.add(i)
        if sum(s)==0:
            s.add(max(nums))
        return (sum(s))