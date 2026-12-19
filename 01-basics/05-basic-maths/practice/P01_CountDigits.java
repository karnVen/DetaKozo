/**
 * 1. Count all Digits of a Number
 */
public class P01_CountDigits {

    public static int countDigit(int n) {
        if (n == 0) return 1;

        int count = 0;
        while (n > 0) {
            n = n / 10;
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countDigit(7789));
    }
}
