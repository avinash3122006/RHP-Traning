import java.util.*;
public class Lazy_faith {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int q=sc.nextInt();
        long s[]=new long[a];
        long t[]=new long[b];
        for(int i=0;i<a;i++) s[i]=sc.nextLong();
        for(int i=0;i<b;i++) t[i]=sc.nextLong();
        Arrays.sort(s);
        Arrays.sort(t);
        while(q-->0){
            long pt=sc.nextLong();
            long ans=0;
            int si=lowerBound(s,pt);
            long sr=s[si];
            long sl=(sr!=s[0]?s[si-1]:sr);
            int ti=lowerBound(t,pt);
            long tr=t[ti];
            long tl=(tr!=t[0]?t[ti-1]:tr);
            if(sr!=s[a-1] && tr!=t[b-1]){
                ans=Math.max(sr,tr)-pt;
            }
            if(sl<=pt && tl<=pt){
                long cur=pt-Math.min(sl,tl);
                ans=Math.min(ans,cur);
            }
            if(sr!=s[a-1] && tl<=pt){
                long cur=Math.min(sr-pt,pt-tl)+(sr-tl);
                ans=Math.min(cur,ans);
            }
            if(tr!=t[b-1] && sl<=pt){
                long cur=Math.min(tr-pt,pt-sl)+(tr-sl);
                ans=Math.min(cur,ans);
            }
            System.out.println(ans);
        }sc.close();
    }
    private static int lowerBound(long arr[],long target){
        int l=0;
        int r=arr.length;
        while(l<r){
            int mid=l+(r-l)/2;
            if(arr[mid]>=target){
                r=mid;
            }else{
                l=mid+1;
            }

        }
        return l;
    }
}
