# LeetCode 1695 – Maximum Erasure Value

**Video Link:** https://www.youtube.com/watch?v=V20m7VFjYKc
**Video Title:** LeetCode 1695 Solution in Hindi | Maximum Erasure Value Solution in Hindi

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept: Sliding Window + HashSet](#core-concept-sliding-window--hashset)
4. [Approach: Variable-Size Window with a Running Sum](#approach-variable-size-window-with-a-running-sum)
5. [Worked Example](#worked-example)
6. [Code](#code)
7. [Complexity](#complexity)
8. [Tips & Tricks](#tips--tricks)
9. [Practice Problems](#practice-problems)
10. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
11. [Summary](#summary)

**Files in this module**
- `Maximum_Erasure_Value_Complete_Guide.md` – this guide
- `MaximumErasureValue.java` – runnable solution with `main`
- `MaximumErasureValueSlidingWindow.java` – standalone sliding window + HashSet approach

---

## Introduction
"Erasure Value" sounds unusual, but the problem is really asking for something very familiar: find the **contiguous subarray with all unique elements** whose **sum is maximum**. The word "erase" simply refers to removing that subarray from the array — its "value" is just the sum of the elements removed. This is a direct extension of the classic **Longest Substring Without Repeating Characters** pattern, except we now track a **sum** instead of a **length**.

---

## Problem Statement
You are given an array of **positive integers** `nums`. You want to erase a **subarray** containing **unique elements only**. The **score** of this subarray is the **sum of its elements**.

Return the **maximum score** you can get by erasing exactly one such subarray.

A subarray is a contiguous part of an array.

| nums | Valid unique subarrays considered | Max sum |
|---|---|---|
| `[4, 2, 4, 5, 6]` | `[4,2]`→6, `[2,4]`→6, `[4,5,6]`→15, `[2,4,5,6]`→17 | **17** |
| `[5, 2, 1, 2, 5, 2, 1, 2, 5]` | best run: `[5,2,1]` or `[2,1,2]`→wait, must stay unique... best is `[5,2,1]`/`[2,5]`-type windows, all length-3 unique windows sum to **8** | **8** |

In the second example every maximal unique window (`5,2,1`, `2,1,2`→invalid since 2 repeats, `1,2,5`, `2,5,2`→invalid, `5,2,1`, ...) that stays unique has length 3 and sum 8 — the repeating pattern caps the window size at 3.

---

## Core Concept: Sliding Window + HashSet
This is a **variable-size sliding window** problem, exactly like finding the longest substring without repeating characters — just replace *"length of window"* with *"sum of window"*:

- Expand the window by moving a `right` pointer forward, adding `nums[right]` to a `HashSet` and to a running `sum`.
- If `nums[right]` is **already in the set** (a duplicate within the current window), the window is no longer "unique" — **shrink from the left** (`left` pointer), removing elements from both the set and the sum, until the duplicate is gone.
- After every expansion (and any necessary shrinking), the current window is guaranteed unique — update the answer with `Math.max(answer, sum)`.

```mermaid
flowchart TD
    S["right = 0 .. n-1: expand window"] --> Q{"set contains nums[right]?"}
    Q -- Yes --> W["while set contains nums[right]: remove nums[left] from set and sum; left++"]
    W --> Q
    Q -- No --> A["set.add(nums[right]); sum += nums[right]"]
    A --> M["answer = max(answer, sum)"]
    M --> S
```

---

## Approach: Variable-Size Window with a Running Sum
1. Create an empty `Set<Integer> set`, and variables `sum = 0`, `left = 0`, `answer = 0`.
2. For each `right` from `0` to `n - 1`:
   - **While** `set` already contains `nums[right]` (a duplicate is about to enter the window): remove `nums[left]` from the set, subtract `nums[left]` from `sum`, and increment `left`. Repeat until the duplicate is cleared from the window.
   - Now it's safe to add: `set.add(nums[right])` and `sum += nums[right]`.
   - Update `answer = Math.max(answer, sum)`.
3. Return `answer` once the loop completes.

This mirrors the generic sliding-window template: start the window at index `0`, expand with `right`, and whenever the "uniqueness" condition is violated, shrink with `left` until it's restored again.

---

## Worked Example
`nums = [4, 2, 4, 5, 6]`

| right | nums[right] | Action | set | sum | answer |
|---|---|---|---|---|---|
| 0 | 4 | not in set → add | `{4}` | 4 | 4 |
| 1 | 2 | not in set → add | `{4,2}` | 6 | 6 |
| 2 | 4 | **in set!** → remove `nums[left]=4` (left=0→1), sum = 2; now add 4 | `{2,4}` | 6 | 6 |
| 3 | 5 | not in set → add | `{2,4,5}` | 11 | 11 |
| 4 | 6 | not in set → add | `{2,4,5,6}` | 17 | **17** |

Final answer: **17** (window `[2, 4, 5, 6]`).

---

## Code

### Approach – Sliding Window with HashSet
```java
public static int maximumUniqueSubarray(int[] nums) {
    Set<Integer> set = new HashSet<>();
    int left = 0;
    int sum = 0;
    int answer = 0;

    for (int right = 0; right < nums.length; right++) {
        while (set.contains(nums[right])) {
            set.remove(nums[left]);
            sum -= nums[left];
            left++;
        }
        set.add(nums[right]);
        sum += nums[right];
        answer = Math.max(answer, sum);
    }
    return answer;
}
```

Run:
```bash
javac MaximumErasureValue.java
java MaximumErasureValue
```
Expected output:
```
17
8
```

---

## Complexity
Let `n` = length of `nums`.

| | Sliding Window + HashSet |
|---|---|
| Time | **O(n)** — each element is added to the set and removed from it **at most once**, so `left` and `right` together make at most `2n` moves |
| Space | **O(m)** — where `m` is the number of unique elements the set can hold at any time (bounded by the window size, at most `n`) |

---

## Tips & Tricks
- This is the exact same sliding-window skeleton used for "Longest Substring Without Repeating Characters" — only the tracked quantity changes from a **count/length** to a **sum**.
- Always update the `sum` and the `set` **together** — add/remove an element from both at the same time to keep them in sync.
- Use a `while` loop (not `if`) for the shrinking step — a single duplicate might require removing **multiple** elements from the left before the window becomes valid again.
- `set.contains(nums[right])` must be checked **before** adding `nums[right]` to the set, otherwise the set would always "contain" the current element trivially.

---

## Practice Problems
- LeetCode 3 – Longest Substring Without Repeating Characters
- LeetCode 1004 – Max Consecutive Ones III
- LeetCode 1248 – Count Number of Nice Subarrays
- LeetCode 713 – Subarray Product Less Than K

---

## Common Mistakes to Avoid
- Forgetting to subtract `nums[left]` from `sum` when shrinking the window (only updating the set, not the sum).
- Using `if` instead of `while` for the shrink step — one shrink step may not be enough to remove the duplicate if there are other elements in between.
- Adding `nums[right]` to the set/sum **before** checking (and resolving) whether it's already present, which breaks the uniqueness invariant.
- Initializing `answer` incorrectly (it should start at `0`, since all elements are positive and an empty subarray has sum `0`, which is a valid baseline).

---

## Summary
- Maximum Erasure Value asks for the maximum-sum **contiguous subarray with all unique elements**.
- Solved with a classic variable-size sliding window: expand with `right`, track elements in a `HashSet` plus a running `sum`.
- Whenever a duplicate would enter the window, shrink from `left` (removing from both set and sum) until the window is unique again.
- Time: **O(n)**, Space: **O(m)** where `m` is the number of unique elements in the window.

