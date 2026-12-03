class Solution {
    public int countBinarySubstrings(String s) {
        int count=0;
        int left=0, right=0;
        int curr=0, prev=0;
        while(right<s.length())
        {
            while(right<s.length() && s.charAt(right)==s.charAt(left))
            {
                right++;
            }
            curr=right-left;
            count=count+Math.min(curr,prev);
            prev=curr;
            left=right;
        }
        return count;
    }
}