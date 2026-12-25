class Solution {
    static int n = 1001;
    static boolean[] prime = new boolean[n];
    static List<Integer> l = new ArrayList<>();

    static {
        Arrays.fill(prime, true);
        prime[0] = prime[1] = false;

        for (int i = 2; i * i < n; i++) {
            if (prime[i]) {
                for (int j = i * i; j < n; j += i) {
                    prime[j] = false;
                }
            }
        }

        for (int i = 2; i < n; i++) {
            if (prime[i]) {
                l.add(i);
            }
        }
    }

    public int distinctPrimeFactors(int[] nums) {
        Set<Integer> s = new HashSet<>();

        for (int x : nums) {
            for (int z : l) {
                if (z > x) break;

                if (x % z == 0) {
                    s.add(z);
                }
            }
        }

        return s.size();
    }
}