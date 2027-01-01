// GeeksforGeeks POTD (NPCI x GfG) — Day 04: Split into Sorted Subsequences
// Problem: https://www.geeksforgeeks.org/problems/split-into-subsequences/1

import java.util.ArrayList;
import java.util.List;

class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        int n = arr.size();
        if (n == 0) return 0;

        int[] tails = new int[n];
        int len = 0;

        for (int x : arr) {
            int left = 0, right = len;

            while (left < right) {
                int mid = left + (right - left) / 2;
                if (tails[mid] <= x) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            tails[left] = x;
            if (left == len) {
                len++;
            }
        }
        return len;
    }
}
