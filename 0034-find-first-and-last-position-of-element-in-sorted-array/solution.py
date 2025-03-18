class Solution:
    def searchRange(self, nums: List[int], target: int) -> List[int]:
        l=[]
        i=0
        j=len(nums)-1
        fc=bc=0
        while(j>0 or i<len(nums)):
            if nums[i]==target and fc==0:
                l.append(i)
                fc=1
            i+=1
            if nums[j]==target and bc==0:
                l.append(j)
                bc=1
            j-=1
            if j<0:
                j=0
            if i>len(nums):
                i=len(nums)-1
        if len(l)==0:
            l=[-1,-1]
        return sorted(l)