import java.util.*;
public class Module_Sum {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        long ans=0;
        for(int i=0;i<n;i++){
            ans+=sc.nextLong()-1;
        }
        System.out.println(ans);
        sc.close();
    }
}
