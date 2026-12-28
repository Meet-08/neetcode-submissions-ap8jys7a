class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length())
            return "";

        Map<Character, Integer> need = new HashMap<>();

        for (char c : t.toCharArray()) {
            need.merge(c, 1, Integer::sum);
        }

        Map<Character, Integer> window = new HashMap<>();
        int required = need.size();
        int formed = 0;
        int bestLen = Integer.MAX_VALUE;
        int bestStart = 0;
        int j = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            window.merge(c, 1, Integer::sum);

            if (need.containsKey(c) && need.get(c).equals(window.get(c)))
                formed++;

            while (formed == required) {
                if (i - j + 1 < bestLen) {
                    bestLen = i - j + 1;
                    bestStart = j;
                }

                char left = s.charAt(j);
                window.put(left, window.get(left) - 1);

                if (need.containsKey(left) && window.get(left) < need.get(left)) {
                    formed--;
                }

                j++;
            }
        }

        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
    }
}
