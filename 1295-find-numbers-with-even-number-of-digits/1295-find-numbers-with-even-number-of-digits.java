class Solution {
    public int findNumbers(int[] nums) {
        int count=0;
        for(int i: nums)
        {
            if(numOfDigits(i)%2==0)
            {
                count+=1;
            }
        }
        return count;
    }

    public int numOfDigits(int num)
    {
        int count=0;
        while(num>0)
        {
            count+=1;
            num/=10;
        }
        return count;
    }
}