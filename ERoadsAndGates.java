import java.util.*;
public class ERoadsAndGates {
    final static long inf=Long.MAX_VALUE;
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        long N=sc.nextLong();
        int M=sc.nextInt();
        long Y=sc.nextLong();
        Map<Long,List<long[]>>g=new HashMap<>();
        for(int i=0;i<M;i++){
            long u=sc.nextLong();
            long v=sc.nextLong();
            long c=sc.nextLong();
            g.computeIfAbsent(u, k-> new ArrayList<>()).add(new long[]{v,c});
            g.computeIfAbsent(v,k-> new ArrayList<>()).add(new long[]{u,c});

        }
        for(int i=1;i<=N;i++){
            long wc=sc.nextLong();
            g.computeIfAbsent((long)i,k-> new ArrayList<>()).add(new long[]{N+1,wc+Y});
            g.computeIfAbsent(N+1,k-> new ArrayList<>()).add(new long[]{i,wc});

        }
        PriorityQueue<long[]> q=new PriorityQueue<>((long[]a,long[]b) -> Long.compare(a[1],b[1]));
        // Map<Long,Long>ans=new HashMap<>();
        // ans.put((long)1,(long)0);
        long[]ans=new long[(int)N+2];
        Arrays.fill(ans,inf);
        ans[1]=0;
        q.offer(new long[]{1,0});
        while(!q.isEmpty()){
            long []p=q.poll();
            long u=p[0];
            long c=p[1];
            if(ans[(int)u]<c) continue;
            for(long[] road:g.get(u)){
                long v=road[0];
                long vcost=road[1];
                long curcost=c+vcost;
                long prevcost=ans[(int)v];
                if(curcost<=prevcost){
                    ans[(int)v]=curcost;
                    q.offer(new long[]{v,curcost});
                }
            }

        }
        for(int key=2;key<=N;key++){
            if(key!=1 && key!=N+1){
                
                System.out.print(ans[key]+" ");
            }
        }
    }
}
