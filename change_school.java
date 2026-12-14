import java.util.*;
public class change_school {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int arr[]=new int [k+1];
        int maxi=0;
        for(int i=1;i<=n;i++){
            int cl=sc.nextInt();
            arr[cl]++;
            if(arr[cl]>maxi){
                maxi=arr[cl];
            }
        }
        int ans=0;
        for(int i=1;i<=k;i++){
            if(arr[i]>=maxi-1){
                ans++;
            }
        }
        System.out.println(ans);
        sc.close();
        
    }
}
