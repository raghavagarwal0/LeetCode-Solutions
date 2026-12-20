class Solution {
    public int totalFruit(int[] fruits) {
        HashMap <Integer,Integer> h = new HashMap<>();
        int low =0;
        int ans =0;
        for(int high =0;high<fruits.length;high++)
        {
            h.put(fruits[high],h.getOrDefault(fruits[high],0)+1);
            while(h.size()>2)
            {
                h.put(fruits[low],h.get(fruits[low])-1);
                if(h.get(fruits[low])<1) h.remove(fruits[low]);
                low++;
            }
            int length = high-low+1;
            ans = Math.max(length,ans);
        }
        return ans;
    }
}