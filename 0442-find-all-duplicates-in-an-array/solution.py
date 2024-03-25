class Solution(object):
    def findDuplicates(self, nums):
        """
        :type nums: List[int]
        :rtype: List[int]
        """
        l=[]
        nums.sort()
        for i in range(len(nums)):
            if len(nums)==1:
                return l
            elif(nums[i-1]==nums[i]):
                l.append(nums[i-1])
        return set(l)