class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        int ans1 = 0, ans2 = 0;
        for (int x : nums1) {
            for (int y : nums2) {
                if (x == y) {
                    ans1++;
                    break;
                }
            }
        }
        for (int x : nums2) {
            for (int y : nums1) {
                if (x == y) {
                    ans2++;
                    break;
                }
            }
        }
        return new int[]{ans1, ans2};
    }
}