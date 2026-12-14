import java.util.*;

public class One_Time_cupon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            long base = 0;
            long minA = Long.MAX_VALUE;

            long[] diff = new long[n];

            for (int i = 0; i < n; i++) {
                long a = sc.nextLong();
                long b = sc.nextLong();

                base += a;
                minA = Math.min(minA, a);

                diff[i] = a - b;
            }

            // Largest savings first
            Arrays.sort(diff);

            long ans = base;
            long cur = base;

            for (int k = 1; k <= n; k++) {

                // diff is ascending, so take from the end
                cur -= diff[n - k];

                // If k > n-k, we need extra coupons.
                long extra = Math.max(0L, 2L * k - n);

                long cost = cur + extra * minA;

                ans = Math.min(ans, cost);
            }

            System.out.println(ans);
        }

        sc.close();
    }
}