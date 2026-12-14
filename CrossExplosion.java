import java.util.*;
public class CrossExplosion {
    public static int lowerbound(List<Integer> arr,int n){
        int l=0;
        int r=arr.size()-1;
        while(l<r){
            int mid=l+(r-l)/2;
            if(arr.get(mid)>=n){
                r=mid;
            }else{
                l=mid+1;
            }
        }return l;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int H=sc.nextInt();
        int W=sc.nextInt();
        int Q=sc.nextInt();
        List<Integer>[] R=new ArrayList[H+1];
        List<Integer>[] C=new ArrayList[W+1];
        for(int i=1;i<=H;i++){
            R[i]=new ArrayList<>();
            for(int j=1;j<=W;j++){
                R[i].add(j);
                if(C[j]==null){
                    C[j]=new ArrayList<>();
                }
                C[j].add(i);
            }
        }

    }
}
