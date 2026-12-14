import java.util.*;
public class Match_problem {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int q=sc.nextInt();
        int rctr=0;
        char rclr='a';
        int [] counter=new int[n+1];
        char colors[]=new char[n+1];
        boolean tog[]=new boolean[n+1];
        Arrays.fill(colors,'a');
        for(int i=1;i<=n;i++){
            int t=sc.nextInt();
            if(t==1){
                int c=sc.nextInt();
                colors[c]=rclr;
                if(tog[c]){
                    tog[c]=false;
                }else{
                    tog[c]=true;
                    counter[c]=i;
                }

            }else{
                char color=sc.next().charAt(0);
                rctr=i;
                rclr=color;
            }
        }
        for(int i=1;i<=n;i++){
            if(tog[i]){
                System.out.print(colors[i]+" ");
            }else{
                System.out.print(rctr+" ");
            }
        }
    }
}
