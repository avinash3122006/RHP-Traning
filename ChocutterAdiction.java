import java.util.*;
public class ChocutterAdiction {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int t=sc.nextInt();
        int curr=0;
        int closed=0;
        for(int i=0;i<n;i++){
            int at=sc.nextInt();
            if(at>=curr){
                 curr=at+100;
                 closed+=Math.min(100,t-at);
            }

        }
        System.out.println(t-closed);
    }
}
