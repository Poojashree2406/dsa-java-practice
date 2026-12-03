class Solution {
    public int buyChoco(int[] prices, int money) {
        int min = Integer.MAX_VALUE, secMin = Integer.MAX_VALUE;

        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < min) {
                secMin = min;
                min = prices[i];
            } else if (prices[i] < secMin) {
                secMin = prices[i];
            }
        }
        int cost = min + secMin;
        return cost > money ? money : money - cost;
    }
}