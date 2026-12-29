import java.util.*;
public class RingOfCanBadges {
    public static void reverse (int arr[],int l,int r){
        while(l<r){
            int temp=arr[l];
            arr[l]=arr[r];
            arr[r]=temp;
            l++;
            r--;
        }
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        int b[]=new int[n];
        for(int i=0;i<n;i++) a[i]=sc.nextInt();
        int ans=0;
        for(int i=0;i<n;i++) {
            b[i]=sc.nextInt();
            if(a[i]==b[i]){
                ans++;
            }
        }
        
        for(int i=n-1;i>=0;i--){
            reverse(b, i, i);
            reverse(b,0,i-1);
            reverse(b,0,n-1);
            int match=0;
            for(int j=0;j<n;j++){
                if(a[j]==b[j]){
                    match++;
                }
            }
            ans=Math.max(match,ans);
        }
        System.out.println(ans);
    }
}
