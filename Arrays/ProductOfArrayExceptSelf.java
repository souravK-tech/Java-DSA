import java.util.*;

public class ProductOfArrayExceptSelf {
    public static int []product(int []n){
        int []res = new int[n.length];
        Arrays.fill(res,1);
        int prefix=1;
        int suffix=1;
        for(int i=1;i<n.length;i++){
            prefix=prefix*n[i-1];
            res[i]=prefix;
        }
        for(int i=(n.length)-1;i>0;i--){
            suffix=suffix*n[i];
            res[i-1]=res[i-1]*suffix;
        }
        return res;
    }
    public static void main(String []args){
        int []n={-1,1,0,-3,3};
        int []ans=product(n);
        System.out.print("[ ");
        for(int i=0;i<n.length;i++){
            System.out.print(ans[i]+"  ");
        }
        System.out.print("]");

    }
}
