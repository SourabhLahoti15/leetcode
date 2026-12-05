class Solution {
    public String resultingString(String s) {
        Stack<Character> stk = new Stack<>();
        for (char ch : s.toCharArray()) {
            if (!stk.isEmpty()) {
                char top = stk.peek();
                int diff = Math.abs(top - ch);
                if (diff == 1 || diff == 25) {
                    stk.pop();
                    continue;
                }
            }
            stk.push(ch);
        }
        StringBuilder sb = new StringBuilder();
        for (char ch : stk) {
            sb.append(ch);
        }
        return sb.toString();
    }
}