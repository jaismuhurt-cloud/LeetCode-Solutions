class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        // Use long to prevent integer overflow during LCM multiplication
        long la = a, lb = b, lc = c;
        
        long ab = lcm(la, lb);
        long bc = lcm(lb, lc);
        long ac = lcm(la, lc);
        long abc = lcm(ab, lc);

        long l = 1;
        long r = 2_000_000_000L; // Guaranteed upper bound from constraints

        while (l < r) {
            long m = l + (r - l) / 2;
            
            // Inclusion-Exclusion Principle to count ugly numbers <= m
            long count = (m / la) + (m / lb) + (m / lc)
                       - (m / ab) - (m / bc) - (m / ac)
                       + (m / abc);

            if (count >= n) {
                r = m;
            } else {
                l = m + 1;
            }
        }

        return (int) l;
    }

    private long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}
