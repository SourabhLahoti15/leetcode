class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> hmap = new HashMap<>();
        for (int i=0; i<n; i++) {
            hmap.put(nums[i], i);
        }
        for (int[] operation : operations) {
            int from = operation[0];
            int to = operation[1];
            int idx = hmap.get(from);
            nums[idx] = to;
            hmap.remove(from);
            hmap.put(to, idx);
        }
        return nums;
    }
}