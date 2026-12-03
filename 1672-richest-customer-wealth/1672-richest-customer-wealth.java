class Solution {
    public int maximumWealth(int[][] accounts) {
        int maxi=0;
        for(int[] fam: accounts)
        {
            int sum=0;
            for(int i: fam)
            {
                sum+=i;
            }
            maxi=Math.max(sum, maxi);
        }
        return maxi;
    }
}