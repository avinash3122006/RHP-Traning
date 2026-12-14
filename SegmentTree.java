import java.util.*;

public class SegmentTree {
    final static int inf=Integer.MAX_VALUE;
    public static int find(int[]seg,int node,int nl,int nr,int ql,int qr){
        if(ql>nr || nl>qr) return inf;
        if(nl>=ql && nr<=qr) return seg[node];
        int mid=(nl+nr)/2;
        int lmin=find(seg,2*node,nl,mid,ql,qr);
        int rmin=find(seg,2*node+1,mid+1,nr,ql,qr);
        return Math.min(lmin,rmin);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int Q=sc.nextInt();
        int newN=1;
        while(newN<N){
            newN=newN*2;
        }
        int seg[]=new int[newN+newN];
        Arrays.fill(seg,inf);
        for(int i=newN;i<newN+N; i++){
            seg[i]=sc.nextInt();
        }
        for(int i=newN-1;i>0;i--){
            seg[i]=Math.min(seg[2*i],seg[2*i+1]);
        }
        N=newN;
        while(Q-->0){
            int ql=sc.nextInt();
            int qr=sc.nextInt();
            System.out.println(find(seg,1,1,N,ql,qr));
        }

    }
}

