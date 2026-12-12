
class Solution {
    public long maxProduct(int[] nums) {
        long max = 100000;

        long a = Long.MIN_VALUE;
        long b = Long.MIN_VALUE;

        for (int num : nums) {
            long x = Math.abs((long) num);

            if (x > a) {
                b = a;
                a = x;
            } else if (x > b) {
                b = x;
            }
        }

        long product = a * b * max;

        java.util.Arrays.sort(nums);

        int n = nums.length;

        long p1 = (long) nums[n - 1] * nums[n - 2] * nums[n - 3];

        long p2 = (long) nums[0] * nums[1] * nums[n - 1];

        long original = Math.max(p1, p2);

        return Math.max(product, original);
    }
}
