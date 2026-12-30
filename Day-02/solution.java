// GeeksforGeeks POTD (NPCI x GfG) — Day 02: Bridge and Torch
// Problem: https://www.geeksforgeeks.org/problems/bridge-and-torch--170647/1

import java.util.Arrays;

class Solution {
    public int minTime(int[] times) {
        Arrays.sort(times);

        int n = times.length;
        long totalTime = 0;

        while (n > 3) {
            long strategy1 = times[0] + 2L * times[1] + times[n - 1];
            long strategy2 = 2L * times[0] + times[n - 2] + times[n - 1];

            totalTime += Math.min(strategy1, strategy2);
            n -= 2;
        }

        if (n == 3) {
            totalTime += (long) times[0] + times[1] + times[2];
        } else if (n == 2) {
            totalTime += times[1];
        } else if (n == 1) {
            totalTime += times[0];
        }

        return (int) totalTime;
    }
}
