import java.util.*;
public class DMultipleof2019 {
    public static void  main(String[]args){
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int base=2019;
        int rem=0;
        int div=1;
        int n=s.length();
        long cnt=0;
        Map<Integer,Integer> map=new HashMap<>();
        map.put(rem,1);
        for(int i=n-1;i>=0;i--){
            int dig=s.charAt(i)-'0';
            rem=rem+(div*dig);
            rem=rem%base;
            if(map.containsKey(rem)){
                cnt+=map.get(rem);
            }
            map.put(rem,map.getOrDefault(rem, 0)+1);
            div=(div*10)%base;
        }
        System.out.println(cnt);

    }
}
