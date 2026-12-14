import java.util.*;
public class Melonpan {
    final static int []diff={0,1,0,-1,0};
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int [][]grid=new int[N][N];
        for(int i=0;i<N;i++){
            for(int j=0;j<N;j++){
                grid[i][j]=sc.nextInt();
            }
        }
        Queue<int[]> q=new LinkedList<>();
        boolean vis[][]=new boolean[N][N];
        q.offer(new int[]{0,0,1});
        vis[0][0]=true;
        while(!q.isEmpty()){
            int a[]=q.poll();
            int r=a[0],c=a[1],steps=a[2];
            if(N-1 == r && N-1 == c){
                System.out.println(steps);
                sc.close();
                return;
            }
            int cn=steps+1;
            for(int k=0;k<4;k++){
                int ar=r+diff[k],ac=c+diff[k+1];
                if(ar>=0 && ar<N && ac>=0 && ac<N && !vis[ar][ac]){
                    if(cn%2==0 && grid[ar][ac]<grid[r][c]){
                        q.offer(new int[]{ar,ac,steps+1});
                        vis[ar][ac]=true;
                    }
                    if(cn%2 !=0 && grid[ar][ac]>grid[r][c]){
                        q.offer(new int[]{ar,ac,steps+1});
                        vis[ar][ac]=true;
                    }
                }
            }

        }System.out.println("-1");
        sc.close();

    }
}
