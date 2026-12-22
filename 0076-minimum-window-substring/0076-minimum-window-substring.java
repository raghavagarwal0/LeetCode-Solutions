class Solution {
    private Boolean flag(int [] arr, int [] jrr)
    {
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>jrr[i]) return false;
        }
        return true;
    }
    public String minWindow(String s, String t) {
        int [] need = new int[258];
        int [] have = new int[258];
        int start =0;
        int end =Integer.MAX_VALUE;
        int low =0;
        for(int i=0;i<t.length();i++)
        {
            need[t.charAt(i)]++;
        }
        for(int high =0; high<s.length(); high++)
        {
            have[s.charAt(high)]++;
            while(flag(need,have))
            {
                int length = high-low+1;
                if(length<end)
                {
                    start =low;
                }
                end = Math.min(length,end);
                have[s.charAt(low)]--;
                low++;
            }
        }
        if(end == Integer.MAX_VALUE) return "";
        return s.substring(start,start+end);
    }
}