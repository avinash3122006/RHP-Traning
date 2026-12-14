import java.util.*;
public class DisJoin_Set {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int []ldr=new int[n+1];
        List<int[]> elist=new ArrayList<>();
        for(int i=1;i<=n;i++){
            ldr[i]=i;
        }
        for(int e=0;e<m;e++){
            int lt=sc.nextInt();
            int rt=sc.nextInt();
            elist.add(new int[]{lt,rt});
            join(ldr,lt,rt);
        }
        Set<Integer> set=new HashSet<>();
        for(int i=1;i<=n;i++){
            set.add(find(ldr,i));
        }
        System.out.println(set.size());
        sc.close();
    }
    private static void join(int [] ldr,int lt,int rt){
        int ldlt=find(ldr,lt);
        int ldrt=find(ldr,rt);
        ldr[ldrt]=ldr[ldlt];
        
    }
    private static int find (int []ldr,int node){
        if(ldr[node]!=node){
            ldr[node]=find(ldr,ldr[node]);
        }
        return ldr[node];
    }
}
