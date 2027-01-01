# Day 04 — Split into Sorted Subsequences

> **GeeksforGeeks POTD (`#GeekStreak` × `#NPCI`)** • Solved on **01 January 2027**

| Metric | Details |
| :--- | :--- |
| **Problem** | [Split into Sorted Subsequences](https://www.geeksforgeeks.org/problems/split-into-subsequences/1) |
| **Difficulty** | `Medium` |
| **Topic / Pattern** | Greedy / Binary Search (Dilworth's Theorem) |
| **Submission** | ✅ Accepted |
| **Solution File** | [`solution.java`](./solution.java) |

---

## 🧩 Problem Summary

Given an integer array `arr[]`, partition the array into the **minimum number of subsequences** such that every subsequence is **strictly decreasing**, and return that minimum count.

### Examples
- **Input:** `arr[] = [3, 5, 1, 2]` → **Output:** `2`
  - Partition into `[3, 1]` and `[5, 2]`
- **Input:** `arr[] = [3, 3, 3]` → **Output:** `3`
  - Strictly decreasing forbids equal elements, requiring `[3]`, `[3]`, and `[3]`

### Constraints
- $1 \le \text{arr.size()} \le 10^6$
- $1 \le \text{arr}[i] \le 10^9$

---

## 💡 Intuition & Approach

1. Maintain an array `tails[0..len - 1]` storing the **last (smallest) element** of each active strictly decreasing subsequence. Notice `tails` stays **non-decreasing**.
2. For each element `x` in `arr`:
   - Use binary search (`upper_bound` via `tails[mid] <= x`) to locate the smallest existing tail **strictly greater than `x`**.
   - Greedily extending the tightest tail `> x` (`tails[left] = x`) keeps larger tails available for later elements.
   - If every active tail is $\le x$ (`left == len`), `x` cannot extend any subsequence, so start a new subsequence (`len++`).
3. By **Dilworth's Theorem**, the minimum number of strictly decreasing subsequences equals the length of the **Longest Non-Decreasing Subsequence (LNDS)**, which `len` computes directly.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(n log n)` — Binary search over `tails` (size at most `n`) for each of the `n` elements.
- **Auxiliary Space:** `O(n)` — The `tails[]` array of size `n`.

---

## 💻 Java Solution

```java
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
```
