class Solution {
    public int maxProfit(int[] prices) {
        if(prices==null || prices.length<2){
            return 0;
        }
        int minprice=prices[0];
        int maxProfit = 0;
        for(int i=1;i<prices.length;i++){
        if(prices[i]<minprice){
            minprice=prices[i];
        }
        else{
            int profit=prices[i]-minprice;
            if(profit>maxProfit){
                maxProfit=profit;
            }
        }
        }
        return maxProfit;
    }
}
