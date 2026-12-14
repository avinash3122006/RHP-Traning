import java.util.*;
public class Outweight {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int [n];
        int b[]=new int[n];
        for(int i=0;i<n;i++) a[i]=sc.nextInt();
        for(int i=0;i<n;i++) b[i]=sc.nextInt();
        int am=0,bm=0;
        for(int i=0;i<n;i++){
            if(a[i]>b[i]) am+=(a[i]-b[i]);
            else if(b[i]>a[i]) bm+=(b[i]-a[i]);
        }
        if(am==0){
            System.out.println("No");
            sc.close();
            return;
        }
        long aweight=(bm/am)+2;
        long ans[]=new long[n];
        for(int i=0;i<n;i++){
            if(a[i]>b[i]){
                ans[i]=aweight;
            }else{
                ans[i]=1;
            }
        }
        System.out.println("Yes");
        for(long w:ans){
            System.out.print(w+" ");
        }
        System.out.println();
        sc.close();
    }
}
