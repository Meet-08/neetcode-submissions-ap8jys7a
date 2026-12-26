class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> freq = new HashMap<>();

        int j = 0;
        int maxFreq = 0;
        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) {
            freq.merge(s.charAt(i), 1, Integer::sum);
            maxFreq = Math.max(maxFreq, freq.get(s.charAt(i)));

            while ((i - j + 1) - maxFreq > k) {
                freq.put(s.charAt(j), freq.get(s.charAt(j)) - 1);
                j++;
            }

            maxLen = Math.max(maxLen, (i - j + 1));
        }

        return maxLen;
    }
}
