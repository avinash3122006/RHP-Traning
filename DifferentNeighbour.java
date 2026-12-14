import java.util.*;
public class DifferentNeighbour {
    final static int inf=Integer.MAX_VALUE;
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int c[]=new int[N+1];
        int lt[]=new int[N+1];
        int rt[]=new int[N+1];
        Arrays.fill(lt,inf);
        Arrays.fill(rt,inf);
        for(int i=1;i<N+1;i++){
            c[i]=sc.nextInt();
        }
        for(int st=1,end=1;end<=N;end++){
            if(c[st]!=c[end]){
                for(int i=st;i<end;i++){
                    lt[i]=end-i;
                }
                st=end;
            }
        }
        for(int st=N,end=N;end>0;end--){
            if(c[st]!=c[end]){
                for(int i=st;i>end;i--){
                    rt[i]=i-end;
                }
                st=end;
            }
        }
        for(int i=1;i<=N;i++){
            System.out.print(Math.min(lt[i],rt[i])+" ");
        }
    }
}
