import java.util.*;
public class CountRsum {
    public static int countRangeSum(int[] nums, int lower, int upper) {
        int n=nums.length;
        int i=0;
        int j=n-1;
        int c=0;
        int psum[]=new int [n+1];
        Arrays.sort(nums);
        for(int k=1;k<=n;k++){
            psum[k]=psum[k-1]+nums[k-1];
        }
        while(i<=j){
            if(nums[j]>=lower && nums[j]<=upper) c++;
            int rsum=psum[j+1]-psum[i+1];
            if(rsum > upper) j--;
            else if(rsum < lower) i++;
            else{
                c++;
            }

        }
        return c;
    }
    public static void main(String[] args) {
        int[] nums = new int[]{-2, 5, -1};
        int lower = -2;
        int upper = 2;
        int n=nums.length;
        int i=0;
        int j=n-1;
        int c=0;
        int psum[]=new int [n+1];
        Arrays.sort(nums);
        for(int k=1;k<=n;k++){
            psum[k]=psum[k-1]+nums[k-1];
        }
        while(i<=j){
            if(nums[j]>=lower && nums[j]<=upper) c++;
            int rsum=psum[j+1]-psum[i+1];
            if(rsum > upper) j--;
            else if(rsum < lower) i++;
            else{
                c++;
                i++;
                j--;
            }

        }
        System.out.println(c);

    }
}
