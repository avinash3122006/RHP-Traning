import java.util.*;
public class Carrot_ChopHard {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int q=sc.nextInt();
        while(q-->0){
            int n=sc.nextInt();
            int m=sc.nextInt();
            int cnt[]=new int[m+1];
            for(int i=1;i<=n;i++){
                int curr=sc.nextInt();
                cnt[curr]++;
            }
            int psum[]=new int[m+1];
            for(int i=1;i<=m;i++){
                psum[i]=psum[i-1]+cnt[i];
            }
            long ans[]=new long[m+1];
            for(int cut=1;cut<=Math.min(m,18);cut++){
                long maxc=0;
                for(int x=1;x<=m;x++){
                    long currc=0;
                    for(int mul=1;mul*x<=m;mul++){
                        int lt=mul*x,rt=lt+x-1;
                        currc+=Math.min((long)1*mul,((long)1<<cut)-1)*(psum[Math.min(rt,m)]-psum[lt-1]);
                    }
                    if(((long)1<<cut)*x<=m){
                        currc+=cnt[(1<<cut)*x];
                    }
                    maxc=Math.max(maxc,currc);
                }
                ans[cut]=maxc;
            }
            for(int i=1;i<=m;i++){
                System.out.print(ans[Math.min(i,18)]+" ");
            }System.out.println();
        }
    }
}
