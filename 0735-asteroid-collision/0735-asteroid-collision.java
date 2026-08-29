class Solution {
    public int[] asteroidCollision(int[] ass) {
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < ass.length; i++) {
            boolean alive = true;

            while (alive && !st.isEmpty() && st.peek() > 0 && ass[i] < 0) {
                if (st.peek() < Math.abs(ass[i])) {
                    st.pop();
                }
                else if (st.peek() == Math.abs(ass[i])) {
                    st.pop();
                    alive = false;
                }
                else {
                    alive = false;
                }
            }

            if (alive) {
                st.push(ass[i]);
            }
        }

        int[] ans = new int[st.size()];

        for (int i = ans.length - 1; i >= 0; i--) {
            ans[i] = st.pop();
        }

        return ans;
    }
}