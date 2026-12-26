
class Solution {
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        int n = nums.length;
        long[] pref = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pref[i + 1] = pref[i] + nums[i];
        }

        // Each segment in deque: {start, end, val} representing [start, end] raised to val
        Deque<int[]> dq = new ArrayDeque<>();
        long cost = 0;
        long ans = 0;
        int r = n - 1;

        for (int l = n - 1; l >= 0; l--) {
            int start = l;
            int end = l;
            int val = nums[l];

            while (!dq.isEmpty() && dq.peekFirst()[2] <= val) {
                int[] seg = dq.pollFirst();
                int len = seg[1] - seg[0] + 1;
                cost -= (long) len * seg[2] - (pref[seg[1] + 1] - pref[seg[0]]);
                end = seg[1];
            }

            int len = end - start + 1;
            cost += (long) len * val - (pref[end + 1] - pref[start]);
            dq.addFirst(new int[]{start, end, val});

            while (cost > k) {
                int[] last = dq.peekLast();
                int lastLen = last[1] - last[0] + 1;
                if (r - last[0] + 1 <= lastLen) {
                    cost -= (long) last[2] - nums[r];
                    if (last[0] == r) {
                        dq.pollLast();
                    } else {
                        last[1] = r - 1;
                    }
                    r--;
                } else {
                    cost -= (long) lastLen * last[2] - (pref[last[1] + 1] - pref[last[0]]);
                    r = last[0] - 1;
                    dq.pollLast();
                }
            }

            ans += (r - l + 1);
        }

        return ans;
    }
}