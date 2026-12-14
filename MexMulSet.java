import java.util.*;
public class MexMulSet {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int q=sc.nextInt();
        while(q-->0){
            int n=sc.nextInt();
            int arr[]=new int[n];
            List<Integer> zi=new ArrayList<>();
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
                if(arr[i]==0){
                    zi.add(i);
                }
            }
            if(zi.size()==1){
                System.out.println("NO");
                continue;
            }
            StringBuilder sb=new StringBuilder();
            for(int i=0;i<n;i++){
                sb.append('C');
            }
            if(zi.size()>0){
                int fzi=zi.get(0);
                sb.setCharAt(fzi,'B');
                for(int i=1;i<zi.size();i++){
                    sb.setCharAt(zi.get(i), 'A');
                }

            }
            System.out.println("YES");
            System.out.println(sb.toString());
        }
        sc.close();
    }
}
