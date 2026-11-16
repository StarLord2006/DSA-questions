class Solution {
    public String digitSum(String s, int k) {
        return rec(s, k);
    }

    String rec(String s, int k) {

        // Base case: If length is already <= k, return s
        if (s.length() <= k) {
            return s;
        }

        StringBuilder s2 = new StringBuilder();

        int i = 0;

        // Divide string into groups of size k
        while (i < s.length()) {

            int sum = 0;

            // Calculate sum of digits in current group
            int j = i;

            while (j < s.length() && j < i + k) {
                sum += s.charAt(j) - '0';
                j++;
            }

            // Append group sum to new string
            s2.append(sum);

            // Move to next group
            i += k;
        }

        // Recursively process the newly generated string
        return rec(s2.toString(), k);
    }
}