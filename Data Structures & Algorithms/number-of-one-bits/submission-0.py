class Solution:
    def updateBits(self, arr: List, n: int):
        for i in range(32):
            if ((n >> i) & 1) == 1:
                arr[i] = 1

    def hammingWeight(self, n: int) -> int:
        arr = [0] * 32

        self.updateBits(arr, n)

        res = 0
        for n in arr:
            if n == 1:
                res += 1

        return res
