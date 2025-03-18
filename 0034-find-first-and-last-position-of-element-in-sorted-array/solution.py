class Solution:
    def searchRange(self, nums: List[int], target: int) -> List[int]:
        f=0
        l=[]
        c=0
        for i in range(len(nums)):
            if nums[i]==target:
                c+=1
            if f==0 and nums[i]==target:
                l.append(i)
                f=1
            if f==1 and nums[i]!=target:
                l.append(i-1)
                break
        if nums and nums[-1]==target and len(l)==1:
            l.append(len(nums)-1)
        if len(l)==0:
            l=[-1,-1]
        if len(l)==1 and c==1:
            l.append(l[0])
        return l