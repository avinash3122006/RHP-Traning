import java.util.*;
public class Odd_Eraser {

    private static int gcd(int a,int b){
        return b==0?a:gcd(b,a%b);
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int q=sc.nextInt();
        while(q-->0){
            int n=sc.nextInt();
            int arr[]=new int[n];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            System.out.println(gcd(arr[0],arr[n-1]));
        }
        sc.close();
    }
}
