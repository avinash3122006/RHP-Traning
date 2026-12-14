import java.util.*;
public class SkipLight {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int K=sc.nextInt();
        char arr[]=sc.next().toCharArray();
        int ans=0;
        for(int i=0;i<K;i++){
            if(arr[i]=='o'){
                ans++;
            }
        }
        for(int i=K;i<N;i++){
            if(arr[i]=='o' && arr[i-K]=='.'){
                ans++;
            }
        }
        System.out.println(ans);
        sc.close();
    }
}
