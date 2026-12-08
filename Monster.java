import java.util.*;
public class Monster {
    final static int inf=Integer.MAX_VALUE;
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        List<int[]> mons=new ArrayList<>();
        for(int i=0;i<N;i++){
            int l=sc.nextInt();
            int p=sc.nextInt();
            mons.add(new int[]{l,p});
        }
        long[] levmin=new long[6001];
        Arrays.fill(levmin,inf);
        levmin[0]=0;
        levmin[1]=0;
        int maxlevl=1;
        for(int m=0;m<N-1;m++){
            int cml=mons.get(m)[0];
            if(cml>maxlevl)continue;
            for(int lev=maxlevl;lev>=cml;lev--){
                long curr=levmin[lev] + mons.get(m)[1];
                levmin[lev+1]=Math.min(levmin[lev+1],curr);
            }
            maxlevl++;
        }
        int need=mons.get(N-1)[0];
        if(maxlevl>=need){
            System.out.println(levmin[need]+mons.get(N-1)[1]);
            sc.close();
            return;
        }
        System.out.println("-1");
        sc.close();
    }
}
