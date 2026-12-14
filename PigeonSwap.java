import java.util.*;
public class PigeonSwap {
    public static void swap(int a,int b,int[]arr){
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;

    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int Q=sc.nextInt();
        int []ploc=new int[n+1];
        int []nloc=new int[n+1];
        int []swappedloc=new int[n+1];
        for(int i=1;i<=n;i++){
            ploc[i]=i;
            nloc[i]=i;
            swappedloc[i]=i;
        }
        while(Q-->0){
            int q=sc.nextInt();
            if(q==1){
                int p=sc.nextInt();
                int dest=sc.nextInt();
                ploc[p]=swappedloc[dest];
            }
            else if(q==2){
                int a=sc.nextInt();
                int b=sc.nextInt();
                int actualA=swappedloc[a];
                int actualB=swappedloc[b];
                swap(actualA,actualB,nloc);
                swap(a,b,swappedloc);
            }
            else{
                int p=sc.nextInt();
                System.out.println(nloc[ploc[p]]);
            }
        }

    }
}
