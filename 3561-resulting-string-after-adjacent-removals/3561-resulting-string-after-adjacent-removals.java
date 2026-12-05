class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            if (sb.length() > 0) {
                char top = sb.charAt(sb.length() - 1);
                if (areConsecutive(top, curr)) {
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }
            sb.append(curr);
        }

        return sb.toString();
    }

    private boolean areConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25; // 'a' (0) and 'z' (25) wrap around
    }
}