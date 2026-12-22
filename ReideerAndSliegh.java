import java.util.*;
public class ReideerAndSliegh {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        while(T-->0){
            int n=sc.nextInt();
            List<int[]> reideer=new ArrayList<>();
            long reiwt=0;
            long pullpow=0;
            for(int i=0;i<n;i++){
                int w=sc.nextInt();
                int p=sc.nextInt();
                reideer.add(new int[]{w+p,p,w});
                reiwt+=w;
            }
            Collections.sort(reideer,(a,b)->{
                int result=Integer.compare(b[0],a[0]);
                if(result==0){
                     result=Integer.compare(b[1],a[1]);
                    if(result==0){
                        return Integer.compare(b[2],a[2]);
                    }
                    return result;
                }
                return result;
            
            });
            int ans=n;
            for(int i=0;i<n && pullpow<reiwt;i++){
                ans--;
                reiwt-=reideer.get(i)[2];
                pullpow+=reideer.get(i)[1];
            }
            System.out.println(ans);



        }
    }
}
