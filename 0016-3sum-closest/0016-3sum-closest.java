class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int ans =0;
        int n =nums.length;
        Arrays.sort(nums);
        int max_dif= 99999999;
        for(int i=0;i<n-2;i++)
        {
            int low=i+1;
            int high = n-1;
            int tar = target;
            tar +=(-1*nums[i]);
            while(low<high)
            {
                int s = nums[low]+nums[high];
                int sum = nums[i]+nums[low]+nums[high];
                int diff = Math.abs(s-tar);
                if(diff<max_dif)
                {
                    ans = sum;
                    max_dif= diff;
                }
                if(sum==target)
                {
                    return sum;
                }
                else if(sum>target) high--;
                else low++;
            }
        }
        return ans;
    }
}