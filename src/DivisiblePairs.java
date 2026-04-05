import java.util.*;

public class DivisiblePairs {

    public static int countPairs(int[] arr, int k) {
        int[] freq = new int[k];
        int count = 0;

        for (int num : arr) {
            int r = num % k;

            // Handle negative numbers (optional but safe)
            if (r < 0) {
                r += k;
            }

            if (r == 0) {
                count += freq[0];
            } else {
                count += freq[k - r];
            }

            freq[r]++;
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(countPairs(arr, k));
        
        sc.close();
    }
}