class Solution {

    public String encode(List<String> strs) {
        StringBuilder builder = new StringBuilder();
        for (String str: strs) {
            String lengthField = String.valueOf(str.length());
            int stringInputLength = lengthField.length();
            if (stringInputLength > 8) continue;
            builder.append("0".repeat(8 - stringInputLength));
            builder.append(lengthField + str);
        }

        return builder.toString();
    }

    public List<String> decode(String str) {
        int ptr = 0;
        List<String> answer = new ArrayList<>();

        while (true) {
            if (ptr >= str.length()) break;

            int strLength = Integer.parseInt(str.substring(ptr, ptr + 8));
            ptr += 8;

            String decrypted = str.substring(ptr, ptr + strLength);
            ptr += strLength;

            answer.add(decrypted);
        }

        return answer;
    }
}
