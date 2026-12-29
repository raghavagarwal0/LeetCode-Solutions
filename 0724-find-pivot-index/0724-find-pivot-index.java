class Solution {
    public int pivotIndex(int[] nums) {
        int n= nums.length;
        int pref =0;
        int sum =0;
        for(int i=0;i<n;i++) sum+=nums[i];
        for(int i=0;i<n;i++)
        {
            
            int suff = sum - nums[i] - pref;
            if(pref==suff) return i;
            pref += nums[i];
        }
        return -1;
    }
}
