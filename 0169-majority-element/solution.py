class Solution:
    def majorityElement(self, nums: List[int]) -> int:
        ele=nums[0]
        c=0
        for i in range(1,len(nums)):
            if nums[i-1]==ele:
                c+=1
            else:
                c-=1
            if c==0:
                ele=nums[i]
        return ele