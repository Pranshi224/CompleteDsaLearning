import java.util.*;

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        // Map each character in `sub` to the set of characters it can become
        Map<Character, Set<Character>> allowed = new HashMap<>();
        for (char[] pair : mappings) {
            char oldChar = pair[0];
            char newChar = pair[1];
            allowed.computeIfAbsent(oldChar, k -> new HashSet<>()).add(newChar);
        }

        for (int i = 0; i <= n - m; i++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                char from = sub.charAt(j);
                char to = s.charAt(i + j);

                if (from == to) {
                    continue;
                }
                Set<Character> replacements = allowed.get(from);
                if (replacements == null || !replacements.contains(to)) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }

        return false;
    }
}