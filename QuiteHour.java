import java.util.*;
public class QuiteHour {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        while(T-->0){
            int arr[]=new int[5];
            for(int i=0;i<5;i++){
                arr[i]=sc.nextInt();
            }
            int st=arr[0];
            int t=arr[4]-1;
            if(st>=arr[2] && st<=arr[3]){
                st=arr[3]+1;
            }
            while(t-->0){
                if(st+arr[1]>=arr[2] && st+arr[1]<=arr[3]){
                    st=arr[3]+1;
                }else{
                    st+=arr[1];
                }
            }
            System.out.println(st);
        }
    }
}
