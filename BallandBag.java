import java.util.*;
public class BallandBag {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int Q=sc.nextInt();
        Map<Integer,Integer>fmap=new HashMap<>();
        Set<Integer> set=new HashSet<>();
        while(Q-->0){
            int q=sc.nextInt();
            if(q==1){
                int x=sc.nextInt();
                set.add(x);
                fmap.put(x,fmap.getOrDefault(x, 0)+1);

            }else if(q==2){
                int x=sc.nextInt();
                fmap.put(x,fmap.get(x)-1);
                if(fmap.get(x)==0){
                    set.remove(x);
                }
            }else{
                System.out.println(set.size());
            }
        }
    }
}
