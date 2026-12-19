/**
 * 3. Check Palindrome Number
 */
public class P03_PalindromeNumber {

    public static boolean isPalindrome(int n) {
        if (n < 0) return false;

        int reverse_number = 0;
        int copy = n;
        while (n > 0) {
            int lastDigit = n % 10;
            n = n / 10;

            if (reverse_number > Integer.MAX_VALUE / 10 ||
                    (reverse_number == Integer.MAX_VALUE / 10 && lastDigit > 7)) {
                return false;
            }

            reverse_number = (reverse_number * 10) + lastDigit;
        }

        return reverse_number == copy;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome(121));
    }
}
