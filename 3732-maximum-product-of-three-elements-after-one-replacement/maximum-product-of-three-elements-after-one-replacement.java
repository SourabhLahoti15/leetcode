class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0;
        long max2 = 0;
        for (long num : nums) {
            num = Math.abs((long) num);
            if (num > max1) {
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max2 = num;
            }
        }
        return max1 * max2 * 100000L;
    }
}