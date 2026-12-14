import java.util.*;
public class MonoCrop_Contest {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int q=sc.nextInt();
        while(q-->0){
            int n=sc.nextInt();
            int arr[]=new int[n];
            int oc=0;
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
                oc+=arr[i];
            }
            int zc=n-oc;
            int ans=0;
            if(zc<2){
                System.out.println("-1");
                continue;
            }
            if(arr[0]==1) ans++;
            if(arr[n-1]==1)ans++;
            System.out.println(ans);
        }
        sc.close();
    }
}
