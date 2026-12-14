import java.util.*;
public class RangeSetInsQuery {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int q=sc.nextInt();
        int sdp[]=new int[n+2];
        Map<Integer,List<int[]>> map=new LinkedHashMap<>();
        for(int i=0;i<q;i++){
            int l=sc.nextInt();
            int r=sc.nextInt();
            int val=sc.nextInt();
            List<int[]>pList=map.get(val);
            if(pList==null){
                pList=new ArrayList<>();
            }
            pList.add(new int[]{l,r});
            map.put(val,pList);
        }
        for(int val=1;val<=q;val++){
            if(map.get(val)==null) continue;
            List<int[]>list=map.get(val);
            list.sort(Comparator.comparingInt((int[]arr)->arr[0]).thenComparingInt(arr->arr[1]));
            int lt=list.get(0)[0];
            int r=list.get(0)[1];
            for(int i=0;i<list.size()-1;i++){
                int rt=list.get(i)[1];
                int nl=list.get(i+1)[0];
                if(nl<=rt+1){
                    r=Math.max(rt,list.get(i+1)[1]);
                }
            }
            sdp[lt]++;
            sdp[r+1]--;

        }
        int ans=0;
        for(int i=1;i<=n;i++){
            ans+=sdp[i];
            System.out.print(ans+" ");
        }
    }
}
