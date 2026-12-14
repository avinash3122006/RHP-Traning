import java.util.*;
public class Sum0 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int lt[]=new int[n];
        int rt[]=new int[n];
        long lsum=0;
        long rsum=0;
        for(int i=0;i<n;i++){
            lt[i]=sc.nextInt();
            rt[i]=sc.nextInt();
            lsum+=lt[i];
            rsum+=rt[i];
        }
        if(lsum>0 || rsum<0){
            System.out.println("No");
            return;
        }
        System.out.println("Yes");
        for(int i=0;i<n;i++){
            if(lsum==0){
                System.out.print(lt[i]+" ");
            }
            else{
                if(lt[i]-lsum<=rt[i]){
                    System.out.print(lt[i]-lsum+" ");
                    lsum=0;
                }else{
                    lsum+=rt[i]-lt[i];
                    System.out.print(rt[i]+" "); 
                }
            }
        }
    }
}
