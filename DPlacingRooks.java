import java.util.*;
public class DPlacingRooks {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        Map<Integer,Integer> rmap=new HashMap<>();
        Map<Integer,Integer> cmap=new HashMap<>();
        boolean [] remove=new boolean[m];
        for(int i=0;i<m;i++){
            int r=sc.nextInt();
            int c=sc.nextInt();
            if(rmap.containsKey(r)){
                remove[rmap.get(r)]=true;
            }rmap.put(r,i);
            if(cmap.containsKey(c)){
                remove[cmap.get(c)]=true;
            }cmap.put(c,i);
        }
        int cnt=0;
        for(int i=0;i<m;i++){
            if(!remove[i]){
                cnt++;
            }
        }System.out.println(cnt);

    }
}
