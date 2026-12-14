import java.util.*;
public class Wrapping_Choclate {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int []cl=new int[n+1];
        int []bl=new int[m+1];
        List<int[]>clist=new ArrayList<>();
        for(int i=1;i<=n;i++){
            int cw=sc.nextInt();
            clist.add(new int[]{cw,-i});
        }
        for(int i=1;i<=n;i++) cl[i]=sc.nextInt();
        for(int i=1;i<=m;i++){
            int bw=sc.nextInt();
            clist.add(new int []{bw,i});
        }
        for(int i=1;i<=m;i++) bl[i]=sc.nextInt();
        clist.sort(Compa);
        sc.close();
    }
}
