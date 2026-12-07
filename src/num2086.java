public class num2086 {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    ++ans;
                    // 直接跳过后续的两个位置
                    i += 2;
                }
                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    ++ans;
                }
                else {
                    return -1;
                }
            }
        }
        return ans;
    }
}
