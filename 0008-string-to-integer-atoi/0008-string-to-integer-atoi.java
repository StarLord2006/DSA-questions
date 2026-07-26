class Solution {

    public int myAtoi(String s) {

        int i = 0;

        
        while (i < s.length() && s.charAt(i) == ' ')
            i++;

        if (i == s.length())
            return 0;

        int sign = 1;

        if (s.charAt(i) == '+' || s.charAt(i) == '-') {
            if (s.charAt(i) == '-')
                sign = -1;
            i++;
        }

        return rec(s, i, 0L, sign);
    }

    int rec(String s, int idx, long ans, int sign) {

        if (idx == s.length() || !Character.isDigit(s.charAt(idx))) {

            ans *= sign;

            if (ans > Integer.MAX_VALUE)
                return Integer.MAX_VALUE;

            if (ans < Integer.MIN_VALUE)
                return Integer.MIN_VALUE;

            return (int) ans;
        }

        int digit = s.charAt(idx) - '0';

        ans = ans * 10 + digit;

        // Early overflow check
        if (sign == 1 && ans > Integer.MAX_VALUE)
            return Integer.MAX_VALUE;

        if (sign == -1 && -ans < Integer.MIN_VALUE)
            return Integer.MIN_VALUE;

        return rec(s, idx + 1, ans, sign);
    }
}