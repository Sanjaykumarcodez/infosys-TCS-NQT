class Solution {
    public int maxProfit(int[] prices) {
        int minimum = prices[0];
        int maxProfit = 0;

        for(int num : prices){
            if(minimum > num){
                minimum = num;
            }

            int profit = num - minimum;

            maxProfit = Math.max(maxProfit,profit);
        }
        return maxProfit;
    }
}