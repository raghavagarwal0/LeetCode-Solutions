class Solution {
    public int characterReplacement(String s, int k) {
        int low = 0;
        HashMap<Character, Integer> h = new HashMap<>();
        int ans = 0;
        int maxFreq = 0; // 1. max frequency track karne ke liye

        for (int high = 0; high < s.length(); high++) {
            char ch = s.charAt(high);
            h.put(ch, h.getOrDefault(ch, 0) + 1);
            maxFreq = Math.max(maxFreq, h.get(ch)); // 2. maxFreq update karo

            // 3. Window length - maxFreq = replacements needed
            while ((high - low + 1) - maxFreq > k) {
                char ch1 = s.charAt(low);
                h.put(ch1, h.get(ch1) - 1);
                if (h.get(ch1) == 0) {
                    h.remove(ch1);
                }
                low++;
            }
            int length = high - low + 1;
            ans = Math.max(ans, length);
        }
        return ans;
    }
}