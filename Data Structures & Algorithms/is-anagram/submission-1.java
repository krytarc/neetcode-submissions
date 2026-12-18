class Solution {
    public boolean isAnagram(String s, String t) {
        char[] charsS = s.toCharArray();
        Arrays.sort(charsS);
        String sortedS = new String(charsS);

        char[] charsT = t.toCharArray();
        Arrays.sort(charsT);
        String sortedT = new String(charsT);

        return sortedS.equals(sortedT);
    }
}
