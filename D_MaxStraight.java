import java.util.*;
public class D_MaxStraight {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Map<Integer,Integer>sublenmap=new HashMap<>();
        for(int i=0;i<n;i++){
            int num=sc.nextInt();
            if(sublenmap.containsKey(num-1)){
                sublenmap.put(num,sublenmap.get(num-1)+1);
            }else{
                sublenmap.put(num,1);
            }
        }
        long ans=0;
        for(int key:sublenmap.keySet()){
            ans=Math.max(ans,(int)sublenmap.get(key));
        }
        System.out.println(ans);
    }
}
