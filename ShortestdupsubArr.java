import java.util.*;
public class ShortestdupsubArr {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Map<Integer,Integer> map=new HashMap<>();
        int mini=Integer.MAX_VALUE;
        boolean found=false;
        for(int i=1;i<=n;i++){
            int cur=sc.nextInt();
            if(map.containsKey(cur)){
                int dist=i-map.get(cur)+1;
                mini=Math.min(mini,dist);
                found=true;
            }
            map.put(cur,i);
        }
        if(found){
            System.out.println(mini);
        }else{
            System.out.println("-1");
        }
    }
}
