import java.util.*;
public class Rotation {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int q=sc.nextInt();
        String s=sc.nextLine();
        int pos=n-1;
        while(q-->0){
            int t=sc.nextInt();
            int x=sc.nextInt();
            x%=n;
            if(t==1){
                pos=pos-x;
                if(pos<0) pos+=n;

            }else{
                int index=(pos+x)%n;
                System.out.println(s.charAt(index));
            }
        }
        sc.close();
    }
}
