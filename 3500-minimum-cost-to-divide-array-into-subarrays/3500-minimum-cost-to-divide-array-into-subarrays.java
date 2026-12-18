class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        
        // Prefix sums for nums and cost
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];
        
        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }
        
        // dp[l] = minimum cost to partition subarray nums[l ... n-1]
        long[] dp = new long[n + 1];
        
        for (int l = n - 1; l >= 0; l--) {
            dp[l] = Long.MAX_VALUE;
            
            // Total cost from index l to the end of the array
            long suffixCost = prefCost[n] - prefCost[l];
            
            for (int r = l; r < n; r++) {
                // Sum of cost[l ... r]
                long subCost = prefCost[r + 1] - prefCost[l];
                
                // Current partition cost + shifted k penalty for remaining suffix + dp[r + 1]
                long currentCost = prefNums[r + 1] * subCost + (long) k * suffixCost + dp[r + 1];
                
                dp[l] = Math.min(dp[l], currentCost);
            }
        }
        
        return dp[0];
    }
}