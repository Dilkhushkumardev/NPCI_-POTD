# Day 05 — Subarrays with Max in Range

> **GeeksforGeeks POTD (`#GeekStreak` × `#NPCI`)** • Solved on **02 January 2027**

| Metric | Details |
| :--- | :--- |
| **Problem** | [Subarrays with Max in Range](https://www.geeksforgeeks.org/problems/number-of-subarrays-with-maximum-values-in-given-range5949/1) |
| **Difficulty** | `Medium` |
| **Topic / Pattern** | Arrays / Sliding Window / Inclusion–Exclusion |
| **Submission** | ✅ Accepted |
| **Solution File** | [`solution.java`](./solution.java) |

---

## 🧩 Problem Summary

Given an integer array `arr[]` and two integers `l` and `r`, count the number of contiguous subarrays whose **maximum element** lies in the inclusive range `[l, r]`.

### Examples
- **Input:** `arr[] = [1, 2, 3, 4, 5], l = 2, r = 5` → **Output:** `14`
- **Input:** `arr[] = [3, 1, 6, 4], l = 3, r = 6` → **Output:** `9`
- **Input:** `arr[] = [1, 2, 3, 4], l = 5, r = 7` → **Output:** `0`

### Constraints
- $1 \le \text{arr.size()} \le 5 \times 10^4$
- $1 \le \text{arr}[i] \le 10^8$
- $1 \le l \le r \le 10^8$

---

## 💡 Intuition & Approach

1. A subarray has its maximum element $\le \text{limit}$ if and only if **every** element in that subarray is $\le \text{limit}$.
2. Let `countAtMost(arr, limit)` count all subarrays whose elements are all $\le \text{limit}$.
   - Any maximal contiguous block of `len` elements $\le \text{limit}$ contributes $\frac{\text{len} \cdot (\text{len} + 1)}{2}$ valid subarrays.
   - Reset `len = 0` whenever an element exceeds `limit`, and add the trailing block after the loop.
3. By inclusion–exclusion, subarrays with maximum in `[l, r]` equal:
   - `countAtMost(arr, r) - countAtMost(arr, l - 1)`
4. Accumulate in `long` to avoid intermediate integer overflow when $\text{len}$ is up to $5 \times 10^4$.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(n)` — Two linear passes over `arr[]`.
- **Auxiliary Space:** `O(1)` — Constant extra variables only.

---

## 💻 Java Solution

```java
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
```
