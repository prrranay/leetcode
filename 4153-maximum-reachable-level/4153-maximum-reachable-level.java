class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        if (t == 0 || x == 100) {
            return x;
        }

        if (x < 70 && t - fastRate >= 0) {
            return maxLevel(x + 1, fastRate, slowRate, t - fastRate);
        }
        if (x >= 70 && t - slowRate >= 0) {
            return maxLevel(x + 1, fastRate, slowRate, t - slowRate);
        }
        return x;
    }
}