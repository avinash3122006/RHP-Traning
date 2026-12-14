import java.util.*;
public class Adjusting_Drone {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int q=sc.nextInt();
        while(q-->0){
            int n=sc.nextInt();
            int k=sc.nextInt();
            int cnt[]=new int[3*n+1];
            for(int i=0;i<n;i++){
                int x=sc.nextInt();
                cnt[x]++;
            }
            int ans=0;
            for(int val=1;val<=2*n;val++){
                int curr=val;
                while(cnt[curr] > k){
                    cnt[curr+1]+= (cnt[curr]-1);
                    cnt[curr] = 1;
                    curr++;
                }
                ans=Math.max(ans,curr-val);
                
            }
            System.out.println(ans);
        }
        sc.close();
    }
}
