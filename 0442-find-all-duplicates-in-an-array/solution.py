class Solution(object):
    def findDuplicates(self, nums):
        """
        :type nums: List[int]
        :rtype: List[int]
        """
        l=[]
        nums.sort()
        for i in range(1,len(nums)):
            if(nums[i-1]==nums[i]):
                l.append(nums[i-1])
        return l