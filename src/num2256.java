public class num2256 {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length, ans = 0;
        long total = 0;
        for (int x : nums) {
            total += x;
        }
        long prefix = 0, minDiff = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            prefix += nums[i];
            long left = prefix / (i + 1);
            long right = i + 1 < n ? (total - prefix) / (n - i - 1) : 0;
            long diff = Math.abs(left - right);
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }
        return ans;
    }
}
