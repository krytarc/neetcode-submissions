class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        char[] chars = s.toCharArray();
        int score = 0, j = 0; //left;

        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            map.putIfAbsent(c, 0);
            map.merge(c, 1, Integer::sum);

            int maxFreq = Collections.max(map.values());
            while ((i - j + 1) - maxFreq > k) {
                map.merge(chars[j], -1, Integer::sum);
                j++;
            }

            score = Math.max(score, i - j + 1);
        }
        return score;
    }
}
