class Solution:
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        for i in range(len(nums)):
            diff = target - nums[i]
            if(diff in nums):
                for j in range(len(nums)):
                    if(i!=j and diff==nums[j]):
                        return [i,j]
        return [-1,-1]