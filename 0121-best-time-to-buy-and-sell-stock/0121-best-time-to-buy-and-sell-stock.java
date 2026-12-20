class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int buyPrice = prices[0];
        for(int i = 1;i < prices.length;i++){
             if(buyPrice > prices[i]){
                buyPrice = prices[i];
             }else{
                int currProfit = prices[i] - buyPrice;
                if(currProfit > maxProfit){
                    maxProfit = currProfit;
                } 
             }

        }
        return maxProfit;
    }
}