class Solution {
    private void swap(int [] nums , int i, int j)
    {
        int temp =nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public void rotate(int[] nums, int k) {
        k = k%nums.length;
        int low= 0;
        int high = nums.length-k-1;
        while(low<high)
        {
            swap(nums,low,high);
            low++;
            high--;
        }
        low= nums.length-k;
        high = nums.length-1;
        while(low<high)
        {
            swap(nums,low,high);
            low++;
            high--;
        }
        low=0;
        high= nums.length-1;
        while(low<high)
        {
            swap(nums,low,high);
            low++;
            high--;
        }

    }
}