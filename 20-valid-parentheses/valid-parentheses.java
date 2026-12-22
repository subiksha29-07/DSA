class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        int n = s.length(), i = 0;
        
        while (i < n) {
            char ch = s.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            } else {
                // If stack is empty when seeing a closing bracket, it's invalid
                if (st.isEmpty()) return false;
                
                if (ch == ')' && st.peek() == '(') {
                    st.pop();
                } else if (ch == '}' && st.peek() == '{') {
                    st.pop();
                } else if (ch == ']' && st.peek() == '[') {
                    st.pop();
                } else {
                    return false; // Mismatched bracket
                }
            }
            i++; // Advance the pointer
        }
        
        return st.isEmpty();
    }
}
