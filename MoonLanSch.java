import java.util.*;
public class MoonLanSch{
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        int q=sc.nextInt();
        while(q-->0){
            int n=sc.nextInt();
            int k=sc.nextInt();
            String s=sc.next();
            int f=n/k;
            boolean []own=new boolean[f];
            for(int i=0;i<s.length();i++){
                if(s.charAt(i)=='0'){
                    int fi=i/k;
                    own[fi]=true;
                }
            }
            int ans=0;
            for(int i=0;i<f;i++){
                if(!own[i]){
                    ans++;
                }
            }
            System.out.println(ans);
        }
        sc.close();
    }
}
