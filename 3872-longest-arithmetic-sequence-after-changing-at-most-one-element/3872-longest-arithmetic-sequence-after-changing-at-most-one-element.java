class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        // Longest arithmetic subarray ending at i
        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        // Longest arithmetic subarray starting at i
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        // Case 1: Replace an endpoint (or extend a single side by 1)
        int ans = Math.max(right[1] + 1, left[n - 2] + 1);

        // Case 2: Replace nums[i] in the middle
        for (int i = 1; i < n - 1; i++) {
            // Extending only left or only right
            ans = Math.max(ans, Math.max(left[i - 1] + 1, right[i + 1] + 1));

            // Bridging left and right if an integer midpoint exists
            int diff = nums[i + 1] - nums[i - 1];
            if (diff % 2 == 0) {
                int d = diff / 2;
                int lLen = (i - 2 >= 0 && nums[i - 1] - nums[i - 2] == d) ? left[i - 1] : 1;
                int rLen = (i + 2 < n && nums[i + 2] - nums[i + 1] == d) ? right[i + 1] : 1;
                ans = Math.max(ans, lLen + 1 + rLen);
            }
        }

        return ans;
    }
}