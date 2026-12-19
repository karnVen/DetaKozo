import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * ----------------------------------------------------------------------------
 * Striver A2Z DSA • Step 1.4: Map Hashing (1-to-1 Translation of hashing.cpp)
 * ----------------------------------------------------------------------------
 * Direct Java equivalent of Striver's map<int, int> demonstration:
 * 1. Reads N and array elements.
 * 2. Precomputes frequencies in a Map in O(N) (HashMap) or O(N log N) (TreeMap).
 * 3. Reads Q queries and fetches each count safely via getOrDefault().
 *
 * Note on C++ STL vs Java Collections:
 * - C++ map<int, int>           --> Java TreeMap<Integer, Integer> (sorted keys, O(log N))
 * - C++ unordered_map<int, int> --> Java HashMap<Integer, Integer> (unsorted, O(1) avg)
 */
public class MapHashing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Read size and array elements
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // 2. Pre-compute frequencies
        // Use HashMap for O(1) avg (like C++ unordered_map),
        // or TreeMap for sorted keys in O(log N) (like C++ map).
        Map<Integer, Integer> mpp = new HashMap<>();
        for (int i = 0; i < n; i++) {
            mpp.put(arr[i], mpp.getOrDefault(arr[i], 0) + 1);
        }

        // Optional: Iterate over sorted keys (equivalent to C++ map iteration)
        // Map<Integer, Integer> sorted = new TreeMap<>(mpp);
        // for (Map.Entry<Integer, Integer> entry : sorted.entrySet()) {
        //     System.out.println(entry.getKey() + " -> " + entry.getValue());
        // }

        // 3. Process Q queries (Fetch safely without mutating the map)
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }
        int q = sc.nextInt();
        while (q-- > 0) {
            int number = sc.nextInt();
            // Fetch (returns 0 if number is absent)
            System.out.println(mpp.getOrDefault(number, 0));
        }

        sc.close();
    }
}
