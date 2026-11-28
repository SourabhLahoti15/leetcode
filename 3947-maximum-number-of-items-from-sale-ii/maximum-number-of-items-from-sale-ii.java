class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] factorfreq = new int[n+1];
        int cheapestPrice = Integer.MAX_VALUE;
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];
            factorfreq[factor]++;
            cheapestPrice = Math.min(cheapestPrice, price);
        }
        int[] factorsum = new int[n+1];
        for (int f=1; f<=n; f++) {
            for (int k=f; k<=n; k += f) {
                factorsum[f] += factorfreq[k];
            }
        }
        List<int[]> units = new ArrayList<>();
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];
            int count = factorsum[factor] - 1;
            if (count > 0 && price < 2L * cheapestPrice)
                units.add(new int[]{price, count});
        }
        units.sort((a, b) -> Integer.compare(a[0], b[0]));
        int result = 0;
        for (int[] unit : units) {
            int price = unit[0];
            int free = unit[1];
            int k = Math.min(free, budget/price);
            budget -= k*price;
            result += 2*k;
        }
        result += budget / cheapestPrice;
        return result;
    }
}