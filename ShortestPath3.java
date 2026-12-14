import java.util.*;

public class ShortestPath3 {
    final static long inf = Long.MAX_VALUE;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        
        int vwt[] = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            vwt[i] = sc.nextInt();
        }
        
        Map<Integer, List<int[]>> g = new LinkedHashMap<>();
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            int c = sc.nextInt();
            
            g.computeIfAbsent(u, k -> new ArrayList<>()).add(new int[]{v, c});
            g.computeIfAbsent(v, k -> new ArrayList<>()).add(new int[]{u, c});
        }
        
        PriorityQueue<long[]> q = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        q.offer(new long[]{vwt[1], 1});
        
        long[] cost = new long[n + 1];
        Arrays.fill(cost, inf);
        cost[1] = vwt[1];
        
        while (!q.isEmpty()) {
            long[] p = q.poll();
            long c = p[0];
            int u = (int) p[1]; 
            if (c > cost[u]) continue;
            
            List<int[]> neighbors = g.get(u);
            if (neighbors != null) {
                for (int[] t : neighbors) {
                    long ccst = t[1] + c + vwt[t[0]];
                    if (cost[t[0]] > ccst) {
                        cost[t[0]] = ccst;
                        q.offer(new long[]{ccst, t[0]});
                    }
                }
            }
        }

        for(int i=2;i<=n;i++){
            System.out.print(cost[i]+" ");
        }
    }
}
