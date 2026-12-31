# Day 03 — Initial Arrangement of Cards

> **GeeksforGeeks POTD (`#GeekStreak` × `#NPCI`)** • Solved on **31 December 2026**

| Metric | Details |
| :--- | :--- |
| **Problem** | [Initial Arrangement of Cards](https://www.geeksforgeeks.org/problems/card-rotation5834/1) |
| **Difficulty** | `Medium` |
| **Topic / Pattern** | Fenwick Tree (BIT) / Binary Lifting |
| **Submission** | ✅ Accepted |
| **Solution File** | [`solution.java`](./solution.java) |

---

## 🧩 Problem Summary

Given `n` cards numbered `1` to `n`, find an initial arrangement (permutation) of the deck such that repeating the following steps for $k = 1, 2, \dots, n$ removes card $k$ at step $k$:
1. Pick the top card and move it to the back of the deck, repeating $k$ times.
2. Pick up the new top card and verify it equals $k$, then discard it.

### Examples
- **Input:** `n = 4` → **Output:** `[2, 1, 4, 3]`
  - Step `k = 1`: rotate 1 (`[1, 4, 3, 2]`), pop `1` → `[4, 3, 2]`
  - Step `k = 2`: rotate 2 (`[2, 4, 3]`), pop `2` → `[4, 3]`
  - Step `k = 3`: rotate 3 (`[3, 4]`), pop `3` → `[4]`
  - Step `k = 4`: rotate 4 (`[4]`), pop `4` → `[]`

### Constraints
- $1 \le n \le 10^5$

---

## 💡 Intuition & Approach

1. Simulating rotations directly with a `Queue` takes $O(n^2)$ time, which times out for $n = 10^5$.
2. Instead, track remaining empty positions `1..n` using a **Fenwick Tree (Binary Indexed Tree)** initialized in $O(n)$ via `bit[i] = i & -i` (every slot starts with availability `1`).
3. Maintain the current 1-indexed cursor `pos` among `rem` remaining empty slots. Moving $k$ cards to the back advances the cursor cyclically to:
   - `pos = (pos - 1 + k) % rem + 1`
4. Use **Binary Lifting** on the BIT (`Integer.highestOneBit(n)` down to `1`) to locate the `pos`-th available slot `idx` in $O(\log n)$ time, place card `k` at `ans[idx] = k`, and decrement slot `idx` in the BIT.
5. After placing `k`, `rem - 1` slots remain; if `pos > rem - 1`, wrap `pos = 1`.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(n log n)` — $O(n)$ BIT build plus `n` binary-lifting queries & point updates in $O(\log n)$ each.
- **Auxiliary Space:** `O(n)` — Fenwick tree (`bit[]`) and answer array (`ans[]`).

---

## 💻 Java Solution

```java
import java.util.*;

class Solution {
    public ArrayList<Integer> rotation(int n) {
        int[] bit = new int[n + 1], ans = new int[n + 1];

        for (int i = 1; i <= n; i++) bit[i] = i & -i;

        for (int k = 1, rem = n, pos = 1; k <= n; k++, rem--) {
            pos = (pos - 1 + k) % rem + 1;

            int idx = 0, t = pos;
            for (int d = Integer.highestOneBit(n); d > 0; d >>= 1) {
                if (idx + d <= n && bit[idx + d] < t) t -= bit[idx += d];
            }
            ans[++idx] = k;

            for (int i = idx; i <= n; i += i & -i) bit[i]--;

            if (pos > rem - 1) pos = 1;
        }

        ArrayList<Integer> res = new ArrayList<>(n);
        for (int i = 1; i <= n; i++) res.add(ans[i]);

        return res;
    }
}
```
