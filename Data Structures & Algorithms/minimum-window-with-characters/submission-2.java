class Solution {
    public String minWindow(String s, String t) {
        if (t.length() > s.length()) return "";

        Map<Character, Integer> map = new HashMap<>();

        for (char c: t.toCharArray()) map.merge(c, 1, Integer::sum);

        int check = map.size(), left = 0;
        int bestSize = Integer.MAX_VALUE, start = -1;
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            map.merge(c, -1, Integer::sum);
            if (map.get(c) == 0) check--;

            while (check == 0) {
                if (i - left + 1 < bestSize) {
                    bestSize = i - left + 1;
                    start = left;
                }

                char charL = s.charAt(left);
                map.merge(charL, 1, Integer::sum);
                if (map.get(charL) == 1) check++;
                left++;
            }
        }

        if (bestSize == Integer.MAX_VALUE) return "";
        return s.substring(start, start + bestSize);
    }
}
