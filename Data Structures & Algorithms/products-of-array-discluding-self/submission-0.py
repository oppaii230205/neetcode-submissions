class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        c = 0

        for n in nums:
            if n == 0:
                c +=1 

        if c >= 2:
            return [0] * len(nums)

        total = 1

        for n in nums:
            if c == 1 and n == 0:
                continue
            total *= n

        arr = []

        for n in nums:
            if c == 1:
                if n != 0:
                    arr.append(0)
                else:
                    arr.append(total)
            else:
                arr.append(total // n)

        return arr