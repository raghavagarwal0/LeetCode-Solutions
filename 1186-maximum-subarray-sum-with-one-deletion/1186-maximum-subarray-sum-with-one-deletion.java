class Solution {
    public int maximumSum(int[] nums) {
        int onedel = Integer.MIN_VALUE/2;
        int nodel = nums[0];
        int sum  = nums[0];
        for(int i=1;i<nums.length;i++)
        {
            int prevno = nodel;
            nodel = Math.max(nodel+nums[i],nums[i]);
            onedel = Math.max(onedel+nums[i],prevno);
            sum = Math.max(Math.max(nodel,onedel),sum);
        }
        return sum;
    }
}