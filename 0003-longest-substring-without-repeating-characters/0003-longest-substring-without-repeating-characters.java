class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> h = new HashMap<>();
        int low =0;
        int ans =0;
        for(int high=0;high<s.length();high++)
        {
            char ch = s.charAt(high);
            h.put(ch,h.getOrDefault(ch,0)+1);
            while(h.get(ch)>1)
            {
                char ch1 = s.charAt(low);
                h.put(ch1,h.get(ch1)-1);
                if(h.get(ch1)<1) h.remove(ch1);
                low++;
            }
            int length = high-low+1;
            ans = Math.max(ans,length);
        }
        return ans;
    }
}