import java.util.*;
public class String_Rotate {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        String s1=sc.next();
        String s2=sc.next();
        s1=s1+s1;
        if(s1.contains(s2)){
            System.out.println("Yes");
            sc.close();
            return ;
        }System.out.println("No");
        sc.close();


    }
}
