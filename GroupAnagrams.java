
import java.util.*;

public class GroupAnagrams {

    public static List<List<String>> groupAnagrams(String[] strs) {

        List<List<String>> ans = new ArrayList<>();

        HashMap<String, List<String>> map = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {

            // Convert string into character array
            char temp[] = strs[i].toCharArray();

            // Sort the character array
            Arrays.sort(temp);

            // Convert character array back to String
            String s = String.valueOf(temp);

            // Check whether sorted string already exists
            if (map.get(s) != null) {

                List<String> a = map.get(s);

                a.add(strs[i]);

                map.put(s, a);

            } else {

                List<String> a = new ArrayList<>();

                a.add(strs[i]);

                map.put(s, a);
            }
        }

        // Extract values from HashMap
        for (Map.Entry<String, List<String>> x : map.entrySet()) {

            ans.add(x.getValue());
        }

        return ans;
    }

    public static void main(String[] args) {

        String[] strs = { "eat", "tea", "tan", "ate", "nat", "bat" };

        List<List<String>> result = groupAnagrams(strs);

        System.out.println("Grouped Anagrams:");

        System.out.println(result);
    }
}