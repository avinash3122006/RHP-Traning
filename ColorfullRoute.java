import java.util.*;
public class ColorfullRoute {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int M=sc.nextInt();
        Map<Integer,List<Integer>> g=new LinkedHashMap<>();
        List<int[]> roads=new ArrayList<>();
        for(int r=0;r<M;r++){
            int u=sc.nextInt();
            int v=sc.nextInt();
            int clr=sc.nextInt();
            roads.add(new int[]{u,v,clr});
            List<Integer>list=g.get(u);
            if(list==null){
                list=new ArrayList<>();
            }
            list.add(r);
            g.put(u,list);
        }
        Queue<int[]> q=new LinkedList<>();
        q.offer(new int[]{1,-1});
        int steps=-1;
        while(!q.isEmpty()){
            steps++;
            int qsize= q.size();
            for(int i=1;i<qsize;i++){
                int []p=q.poll();
                int city=p[0];
                int color=p[1];
                if(city==N){
                    System.out.println(steps);
                    return;

                }
                List<Integer>nv=new ArrayList<>();
                for(int r:g.get(city)){
                    int ocity=roads.get(r)[1];
                    int clr=roads.get(r)[2];
                    if(clr!=color){
                        q.offer(new int[]{ocity,clr});
                    }else{
                        nv.add(r);
                    }
                }
                g.put(city,nv);
            }
        }
        System.out.println("-1");
    }
}
