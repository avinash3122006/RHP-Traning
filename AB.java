import java.util.*;
public class AB {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        char[] S=sc.next().toCharArray();
        char[] T=sc.next().toCharArray();
        char[] U=sc.next().toCharArray();
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){

                if((S[i]==U[0] && T[j]==U[1])){
                    System.out.println("Yes");
                    return;
                }
            }
        }System.out.println("No");
    }
}
