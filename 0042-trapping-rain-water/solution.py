class Solution:
    def trap(self, height: list[int]) -> int:
        s=0
        l=0
        lmax=0
        rmax=0
        r=len(height)-1
        while(l<r):
            lmax=max(height[l],lmax)
            rmax=max(height[r],rmax)
            if(height[l]>=height[r]):
                s+=rmax-height[r]
                r-=1
            elif(height[r]>height[l]):
                s+=lmax-height[l]
                l+=1
        return s