class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int ans = nums[0];
        int min = nums[0];
        int max = nums[0];
        for(int i=1;i<nums.length;i++)
        {
            int prevmin  = min;
            int prevmax = max;
            min = Math.min(Math.min(min+nums[i],prevmax+nums[i]),nums[i]);
            max = Math.max(Math.max(prevmin+nums[i],max+nums[i]),nums[i]);
            ans = Math.max(Math.max(Math.abs(min),Math.abs(max)),Math.abs(ans));
        }
        return Math.abs(ans);
    }
}