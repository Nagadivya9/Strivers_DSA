class Solution {
    public int countBinarySubstrings(String s) {
        Stack<Integer> st0=new Stack<>();
        Stack<Integer> st1=new Stack<>();
        int count=0;
        
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch=='0')
            {
                st0.clear(); // reset st0 for this fresh group of 0s
                while(i<s.length() && s.charAt(i)=='0')
                {
                    st0.push(0);
                    if(!st1.isEmpty()) // match against previous group of 1s
                    {
                        st1.pop();
                        count+=1;
                    }
                    i++;
                }
                i--;
            }
            if(ch=='1')
            {
                st1.clear(); // reset st1 for this fresh group of 1s
                while(i<s.length() && s.charAt(i)=='1')
                {
                    st1.push(1);
                    if(!st0.isEmpty()) // match against previous group of 0s
                    {
                        st0.pop();
                        count+=1;
                    }
                    i++;
                }
                i--;
            }
        }
        return count;
    }
}
