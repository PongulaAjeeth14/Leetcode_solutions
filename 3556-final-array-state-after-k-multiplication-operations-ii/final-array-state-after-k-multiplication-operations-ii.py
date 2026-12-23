class Solution:
    def getFinalState(self, nums: List[int], k: int, multiplier: int) -> List[int]:
        import heapq
        mod = 10**9 + 7
        if multiplier == 1:
            return nums
        heap = [(v, i) for i, v in enumerate(nums)]
        heapq.heapify(heap)
        maximum = max(nums)
        while k > 0 and heap[0][0] * multiplier <= maximum:
            value, i = heapq.heappop(heap)
            heapq.heappush(heap, (value * multiplier, i))
            k -= 1
        q, r = divmod(k, len(nums))
        factor = pow(multiplier, q, mod)
        for rank in range(len(nums)):
            value, i = heapq.heappop(heap)
            nums[i] = value % mod * factor % mod
            if rank < r:
                nums[i] = nums[i] * multiplier % mod
        return nums