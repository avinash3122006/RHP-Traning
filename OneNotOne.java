import java.util.*;
public class OneNotOne {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int q=sc.nextInt();
        while(q-->0){
            int n=sc.nextInt();
            int arr[]=new int [n];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            int l=0;
            int r=n-1;
            for(int i=0;i<n;i++){
                if(arr[i]!=0){
                    l=i;
                    break;
                }
            }
            for(int i=n-1;i>=0;i--){
                if(arr[i]!=0){
                    r=i;
                    break;
                }
            }if(arr[l]==-1){
                arr[l]=1;
            }
            if(arr[r]==-1){
                arr[r]=1;
            }
            for(int i=l+1;i<r;i++){
                if(arr[i]==-1){
                    arr[i]=0;
                }
            }
            for(int i=0;i<n;i++){
                System.out.print(arr[i]+" ");
            }System.out.println();
        }
    }
}
