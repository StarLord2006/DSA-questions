class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);

            int n = st.length();

            if (n > 0) {
                char top = st.charAt(n - 1);

                if (Math.abs(top - current) == 1 ||
                    Math.abs(top - current) == 25) {

                    st.deleteCharAt(n - 1);
                    continue;
                }
            }

            st.append(current);
        }

        return st.toString();
    }
}