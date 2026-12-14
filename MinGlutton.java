import java.util.*;
public class MinGlutton {
    public static int minfind(Integer []arr,long limit){
        int cnt=0;
        int n=arr.length;
        while(limit>=0 && cnt<n){
            limit-=arr[cnt++];
        }
        return cnt;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        long x=sc.nextLong();
        long y=sc.nextLong();
        Integer sweet[]=new Integer [n];
        Integer salt[]=new Integer[n];
        for(int i=0;i<n;i++){
            sweet[i]=sc.nextInt();

        }
        for(int i=0;i<n;i++){
            salt[i]=sc.nextInt();
        }
        Arrays.sort(sweet,Comparator.reverseOrder());
        Arrays.sort(salt,Comparator.reverseOrder());
        int sweetmin=minfind(sweet,x);
        int saltmin=minfind(salt,y);
        System.out.println(Math.min(sweetmin,saltmin));

    }
}
