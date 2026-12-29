import java.util.*;
public class ChrismasTreeDecoration {
    static int  MOD=998244353;
    static int MAXN=51;
    static long fac[]=new long[51];
    static long ifac[]=new long[51];
    public static void initCombo(){
        fac[0]=fac[1]=1;
        for(int i=2;i<MAXN;i++){
            fac[i]=(fac[i-1]*i)%MOD;
        }
        ifac[0]=ifac[1]=1;
        for(int i=2;i<MAXN;i++){
            ifac[i]=MOD-(MOD/i)*(ifac[MOD%i])%MOD;
        }
        for(int i=2;i<MAXN;i++){
            ifac[i]=(ifac[i-1]*ifac[i])%MOD;
        }
    }
    public long nCr(int n,int r){
        if(r<0 || r>n) return 0;
        return (((fac[n]*ifac[n-r])%MOD)*ifac[r])%MOD;

    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        initCombo();
        int T=sc.nextInt();
        while(T-->0){
            int n=sc.nextInt();
            int boxes[]=new int[n];
            long sum=0;
            for(int i=0;i<n;i++) {
                boxes[i]=sc.nextInt();
                sum+=boxes[i];
            }

        }
    }
}
