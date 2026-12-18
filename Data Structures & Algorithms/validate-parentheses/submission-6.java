class Solution {
    public boolean isValid(String s) {
        ArrayDeque<String> stack = new ArrayDeque<>();

        for (char sign: s.toCharArray()) {
            switch(sign) {
                case '[':
                    stack.push("[");
                    continue;
                case '(':
                    stack.push("(");
                    continue;
                case '{':
                    stack.push("{");
                    continue;
                case ']':
                    if (stack.isEmpty() || !stack.pop().equals("[")) 
                        return false;
                    continue;
                case '}':
                    if (stack.isEmpty() || !stack.pop().equals("{")) 
                        return false;
                    continue;
                case ')':
                    if (stack.isEmpty() || !stack.pop().equals("(")) 
                        return false;
                    continue;
            }
        } 
        if (!stack.isEmpty()) return false;
        return true;
    }
}
