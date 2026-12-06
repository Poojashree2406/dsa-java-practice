class Solution {
    public String decodeString(String s) {
        Stack<Integer> st = new Stack<>();
        Stack<StringBuilder> sb = new Stack<>();
        sb.push(new StringBuilder());
        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(c == ']') {
                StringBuilder x = sb.pop();
                sb.peek().repeat(x,st.pop());
                continue;
            }
            boolean isDigit = false;
            int amount = 0;
            while(c >= '0' && c <= '9') {
                isDigit = true;
                amount *= 10;
                amount += c-'0';
                c = s.charAt(++i); // Also skips following '['
            }
            if(isDigit) {
                st.push(amount);
                sb.push(new StringBuilder());
                continue;
            }
            sb.peek().append(c);
        }

        return sb.pop().toString();
    }
}