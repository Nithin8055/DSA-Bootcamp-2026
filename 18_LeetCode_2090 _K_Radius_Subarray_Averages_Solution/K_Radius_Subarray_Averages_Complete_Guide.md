# LeetCode 2090: K Radius Subarray Averages — Complete Guide

**Video Link:** https://www.youtube.com/watch?v=aCoVCj6TyfU
**Video Title:** LeetCode 2090 | K Radius Subarray Averages Solution

---

## Table of Contents
1. [Problem Statement](#problem-statement)
2. [Core Concept: Reframing as a Fixed-Size Window](#core-concept-reframing-as-a-fixed-size-window)
3. [Algorithm Walkthrough](#algorithm-walkthrough)
4. [Worked Example](#worked-example)
5. [Complexity Analysis](#complexity-analysis)
6. [Edge Cases](#edge-cases)
7. [Code](#code)
8. [Tips & Tricks](#tips--tricks)
9. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
10. [Practice Problems](#practice-problems)
11. [Summary](#summary)

---

## Problem Statement

You are given a `0`-indexed array `nums` of `n` integers, and an integer `k`.

The **k-radius average** for a subarray of `nums` centered at index `i` with radius `k` is the average of all elements in `nums` between the indices `i - k` and `i + k` (inclusive). If there are fewer than `k` elements on either side of index `i`, then the k-radius average is `-1`.

Build and return a `0`-indexed array `avgs` of length `n` where `avgs[i]` is the k-radius average for the subarray centered at index `i`.

The **average** of `x` elements is the sum of the `x` elements divided by `x`, using **integer division** (the decimal part is dropped).

```
Example 1:
Input:  nums = [7,4,3,9,1,8,5,2,6], k = 3
Output: [-1,-1,-1,5,4,4,-1,-1,-1]

Example 2:
Input:  nums = [100000], k = 0
Output: [100000]

Example 3:
Input:  nums = [8], k = 100000
Output: [-1]
```

---

## Core Concept: Reframing as a Fixed-Size Window

Picture index `3` (value `9`) in Example 1: `[7,4,3,9,1,8,5,2,6]`. It has exactly 3 elements to its left (`7,4,3`) and 3 elements to its right (`1,8,5`) — so with `k = 3`, index `3` qualifies for a real k-radius average. The 7-element subarray `[7,4,3,9,1,8,5]` sums to `37`, and `37 / 7 = 5` (integer division), so `avgs[3] = 5`.

```mermaid
flowchart LR
    subgraph pivot3["Window centered at i=3 (value 9), radius k=3"]
        direction LR
        p0["7"] --> p1["4"] --> p2["3"] --> p3["9 (center)"] --> p4["1"] --> p5["8"] --> p6["5"]
    end
```

Every valid center `i` needs the sum of a **fixed-size subarray** of length `2k + 1` (`k` elements on the left, the center itself, `k` elements on the right). A subarray with a size that never changes — only its position slides — is the simplest case of the **sliding window** technique: compute the sum once, then update it by removing the element that falls out on the left and adding the element that joins on the right, instead of re-summing from scratch every time.

```mermaid
graph TD
    A["Problem needs: sum of a subarray of FIXED length (2k+1), for every valid center i"] --> B{"Does the window size ever change as i moves?"}
    B -->|No, always 2k+1| C["This is the fixed-size sliding window pattern"]
    C --> D["Build the sum once for the first window"]
    D --> E["Slide: subtract outgoing element, add incoming element"]
```

---

## Algorithm Walkthrough

1. **Check feasibility.** If `2k + 1 > n` (the window itself is bigger than the whole array), no index has `k` elements on both sides — return an array of all `-1`s immediately.
2. **Initialize the answer array to all `-1`.** Any index that never gets written (because it's too close to either edge) is supposed to stay `-1`, so filling it up front avoids any special-casing later.
3. **Build the first window's sum.** The first valid center is `i = k` (the earliest index with exactly `k` elements to its left). Sum `nums[0..2k]` and store `avgs[k] = windowSum / (2k + 1)`.
4. **Slide the window for every remaining valid center**, from `i = k + 1` up to `i = n - 1 - k`:
   - Subtract the element leaving the window on the left: `nums[i - k - 1]`.
   - Add the element entering the window on the right: `nums[i + k]`.
   - Store `avgs[i] = windowSum / (2k + 1)`.

```mermaid
flowchart TD
    S["Start: windowSize = 2k+1"] --> C1{"windowSize > n ?"}
    C1 -->|yes| R1["Return array of all -1"]
    C1 -->|no| F["Fill avgs[] with -1"]
    F --> B["Build first window sum: nums[0..2k], store avgs[k]"]
    B --> L["For i = k+1 to n-1-k:"]
    L --> SUB["windowSum -= nums[i-k-1] (remove left-most old element)"]
    SUB --> ADD["windowSum += nums[i+k] (add new right-most element)"]
    ADD --> STORE["avgs[i] = windowSum / windowSize"]
    STORE --> L
    L --> DONE["Return avgs"]
```

### Why long, not int, for the running sum

`nums[i]` can be as large as `10^5`, and a window can hold up to `10^5` elements, so the window sum can reach roughly `10^5 * 10^5 = 10^10` — far beyond `int`'s ~`2.1 * 10^9` limit. The running `windowSum` must be a `long` to avoid silent overflow (the final averages, however, always fit back into `int`).

---

## Worked Example

`nums = [7,4,3,9,1,8,5,2,6]`, `k = 3` → `windowSize = 2*3+1 = 7`

```
idx:   0  1  2  3  4  5  6  7  8
val:   7  4  3  9  1  8  5  2  6
```

`windowSize (7) <= n (9)`, so some centers are valid: indices `3, 4, 5` (the only ones with `>= 3` elements on both sides).

| i (center) | window indices | window elements | sum | avg (sum / 7) | avgs[i] |
|---|---|---|---|---|---|
| 0 | n/a (only 0 left neighbors) | — | — | — | -1 |
| 1 | n/a (only 1 left neighbor) | — | — | — | -1 |
| 2 | n/a (only 2 left neighbors) | — | — | — | -1 |
| 3 | [0..6] | [7,4,3,9,1,8,5] | 37 | 37/7 = 5 | **5** |
| 4 | [1..7] | [4,3,9,1,8,5,2] | 32 | 32/7 = 4 | **4** |
| 5 | [2..8] | [3,9,1,8,5,2,6] | 34 | 34/7 = 4 | **4** |
| 6 | n/a (only 2 right neighbors) | — | — | — | -1 |
| 7 | n/a (only 1 right neighbor) | — | — | — | -1 |
| 8 | n/a (only 0 right neighbors) | — | — | — | -1 |

### How the window slides from `i=3` to `i=4` to `i=5`

```mermaid
flowchart LR
    subgraph w3["i=3: window [0..6], sum=37, avg=5"]
        direction LR
        a0["7"] --> a1["4"] --> a2["3"] --> a3["9"] --> a4["1"] --> a5["8"] --> a6["5"]
    end
```

Slide right by one: subtract `nums[0]=7` (leaving on the left), add `nums[7]=2` (entering on the right): `37 - 7 + 2 = 32`.

```mermaid
flowchart LR
    subgraph w4["i=4: window [1..7], sum=32, avg=4"]
        direction LR
        b0["4"] --> b1["3"] --> b2["9"] --> b3["1"] --> b4["8"] --> b5["5"] --> b6["2"]
    end
```

Slide right again: subtract `nums[1]=4`, add `nums[8]=6`: `32 - 4 + 6 = 34`.

```mermaid
flowchart LR
    subgraph w5["i=5: window [2..8], sum=34, avg=4"]
        direction LR
        c0["3"] --> c1["9"] --> c2["1"] --> c3["8"] --> c4["5"] --> c5["2"] --> c6["6"]
    end
```

Final result: `avgs = [-1,-1,-1,5,4,4,-1,-1,-1]`, matching `getAverages(nums1, 3)`.

---

## Complexity Analysis

| Aspect | Complexity | Explanation |
|---|---|---|
| Time | **O(n)** | The first window sum costs O(2k+1); every subsequent center costs O(1) (one subtraction, one addition) — total work across the whole array is O(n), never O(n·k). |
| Space | **O(1)** extra | Besides the required output array (`avgs`, which doesn't count against extra space since it's the answer itself), only a running `long windowSum` and a couple of index variables are used. |

A naive approach that re-sums the `2k+1` window from scratch for every center would cost **O(n·k)**, which degrades to O(n²) when `k` is close to `n/2` — the sliding window keeps it at O(n) regardless of `k`.

---

## Edge Cases

- **`2k + 1 > n`** (window bigger than the array): no index can have `k` neighbors on both sides — every answer is `-1`. Checked explicitly up front to avoid building an invalid first window.
- **`k = 0`**: the window is just a single element (`windowSize = 1`), so `avgs[i] = nums[i]` for every index — no index is ever `-1`.
- **Overflow**: always accumulate `windowSum` as a `long`, since `nums[i]` and the window size can each be up to `10^5`.
- **Single-element array with large `k`** (e.g. `nums = [8], k = 100000`): `2k+1` is far bigger than `n = 1`, so the feasibility check correctly short-circuits to all `-1`.

---

## Code

See `KRadiusSubarrayAverages.java` in this module for the full, runnable solution (method `getAverages`), including the three worked examples above printed from `main`.

```
javac KRadiusSubarrayAverages.java
java KRadiusSubarrayAverages
```

---

## Tips & Tricks

- Whenever a problem asks for a value **"for every center/index"** based on a **fixed number of neighbors on each side**, think "fixed-size window of length `2k+1`" immediately.
- Pre-fill the answer array with the "invalid" sentinel (`-1` here) *before* the main loop, so edge indices near the array boundaries never need special handling inside the loop.
- The slide step is always just two operations — "remove what falls off the left, add what joins on the right" — never recompute the whole sum again.
- Watch the loop bounds carefully: the first valid center is `i = k` and the last valid center is `i = n - 1 - k`; anything outside that range simply never gets touched (and stays `-1`).

---

## Common Mistakes to Avoid

❌ Using `int` for the running window sum — with `nums[i]` and window size both up to `10^5`, the sum can reach `~10^10`, silently overflowing `int`.
❌ Forgetting the `2k + 1 > n` feasibility check and attempting to build a first window that reads out of bounds.
❌ Re-summing the whole window from scratch on every slide — this works but is O(n·k), defeating the purpose of the sliding window.
❌ Using `i - k` / `i + k` directly as subarray bounds without double-checking which exact element enters/leaves — the element leaving is `nums[i - k - 1]`, *not* `nums[i - k]` (that one is still inside the new window).

---

## Practice Problems

1. **LeetCode 643 — Maximum Average Subarray I**: find the contiguous subarray of fixed length `k` with the maximum average (same fixed-size sliding window skeleton, but tracking a maximum instead of filling an array).
2. **LeetCode 1176 — Diet Plan Performance**: fixed-size window of length `k` over calorie counts, comparing the window sum against `lower`/`upper` thresholds.
3. **LeetCode 1343 — Number of Sub-arrays of Size K and Average Greater than or Equal to Threshold**: count how many fixed-size windows satisfy an average condition.

---

## Summary

- The problem reduces to computing the sum of a **fixed-size window** of length `2k + 1`, centered at every index that has enough neighbors on both sides.
- Build the first window's sum directly, then **slide** one element at a time (subtract the outgoing element, add the incoming one) for O(1) work per step — O(n) total.
- Pre-fill the answer with `-1` so indices too close to either edge are automatically left untouched.
- Always accumulate the window sum as a `long` to avoid overflow with large array values and large windows.
