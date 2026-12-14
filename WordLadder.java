import java.util.*;
public class WordLadder {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        char[] S=sc.next().toCharArray();
        char[] T=sc.next().toCharArray();
        List<String> X=new ArrayList<>();
        int n=S.length;
        for(int i=0;i<n;i++){
            if(S[i]>T[i]){
                S[i]=T[i];
                X.add(new String(S));

            }
        }
        for(int i=n-1;i>=0;i--){
            if(S[i]<T[i]){
                S[i]=T[i];
                X.add(new String(S));
            }
        }
        System.out.println(X.size());
        for(String s:X){
            System.out.println(s);
        }
    }
}
