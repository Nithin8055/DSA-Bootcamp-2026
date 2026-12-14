# LeetCode 1004: Max Consecutive Ones III — Complete Guide

**Video Title:** Expert Tips for Solving Leetcode Problem 1004: Max Consecutive Ones III
**Video Link:** https://www.youtube.com/watch?v=Y4SrfoquEpk

## Files in this module

| File | Description | Run it |
|---|---|---|
| `MaxConsecutiveOnesIII.java` | Complete solution (sliding window, at-most-k-zeros) | `javac MaxConsecutiveOnesIII.java && java MaxConsecutiveOnesIII` |

This problem has a single natural solution (sliding window), so one self-contained file serves as both the combined demo and the standalone runnable program.

---

## Table of Contents

1. [Problem Statement](#problem-statement)
2. [Reframing the Problem](#reframing-the-problem)
3. [Sliding Window Algorithm](#sliding-window-algorithm)
4. [Worked Example](#worked-example)
5. [Java Implementation](#java-implementation)
6. [Complexity Analysis](#complexity-analysis)
7. [Tips for Interviews](#tips-for-interviews)
8. [Common Mistakes](#common-mistakes)
9. [Practice Problems](#practice-problems)
10. [Summary](#summary)

---

## Problem Statement

Given a binary array `nums` and an integer `k`, return the maximum number of consecutive `1`s in the array **if you can flip at most `k` `0`s**.

**Example 1**
```
Input:  nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2
Output: 6
```

**Example 2**
```
Input:  nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k = 3
Output: 10
```

---

## Reframing the Problem

This is the direct generalization of **Max Consecutive Ones II** (LeetCode 487, Module 16), which only allowed flipping at most **one** `0`. Here `k` can be any value. The same reframing trick applies:

> What is the **longest subarray** that contains **at most `k` `0`s**?

Whatever zeros happen to be inside that subarray can always be flipped to `1`s, so the subarray's length is exactly the answer. "Longest subarray satisfying a condition" is the classic signal to reach for the **sliding window** technique.

```mermaid
flowchart TD
    A["Max Consecutive Ones III: flip at most k zeros"] --> B["Reframe: find longest subarray with at most k zeros"]
    B --> C["Longest subarray satisfying a condition -> sliding window"]
    C --> D["Generalizes Max Consecutive Ones II (k=1) and Max Consecutive Ones (k=0)"]
```

---

## Sliding Window Algorithm

A window `[left, right]` is valid when it contains **at most `k` `0`s**. Since `nums` is binary, the number of zeros in the window is `windowLength - windowSum` (where `windowSum` is the count of `1`s). So the validity condition is:

```
windowLength - windowSum <= k
```

which can be rearranged to avoid a subtraction underflow concern and read directly as:

```
windowSum + k >= windowLength
```

If this fails, the window has more than `k` zeros and must shrink from the left until it's valid again.

```mermaid
flowchart TD
    A["left = 0, windowSum = 0, answer = 0"] --> B["For right = 0 to n-1"]
    B --> C["windowSum += nums[right]; windowLength = right - left + 1"]
    C --> D{"windowSum + k < windowLength?"}
    D -- Yes --> E["windowSum -= nums[left]; left++; recompute windowLength"]
    E --> D
    D -- No --> F["answer = max(answer, windowLength)"]
    F --> B
    B -- done --> G[Return answer]
```

Notice this is exactly the Module 16 template with `k` generalized from the hardcoded value `1`:
- Module 16 (k=1): valid when `windowSum == windowLength` or `windowSum == windowLength - 1`.
- Module 17 (general k): valid when `windowSum + k >= windowLength`, which covers any number of allowed zeros in one unified comparison.

---

## Worked Example

`nums = [1,1,1,0,0,0,1,1,1,1,0]`, `k = 2`

```mermaid
graph TD
    A["Expand right through the first three 1s and three 0s: window reaches at most 2 zeros before trouble"]
    A --> B["At the third 0, windowSum+k < windowLength -> shrink left until only 2 zeros remain"]
    B --> C["Continue expanding right through four more 1s: window = [1,1,0,0,1,1,1,1], 2 zeros, valid, length 8... but a stray 0 at the far right eventually forces one more shrink"]
    C --> D["Best valid window found: length 6, e.g. covering indices with 1,1,1,0,0,1,1,1,1-style runs with exactly 2 zeros"]
    D --> R["Final answer = 6"]
```

(The exact index trace is mechanical — the key fixed point is that the window always shrinks just enough to keep the zero-count at or below `k`, and the best length seen along the way is `6`.)

---

## Java Implementation

```java
private static int longestOnes(int[] nums, int k) {
    int left = 0;
    int windowSum = 0;
    int answer = 0;

    for (int right = 0; right < nums.length; right++) {
        windowSum += nums[right];
        int windowLength = right - left + 1;

        while (windowSum + k < windowLength) {
            windowSum -= nums[left];
            left++;
            windowLength = right - left + 1;
        }

        answer = Math.max(answer, windowLength);
    }

    return answer;
}
```

**Expected output (from `MaxConsecutiveOnesIII.java`):**
```
nums1 = [1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0], k=2
longestOnes(nums1, k1) = 6
nums2 = [0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1], k=3
longestOnes(nums2, k2) = 10
```

---

## Complexity Analysis

| Metric | Value | Reason |
|---|---|---|
| Time | O(n) | `left` and `right` each move forward at most `n` times total (amortized, not O(n²)) |
| Space | O(1) | Only a few scalar variables are used; no extra arrays |

---

## Tips for Interviews

- Immediately connect this problem to its predecessors: Max Consecutive Ones (k=0 flips) and Max Consecutive Ones II (k=1 flip) — recognizing a problem family and generalizing the solution is exactly what interviewers look for.
- State the window-validity condition in plain English first: "the number of zeros in the window must not exceed `k`," then translate it to `windowSum + k >= windowLength` to avoid subtraction/underflow concerns.
- Emphasize that the same sliding-window skeleton (expand right, shrink left while invalid, update answer) is reused across this entire family of problems — only the validity condition changes.
- Be ready to explain the amortized O(n) argument: despite the nested `while` inside the `for`, `left` only moves forward and does so at most `n` times total.

## Common Mistakes

- Writing the condition as `windowLength - windowSum > k` instead of `windowSum + k < windowLength` — mathematically equivalent, but some implementations risk integer underflow or sign confusion with the subtraction form; the addition form is safer and clearer.
- Using `if` instead of `while` when shrinking — a single shrink step may not restore validity when the window has drifted far past `k` zeros (though in this one-step-growth loop it usually only needs one shrink per iteration, `while` is the robust general pattern).
- Forgetting to recompute `windowLength` after moving `left` inside the shrink loop, causing a stale comparison on the next check.
- Not recognizing the connection to Max Consecutive Ones II and reimplementing the whole sliding window from scratch instead of just generalizing the one condition.

## Practice Problems

1. **LeetCode 1004** — Max Consecutive Ones III (this problem).
2. **LeetCode 487** — Max Consecutive Ones II (Module 16; the special case `k = 1`).
3. **LeetCode 485** — Max Consecutive Ones (Module 15; the special case `k = 0`).
4. **LeetCode 3** — Longest Substring Without Repeating Characters (another "longest subarray/substring with a condition" sliding window problem).

## Summary

- Flipping at most `k` zeros is equivalent to finding the longest subarray containing at most `k` zeros.
- The sliding window's validity check generalizes cleanly: `windowSum + k >= windowLength`.
- This single parameterized condition subsumes both Max Consecutive Ones (`k=0`) and Max Consecutive Ones II (`k=1`) as special cases.
- The algorithm runs in O(n) time and O(1) space, using the same expand-right/shrink-left-while-invalid sliding window skeleton as its predecessors.
