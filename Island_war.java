import java.util.*;
public class Island_war {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int q=sc.nextInt();
        List<int[]> list=new ArrayList<>();
        for(int i=0;i<q;i++){
            int lt=sc.nextInt();
            int rt=sc.nextInt();
            list.add(new int[]{rt,lt});
        }
        list.sort((x,y)-> Integer.compare(x[0], y[0]));
        int c=0,rtmax=0;
        for(int arr[]:list){
            int lt=arr[1];
            int rt=arr[0];
            if(lt>=rtmax){
                rtmax=rt;
                c++;
            }
        }
        System.out.println(c);
        sc.close();
    }
}
