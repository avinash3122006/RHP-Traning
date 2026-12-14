import java.util.*;

public class RabbitCarrot2 {
    final static int[][]diff={{0,1},{0,-1},{-1,0},{1,0},{1,1},{-1,-1},{-1,1},{1,-1}};
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int R=sc.nextInt();
        int C=sc.nextInt();
        sc.nextLine();
        char [][]grid=new char[R][C];
        boolean vis[][]=new boolean[R][C];
        Queue<int[]> q=new LinkedList<>();
        for(int i=0;i<R;i++){
            String s=sc.nextLine().replace(" ","");
            for(int j=0;j<C;j++){
                grid[i][j]=s.charAt(j);
                if(grid[i][j]=='R'){
                    q.offer(new int[]{i,j,0});
                    vis[i][j]=true;
                }
            }
        }

        int steps=-1;
        while(!q.isEmpty()){
            steps++;
            int qsize=q.size();
            for(int i=0;i<qsize;i++){
                int a[]=q.poll();
                int r=a[0];
                int c=a[1];
                if(grid[r][c]=='C'){
                    System.out.println(steps);
                    sc.close();
                    return;
                }
                for(int k=0;k<8;k++){
                    int ar=r+diff[k][0],ac=c+diff[k][1];
                    if(ar>=0 && ar<R && ac>=0 && ac<C && (grid[ar][ac]=='0' || grid[ar][ac]=='C')&& !vis[ar][ac] ){
                        q.offer(new int[]{ar,ac});
                        vis[ar][ac]=true;
                    }
                }
            }

        }System.out.println("carrot is not found");
        sc.close();
    }
}
