import java.util.*;
public class ProductionSnowmen {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        while(T-->0){
            int n=sc.nextInt();
            int a[]=new int[n];
            int b[]=new int[n];
            int c[]=new int[n];
            for(int i=0;i<n;i++) a[i]=sc.nextInt();
            for(int i=0;i<n;i++) b[i]=sc.nextInt();
            for(int i=0;i<n;i++) c[i]=sc.nextInt();
            long ans=0,abmatch=0,bcmatch=0;
            for(int sh=0;sh<n;sh++){
                boolean match=true;
                for(int ai=0;ai<n;ai++){
                    if(a[ai]>=b[(sh+ai)%n]){
                        match=false;
                        break;
                    }
                }
                if(match) abmatch++;
            }
            for(int sh=0;sh<n;sh++){
                boolean match=true;
                for(int bi=0;bi<n;bi++){
                    if(b[bi]>=c[(sh+bi)%n]){
                        match=false;
                        break;
                    }
                }
                if(match) bcmatch++;
            }
            ans=n*abmatch*bcmatch;
            System.out.println(ans);
        }
    }
}
