class Solution {
    public int maxProfit(int[] prices) {

        int maxProfit = 0;
        
        for(int i = 0; i < prices.length ; i++){

            int actualPrice = prices[i];

            for(int j = i + 1; j < prices.length ; j++){

                int sellPrice = prices[j];

                int actualProfit = sellPrice - actualPrice;

                if(actualProfit != 0 && maxProfit <= actualProfit){
                    maxProfit = actualProfit;
                }
            }
        }


        return maxProfit;
    }
}

