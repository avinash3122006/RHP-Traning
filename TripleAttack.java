import java.util.*;
public class TripleAttack {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        long pts=0;
        for(int ctr=1;ctr<=n;ctr++){
            long h=sc.nextLong();
            if(h>=5){
                pts+=(h/5)*3;
                h%=5;
            }
            while(h>0){
                pts++;
                if(pts%3==0){
                    h-=3;
                }else{
                    h--;
                }
            }
        }System.out.println(pts);
    }
}
