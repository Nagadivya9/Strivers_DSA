class Solution {
    public int minChanges(int n, int k) {
        
        if ((n & k) != k) {
            return -1;
        }
        
        int differentBits = n ^ k;
        return Integer.bitCount(differentBits);
    }
}