import java.util.*;
public class containsDuplicate {
    public static boolean duplicate(int []n){
        HashSet<Integer> set=new HashSet<>();
        boolean res=false;
        for(int i=0;i<n.length;i++){
            if(!set.add(n[i])){
                res=true;
                break;
            }
        }
        return res;
    }
    public static void main(String []args){
        int []n={5,2,8,3,9};
        boolean ans=duplicate(n);
        System.out.println("Contains Duplicate ?  --- "+ans);
    }
}
