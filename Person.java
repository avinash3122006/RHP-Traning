import java.util.*;
public class Person {
    static final int [][]diff={{0,-1,1},{0,1,2},{-1,0,3},{1,0,4}};
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int R=sc.nextInt();
        int C=sc.nextInt();
        char [][]grid =new char[R][C];
        int startr=-1,startc=-1;
        for(int i=0;i<R;i++){
            for(int j=0;j<C;j++){
                grid[i][j]=sc.next().charAt(0);
                if(grid[i][j]=='P'){
                    startr=i;
                    startc=j;
                }
            }
        }
        boolean [][]vis=new boolean[R][C];
        Queue<int[]>q=new LinkedList<>();
        q.add(new int[]{startr,startc,0,0});
        while(!q.isEmpty()){
            int []cur=q.poll();
            int r=cur[0];
            int c=cur[1];
            int d=cur[2];
            int dc=cur[3];
            vis[r][c]=true;
            if(grid[r][c]=='D'){
                System.out.println(dc);
                sc.close();
                return;
                
            }
            for(int k=0;k<4;k++){
                int ar=r+diff[k][0], ac=c+diff[k][1];
                int ad=diff[k][2];
                if(ar>=0 && ar<R && ac>=0 && ac<C && !vis[ar][ac] && grid[ar][ac]!='x'){
                    q.offer(new int[]{ar,ac,ad,(d!=ad)?dc+1:dc});
                }
            }
        }
        System.out.println("Impossible");
        sc.close();

    }
}
