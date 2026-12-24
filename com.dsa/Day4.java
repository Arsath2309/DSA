public class Day4 {
    public int maxProfit(int[] prices){
        int buy = prices[0];
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
           if(prices[i] < buy){
                buy = prices[i];
           } else if(prices[i] - buy > profit){
                profit = prices[i] - buy;
           }
        }

        return profit;
    }
    public static void main(String[] args) {
        Day4 day4 = new Day4();
        int[] prices = {7,1,5,3,6,4};
        int result = day4.maxProfit(prices);
        System.out.println("Max Profit : " + result);

    }
}
