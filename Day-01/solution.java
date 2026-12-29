// GeeksforGeeks POTD (NPCI x GfG) — Day 01: Minimum Subsets with Distinct
// Problem: https://www.geeksforgeeks.org/problems/minimum-subsets-with-distinct-elements/1

import java.util.HashMap;

class Solution {
    public static int minSubsets(int[] arr) {
        HashMap<Integer, Integer> freqMap = new HashMap<>();
        int maxFreq = 1;

        for (int num : arr) {
            int currentFreq = freqMap.getOrDefault(num, 0) + 1;
            freqMap.put(num, currentFreq);

            maxFreq = Math.max(maxFreq, currentFreq);
        }
        return maxFreq;
    }
}
