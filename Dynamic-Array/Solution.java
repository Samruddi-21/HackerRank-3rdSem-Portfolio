import java.util.*;

public class Solution {
    public static List<Integer> dynamicArray(int n, List<List<Integer>> queries) {
        List<List<Integer>> seq = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            seq.add(new ArrayList<>());
        }

        int lastAnswer = 0;
        List<Integer> result = new ArrayList<>();

        for (List<Integer> q : queries) {
            int type = q.get(0);
            int x = q.get(1);
            int y = q.get(2);
            int idx = (x ^ lastAnswer) % n;

            if (type == 1) {
                seq.get(idx).add(y);
            } else {
                List<Integer> s = seq.get(idx);
                lastAnswer = s.get(y % s.size());
                result.add(lastAnswer);
            }
        }

        return result;
    }
}
