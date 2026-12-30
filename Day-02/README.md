# Day 02 — Bridge and Torch

> **GeeksforGeeks POTD (`#GeekStreak` × `#NPCI`)** • Solved on **30 December 2026**

| Metric | Details |
| :--- | :--- |
| **Problem** | [Bridge and Torch](https://www.geeksforgeeks.org/problems/bridge-and-torch--170647/1) |
| **Difficulty** | `Medium` (4 Points) |
| **Topic / Pattern** | Greedy / Sorting / Dynamic Programming |
| **Submission** | ✅ Accepted |
| **Solution File** | [`solution.java`](./solution.java) |

---

## 🧩 Problem Summary

Given an array `times[]` of positive distinct integers where `times[i]` is the time taken by the $i$-th person to cross a bridge (`n` people total, one torch):
- At most **two people** can cross at a time, moving at the **slower person's pace** (`max`).
- The torch must be carried across and returned whenever people remain on the starting side.
- Find the **minimum total time** for everyone to cross.

### Examples
- **Input:** `times[] = [1, 2, 5, 8]` → **Output:** `15` (`2 + 1 + 8 + 2 + 2 = 15`)
- **Input:** `times[] = [10, 20, 30]` → **Output:** `60` (`20 + 10 + 30 = 60`)

### Constraints
- $1 \le \text{times.size()},\ \text{times}[i] \le 10^5$
- All elements of `times[]` are distinct.

---

## 💡 Intuition & Approach

1. Sort `times[]` in ascending order so `times[0]`, `times[1]` are the two fastest people and `times[n - 2]`, `times[n - 1]` are the two slowest.
2. Whenever $n > 3$, there are only two optimal strategies to move the two slowest people across and return the torch:
   - **Strategy 1 (Two Fastest Couriers):** `(0, 1)` cross → `0` returns → `(n-2, n-1)` cross → `1` returns.  
     Cost: `times[0] + 2 * times[1] + times[n - 1]`
   - **Strategy 2 (Fastest Escort):** `(0, n-1)` cross → `0` returns → `(0, n-2)` cross → `0` returns.  
     Cost: `2 * times[0] + times[n - 2] + times[n - 1]`
3. Add `Math.min(strategy1, strategy2)` to `totalTime`, decrement `n -= 2`, and handle base cases (`n = 1, 2, 3`) after the loop.
4. Use `long` during accumulation to guard intermediate arithmetic and keep the loop iterative for true `O(1)` auxiliary space.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(n log n)` — Sorting `times[]` dominates the `O(n)` greedy reduction loop.
- **Auxiliary Space:** `O(1)` — Iterative state variables only (no recursion stack).

---

## 💻 Java Solution

```java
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
```
