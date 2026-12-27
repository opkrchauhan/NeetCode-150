class Solution {
    static int closestNumber(int n, int m) {
        int q = n / m;

        // 1st possible closest multiple
        int n1 = m * q;

        // 2nd possible closest multiple (avoiding n * m overflow)
        int n2 = ((n > 0 && m > 0) || (n < 0 && m < 0)) ? m * (q + 1) : m * (q - 1);

        if (Math.abs(n - n1) < Math.abs(n - n2)) {
            return n1;
        }
        return n2;
    }
}
