import java.util.*;
public class Dubious_Doc {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int cm[]=new int[26];
        for(int i=0;i<26;i++){
            cm[i]=50;
        }
        while(n-->0){
            String s=sc.next();
            int cur[]=new int [26];
            for(char c:s.toCharArray()){
                cur[(c-'a')]++;
            }
            for(int i=0;i<26;i++){
                cm[i]=Math.min(cm[i],cur[i]);
            }
           
        }
        for(int i=0;i<26;i++){
                while(cm[i]-->0){
                    System.out.print((char)('a'+i));
                }
            }
        sc.close();
    }
}
