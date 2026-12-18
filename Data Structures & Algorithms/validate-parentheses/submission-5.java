class Solution {
    public boolean isValid(String s) {
        ArrayDeque<String> stack = new ArrayDeque<>();

        for (char sign: s.toCharArray()) {
            if (sign == '[') {
                stack.push("[");
                continue;
            } 
            if (sign == '(') {
                stack.push("(");
                continue;
            } 
            if (sign == '{') {
                stack.push("{");
                continue;
            } 
            if (sign == ']') {
                if (stack.isEmpty()) return false;
                String top = stack.pop();
                if (!top.equals("[")) return false;
                continue;
            } 
            if (sign == ')') {
                if (stack.isEmpty()) return false;
                String top = stack.pop();
                if (!top.equals("(")) return false;
                continue;
            } 
            if (sign == '}') {
                if (stack.isEmpty()) return false;
                String top = stack.pop();
                if (!top.equals("{")) return false;
                continue;
            } 
        }
        if (!stack.isEmpty()) return false;
        return true;
    }
}
