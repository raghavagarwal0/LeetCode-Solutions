class Solution {
    public int maxProduct(int[] nums) {
        int max1 = nums[0];
        int min1 = nums[0];
        int max = nums[0];
        for(int i=1;i<nums.length;i++)
        {
            int temp =max1;
            max1 = Math.max(Math.max(nums[i]*temp,nums[i]*min1),nums[i]);
            min1 = Math.min(Math.min(nums[i]*temp,nums[i]*min1),nums[i]);
            max= Math.max(max,max1);
        }
        return max;
    }
}