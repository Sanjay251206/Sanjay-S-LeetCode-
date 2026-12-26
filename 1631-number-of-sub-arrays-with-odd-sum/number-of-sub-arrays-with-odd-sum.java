class Solution {
    public int numOfSubarrays(int[] arr) {
        final int MOD = 1_000_000_007;
        long evenCount = 1;
        long oddCount = 0;
        int parity = 0;
        long ans = 0;

        for (int x : arr) {
            parity ^= (x & 1);
            if (parity == 1) {
                ans = (ans + evenCount) % MOD;
                oddCount++;
            } else {
                ans = (ans + oddCount) % MOD;
                evenCount++;
            }
        }

        return (int) ans;
    }
}