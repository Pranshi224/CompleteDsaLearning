class Solution {
    public int minimumBuckets(String hamsters) {
        int buckets = 0;
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // 1. Check if already fed by a bucket on the left
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }
                
                // 2. Greedily try placing a bucket on the right (can feed i + 2 too)
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                } 
                // 3. Otherwise, place a bucket on the left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    buckets++;
                } 
                // 4. Impossible to feed this hamster
                else {
                    return -1;
                }
            }
        }
        return buckets;
    }
}