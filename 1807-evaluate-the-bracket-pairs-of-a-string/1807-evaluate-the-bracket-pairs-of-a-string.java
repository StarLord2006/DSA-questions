import java.util.*;

class Solution {
    public String evaluate(String s, List<List<String>> knowledge) {

        StringBuilder str = new StringBuilder();

        HashMap<String, String> map = new HashMap<>();

        for (List<String> pair : knowledge) {
            map.put(pair.get(0), pair.get(1));
        }

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {

                StringBuilder temp = new StringBuilder();

                int j = i + 1;

                while (s.charAt(j) != ')') {
                    temp.append(s.charAt(j));
                    j++;
                }

                String key = temp.toString();

                if (map.containsKey(key)) {
                    str.append(map.get(key));
                } else {
                    str.append("?");
                }

                i = j;
            } 
            else {
                str.append(s.charAt(i));
            }
        }

        return str.toString();
    }
}