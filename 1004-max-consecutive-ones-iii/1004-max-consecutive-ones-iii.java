class Solution {
    public int longestOnes(int[] nums, int k) {
        int one= 0;
        int zero= 0;
        int low = 0;
        int ans =0;
        for(int high=0;high<nums.length;high++)
        {
            if(nums[high]==0) zero++;
            else one++;
            while(zero>k)
            {
                if(nums[low]==0) zero--;
                one--;
                low++;
            }
            int length = high-low+1;
            ans = Math.max(ans,length);
        }
        return ans;
    }
}