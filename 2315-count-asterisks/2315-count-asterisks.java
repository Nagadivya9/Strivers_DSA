class Solution {
    public int countAsterisks(String s) {
        int count=0;
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch=='*')
            {
                count+=1;
            }
            if(ch=='|')
            {
                i++;
                while(i<s.length() && s.charAt(i)!='|')
                {
                    i++;
                }
            }
        }
        return count;
    }
}