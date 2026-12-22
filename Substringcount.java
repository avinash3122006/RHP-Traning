import java.util.*;
public class Substringcount {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        Map<Character,Integer> freqMap=new HashMap<>();
        for(int i=0;i<s.length();i++){
            freqMap.put(s.charAt(i),freqMap.getOrDefault(s.charAt(i), 0)+1);
        }
        long ans=0;
        for(char c:freqMap.keySet()){
            int freq=freqMap.get(c);
            if(freq>1){
                ans+=(freq*(freq-1))/2;
            }
        }
        System.out.println(ans);
    }
}
