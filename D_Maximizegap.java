import java.util.*; 
public class D_Maximizegap {

    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int k=sc.nextInt();
        List<int []>list=new ArrayList<>();
        for(int i=0;i<n;i++){
            int l=sc.nextInt();
            int r=sc.nextInt();
            list.add(new int[]{l,r});
        }

        list.sort((a,b)-> a[1]-b[1]);

        int lt=0;
        int rt=1000000001;
        while(lt+1<rt){
            int mid=(lt+rt)/2;
            int cnt=1;
            int till=list.get(0)[1]+mid;
            for(int i=1;i<n;i++){
                if(list.get(i)[0]>=till){
                    cnt++;
                    till=list.get(i)[1]+mid;
                }
            }
            if(cnt>=k){
                lt=mid;
            }else{
                
                rt=mid;
            }
        }
        if(lt<=0){
            System.out.println(-1);
            
        }
        else{
            System.out.println(lt);
        }


    }
}
