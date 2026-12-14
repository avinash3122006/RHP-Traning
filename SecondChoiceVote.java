import java.util.*;
public class SecondChoiceVote {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int M=sc.nextInt();
        int votes[]=new int[N+1];
        Map<Integer,List<Integer>> scm=new HashMap<>();
        for(int i=1;i<=M;i++){
            int fc=sc.nextInt();
            int secc=sc.nextInt();
            votes[fc]++;
            scm.computeIfAbsent(fc, k-> new ArrayList<>()).add(secc);
        }
        List<int[]> cands=new ArrayList<>();
        for(int ctr=1;ctr<=N;ctr++){
            cands.add(new int[]{votes[ctr],ctr});
        }
        Collections.sort(cands,(a,b)->{
            int result=Integer.compare(b[0],a[0]);
            if(result==0){
                return Integer.compare(a[1],b[1]);
            }return result;
        });
        for(int k=1;k<=N;k++){
            int[]win=cands.get(0);
            if(win[1]==k){
                win=cands.get(1);
            }
            int[] temp=new int[N+1];
            List<Integer> list=scm.get(k);
            if(list==null){
                System.out.println(win[1]);
                continue;
            }
            for(int seconcand:list){
                temp[seconcand]++;
                if(votes[seconcand]+temp[seconcand] > win[0]+temp[1]){
                    win=new int[]{votes[seconcand]+temp[seconcand],seconcand};
                }else if(votes[seconcand]+temp[seconcand] == win[0]+temp[1] && seconcand<win[1]){
                    win=new int[]{votes[seconcand]+temp[seconcand],seconcand};
                }
            }
            System.out.println(win[1]);
        }
    }
}
