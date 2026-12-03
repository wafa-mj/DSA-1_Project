public class KisanRateCo1 {
    public static void findBestSellingDayBruteForce(int[] prices) {
        int n = prices.length;
        int maxGain = 0;
        int bestBuyDay = 0;
        int bestSellDay = 0;
        long operations = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                operations++;
                int gain = prices[j] - prices[i];
                if (gain > maxGain) {
                    maxGain = gain;
                    bestBuyDay = i;
                    bestSellDay = j;
                }
            }
        }
        System.out.println("Brute-Force:");
        System.out.println("  Best Buy Day : Day " + (bestBuyDay + 1) + " (Price: " + prices[bestBuyDay] + ")");
        System.out.println("  Best Sell Day: Day " + (bestSellDay + 1) + " (Price: " + prices[bestSellDay] + ")");
        System.out.println("  Max Gain     : +" + maxGain + " per quintal");
        System.out.println("  Operations   : " + operations);
    }
    public static void main(String[] args) {
        int[] mandiPrices = {4200, 3950, 4100, 4500, 4400, 4850, 4700, 5100, 4950, 5050};
        System.out.println("KisanRate: Cost Mindset");
        findBestSellingDayBruteForce(mandiPrices);
    }
}