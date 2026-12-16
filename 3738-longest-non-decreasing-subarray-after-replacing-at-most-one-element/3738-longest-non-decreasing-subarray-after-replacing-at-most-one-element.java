class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 1) {
            return n;
        }
        int prevStart = -1;
        int currStart = 0;
        int maxLength = 1;
        for (int currEnd = 0; currEnd < n; currEnd++) {
            if (currEnd + 1 < n && nums[currEnd] <= nums[currEnd + 1]) {
                continue;
            }
            int currSize = currEnd - currStart + 1;
            maxLength = Math.max(maxLength, currSize);
            if (prevStart != -1) {
                int prevEnd = currStart - 1;
                int prevSize = prevEnd - prevStart + 1;
                int candidate;
                if (prevSize == 1 || currSize == 1) {
                    candidate = prevSize + currSize;
                } else {
                    int a = nums[prevEnd - 1];
                    int b = nums[prevEnd];
                    int c = nums[currStart];
                    int d = nums[currStart + 1];
                    if (c >= a || d >= b) {
                        candidate = prevSize + currSize;
                    } else {
                        candidate = Math.max(prevSize, currSize) + 1;
                    }
                }
                maxLength = Math.max(maxLength, candidate);
            }
            prevStart = currStart;
            currStart = currEnd + 1;
        }
        return maxLength;
    }
}