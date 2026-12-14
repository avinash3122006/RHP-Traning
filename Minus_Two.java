import java.util.*;
public class Minus_Two {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int q=sc.nextInt();
        while(q-->0){
            int n=sc.nextInt();
            int odd=0;
            int eoddq=0;
            int eevenq=0;
            for(int i=0;i<n;i++){
                int t=sc.nextInt();
                if(t%2!=0){
                    odd++;
                }else{
                    int qo=t/2;
                    if(qo%2!=0){
                        eoddq++;
                    }else{
                        eevenq++;
                    }
                }
            }
            int ans=0;
            ans=Math.max(odd,eoddq);
            ans=Math.max(ans,eevenq);
            System.out.println(ans);
        }
        sc.close();
    }
}
