import java.util.*;
public class ABC {
    public static int find(String s,int N){
        int ac = 0;
        int bc = 0;
        int cc = 0;
        for(int i=0;i<N;i++){
            if(s.charAt(i)=='A') ac++;
            if(s.charAt(i)=='B') bc++;
            if(s.charAt(i)=='C') cc++;
            if(ac>0 && bc>0 && cc>0){
                return i;
            }

        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String s=sc.next();
        int lt=find(s,n);
        String rev= new StringBuilder(s).reverse().toString();
        int rt=(n-1)-find(rev,n);
        long ans=0;
        int cnt[]=new int[3];
        if(lt<rt){
            for(int st=lt+1,end=lt+1;end<rt;end++){
                cnt[s.charAt(end)-'A']++;

                while(st<end && cnt[0]>0 && cnt[1]>0 && cnt[2]>0){
                    ans+=rt-end;
                    cnt[s.charAt(st)-'A']--;
                    st++;

                }
            }
        }System.out.println(ans);
    }
}
