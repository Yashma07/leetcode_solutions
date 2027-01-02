class Solution {
    public int secondHighest(String s) {
        int highest = -1;
        int secondhighest = -1;

        for (char ch : s.toCharArray()) {
            char let = (char) (ch - 'a');

            if (ch >= 'a' && ch <= 'z') {
                continue;
            }

            int dig = ch - '0';

            if (dig > highest) {
                secondhighest = highest;
                highest = dig;
            } else if (dig == highest) {

            } else if (dig > secondhighest) {
                secondhighest = dig;
            }
        }

        return secondhighest;
    }
}