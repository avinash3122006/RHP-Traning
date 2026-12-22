import java.util.*;
public class DMovingRooms {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n+1];
        int newn=0;
        int var=1;
        while(var<n){
            var*=2;
            newn++;
        
        }
        for(int i=1;i<=n;i++)arr[i]=sc.nextInt();
        
        for(int i=0;i<newn;i++){
            int dp[]=new int[n+1];
            for(int j=1;j<=n;j++){
                dp[j]=arr[arr[j]];
            }
            arr=dp;
        }
        long cnt[]=new long[200001];
        for(int r:arr){
            cnt[r]++;
        }
        long ans=0;
        for(int i=1;i<200001;i++){
            if(cnt[i]>1){
                ans+=((cnt[i]*(cnt[i]-1))/2);
            }
        }
        System.out.println(ans);
    }
}
