import java.util.*;
public class Min_Max_Pair {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int [] arr=new int[n+1];
        for(int i=1;i<=n;i++) arr[i]=sc.nextInt();
        int same=0;
        int exch=0;
        for(int i=1;i<=n;i++){
            if(i==arr[i]) same++;
            else if(i==arr[arr[i]]) exch++;
        }
        long ans=exch/2+((long) same*(same-1))/2;
        System.out.println(ans);
        sc.close();
    }
}
