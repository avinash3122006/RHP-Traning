import java.util.*;
public class SelfStoppingShower {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int K=sc.nextInt();
        int T=sc.nextInt();
        int A[]=new int[N];
        for(int i=0;i<N;i++){
            A[i]=sc.nextInt();
        }
        Arrays.sort(A);
        int till=0;
        int ans=0;
        for(int pt:A){
            if(till<T && till<pt){
                int gap=Math.min(T,pt)-till;
                ans+=(gap-1)/K + 1;

            }
            till=pt+K;
        }
        if(till<T){
            int gap=T-till;
            ans+=(gap-1)/K + 1;
        }
        System.out.println(ans);
    }
}
