import java.util.*;

class Solution {
    public String reverseParentheses(String s) {

        Stack<StringBuilder> stack = new Stack<>();

        StringBuilder current = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == '(') {

                // Save current level
                stack.push(current);

                // Start a new level
                current = new StringBuilder();

            } else if (ch == ')') {

                // Reverse the innermost substring
                current.reverse();

                // Get previous level
                StringBuilder previous = stack.pop();

                // Attach reversed substring
                previous.append(current);

                current = previous;

            } else {

                // Normal character
                current.append(ch);
            }
        }

        return current.toString();
    }
}