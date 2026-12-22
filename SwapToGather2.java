import java.util.*;
public class SwapToGather2 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String s=sc.next();
        int oc=0;
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='1'){
                oc++;
            }
        }
        int winc=0;
        for(int i=0;i<oc;i++){
            if(s.charAt(i)=='0'){
                winc++;
            }
        }
        int ans=winc;
        for(int end=oc;end<n;end++){
            if(s.charAt(end-oc)=='0') winc--;
            if(s.charAt(end)=='0') winc++;
            ans=Math.min(ans,winc);
        }
        System.out.println(ans);
    }
}
