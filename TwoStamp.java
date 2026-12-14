import java.util.*;
public class TwoStamp {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int M=sc.nextInt();
        List<int[]> sor=new ArrayList<>();
        List<int[]> dest=new ArrayList<>();
        for(int i=0;i<N;i++){
            int x=sc.nextInt();
            int y=sc.nextInt();
            sor.add(new int[]{x,y});
        }
        for(int i=0;i<M;i++){
            int x=sc.nextInt();
            int y=sc.nextInt();
            dest.add(new int[]{x,y});
        }
        sor.sort(Comparator.comparingInt((int[]arr) -> arr[0]).thenComparingInt(arr -> arr[1]));
        dest.sort(Comparator.comparingInt((int[]arr) -> arr[0]).thenComparingInt(arr -> arr[1]));
        Set<int[]> target=new TreeSet<>();
        for(int i=0;i<M;i++){
            target.add(dest.get(i));
        }
        int x1=dest.get(0)[0]-sor.get(0)[0];
        int y1=dest.get(0)[1]-sor.get(0)[1];
        int x2=dest.get(M-1)[0]-sor.get(N-1)[0];
        int y2=dest.get(M-1)[1]-sor.get(N-1)[1];
        Set<int[]> st=new TreeSet<>();
        for(int i=0;i<M;i++){
            int []p1={dest.get(i)[0]+x1,dest.get(i)[1]+y1};
            int []p2={dest.get(i)[0]+x2,dest.get(i)[1]+y2};
            if(target.contains(p1) || target.contains(p2)){
                st.add(p1);
                st.add(p2);
            }
        }
        if(st.size()!=target.size()){
            System.out.println("-1");
            return;
        }
        System.out.println("2");
        System.out.println(x1+" "+y1);
        System.out.println(x2+" "+y2);
    }
}
