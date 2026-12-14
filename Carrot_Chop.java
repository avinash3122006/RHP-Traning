import java.util.*;
public class Carrot_Chop {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int q=sc.nextInt();
        while(q-->0){
            int n=sc.nextInt();
            int m=sc.nextInt();
            int cnt[]=new int[m+1];
            for(int i=1;i<=n;i++){
                int curr=sc.nextInt();
                cnt[curr]++;
            }
            int psum[]=new int[m+1];
            for(int i=1;i<=m;i++){
                psum[i]=psum[i-1]+cnt[i];
            }
            int ans=0;
            for(int x=1;x<=m;x++){
                int carrotcnt=psum[m]-psum[x-1];
                if(2*x <= m){
                    carrotcnt+=cnt[2*x];
                }
                ans=Math.max(ans,carrotcnt);
            }
            System.out.println(ans);
        }
        sc.close(); 
    }
}
