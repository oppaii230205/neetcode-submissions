class Solution:
    def maxArea(self, height: list[int]) -> int:
        l, r = 0, len(height) - 1

        res = 0
        cur = 0

        while l < r:
            cur = (r - l) * min(height[r], height[l])
            res = max(res, cur)

            if height[l] < height[r]:
                l += 1
            else:
                r -= 1

        return res