class Solution:
    def maxAdjacentDistance(self, nums: List[int]) -> int:
        m=0
        for i in range(len(nums)-1):
            if m<abs(nums[i]-(nums[i+1])):
                m=abs(nums[i]-(nums[i+1]))
        if m<abs(nums[0]-nums[-1]):
            m=abs(nums[0]-nums[-1])
        return m