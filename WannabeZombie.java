import java.util.*;
public class WannabeZombie {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int arr[]=new int[N+1];
        for(int i=1;i<=N;i++){
            arr[i]=sc.nextInt();
        }
        int ans[]=new int[N+1];
        ans[1]=ans[N]=(arr[N]-arr[1])/2;
        for(int k=2;k<N;k++){
            int ltc=(arr[k]-arr[k-1])+(arr[k-1]-arr[1])/2;
            int rtc=(arr[k+1]-arr[k])+(arr[N]-arr[k+1])/2;
            int sc1=Math.max(ltc,rtc);

            int ftlc=(arr[k]-arr[k-1])/2;
            ltc=ftlc+((arr[k-1]-arr[1])/2);
            rtc=ftlc+((arr[N]-arr[k])/2);
            int sc2=Math.max(ltc,rtc);

            int ftrc=(arr[k+1]-arr[k])/2;
            rtc=ftrc+((arr[N]-arr[k+1])/2);
            ltc=ftrc+((arr[k]-arr[1])/2);
            int sc3=Math.max(ltc,rtc);

            ans[k]=Math.min(sc1,Math.min(sc2,sc3));

        }
        for(int i=1;i<=N;i++){
            System.out.println(ans[i]);
        }
    }
}
