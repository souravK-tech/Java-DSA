public class BuyandSell_Stocks {
    public static int stocks(int []n){
        int buy=n[0];
        int profit=Integer.MIN_VALUE;
        int mProfit=0;
        for(int i=1;i<n.length;i++){
            if(buy<n[i]){
                profit=n[i]-buy;
                if(profit>mProfit)
                    mProfit=profit;
            }
            else{
                buy=n[i];
            }
        }
        return mProfit;

    }
    public static void main(String []args){
        int []n={3,8,2,5,10,1,7};
        int res=stocks(n);
        System.out.println("profit: "+res);
    }
}
