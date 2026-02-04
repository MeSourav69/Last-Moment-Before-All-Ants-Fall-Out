class Solution {
    public int getLastMoment(int n, int left[], int right[]) {
        int maxTime = 0;

        for (int x : left) {
            maxTime = Math.max(maxTime, x);
        }

        for (int x : right) {
            maxTime = Math.max(maxTime, n - x);
        }

        return maxTime;
    }
}
