import java.util.*;
public class unbelievable_array {
    public static void join(int[] ldr,int lt,int rt){
        ldr[find(ldr,lt)]=find(ldr,rt);
    }
    public static int find(int[] ldr,int node){
        if(ldr[node]!=node){
            ldr[node]=find(ldr,ldr[node]);
        }
        return ldr[node];
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int crt =sc.nextInt();
        int n=sc.nextInt();
        int q=sc.nextInt();
        int[] arr=new int[n+1];
        int[] ldr=new int[n+1];
        Map<Integer,Integer> vlm=new HashMap<>();
        Map<Integer,Integer> lvm=new HashMap<>();
        for(int i=1;i<=n;i++){
            arr[i]=sc.nextInt();
            if(!vlm.containsKey(arr[i])){
                vlm.put(arr[i],i);
                lvm.put(i,arr[i]);
            }
            ldr[i]=vlm.get(arr[i]);


        }
        System.out.println("Case "+crt++ +":");
        while(q-->0){
            int t=sc.nextInt();
            if(t==1){
                int x=sc.nextInt();
                int y=sc.nextInt();
                if(x==y) continue;
                if(!vlm.containsKey(x)) continue;
                if( vlm.containsKey(y)){
                    int xldr=vlm.get(x);
                    int yldr=vlm.get(y);
                    join(ldr,xldr,yldr);
                    lvm.remove(xldr);
                    vlm.remove(x);
                    
                }else{
                    int xldr=vlm.get(x);
                    lvm.replace(xldr,y);
                    vlm.remove(x);
                    vlm.put(y,xldr);
                }
            }
            else{
                int idx=sc.nextInt();
                System.out.println(lvm.get(find(ldr,idx)));
            }
        }
        sc.close();


    }
}
