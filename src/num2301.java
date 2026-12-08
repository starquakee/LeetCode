import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class num2301 {
    class Solution {
        public boolean matchReplacement(String s, String sub, char[][] mappings) {
            int n = s.length();
            int m = sub.length();
            Map<Character, Set<Character>> mapping = new HashMap<>();
            for (char[] p : mappings) {
                mapping.computeIfAbsent(p[0], c -> new HashSet<>()).add(p[1]);
            }
            for (int i = 0; i < n - m + 1; i++) {
                for (int j = 0; j < m; j++) {
                    if (s.charAt(i + j) != sub.charAt(j)
                            && (!mapping.containsKey(sub.charAt(j)) || !mapping.get(sub.charAt(j)).contains(s.charAt(i + j)))) {
                        break;
                    }
                    if (j == m - 1) {
                        return true;
                    }
                }
            }
            return false;
        }
    }
}
