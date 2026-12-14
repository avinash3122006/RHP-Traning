import java.util.*;
public class Exit_Order {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n+1];
        for(int i=1;i<=n;i++){
            arr[i]=sc.nextInt();
        }
        int st=1,en=10;
        for(int i=1;i<=n;i++){
            if(!(arr[i]>=st && arr[i]<=en)){
                System.out.println("No");
                return;
            }
            if(i%10==0){
                st+=10;
                en+=10;
            }
        }
        System.out.println("Yes");
        sc.close();
    }
}
