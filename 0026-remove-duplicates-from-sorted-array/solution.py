class Solution:
    def removeDuplicates(self, nums: List[int]) -> int:
        w=1
        for i in range(len(nums)-1):
            if nums[i]!=nums[i+1]:
                nums[w]=nums[i+1]
                w+=1
        print(nums)
        l=len(nums)
        while(l>w):
            nums.pop()
            l-=1
        