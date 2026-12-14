import java.util.*;
public class Sign_Prefix_Sum {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int q=sc.nextInt();
        while(q-->0){
            int n=sc.nextInt();
            String s=sc.next();
            if(s.charAt(0)=='0'|| s.contains("00")){
                System.out.println("-1");
                continue;
            }
            int ans=-1;
            if(s.contains("+-") || s.contains("-+")){
                if(s.contains("+--+") || s.contains("-++-")){
                    ans=3;
                }else{
                    ans=2;
                }
            }
            else{
                ans=1;
                for(int i=0;i<n;i+=2){
                    if(s.charAt(i)=='0'){
                        ans=2;
                        break;
                    }
                }
            }
            System.out.println(ans);
        }
        sc.close();
    }
}
