import java.util.*;
public class PigeonHoleQuery {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int Q=sc.nextInt();
        int narr[]=new int[n+1];
        int parr[]=new int[n+1];
        for(int i=1;i<=n;i++){
            narr[i]=1;
            parr[i]=i;
        }
        int ans=0;
        while(Q-->0){
            int q=sc.nextInt();
            if(q==1){
                int p=sc.nextInt();
                int nest=sc.nextInt();
                int pn=parr[p];
                if(--narr[pn]==1){
                    ans--;
                }
                parr[p]=nest;
                if(++narr[nest]==2){
                    ans++;
                }
            }else{
                System.out.println(ans);
            }

        }
    }
}
