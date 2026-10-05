class Solution {
    public int scoreOfParentheses(String s) {

        Stack<Integer> st = new Stack<>();
        st.push(0);

        for (char ch : s.toCharArray()) {

            if (ch == '(') {
                st.push(0);
            }
            else {
                int inside = st.pop();

                if (inside == 0) {
                    inside = 1;
                }
                else {
                    inside = 2 * inside;
                }

                int previous = st.pop();
                st.push(previous + inside);
            }
        }

        return st.pop();
    }
}