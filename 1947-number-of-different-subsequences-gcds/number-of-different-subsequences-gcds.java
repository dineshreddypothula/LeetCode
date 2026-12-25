class Solution {
    public int countDifferentSubsequenceGCDs(int[] nums) {
        int max = 0;
        for (int num : nums) {
            max = Math.max(max, num);
        }
        boolean[] present = new boolean[max + 1];
        for (int num : nums) {
            present[num] = true;
        }
        int ans = 0;
        for (int g = 1; g <= max; g++) {
            int currGcd = 0;
            for (int j = g; j <= max; j += g) {
                if (present[j]) {
                    currGcd = gcd(currGcd, j);
                }
                if (currGcd == g) {
                    ans++;
                    break;
                }
            }
        }
        return ans;
    }
    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}