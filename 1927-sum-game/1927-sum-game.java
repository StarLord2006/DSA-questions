class Solution {
    public boolean sumGame(String num) {
        int n = num.length();
        int diff = 0;
        int question = 0;

        for (int i = 0; i < n; i++) {
            if (num.charAt(i) == '?') {
                if (i < n / 2) {
                    question++;
                } else {
                    question--;
                }
            } else {
                int digit = num.charAt(i) - '0';

                if (i < n / 2) {
                    diff += digit;
                } else {
                    diff -= digit;
                }
            }
        }

        if (question == 0) {
            return diff != 0;
        }

        return 2 * diff + 9 * question != 0;
    }
}