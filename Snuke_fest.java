import java.util.*;
public class Snuke_fest {
    static Scanner sc=new Scanner(System.in);
    private static void gi(int[]arr,int n){
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
    }
    private static int upper_bound(int []arr,int t){
        int low=0;
        int high=arr.length;
        while(low<high){
            int mid=low+(high-low)/2;
            if(arr[mid]>t){
                high=mid;
            }else{
                low=mid+1;
            }
        }return low;
    }
    public static void main(String[]args){
        int n=sc.nextInt();
        int u[]=new int[n];
        int m[]=new int[n];
        int l[]=new int[n];
        gi(u,n);
        gi(m,n);
        gi(l,n);
        long pmid[]=new long[n];
        for(int i=0;i<n;i++){
            int idx=upper_bound(l,m[i]);
            if(idx!=n){
                pmid[i]=n-idx;
            }
        }
        for(int i=1;i<n;i++){
            pmid[i]+=pmid[i-1];
        }
        long ans=0;
        for(int i=0;i<n;i++){
            int idx=upper_bound(m, u[i]);
            if(idx!=n){
                ans+=pmid[n-1]-(idx>0?pmid[idx-1]:0);
            }
        }
        System.out.println(ans);
        sc.close();
    }
}
