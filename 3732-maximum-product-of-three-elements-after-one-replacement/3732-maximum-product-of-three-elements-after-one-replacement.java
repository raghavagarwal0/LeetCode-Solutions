class Solution {
    public long maxProduct(int[] nums) {
        int max =Math.abs(nums[0]);
        int max1 = Integer.MIN_VALUE;
        for(int i=1;i<nums.length;i++)
        {
            int digit = Math.abs(nums[i]);
            if(digit>=max)
            {
                max1 = max;
                max = digit;
            }
            else if(digit>max1)
            {
                max1 = digit;
            }
        }
        return (long) max * max1 * 100000;
    }
}