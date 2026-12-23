class Solution {
    private Boolean flag(int [] need, int [] have)
    {
        for(int i=0;i<have.length;i++)
        {
            if(need[i]>have[i])
            {
                return false;
            }
        }
        return true;
    } 
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        int low=0;
        int [] need = new int[258];
        int [] have = new int [258];
        for(int i=0;i<p.length();i++)
        {
            need[p.charAt(i)]++;
        }
        for(int high =0;high<s.length();high++)
        {
            have[s.charAt(high)]++;
            while(flag(need,have))
            {
                if(high-low+1==p.length()) ans.add(low);
                have[s.charAt(low)]--;
                low++;
            }
        }
        return ans;
    }
}