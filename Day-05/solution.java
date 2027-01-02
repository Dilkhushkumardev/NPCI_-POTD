// GeeksforGeeks POTD (NPCI x GfG) — Day 05: Subarrays with Max in Range
// Problem: https://www.geeksforgeeks.org/problems/number-of-subarrays-with-maximum-values-in-given-range5949/1

class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        return (int) (countAtMost(arr, r) - countAtMost(arr, l - 1));
    }

    private long countAtMost(int[] arr, int limit) {
        long count = 0;
        long len = 0;

        for (int num : arr) {
            if (num <= limit) {
                len++;
            } else {
                count += len * (len + 1) / 2;
                len = 0;
            }
        }
        count += len * (len + 1) / 2;

        return count;
    }
}
