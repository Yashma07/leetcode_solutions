class Solution {
    public int minDeletion(String s, int k) {
        int[] arr = new int[26];
        int distinct = 0;

        for(int i=0;i<s.length();i++){
            int x = s.charAt(i)-'a';

            if(arr[x] == 0){
                distinct++;
            }

            arr[x]++;
        }

        if(distinct == k){
            return 0;
        }

        int count = 0;

        while(distinct > k){
            int min = Integer.MAX_VALUE;
            int pos = 0;

            for(int i=0;i<26;i++){
                if(arr[i] != 0  && min > arr[i]){
                    min = arr[i];
                    pos = i;
                }
            }

            count += arr[pos];
            arr[pos] = 0;
            distinct--;
        }

        return count;

    }
}