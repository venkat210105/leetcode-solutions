class Solution:
    def threeSumClosest(self, nums: List[int], target: int) -> int:
        nums.sort()
        k=float('inf')
        for i in range(len(nums)-2):
            if i>0 and nums[i]==nums[i-1]:
                    continue
            l=i+1
            r=len(nums)-1
            while(l<r):
                c=nums[l]+nums[i]+nums[r]
                if abs(target - c) < abs(target - k):
                    k=c
                if nums[l]+nums[r]+nums[i]==target:  
                    return c
                elif nums[l]+nums[r]+nums[i]>target:
                    c=nums[l]+nums[i]+nums[r]
                    r-=1
                else:
                    c=nums[l]+nums[i]+nums[r]
                    l+=1
        return k