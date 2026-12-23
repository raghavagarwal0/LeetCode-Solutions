class Solution {
    private Boolean flag (int [] need, int [] have)
    {
        for(int i=0;i<need.length;i++)
        {
            if(need[i]>have[i]) return false;
        }
        return true;
    } 
    public boolean checkInclusion(String s1, String s2) {
        int [] need = new int[258];
        int [] have = new int[258];
        int low=0;
        Boolean flag = false;
        for(int i=0;i<s1.length();i++) need[s1.charAt(i)]++;
        for(int high =0;high<s2.length();high++)
        {
            have[s2.charAt(high)]++;
            while(high-low+1>s1.length())
            {
                have[s2.charAt(low)]--;
                low++;
            }
            if(flag(need,have)) return true;
        }
        return false;

    }
}