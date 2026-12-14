import java.util.*;
public class GhostAnt {
    public static int lowerbound(List<Long> arr,long n){
        int l=0;
        int r=arr.size();
        while(l<r){
            int mid=l+(r-l)/2;
            if(arr.get(mid)>=n){
                r=mid;
            }else{
                l=mid+1;
            }
        }
        return l;
    }
    public static int upperbound(List<Long> arr,long n){
        int l=0;
        int r=arr.size();
        while(l<r){
            int mid=l+(r-l)/2;
            if(arr.get(mid)>n){
                r=mid;
            }else{
                l=mid+1;
            }
        }
        return l;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int t=sc.nextInt();
        String s=sc.next();
        List<Long> neg=new ArrayList<>();
        List<Long> pos=new ArrayList<>();
        for(int i=0;i<n;i++){
            long ant=sc.nextLong();
            if(s.charAt(i)=='0'){
                neg.add(ant);
            }else{
                pos.add(ant);
            }
        }
        Collections.sort(neg);
        long ans=0;
        for(int i=0;i<pos.size();i++){
            int lb=lowerbound(neg, pos.get(i));
            int ub=upperbound(neg, pos.get(i)+t+t);
            ans+=ub-lb;
        }
        System.out.println(ans);

    }
}
