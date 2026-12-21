
public class PalindromeNumber {
    

    public boolean isPalindrome(int n) {

        if (n < 0) {
            return false;
        }

        int original = n;
        int rev = 0;

        while (n > 0) {
            int digit = n % 10;

            if (rev > (Integer.MAX_VALUE - digit) / 10) {
                return false;
            }

            rev = rev * 10 + digit;
            n = n / 10;
        }

        return original == rev;
    }
}


