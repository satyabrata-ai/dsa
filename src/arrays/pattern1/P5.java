package arrays.pattern1;

public class P5 {
    public static void main(String[] args) {

        int[] array = {7, 1, 5, 3, 6, 4,15};
        System.out.println(maxProfit(array));

    }

    static int maxProfit(int[] prices) {
        int min_price = prices[0];
        int max_profit = 0;
        for(int i = 1;i<prices.length;i++){
            min_price = Math.min(min_price,prices[i]);
            int profit = prices[i]-min_price;
            max_profit = Math.max(profit,max_profit);
        }
        return  max_profit;
    }


}
