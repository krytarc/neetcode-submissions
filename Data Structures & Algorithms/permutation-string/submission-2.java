class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;

        Map<Character, Integer> map = new HashMap<>();
        for (char c: s1.toCharArray()) map.merge(c, 1, Integer::sum);

        int j = 0, len = s1.length();

        for (int i = 0; i < s2.length(); i++) {
            char c = s2.charAt(i);

            if (!map.containsKey(c)) {
                while(j < i) {
                    map.merge(s2.charAt(j), 1, Integer::sum);
                    j++;
                }
                j = i + 1;
                continue;
            }

            map.merge(c, -1, Integer::sum);

            if (i - j + 1 > len) {
                map.merge(s2.charAt(j), 1, Integer::sum);
                j++;
            }

            boolean check = map.values()
                                .stream()
                                .allMatch(v -> v == 0);
            if (check) return true;
        }
        
        return false;
    }
}
