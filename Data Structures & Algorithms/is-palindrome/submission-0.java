class Solution {
    public boolean isPalindrome(String s) {
        int pPtr = 0, sPtr = s.length() - 1;
        while (pPtr < sPtr) {
            while (pPtr < sPtr && !Character.isLetterOrDigit(s.charAt(pPtr))) {
                pPtr++;
            }
            while (pPtr < sPtr && !Character.isLetterOrDigit(s.charAt(sPtr))) {
                sPtr--;
            }
            if (Character.toLowerCase(s.charAt(pPtr)) !=                    Character.toLowerCase(s.charAt(sPtr))) return false;
            pPtr++;
            sPtr--;
        }
        return true;
    }
}
