import java.util.*;
public class Offshores {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        while(T-->0){
            int n=sc.nextInt();
            int x=sc.nextInt();
            int y=sc.nextInt();
            int rubles[]=new int[n];
            int con[]=new int[n];
            long total=0;
            for(int i=0;i<n;i++){
                rubles[i]=sc.nextInt();
                con[i]=(rubles[i]/x)*y;
                total+=con[i];
            }
            long ans=0;
            for(int i=0;i<n;i++){
                ans=Math.max(ans,rubles[i]+(total-con[i]));
            }
            System.out.println(ans);
        }
    }
}
