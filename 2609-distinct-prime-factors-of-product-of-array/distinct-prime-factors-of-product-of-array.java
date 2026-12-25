class Solution {
    public int distinctPrimeFactors(int[] nums) {
        Set<Integer> s = new HashSet<>();
        for (int x : nums) {
            for (int i = 2; i * i <= x; i++) {
                while (x % i == 0) {
                    s.add(i);
                    x /= i;
                }
            }
            if (x > 1) {
                s.add(x);
            }
        }
        return s.size();
    }
}