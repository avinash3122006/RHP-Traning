import java.util.*;
public class PawnLine {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        while(T-->0){
            long ans=0;
            int  n=sc.nextInt();
            int R[]=new int[n];
            for(int i=0;i<n;i++) R[i]=sc.nextInt();
            for(int lt=0,rt=n-1;lt<n-1 && rt>0;lt++,rt--){
                if(!(R[lt]-R[lt+1]<=1 && R[lt]-R[lt+1]>=-1)){
                    int top=Math.min(R[lt],R[lt+1]);
                    if(top==R[lt]){
                        ans+=R[lt+1]-(R[lt]+1);
                        R[lt+1]=R[lt]+1;
                    }else{
                        ans+=R[lt]-(R[lt+1]+1);
                        R[lt]=R[lt+1]+1;
                    }
                }
                if(!(R[rt]-R[rt-1]<=1 && R[rt]-R[rt-1]>=-1)){
                    int top=Math.min(R[rt],R[rt-1]);
                    if(top==R[rt]){
                        ans+=R[rt-1]-(R[rt]+1);
                        R[rt-1]=R[rt]+1;
                    }else{
                        ans+=R[rt]-(R[rt-1]+1);
                        R[rt]=R[rt-1]+1;
                    }
                }
            }
            System.out.println(ans);
        }
    }
}
