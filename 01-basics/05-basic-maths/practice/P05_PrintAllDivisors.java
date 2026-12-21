import java.util.ArrayList;
import java.util.List;

/**
 * 5. Print All Divisors of a Number
 */
public class P05_PrintAllDivisors {

    public static List<Integer> getDivisors(int n) {
        List<Integer> ans = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                ans.add(i);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(getDivisors(36));
    }
}
