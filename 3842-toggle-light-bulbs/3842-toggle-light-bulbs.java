class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> h = new HashSet<>();
        
        for(int i: bulbs)
        {
            if(h.contains(i)) h.remove(i);
            else h.add(i);
        }
        List<Integer> ans = new ArrayList<>(h);
        Collections.sort(ans);
        return ans;

    }
}