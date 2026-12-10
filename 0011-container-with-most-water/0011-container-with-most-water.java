class Solution {
    public int maxArea(int[] height) {
        int low =0;
        int high = height.length-1;
        int ans =0;
        while(low<high)
        {
            int area = Math.min(height[low],height[high])*(high-low);
            
            if(height[low]<height[high])
            {
                low++;
            }
            else 
            {
                high--;
            }
            ans = Math.max(area,ans);
            
        }
        return ans;
    }
}