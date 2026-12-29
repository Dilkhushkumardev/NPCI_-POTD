# Day 01 — Minimum Subsets with Distinct

> **GeeksforGeeks POTD (`#GeekStreak` × `#NPCI`)** • Solved on **29 December 2026**

| Metric | Details |
| :--- | :--- |
| **Problem** | [Minimum Subsets with Distinct](https://www.geeksforgeeks.org/problems/minimum-subsets-with-distinct-elements/1) |
| **Difficulty** | `Easy` (2 Points) |
| **Topic / Pattern** | Hashing / Frequency Map |
| **Submission** | ✅ Accepted (`1118 / 1118` test cases passed, `100%` accuracy) |
| **Solution File** | [`solution.java`](./solution.java) |

---

## 🧩 Problem Summary

Given an integer array `arr[]`, divide its elements into the **minimum number of subsets** such that **no subset contains duplicate elements**.

### Examples
- **Input:** `arr[] = [1, 2, 3, 4]` → **Output:** `1` (`[1, 2, 3, 4]`)
- **Input:** `arr[] = [1, 2, 3, 3]` → **Output:** `2` (`[1, 2, 3]` and `[3]`)

### Constraints
- $1 \le \text{arr.size()} \le 10^5$
- $1 \le \text{arr}[i] \le 10^9$

---

## 💡 Intuition & Approach

1. No subset can hold two identical elements, so any value that appears $f$ times **must** be placed into $f$ separate subsets.
2. Therefore, if the most frequent element occurs $\text{maxFreq}$ times, at least $\text{maxFreq}$ subsets are required.
3. Conversely, $\text{maxFreq}$ subsets are always sufficient: every distinct value with frequency $f \le \text{maxFreq}$ can be distributed one copy per subset across the first $f$ subsets without collisions.
4. Track frequencies in a `HashMap<Integer, Integer>` in a single pass and return the maximum frequency seen.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(N)` — Single pass over the array with `O(1)` average `HashMap` operations.
- **Space Complexity:** `O(N)` — At most `N` distinct elements stored in `freqMap`.

---

## 💻 Java Solution

```java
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
```
