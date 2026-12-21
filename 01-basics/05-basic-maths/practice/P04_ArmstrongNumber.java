/**
 * 4. Check Armstrong Number
 */
public class P04_ArmstrongNumber {

    public static boolean isArmstrong(int n) {
        if (n < 0) return false;
        if (n == 0) return true;

        int copy = n;
        int digits = 0;
        while (n > 0) {
            n /= 10;
            digits++;
        }

        n = copy;
        long sum = 0;
        while (n > 0) {
            int lastDigit = n % 10;
            sum += (long) Math.pow(lastDigit, digits);
            n /= 10;
        }

        return sum == copy;
    }

    public static void main(String[] args) {
        System.out.println(isArmstrong(153));
    }
}
