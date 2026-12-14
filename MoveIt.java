import java.util.*;
public class MoveIt{
    public static void main(String[]args){

        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int []marr=new int[n+1];
        int tw=0;
        int arr[]=new int[n+1];
        for(int i=1;i<=n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=1;i<=n;i++){
            int w=sc.nextInt();
            marr[arr[i]]=Math.max(marr[arr[i]],w);
            tw+=w;
        }
        for(int i=1;i<=n;i++){
            if(marr[i]!=0){
                tw-=marr[i];
            }
        }
        System.out.println(tw);

    }

}
