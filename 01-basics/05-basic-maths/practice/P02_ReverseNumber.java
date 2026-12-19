/**
 * 2. Reverse a Number
 */
public class P02_ReverseNumber {

    public static int reverseNumber(int n) {
        int reverse_number = 0;
        while (n != 0) {
            int lastDigit = n % 10;
            n = n / 10;

            if (reverse_number > Integer.MAX_VALUE / 10 ||
                    (reverse_number == Integer.MAX_VALUE / 10 && lastDigit > 7)) {
                return 0;
            }
            if (reverse_number < Integer.MIN_VALUE / 10 ||
                    (reverse_number == Integer.MIN_VALUE / 10 && lastDigit < -8)) {
                return 0;
            }

            reverse_number = (reverse_number * 10) + lastDigit;
        }
        return reverse_number;
    }


    public static void main(String[] args) {
        System.out.println(reverseNumber(12345));
    }
}
