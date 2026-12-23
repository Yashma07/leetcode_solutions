class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);
        long dp = 0;
        long ans = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            int p = last[c];
            dp = dp + i - p;
            ans += dp;
            last[c] = i;
        }
        return ans;
    }
}