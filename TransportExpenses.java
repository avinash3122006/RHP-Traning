import java.util.*;
public class TransportExpenses {
    public static long find(int arr[],long val){
        long s=0;
        for(int n:arr){
            s+=Math.min(n,val);
        }
        return s;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        long m=sc.nextLong();
        int []A=new int[n];
        long sum=0;
        for(int i=0;i<n;i++){
            A[i]=sc.nextInt();
            sum+=A[i];
        }
        if(sum<=m){
            System.out.println("infinite");
            return;
        }
        long lt=0;
        long rt=m;
        long ans=m;
        while(lt<rt){
            long mid=lt+(rt-lt)/2;
            long Ssum=find(A,mid);
            if(Ssum<=m){
                ans=mid;
                lt=mid+1;
            }
            else{
                rt=mid;
            }

        }
        System.out.println(ans);


    }
}
