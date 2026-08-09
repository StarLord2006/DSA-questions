class Solution {

    List<String> ans = new ArrayList<>();

    public List<String> letterCombinations(String digits) {

        if (digits.length() == 0) {
            return ans;
        }

        HashMap<Character, String> map = new HashMap<>();

        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

        rec(map, digits, 0, new StringBuilder());

        return ans;
    }

    void rec(HashMap<Character, String> map,
             String digits,
             int idx,
             StringBuilder str) {

        // Base case
        if (idx == digits.length()) {
            ans.add(str.toString());
            return;
        }

        // Get letters corresponding to current digit
        String letters = map.get(digits.charAt(idx));

        // Try every letter
        for (int i = 0; i < letters.length(); i++) {

            // Choose
            str.append(letters.charAt(i));

            // Move to next digit
            rec(map, digits, idx + 1, str);

            // Undo (backtrack)
            str.deleteCharAt(str.length() - 1);
        }
    }
}