import java.util.*;
public class K_Divisible_Subarray {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int arr[]=new int[n+1];
        int dp[]=new int[n+1];
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=1;i<=n;i++){
            arr[i]=sc.nextInt();
        }
        map.put(0,0);
        int rem=0;
        for(int i=1;i<=n;i++){
            rem=(rem+arr[i])%k;
            if(map.containsKey(rem)){
                dp[i]=Math.max(dp[i-1],dp[map.get(rem)]+1);
                map.put(rem,i);
            }else{
                map.put(rem,i);
                dp[i]=dp[i-1];
            }
        }System.out.println(dp[n]);
        sc.close();
    }
}
