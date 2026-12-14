import java.util.*;
public class Remove_Append {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int q=sc.nextInt();
        int arr[]=new int[n+1];
        for(int i=1;i<=n;i++){
            int cur=sc.nextInt();
            arr[cur]=i;
        }
        int npos=n+1;
        while(q-->0){
            int a=sc.nextInt();
            arr[a]=npos;
            npos++;
        }
        Map<Integer,Integer> ans=new TreeMap<>();
        for(int val=1;val<=n;val++){
            ans.put(arr[val],val);
        }
        for(int pos:ans.keySet()){
            System.out.print(ans.get(pos)+" ");
        }
        System.out.println();
        sc.close();

    }
}
