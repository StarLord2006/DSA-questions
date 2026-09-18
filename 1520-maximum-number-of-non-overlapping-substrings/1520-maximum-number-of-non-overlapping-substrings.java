import java.util.*;

class Solution {

    public List<String> maxNumOfSubstrings(String s) {

        int n = s.length();
        int[] first = new int[26];
        int[] last = new int[26];

        Arrays.fill(first, n);
        for (int i = 0; i < n; i++) {

            int index = s.charAt(i) - 'a';

            first[index] = Math.min(first[index], i);
            last[index] = i;
        }
        List<int[]> intervals = new ArrayList<>();
        for (int c = 0; c < 26; c++) {
            if (first[c] == n) {
                continue;
            }

            int left = first[c];
            int right = last[c];

            boolean valid = true;
            for (int i = left; i <= right; i++) {

                int currentCharacter = s.charAt(i) - 'a';
                if (first[currentCharacter] < left) {
                    valid = false;
                    break;
                }
                right = Math.max(right, last[currentCharacter]);
            }

            if (valid) {
                intervals.add(new int[]{left, right});
            }
        }
        intervals.sort((a, b) -> a[1] - b[1]);

        List<String> answer = new ArrayList<>();

        int previousEnd = -1;

        for (int[] interval : intervals) {

            int left = interval[0];
            int right = interval[1];
            if (left > previousEnd) {

                answer.add(s.substring(left, right + 1));

                previousEnd = right;
            }
        }

        return answer;
    }
}