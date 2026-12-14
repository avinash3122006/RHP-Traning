import java.util.*;
public class Treasure_Map {

    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int q=sc.nextInt();
        while(q-->0){
            int n=sc.nextInt();
            int arr[]=new int[n+1];
            int psum[]=new int[n+1];
            for(int i=1;i<=n;i++){
                arr[i]=sc.nextInt();
                if(arr[i]>0){
                    psum[Math.max(1,i-arr[i]+1)]++;
                
                if(i+arr[i]<=n){
                    psum[i+arr[i]]--;
                }
            }
            }
            for(int i=1;i<=n;i++){
                psum[i]+=psum[i-1];
            }
            boolean p=false;
            StringBuilder ans=new StringBuilder();
            for(int i=1;i<=n;i++){
                if(arr[i]==-1){
                    boolean valid =false;
                    if(i-arr[i] >=1 && psum[i-arr[i]]==0) valid=true;
                    if(i+arr[i]<=n && psum[i+arr[i]]==0) valid=true;
                    if(!valid){
                        System.out.println("-1");
                        p=true;
                        break;
                    }
                }
                ans.append(psum[i]==0?'1':'0');

            }
            if(!p){
                System.out.println(ans.toString());
            }
        }
        sc.close();
    }
}