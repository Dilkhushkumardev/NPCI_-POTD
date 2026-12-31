// GeeksforGeeks POTD (NPCI x GfG) — Day 03: Initial Arrangement of Cards
// Problem: https://www.geeksforgeeks.org/problems/card-rotation5834/1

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
