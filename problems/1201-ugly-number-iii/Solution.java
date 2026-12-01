class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        int lo = 1;
        int hi = 2000000000;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            if (count(mid, a, b, c) >= n) {
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        return lo;
    }

    int count(int t, int a, int b, int c) {
        int sum = t / a + t / b + t / c;

        sum -= t / lcm(a, b) + t / lcm(b, c) + t / lcm(a, c);

        sum += t / lcm(a, lcm(b, c));

        return sum;
    }

    long lcm(long a, long b) {
        return a * b / gcd(a, b);
    }

    long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
