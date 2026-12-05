//import java.util.*;
public class MaximumSubArray_Sum{
    public static int max_subarray_sum(int []a,int n){
        int currSum=a[0];
        int mSum =a[0];
        for(int i=1;i<n;i++){
            currSum=Math.max(a[i],currSum+a[i]);
            mSum=Math.max(mSum,currSum);
        }
        return mSum;
    }
    public static void main(String []args){
        int[] arr = {-3,-2,-5,-1};
        int ans=max_subarray_sum(arr,arr.length);
        System.out.println("Maximum Sub-Array sum for the given array : "+ans);
    }
}
