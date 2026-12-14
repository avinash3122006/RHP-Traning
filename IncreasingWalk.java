import java.util.*;
public class IncreasingWalk {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        while(T-->0){
            int N=sc.nextInt();
            int M=sc.nextInt();
            long dp[]=new long[N+1];
            long npu[]=new long[M];
            long npv[]=new long[M];
            List<int[]> edg=new ArrayList<>();
            for(int i=0;i<M;i++){
                int u=sc.nextInt();
                int v=sc.nextInt();
                int c=sc.nextInt();
                edg.add(new int[]{u,v,c});
            }
            edg.sort((x,y)-> Integer.compare(x[2],y[2]));
            int prev=edg.get(0)[2];
            int pp=0;
            long ans=0;
            for(int i=0;i<M;i++){
                int u=edg.get(i)[0];
                int v=edg.get(i)[1];
                int c=edg.get(i)[2];
                if(prev==c){
                    npu[i]=Math.max(npu[i],dp[v]+c);
                    npv[i]=Math.max(npv[i],dp[u]+c);
                    ans=Math.max(ans,Math.max(npu[i],npv[i]));
                }else{
                    
                    for(int j=pp;j<i;j++){
                        int v1=edg.get(j)[0];
                        int v2=edg.get(j)[1];
                        dp[v1]=Math.max(dp[v1],npu[j]);
                        dp[v2]=Math.max(dp[v2],npv[j]);
                    }
                    npu[i]=Math.max(npu[i],dp[v]+c);
                    npv[i]=Math.max(npv[i],dp[u]+c);
                    ans=Math.max(ans,Math.max(npu[i],npv[i]));
                    prev=edg.get(i)[2];
                    pp=i;
                }
            }System.out.println(ans);
        }
    }
}
