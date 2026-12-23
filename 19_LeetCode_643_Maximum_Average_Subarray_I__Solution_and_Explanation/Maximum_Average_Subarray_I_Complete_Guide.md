# LeetCode 643: Maximum Average Subarray I — Complete Guide

**Video Link:** https://www.youtube.com/watch?v=jS1_eAGof5U
**Video Title:** LeetCode 643: Maximum Average Subarray I - Solution and Explanation

---

## Table of Contents
1. [Problem Statement](#problem-statement)
2. [Core Concept: Compare Sums, Not Averages](#core-concept-compare-sums-not-averages)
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

You are given an integer array `nums` consisting of `n` elements, and an integer `k`.

Find a **contiguous subarray** whose length is **equal to `k`** that has the **maximum average value**, and return this value. Any answer with a calculation error less than `10^-5` is accepted.

```
Example 1:
Input:  nums = [1,12,-5,-6,50,3], k = 4
Output: 12.75000
Explanation: Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75

Example 2:
Input:  nums = [5], k = 1
Output: 5.00000
```

---

## Core Concept: Compare Sums, Not Averages

This problem asks for the subarray with the **maximum average**, but every candidate subarray has the exact same length `k`. When the denominator never changes, comparing `sum / k` for two windows gives the same ordering as comparing `sum` alone — so there is no need to divide inside the loop at all. Track the **maximum sum** across every window of length `k`, and divide by `k` **once**, at the very end, to produce the actual average the problem wants.

```mermaid
flowchart TD
    A["Every candidate window has the SAME fixed length k"] --> B{"Does dividing by k change which window is bigger?"}
    B -->|No - k is constant| C["Compare raw window SUMS instead of averages"]
    C --> D["Track the maximum sum seen across all windows"]
    D --> E["Divide the final best sum by k ONCE, at the end"]
```

This is the same **fixed-size sliding window** skeleton used in Module 18 (K Radius Subarray Averages) — build the first window directly, then slide one element at a time — except here the goal is a single running **maximum**, not a value written per index.

---

## Algorithm Walkthrough

1. **Build the first window's sum directly:** sum `nums[0..k-1]`.
2. **Initialize `best` to that first window's sum** — it's the only candidate seen so far.
3. **Slide the window one step at a time**, for every window ending at `right = k, k+1, ..., n-1`:
   - Add the element entering on the right: `nums[right]`.
   - Subtract the element leaving on the left: `nums[right - k]`.
   - Update `best = max(best, windowSum)`.
4. **Convert `best` from a sum into an average**: return `best / (double) k`.

```mermaid
flowchart TD
    S["Build first window sum: nums[0..k-1]"] --> I["best = that first window's sum"]
    I --> L["For right = k to n-1:"]
    L --> ADD["windowSum += nums[right] (new element enters on the right)"]
    ADD --> SUB["windowSum -= nums[right-k] (old element leaves on the left)"]
    SUB --> CMP["best = max(best, windowSum)"]
    CMP --> L
    L --> FINAL["Return best / k as a double"]
```

Notice there's only **one pointer** moving (`right`) and **no inner `while` loop** at all — unlike Max Consecutive Ones I/II/III (Modules 15–17), the window size here is always exactly `k`, so there's nothing to shrink or validate; every window of length `k` is automatically "valid," the only question is whether its sum beats the current best.

---

## Worked Example

`nums = [1,12,-5,-6,50,3]`, `k = 4`

```
idx:   0   1   2   3   4   5
val:   1  12  -5  -6  50   3
```

**Step 1 — build the first window:** `nums[0..3] = [1,12,-5,-6]`, sum `= 1+12-5-6 = 2`. `best = 2`.

```mermaid
flowchart LR
    subgraph w0["First window: indices 0-3, sum=2"]
        direction LR
        a0["1"] --> a1["12"] --> a2["-5"] --> a3["-6"]
    end
```

**Step 2 — slide to `right=4`:** add `nums[4]=50`, subtract `nums[0]=1`: `2 + 50 - 1 = 51`. `best = max(2, 51) = 51`.

```mermaid
flowchart LR
    subgraph w1["right=4: window indices 1-4, sum=51"]
        direction LR
        b0["12"] --> b1["-5"] --> b2["-6"] --> b3["50"]
    end
```

**Step 3 — slide to `right=5`:** add `nums[5]=3`, subtract `nums[1]=12`: `51 + 3 - 12 = 42`. `best = max(51, 42) = 51` (unchanged).

```mermaid
flowchart LR
    subgraph w2["right=5: window indices 2-5, sum=42"]
        direction LR
        c0["-5"] --> c1["-6"] --> c2["50"] --> c3["3"]
    end
```

**Final step:** `best = 51`, so the answer is `51 / 4 = 12.75`, matching `findMaxAverage(nums1, 4) = 12.75`.

```mermaid
graph TD
    S["Start: build window[0..3], sum=2, best=2"] --> R4["right=4: slide -> sum=51, best=51 (new max)"]
    R4 --> R5["right=5: slide -> sum=42, best stays 51"]
    R5 --> F["Final: return 51 / 4 = 12.75"]
```

---

## Complexity Analysis

| Aspect | Complexity | Explanation |
|---|---|---|
| Time | **O(n)** | The first window costs O(k); every remaining window costs O(1) (one addition, one subtraction) — total work is O(n), never O(n·k) from re-summing each window. |
| Space | **O(1)** | Only a running `windowSum`/`best` and a loop index are kept — no extra data structures. |

A naive approach that re-sums every length-`k` window from scratch is **O(n·k)**, which is noticeably slower for large `k` — the sliding window keeps it at O(n) regardless of `k`.

---

## Edge Cases

- **`k == n`**: there is only one possible window (the whole array) — the loop simply never executes beyond building the first window, and that single sum is the answer.
- **`k == 1`**: every single element is its own "window" of length 1; the answer is just the maximum element in `nums`.
- **Negative numbers**: the sliding window logic doesn't care about sign — `windowSum` can legitimately be negative, and `Math.max` still correctly finds the best (least negative, or positive) window.
- **Precision**: the division into a `double` must happen exactly **once**, at the end — dividing inside the loop on every window (rather than comparing raw sums) would work too but is unnecessary extra floating-point work on every iteration.

---

## Code

See `MaximumAverageSubarrayI.java` in this module for the full, runnable solution (method `findMaxAverage`), including both worked examples above printed from `main`.

```
javac MaximumAverageSubarrayI.java
java MaximumAverageSubarrayI
```

---

## Tips & Tricks

- When every candidate subarray/window has the **same fixed length**, you almost never need to divide inside the loop — compare sums, and divide once at the end.
- This is the "simplest shape" of sliding window: one outer loop, no inner `while` loop, because the window never needs to shrink (its size is fixed by `k`, not by some validity condition).
- Building the first window directly (a simple `for` loop summing `nums[0..k-1]`) before entering the main sliding loop is a common and clean pattern — it avoids needing to special-case "is this the very first window?" inside the main loop.

---

## Common Mistakes to Avoid

❌ Dividing by `k` inside the loop on every window instead of once at the end — not wrong, just unnecessary extra work (and a common source of needless floating-point rounding if done carelessly).
❌ Mixing up which element enters and leaves: the element leaving is `nums[right - k]` (the one *k* positions behind the new right edge), not `nums[right - k - 1]` or `nums[left]` tracked separately — with a fixed-size window, `left` is always implicitly `right - k + 1`, so it doesn't need its own variable.
❌ Forgetting that `windowSum` can be negative (if `nums` contains negative numbers) and assuming `best` should start at `0` instead of the actual first window's sum.
❌ Using `int` division (`best / k`) instead of casting to `double` first — in Java, `int / int` truncates, silently producing a wrong integer-only result instead of the required decimal average.

---

## Practice Problems

1. **LeetCode 2090 — K Radius Subarray Averages (Module 18)**: the same fixed-size window skeleton, but writing an average per valid center index instead of tracking a single maximum.
2. **LeetCode 1343 — Number of Sub-arrays of Size K and Average Greater than or Equal to Threshold**: fixed-size window, but counting how many windows satisfy a condition instead of finding the best one.
3. **LeetCode 1176 — Diet Plan Performance**: fixed-size window of length `k`, comparing the window sum against `lower`/`upper` thresholds to accumulate points.

---

## Summary

- Every window considered has the **same fixed length `k`**, so comparing raw **sums** is equivalent to comparing averages — divide by `k` only once, at the end.
- Build the first window directly, then **slide** one element at a time (add the incoming element, subtract the outgoing one) for O(1) work per step — O(n) total, with no inner `while` loop needed.
- This is the simplest member of the fixed-size sliding window family, directly reusable for other "best/worst/count of fixed-length windows" problems.
- Both worked examples confirm the implementation output: `findMaxAverage(nums1, 4) = 12.75` and `findMaxAverage(nums2, 1) = 5.0`.
