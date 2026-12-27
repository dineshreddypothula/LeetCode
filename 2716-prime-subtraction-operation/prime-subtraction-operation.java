import java.util.Arrays;

class Solution {
    static int n = 1009;
    static boolean prime[] = new boolean[n];
    static int pc[] = new int[n];

    static {
        Arrays.fill(prime, true);
        prime[0] = prime[1] = false;

        // Sieve of Eratosthenes
        for (int i = 2; i * i < n; i++) {
            if (prime[i]) {
                for (int j = i * i; j < n; j += i) {
                    prime[j] = false;
                }
            }
        }

        // Store next prime strictly greater than i
        int np = -1;

        for (int i = n - 1; i >= 0; i--) {
            pc[i] = np;

            if (prime[i]) {
                np = i;
            }
        }
    }

    public boolean primeSubOperation(int[] nums) {
        int len = nums.length;

        for (int i = len - 2; i >= 0; i--) {

            if (nums[i] >= nums[i + 1]) {

                int diff = nums[i] - nums[i + 1];

                // Smallest prime strictly greater than diff
                int p = pc[diff];

                // Check whether subtraction is possible
                if (p == -1 || p >= nums[i]) {
                    return false;
                }

                nums[i] -= p;
            }
        }

        return true;
    }
}