class Solution {
    public boolean isHappy(int n) {
       HashSet<Integer> seen = new HashSet<>();

        while (n != 1 && !seen.contains(n)) {
            seen.add(n);
            int sqrSum = 0;

            while (n != 0) {
                int ld = n % 10;
                sqrSum += ld * ld;
                n /= 10;
            }

            n = sqrSum;
        }

        return n == 1;
    }
}