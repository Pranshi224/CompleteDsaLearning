class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        int ans = 2;

        for (int i = 2; i < n; i++) {
            long d1 = (long) nums[i - 1] - nums[i - 2];
            long d2 = (long) nums[i] - nums[i - 1];
            if (d1 == d2) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, left[i]);
        }

        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        ans = Math.max(ans, right[n - 2]);

        for (int i = n - 3; i >= 0; i--) {
            long d1 = (long) nums[i + 1] - nums[i];
            long d2 = (long) nums[i + 2] - nums[i + 1];
            if (d1 == d2) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
            ans = Math.max(ans, right[i]);
        }

        for (int i = 0; i < n; i++) {
            // Extend left subarray by replacing nums[i]
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            // Extend right subarray by replacing nums[i]
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
            // Bridge nums[i - 1] and nums[i + 1] with common difference d
            if (i > 0 && i + 1 < n) {
                long span = (long) nums[i + 1] - nums[i - 1];
                if (span % 2 == 0) {
                    long d = span / 2;
                    int lCount = 1;
                    if (i >= 2 && (long) nums[i - 1] - nums[i - 2] == d) {
                        lCount = left[i - 1];
                    }
                    int rCount = 1;
                    if (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d) {
                        rCount = right[i + 1];
                    }
                    ans = Math.max(ans, lCount + 1 + rCount);
                }
            }
        }

        return ans;
    }
}