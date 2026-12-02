class Solution {
    public boolean isOneBitCharacter(int[] bits) {
        int currIndex=0;
        int arrayLength=bits.length;
        while(currIndex<arrayLength-1)
        {
            currIndex+=bits[currIndex]+1;
        }
        return currIndex==arrayLength-1;
    }
}