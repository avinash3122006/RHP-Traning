import java.util.*;
public class xor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();
        int[] a = new int[n];
        Set<Integer> active = new HashSet<>();
        int ans = 0;
        while (q-- > 0) {
            int type = sc.nextInt();
            if (type == 1) {
                int x = sc.nextInt() - 1;
                ans ^= a[x];
                a[x]++;
                ans ^= a[x];
                active.add(x);
            } 
            else {
                Iterator<Integer> it = active.iterator();
                while (it.hasNext()) {
                    int x = it.next();
                    ans ^= a[x];
                    a[x]--;
                    ans ^= a[x];
                    if (a[x] == 0)
                        it.remove();
                }
            }
            System.out.println(ans);
        }
        sc.close();
    }
}