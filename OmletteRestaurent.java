import java.util.*;
public class OmletteRestaurent {
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        int T=sc.nextInt();
        while(T-->0){
            int N=sc.nextInt();
            int D=sc.nextInt();
            int []e=new int[N+1];
            int []u=new int[N+1];
            int bal[]=new int[N+1];
            for(int day=1;day<=N;day++) e[day]=sc.nextInt();
            for(int day=1;day<=N;day++) u[day]=sc.nextInt();
            int balptr=1;
            for(int day=1;day<=N;day++){
                int need=u[day];
                while(balptr<day-D) balptr++;
                bal[day]=e[day];
                while(need>0 && balptr<day+1){
                    int baluse=Math.min(need,bal[balptr]);
                    bal[balptr]-=baluse;
                    need-=baluse;
                    if(bal[balptr]==0) balptr++;
                }
            }
            int ans=0;
            for(int day=N-D+1;day<=N;day++){
                ans+=bal[day];
            }
            System.out.println(ans);
        }
    }
}
