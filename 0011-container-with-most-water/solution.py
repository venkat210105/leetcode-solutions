class Solution(object):
    def maxArea(self, height):
        """
        :type height: List[int]
        :rtype: int
        """
        max_area = 0
        f = 0
        b = len(height) - 1

        while f < b:
            max_area = max(max_area, min(height[f], height[b]) * (b - f))
            if height[f] < height[b]:
                f += 1
            else:
                b -= 1

        return max_area
