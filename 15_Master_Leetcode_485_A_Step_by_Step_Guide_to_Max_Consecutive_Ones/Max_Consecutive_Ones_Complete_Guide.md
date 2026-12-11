# LeetCode 485: Max Consecutive Ones — Complete Guide

**Video Title:** Master Leetcode 485: A Step by Step Guide to Max Consecutive Ones
**Video Link:** https://www.youtube.com/watch?v=9g1dV8UuYiM

## Files in this module

| File | Description | Run it |
|---|---|---|
| `MaxConsecutiveOnes.java` | Combined demo — both approaches in one `main` | `javac MaxConsecutiveOnes.java && java MaxConsecutiveOnes` |
| `SimpleCounterMaxConsecutiveOnes.java` | Simple running-streak counter, standalone | `javac SimpleCounterMaxConsecutiveOnes.java && java SimpleCounterMaxConsecutiveOnes` |
| `SlidingWindowMaxConsecutiveOnes.java` | Generic sliding-window template, standalone | `javac SlidingWindowMaxConsecutiveOnes.java && java SlidingWindowMaxConsecutiveOnes` |

Each file is self-contained — compile and run it on its own to see just that approach in action.

---

## Table of Contents

1. [Problem Statement](#problem-statement)
2. [Approach 1: Simple Counter](#approach-1-simple-counter)
3. [Approach 2: Sliding Window (Generic Template)](#approach-2-sliding-window-generic-template)
4. [Worked Example](#worked-example)
5. [Java Implementation](#java-implementation)
6. [Complexity Analysis](#complexity-analysis)
7. [Tips for Interviews](#tips-for-interviews)
8. [Common Mistakes](#common-mistakes)
9. [Practice Problems](#practice-problems)
10. [Summary](#summary)

---

## Problem Statement

Given a binary array `nums` (containing only `0`s and `1`s), return the **maximum number of consecutive `1`s** in the array.

**Example 1**
```
Input:  nums = [1,1,0,1,1,1]
Output: 3
```

**Example 2**
```
Input:  nums = [1,0,1,1,0,1]
Output: 2
```

---

## Approach 1: Simple Counter

Any answer to this problem is always a **subarray** — a contiguous run of `1`s. Whenever a problem's answer is guaranteed to be a contiguous subarray, it's worth asking: *could this be solved with a sliding window?* Here, though, a window isn't even strictly necessary — a single running streak counter is enough.

```mermaid
flowchart TD
    A[Start: currentStreak = 0, maxStreak = 0] --> B[For each num in nums]
    B --> C{num == 1?}
    C -- Yes --> D[currentStreak++]
    C -- No --> E[currentStreak = 0]
    D --> F["maxStreak = max(maxStreak, currentStreak)"]
    E --> F
    F --> B
    B -- done --> G[Return maxStreak]
```

- **Time:** O(n) — single pass
- **Space:** O(1)

---

## Approach 2: Sliding Window (Generic Template)

This problem is simple enough that the counter above is the natural solution, but it's also a great first example for learning the **general sliding-window template**, which becomes essential for harder subarray/substring problems later on.

### The General Sliding Window Template

Every sliding window problem follows the same shape:
1. Maintain a window `[left, right]` and some running value for it (a sum, a count, a set of characters, etc.).
2. Expand the window by moving `right` forward one step at a time, updating the running value.
3. While the window's condition is **not satisfied**, shrink the window from the left (update the running value, then move `left` forward) until it's satisfied again.
4. Update the answer using the current (now-valid) window size.

```mermaid
flowchart TD
    A["left = 0, windowSum = 0, answer = 0"] --> B["For right = 0 to n-1"]
    B --> C["windowSum += nums[right]"]
    C --> D{"(right - left + 1) != windowSum?"}
    D -- Yes --> E["windowSum -= nums[left]; left++"]
    E --> D
    D -- No --> F["answer = max(answer, right - left + 1)"]
    F --> B
    B -- done --> G[Return answer]
```

For this specific problem, the window is "valid" exactly when **every element in it is a `1`** — which is true precisely when `windowSum` (count of 1s in the window) equals the window's length (`right - left + 1`). If a `0` ever enters the window, the counts no longer match, so the `while` loop shrinks from the left until the `0` has been pushed out.

- **Time:** O(n) — even though there's a nested `while` loop, `left` only ever moves forward, and it can move at most `n` times across the *entire* run of the algorithm (not per iteration of `right`). So the total work is O(n) + O(n) = O(n), not O(n²).
- **Space:** O(1)

---

## Worked Example

`nums = [1, 1, 0, 1, 1, 1]`

```mermaid
graph TD
    A["right=0 (1): windowSum=1, len=1, 1==1 valid -> answer=1"]
    A --> B["right=1 (1): windowSum=2, len=2, 2==2 valid -> answer=2"]
    B --> C["right=2 (0): windowSum=2, len=3, 3!=2 -> shrink until len==windowSum -> left=3, windowSum=0, len=0 -> answer stays 2"]
    C --> D["right=3 (1): windowSum=1, len=1, valid -> answer stays 2"]
    D --> E["right=4 (1): windowSum=2, len=2, valid -> answer stays 2"]
    E --> F["right=5 (1): windowSum=3, len=3, valid -> answer=3"]
    F --> R["Final answer = 3"]
```

---

## Java Implementation

```java
// Approach 1: Simple counter
private static int findMaxConsecutiveOnesSimple(int[] nums) {
    int currentStreak = 0;
    int maxStreak = 0;
    for (int num : nums) {
        currentStreak = (num == 1) ? currentStreak + 1 : 0;
        maxStreak = Math.max(maxStreak, currentStreak);
    }
    return maxStreak;
}

// Approach 2: Sliding window
private static int findMaxConsecutiveOnesSlidingWindow(int[] nums) {
    int left = 0;
    int windowSum = 0;
    int answer = 0;

    for (int right = 0; right < nums.length; right++) {
        windowSum += nums[right];

        while ((right - left + 1) != windowSum) {
            windowSum -= nums[left];
            left++;
        }

        answer = Math.max(answer, right - left + 1);
    }
    return answer;
}
```

**Expected output (from `MaxConsecutiveOnes.java`):**
```
nums1 = [1, 1, 0, 1, 1, 1]
findMaxConsecutiveOnesSimple(nums1) = 3
findMaxConsecutiveOnesSlidingWindow(nums1) = 3
nums2 = [1, 0, 1, 1, 0, 1]
findMaxConsecutiveOnesSimple(nums2) = 2
findMaxConsecutiveOnesSlidingWindow(nums2) = 2
```

---

## Complexity Analysis

| Approach | Time | Space | Notes |
|---|---|---|---|
| Simple counter | O(n) | O(1) | Simplest, most direct solution for this problem |
| Sliding window | O(n) amortized | O(1) | More machinery than needed here, but the template generalizes to harder problems |

---

## Tips for Interviews

- Recognize the signal: whenever an answer must be a **contiguous subarray/substring**, sliding window is worth considering.
- For this specific problem, mention upfront that a simple counter is the cleanest solution — but demonstrating the sliding-window template shows you understand the more general technique interviewers often want to see.
- Be ready to justify why the nested `while` loop inside a `for` loop is still O(n) overall: `left` and `right` each traverse the array at most once across the whole run, so total movements are bounded by `2n`, not `n²`.
- Clearly state the window's "valid" condition in words before coding it — here: "every element in the window is a 1," translated to `(right - left + 1) == windowSum`.

## Common Mistakes

- Forgetting to reset the streak to `0` (not decrement or leave unchanged) when a `0` is encountered in the simple-counter approach.
- In the sliding-window approach, shrinking the window with `if` instead of `while` — a single shrink step might not be enough to restore validity if multiple elements need to be removed (not an issue in this exact problem since one `0` triggers exactly one shrink per entry, but the `while` is the correct general pattern).
- Updating the answer *before* the window becomes valid again (inside the `while` loop) instead of after it exits.
- Assuming sliding window implies O(n²) because of the nested loop — missing the amortized O(n) argument.

## Practice Problems

1. **LeetCode 485** — Max Consecutive Ones (this problem).
2. **LeetCode 1004** — Max Consecutive Ones III (allows flipping up to `k` zeros — same sliding-window template, harder condition).
3. **LeetCode 3** — Longest Substring Without Repeating Characters (classic sliding window on strings).
4. **LeetCode 209** — Minimum Size Subarray Sum (sliding window with a "shrink while sum >= target" condition).

## Summary

- The answer to "max consecutive 1s" is always a contiguous subarray, which is a strong hint to consider sliding window.
- A simple running-streak counter is actually the most direct solution for this specific problem.
- The generic sliding-window template — expand right, shrink left while invalid, then update the answer — is worth practicing here because it scales to much harder subarray problems (e.g., Max Consecutive Ones III, which adds a "flip at most k zeros" twist).
- Both approaches run in O(n) time and O(1) space.
