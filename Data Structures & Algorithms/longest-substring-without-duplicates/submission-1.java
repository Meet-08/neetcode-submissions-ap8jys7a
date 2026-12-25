class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();

        int j = 0;
        int res = 0;

        for (int i = 0; i < s.length(); i++) {
            while (set.contains(s.charAt(i))) {
                set.remove(s.charAt(j));
                j++;
            }

            res = Math.max(res, i - j + 1);
            set.add(s.charAt(i));
        }

        return res;
    }
}
