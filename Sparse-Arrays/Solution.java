import java.util.*;

public class Solution {

    public static List<Integer> matchingStrings(List<String> stringList, List<String> queries) {
        Map<String, Integer> map = new HashMap<>();

        for (String s : stringList) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        List<Integer> result = new ArrayList<>();

        for (String q : queries) {
            result.add(map.getOrDefault(q, 0));
        }

        return result;
    }
}
