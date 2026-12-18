class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefNum = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
        }

        long[] sufCost = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            sufCost[i] = sufCost[i + 1] + cost[i];
        }

        long[] dp = new long[n + 1];
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            long best = Long.MAX_VALUE;
            long costSuffixI = sufCost[i];

            for (int r = i + 1; r <= n; r++) {
                long firstPieceCost = (prefNum[r] + k) * (costSuffixI - sufCost[r]);
                long shiftedRestCost = dp[r] + k * sufCost[r];
                best = Math.min(best, firstPieceCost + shiftedRestCost);
            }
            dp[i] = best;
        }

        return dp[0];
    }
}