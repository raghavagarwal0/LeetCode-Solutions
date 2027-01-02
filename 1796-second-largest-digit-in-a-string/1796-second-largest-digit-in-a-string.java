class Solution {
    public int secondHighest(String s) {
        int ans =-1;
        int max = -1;
        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            if(ch>='0' && ch<='9')
            {
                int digit = ch-'0';
                if(digit>max)
                {
                    ans = max;
                    max = digit;
                }
                else if(ans<digit && digit<max) ans = digit;
                else continue;
            }
        }
        return ans;

    }
}