class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        left, right=0,0
        last_seen={}
        max_len=0

        for right, char in enumerate(s):
            if(char in last_seen and last_seen[char]>=left):
                left=last_seen[char]+1
            last_seen[char]=right
            right+=1
            max_len = max(max_len, right-left)
        return max_len