import java.util.*;
public class LaserTakashi {
    public static int upperbound(double []arr,double deg){
        int l=0;
        int r=arr.length;
        while(l<r){
            int mid=l+(r-l)/2;
            if(arr[mid]>deg){
                r=mid;
            }else{
                l=mid+1;
            }
        }
        return l;
    }
    public static int lowerbound(double []arr,double deg){
        int l=0;
        int r=arr.length-1;
        while(l<r){
            int mid=l+(r-l)/2;
            if(arr[mid]>=deg){
                r=mid;
            }else{
                l=mid+1;
            }
        }
        return l;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();
        int q=sc.nextInt();
        double []mdeg=new double[n];
        double []pos=new double[n+1];
        for(int i=0;i<n;i++){
            long x=sc.nextLong();
            long y=sc.nextLong();
            double deg=Math.toDegrees(Math.atan2(y,x));
            if(deg<0){
                deg+=360;
            }
            mdeg[i]=deg;
            pos[i+1]=deg;
        }
        Arrays.sort(mdeg);
        while(q-->0){
            int a=sc.nextInt();
            int b=sc.nextInt();
            double degA=pos[a],degB=pos[b];
            // System.out.println(degA+ " "+ degB);
            int uit=upperbound(mdeg,degA);
            int lit=lowerbound(mdeg,degB);
            // System.out.println(uit+" "+lit);
            if(degA>=degB){
                System.out.println((n-lit)-(n-uit));
            }else{
                int notdest=(n-uit)-(n-lit);
                System.out.println(n-notdest);
            }
        }
    }
}
