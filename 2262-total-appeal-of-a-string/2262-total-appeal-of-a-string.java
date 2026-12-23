import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int[] lastPos = new int[26];
        Arrays.fill(lastPos, -1);

        long ans = 0;
        long cur = 0;

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            cur += i - lastPos[idx];
            lastPos[idx] = i;
            ans += cur;
        }

        return ans;
    }
}