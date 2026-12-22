import java.util.*;
public class HuigePile {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        while(T-->0){
            int n=sc.nextInt();
            int k=sc.nextInt();
            int low=n;
            int high=n;
            int i=0;
            boolean f=false;
            while(low>=k || high>=k){
                if(low==k || high==k){
                    System.out.println(i);
                    f=true;
                    break;
                }
                i+=1;
                low=low/2;
                high=(high+1)/2;
            }
            if(!f){
                System.out.println(-1);
            }
        }
    }
}
