import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        long minPrice = Long.MAX_VALUE;
        int[] freq = new int[n + 1];
        for (int[] item : items) {
            minPrice = Math.min(minPrice, item[1]);
            freq[item[0]]++;
        }

        // Count how many item types each factor divides.
        int[] divisibleCount = new int[n + 1];

        for (int f = 1; f <= n; f++) {
            for (int multiple = f; multiple <= n; multiple += f) {
                divisibleCount[f] += freq[multiple];
            }
        }

        // Sort items by price.
        int[][] sorted = items.clone();

        Arrays.sort(sorted, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        long remaining = budget;
        long bonusBought = 0;

        // Buy the cheapest useful bonus opportunities first.
        for (int[] item : sorted) {

            long price = item[1];

            if (price > 2L * minPrice) {
                break;
            }

            int factor = item[0];

            // Exclude the item itself.
            long opportunities = divisibleCount[factor] - 1L;

            long take = Math.min(
                opportunities,
                remaining / price
            );

            bonusBought += take;
            remaining -= take * price;
        }

        // Spend the remaining budget on the cheapest item.
        long normalBought = remaining / minPrice;

        return (int)(2L * bonusBought + normalBought);
    }
}