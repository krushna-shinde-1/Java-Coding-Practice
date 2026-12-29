import java.util.*;
class Solution {
    
    public boolean isArmstrong(int n) {

        int original = n;
        int temp = n;

        int digits = 0;
        int sum = 0;

        while (temp > 0) {
            digits++;
            temp = temp / 10;
        }

        temp = n;

        while (temp > 0) {
            int digit = temp % 10;

            sum += (int) Math.pow(digit, digits);

            temp = temp / 10;
        }

        return sum == original;
    }
}