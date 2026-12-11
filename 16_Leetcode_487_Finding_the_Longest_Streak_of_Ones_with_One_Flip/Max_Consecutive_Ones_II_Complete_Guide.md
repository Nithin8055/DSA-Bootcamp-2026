# LeetCode 487: Max Consecutive Ones II — Complete Guide

**Video Title:** Leetcode 487 Walkthrough : Finding the Longest Streak of Ones with One Flip
**Video Link:** https://www.youtube.com/watch?v=pAFw8eVJRiE

## Files in this module

| File | Description | Run it |
|---|---|---|
| `MaxConsecutiveOnesII.java` | Complete solution (sliding window, at-most-one-zero) | `javac MaxConsecutiveOnesII.java && java MaxConsecutiveOnesII` |

This problem has a single natural solution (sliding window), so one self-contained file serves as both the combined demo and the standalone runnable program.

> Note: LeetCode 487 is a premium problem. This module explains and implements the same algorithm independently of LeetCode access.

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

Given a binary array `nums`, return the maximum number of consecutive `1`s in the array **if you can flip at most one `0`**.

**Example 1**
```
Input:  nums = [1,0,1,1,0]
Output: 4
```

**Example 2**
```
Input:  nums = [1,0,1,1,0,1]
Output: 4
```

---

## Reframing the Problem

This is a direct follow-up to **Max Consecutive Ones** (LeetCode 485, Module 15). Flipping a `0` to a `1` is a side-effect of a simpler question:

> What is the **longest subarray** that contains **at most one `0`**?

Whatever single `0` happens to be inside that subarray can always be flipped to a `1`, so the subarray's length is exactly the answer. "Longest subarray satisfying some condition" is the classic signal to reach for the **sliding window** technique — the same template used for Max Consecutive Ones.

```mermaid
flowchart TD
    A["Max Consecutive Ones II: flip at most one 0"] --> B["Reframe: find longest subarray with at most one 0"]
    B --> C["Longest subarray satisfying a condition -> sliding window"]
```

---

## Sliding Window Algorithm

A window `[left, right]` is valid when it contains **at most one `0`**. Since `nums` is binary, this is equivalent to comparing `windowSum` (count of `1`s in the window) against `windowLength = right - left + 1`:

- `windowSum == windowLength` -> zero `0`s in the window.
- `windowSum == windowLength - 1` -> exactly one `0` in the window.

If neither holds, the window has **more than one** `0` and must shrink from the left until one of the two conditions is true again.

```mermaid
flowchart TD
    A["left = 0, windowSum = 0, answer = 0"] --> B["For right = 0 to n-1"]
    B --> C["windowSum += nums[right]; windowLength = right - left + 1"]
    C --> D{"windowSum == windowLength OR windowSum == windowLength - 1?"}
    D -- No --> E["windowSum -= nums[left]; left++; recompute windowLength"]
    E --> D
    D -- Yes --> F["answer = max(answer, right - left + 1)"]
    F --> B
    B -- done --> G[Return answer]
```

---

## Worked Example

`nums = [1, 0, 1, 1, 0]`

```mermaid
graph TD
    A["right=0 (1): windowSum=1, len=1, 1==1 valid -> answer=1"]
    A --> B["right=1 (0): windowSum=1, len=2, 1==2-1 valid -> answer=2"]
    B --> C["right=2 (1): windowSum=2, len=3, 2==3-1 valid -> answer=3"]
    C --> D["right=3 (1): windowSum=3, len=4, 3==4-1 valid -> answer=4"]
    D --> E["right=4 (0): windowSum=3, len=5 -> invalid (3!=5, 3!=4) -> shrink left twice"]
    E --> F["After shrinking: left=2, windowSum=2, len=3, 2==3-1 valid -> answer stays 4"]
    F --> R["Final answer = 4"]
```

---

## Java Implementation

```java
private static int findMaxConsecutiveOnesWithOneFlip(int[] nums) {
    int left = 0;
    int windowSum = 0;
    int answer = 0;

    for (int right = 0; right < nums.length; right++) {
        windowSum += nums[right];
        int windowLength = right - left + 1;

        while (!(windowSum == windowLength || windowSum == windowLength - 1)) {
            windowSum -= nums[left];
            left++;
            windowLength = right - left + 1;
        }

        answer = Math.max(answer, right - left + 1);
    }

    return answer;
}
```

**Expected output (from `MaxConsecutiveOnesII.java`):**
```
nums1 = [1, 0, 1, 1, 0]
findMaxConsecutiveOnesWithOneFlip(nums1) = 4
nums2 = [1, 0, 1, 1, 0, 1]
findMaxConsecutiveOnesWithOneFlip(nums2) = 4
```

---

## Complexity Analysis

| Metric | Value | Reason |
|---|---|---|
| Time | O(n) | `left` and `right` each move forward at most `n` times total (amortized, not O(n²) despite the nested loop) |
| Space | O(1) | Only a few scalar variables are used |

---

## Tips for Interviews

- Explicitly reframe "flip at most one 0" as "find the longest subarray with at most one 0" — this reframing is the key insight that unlocks the sliding window approach.
- State the window-validity condition in plain English before coding it: "the window contains zero or one zero."
- Mention that this problem directly generalizes from Max Consecutive Ones (LeetCode 485) and itself generalizes further into Max Consecutive Ones III (LeetCode 1004, allowing up to `k` flips) — recognizing problem families impresses interviewers.
- Justify the O(n) time complexity by noting `left` never resets and only moves forward, across the whole run, at most `n` times.

## Common Mistakes

- Trying to track "has one 0 been flipped yet" with a boolean flag instead of comparing window sum to window length — this gets complicated quickly when the window needs to shrink and "un-flip" a zero.
- Using `if` instead of `while` when shrinking the window — a single shrink step may not be enough to restore validity.
- Off-by-one errors in the validity check — forgetting that `windowSum == windowLength - 1` (not `windowLength`) represents "exactly one zero."
- Forgetting to recompute `windowLength` after `left` moves inside the shrinking loop, leading to a stale comparison on the next iteration.

## Practice Problems

1. **LeetCode 487** — Max Consecutive Ones II (this problem, premium).
2. **LeetCode 485** — Max Consecutive Ones (Module 15; the base case with zero flips allowed).
3. **LeetCode 1004** — Max Consecutive Ones III (generalizes to at most `k` flips).
4. **LeetCode 3** — Longest Substring Without Repeating Characters (another "longest subarray/substring with a condition" sliding window problem).

## Summary

- Flipping at most one `0` is equivalent to finding the longest subarray containing at most one `0`.
- The sliding window's validity check reduces to a simple comparison: `windowSum` (count of 1s) must equal `windowLength` or `windowLength - 1`.
- Shrinking the window with a `while` loop guarantees validity is restored before updating the answer.
- This is the exact same template as Max Consecutive Ones (Module 15) and is a stepping stone to Max Consecutive Ones III, which allows up to `k` flips instead of just one.
