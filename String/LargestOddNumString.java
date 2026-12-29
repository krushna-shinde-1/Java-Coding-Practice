class Solution {
    public String largeOddNum(String s) {

        int i = s.length() - 1;

        while (i >= 0) {
            int digit = s.charAt(i) - '0';

            if (digit % 2 != 0) {
                String ans = s.substring(0, i + 1);

                return ans.replaceFirst("^0+", "");
            }

            i--;
        }

        return "";
    }
}