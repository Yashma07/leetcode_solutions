class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // Prefer placing a bucket to the right to potentially feed i + 2
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    i += 2; // Skip i + 1 (bucket) and i + 2 (already fed)
                } 
                // Otherwise, must place a bucket to the left
                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } 
                // Trapped hamster with no adjacent empty space
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}