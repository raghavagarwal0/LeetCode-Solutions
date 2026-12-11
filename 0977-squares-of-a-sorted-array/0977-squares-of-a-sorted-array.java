class Solution {
    public int[] sortedSquares(int[] nums) {
        int low = 0;
        int high = nums.length-1;
        int [] ans = new int [high+1];
        int i=high;
        while(low<=high)
        {
            int p1 = nums[low]*nums[low];
            int p2 = nums[high]*nums[high];
            if(p1>p2)
            {
                low++;
                ans[i--] = p1;
            }
            else
            {
                high--;
                ans[i--] = p2;
            }
        }
        return ans;
    }
}