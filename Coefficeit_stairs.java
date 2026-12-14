import java.util.*;
public class Coefficeit_stairs {
    static int n;
    static int[] arr;
    static List<int[]> answers = new ArrayList<>();
    static void dfs(int slot, int balance) {
        if (slot == 0) {
            if (balance == 0) {
                answers.add(arr.clone());
            }
            return;
        }
        int currentBalance = balance;
        for (int value = 0; currentBalance >= 0; value++) {
            arr[slot] = value;
            dfs(slot - 1, currentBalance);
            currentBalance -= slot;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int k = sc.nextInt();
        arr = new int[n + 1];
        dfs(n, k);
        answers.sort((a, b) -> {
            for (int i = 1; i <= n; i++) {
                if (a[i] != b[i]) {
                    return Integer.compare(a[i], b[i]);
                }
            }
            return 0;
        });
        for (int[] answer : answers) {
            for (int i = 1; i <= n; i++) {
                if (i > 1) {
                    System.out.print(" ");
                }
                System.out.print(answer[i]);
            }
            System.out.println();
        }sc.close();
    }
}