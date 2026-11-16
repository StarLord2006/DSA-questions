class Solution {
    int ans = 0;

    public int countSubstrings(String s) {

        for (int i = 0; i < s.length(); i++) {

            // Odd length palindrome
            pal(s, i, i);

            // Even length palindrome
            pal(s, i, i + 1);
        }

        return ans;
    }

    void pal(String s, int left, int right) {

        // Expand while characters are matching
        while (left >= 0 && right < s.length() &&
               s.charAt(left) == s.charAt(right)) {

            // Every valid expansion is a palindrome
            ans++;

            left--;
            right++;
        }
    }
}