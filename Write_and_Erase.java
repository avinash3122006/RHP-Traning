import java.util.*;
public class Write_and_Erase {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Map<Integer,Integer> list=new HashMap<>();
        for(int i=0;i<n;i++){
            int a=sc.nextInt();
            if(list.containsKey(a)){
                int pre=list.get(a);
                list.put(a,pre+1);
                continue;
            }
            list.put(a,1);
        }
        int ans=0;
        for(int k:list.keySet()){
            if((list.get(k)%2) ==1){
                ans++;
            }
        }
        System.out.println(ans);
        sc.close();
    }
}
