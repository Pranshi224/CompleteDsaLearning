class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) {
            return false;
        }
        
        // pref[i] = earliest index in t where s[0..i] finishes matching
        int[] pref = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                pref[i] = j;
                j++;
            } else {
                pref[i] = m;
            }
        }
        
        // Already a subsequence without any replacement
        if (pref[n - 1] < m) {
            return true;
        }
        
        // suff[i] = latest index in t where s[i..n-1] starts matching
        int[] suff = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                suff[i] = j;
                j--;
            } else {
                suff[i] = -1;
            }
        }
        
        // Check if replacing s[i] allows s[0..i-1] and s[i+1..n-1] to connect
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : pref[i - 1];
            int right = (i == n - 1) ? m : suff[i + 1];
            
            if (left < m && right > -1 && left + 1 < right) {
                return true;
            }
        }
        
        return false;
    }
}