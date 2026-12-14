import java.util.*;
public class BandCount {
    public static int lowerbound(int []arr,int n){
        int l=0;
        int r=arr.length;
        while(l<r){
            int mid=l+(r-l)/2;
            if(arr[mid]>=n){
                r=mid;
            }else{
                l=mid+1;
            }

        }return l;
    }
    public static int upperbound(int []arr,int n){
        int l=0;
        int r=arr.length;
        while(l<r){
            int mid=l+(r-l)/2;
            if(arr[mid]>n){
                r=mid;
            }else{
                l=mid+1;
            }

        }return l;
    }
    public static int dist(int[]arr,int fr,int to){
        int uit=upperbound(arr,to);
        int lit=lowerbound(arr,fr);
        return uit-lit;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int R=sc.nextInt();
        int C=sc.nextInt();
        int N=sc.nextInt();
        int Q=sc.nextInt();
        int rp[]=new int[N];
        int cp[]=new int[N];
        for(int i=0;i<N;i++){
            rp[i]=sc.nextInt();
            cp[i]=sc.nextInt();
        }
        Arrays.sort(rp);
        Arrays.sort(cp);
        while(Q-->0){
            int q=sc.nextInt();
            int fr=sc.nextInt();
            int to=sc.nextInt();
            if(q==1){
                System.out.println(dist(rp,fr,to));
            }else{
                System.out.println(dist(cp,fr,to));
            }
        }
    }
}
