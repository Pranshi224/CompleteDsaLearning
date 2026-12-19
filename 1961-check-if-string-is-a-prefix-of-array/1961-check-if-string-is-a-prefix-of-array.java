class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder prefix = new StringBuilder();

        for (String word : words) {
            prefix.append(word);

            if (prefix.length() == s.length()) {
                return prefix.toString().equals(s);
            }
            if (prefix.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}