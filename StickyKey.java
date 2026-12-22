import java.util.*;
public class StickyKey {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        while(T-->0){
            int n=sc.nextInt();
            String s=sc.next();
            int lt=0;
            int ans=0;
            int rt=0;
            while(rt<=n){
                if(s.charAt(lt)!=s.charAt(rt) && rt-lt>1){
                    lt=rt;
                    rt++;
                    ans++;
                }
                rt++;
            }
            ans+=s.charAt(lt)==s.charAt(n)?1:0;
            System.out.println(ans);
        }
    }
}
