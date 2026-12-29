# LeetCode 1438 – Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit

**Video Link:** https://www.youtube.com/watch?v=-03XJSf8R9E
**Video Title:** LeetCode 1438: Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Brute Force](#approach-1-brute-force)
5. [Approach 2: Sliding Window + Two Monotonic Deques](#approach-2-sliding-window--two-monotonic-deques)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Longest_Subarray_Absolute_Diff_Limit_Complete_Guide.md` – this guide
- `LongestSubarrayLimit.java` – combined demo running both approaches
- `BruteForceSubarrays.java` – standalone brute force solution
- `TwoMonotonicDeques.java` – standalone `O(n)` sliding window solution

```powershell
javac TwoMonotonicDeques.java
java TwoMonotonicDeques
```

---

## Introduction

Find the longest continuous subarray in which **every pair of elements differs by at most `limit`**. Checking pairs is unnecessary: only the **maximum and minimum** of the subarray matter. A sliding window that tracks both with **two monotonic deques** (one for the maximum, one for the minimum) solves it in one pass. It combines the ideas of Sliding Window Maximum and the sliding window blueprint.

---

## Problem Statement

Given an integer array `nums` and an integer `limit`, return the size of the longest non-empty subarray such that the absolute difference between any two of its elements is **less than or equal to `limit`**.

| `nums` | `limit` | Result | Longest valid subarray |
|---|---|---|---|
| `[8, 2, 4, 7]` | 4 | 2 | `[2, 4]` or `[4, 7]` |
| `[10, 1, 2, 4, 7, 2]` | 5 | 4 | `[2, 4, 7, 2]` |
| `[4, 2, 2, 2, 4, 4, 2, 2]` | 0 | 3 | `[2, 2, 2]` |

For `[8, 2, 4, 7]` with `limit = 4`:

```mermaid
flowchart LR
    A["[8] diff 0, valid, size 1"]
    B["[8 2] diff 6, invalid"]
    C["[8 2 4] diff 6, invalid"]
    D["[8 2 4 7] diff 6, invalid"]
    E["[2] [4] [7] valid, size 1"]
    F["[2 4] diff 2, valid, size 2"]
    G["[2 4 7] diff 5, invalid"]
    H["[4 7] diff 3, valid, size 2"]
    A --> B --> C --> D
    E --> F --> G
    F --> H
```

---

## Core Concepts

### Concept 1: Only max − min matters
The largest absolute difference between any two elements of a subarray is simply

> **maximum of the subarray − minimum of the subarray**

So a subarray is valid when `max - min <= limit`.

```mermaid
flowchart TD
    A["subarray"] --> B["find max"]
    A --> C["find min"]
    B --> D["max - min"]
    C --> D
    D --> E{"<= limit?"}
    E -- Yes --> F["valid, counts toward answer"]
    E -- No --> G["invalid"]
```

### Concept 2: "Subarray" should ring the sliding window bell
Subarray + a condition that only gets worse as the window grows = **sliding window**.

1. **Expand** – add `nums[right]` to the window.
2. **Check** – did adding it break the condition?
3. **Shrink** – while broken, remove from the left.
4. **Update** the answer with the window size.

### Concept 3: Max and min of a window need two deques
From Sliding Window Maximum, a **monotonic decreasing deque** keeps the window maximum at its front. Symmetrically, a **monotonic increasing deque** keeps the window **minimum** at its front.

| Deque | Order (front → back) | Front holds |
|---|---|---|
| `maxDeque` | decreasing | window maximum |
| `minDeque` | increasing | window minimum |

### Concept 4: Insert while keeping order
Before adding `x`:
- `maxDeque`: pop from the back while `back < x` (those can never be the maximum again).
- `minDeque`: pop from the back while `back > x` (those can never be the minimum again).

Equal values are **not** popped, so duplicates stay in the deque (see the tips below).

```mermaid
flowchart LR
    A["maxDeque: 8"] -- "2 arrives, 8 < 2? no" --> B["maxDeque: 8, 2"]
    C["minDeque: 8"] -- "2 arrives, 8 > 2: pop" --> D["minDeque: 2"]
```

### Concept 5: Shrinking from the left
Store **values** in the deques. When the left element leaves the window, if it equals the front of a deque, remove that front; otherwise it was already discarded earlier and nothing needs to happen.

```mermaid
flowchart TD
    A["window invalid: max - min > limit"] --> B{"minDeque front == nums[left]?"}
    B -- Yes --> C["minDeque.pollFirst()"]
    B -- No --> D["skip"]
    C --> E{"maxDeque front == nums[left]?"}
    D --> E
    E -- Yes --> F["maxDeque.pollFirst()"]
    E -- No --> G["skip"]
    F --> H["left++"]
    G --> H
    H --> I{"still invalid?"}
    I -- Yes --> B
    I -- No --> J["update answer"]
```

### Full algorithm per `right`

```mermaid
flowchart TD
    S["for right = 0 .. n-1"] --> A["insert nums[right] into minDeque and maxDeque"]
    A --> B{"maxFront - minFront > limit?"}
    B -- Yes --> C["remove nums[left] from deque fronts if equal, left++"]
    C --> B
    B -- No --> D["result = max(result, right - left + 1)"]
    D --> S
```

---

## Approach 1: Brute Force

For each start index, extend the end index while tracking the running maximum and minimum. Once `max - min > limit`, stop extending (adding elements can only widen the range). Record the longest valid size.

It is simple but checks up to `n²` subarrays.

---

## Approach 2: Sliding Window + Two Monotonic Deques

1. Create `minDeque`, `maxDeque`, `left = 0`, `result = 0`.
2. For each `right`:
   - Insert `nums[right]` into both deques, preserving their order.
   - While `maxDeque.first - minDeque.first > limit`:
     - If `minDeque.first == nums[left]`, remove it.
     - If `maxDeque.first == nums[left]`, remove it.
     - `left++`.
   - `result = max(result, right - left + 1)`.
3. Return `result`.

---

## Worked Examples

### Example 1: `nums = [8, 2, 4, 7]`, `limit = 4`

| `right` | Value | `minDeque` | `maxDeque` | `max - min` | Shrink | `left` | Window size | `result` |
|---|---|---|---|---|---|---|---|---|
| 0 | 8 | `8` | `8` | 0 | – | 0 | 1 | 1 |
| 1 | 2 | `2` (8 popped) | `8, 2` | 6 > 4 | `8` leaves `maxDeque` | 1 | 1 | 1 |
| 2 | 4 | `2, 4` | `4` (2 popped) | 2 | – | 1 | 2 | 2 |
| 3 | 7 | `2, 4, 7` | `7` (4 popped) | 5 > 4 | `2` leaves `minDeque` | 2 | 2 | 2 |

After the last shrink: `minDeque = 4, 7`, `maxDeque = 7`, difference `3 <= 4`. Answer **2** ✅

Check step `right = 1` in detail:

```mermaid
sequenceDiagram
    participant R as right = 1 (value 2)
    participant Min as minDeque
    participant Max as maxDeque
    R->>Min: pop 8 (8 > 2), add 2 -> [2]
    R->>Max: keep 8 (8 < 2 false), add 2 -> [8, 2]
    Note over Min,Max: 8 - 2 = 6 > 4, window invalid
    R->>Max: nums[left] = 8 equals front, pollFirst -> [2]
    Note over R: left becomes 1, 2 - 2 = 0 is valid
```

### Example 2: `nums = [4, 2, 2, 2, 4, 4, 2, 2]`, `limit = 0`

With `limit = 0` every element in the window must be equal. The longest run of equal values is `[2, 2, 2]`, so the answer is **3** ✅. Because duplicates are kept in the deques, removing one `2` on the left removes only one copy, leaving the others correctly in place.

### Example 3: `nums = [10, 1, 2, 4, 7, 2]`, `limit = 5`

The window grows to `[10]`, `[10, 1]` is invalid (diff 9) and shrinks to `[1]`, then grows to `[1, 2, 4]` (diff 3); adding `7` gives diff 6, so `1` is dropped, leaving `[2, 4, 7]` (diff 5); adding `2` gives `[2, 4, 7, 2]` (diff 5) → size 4. Answer **4** ✅

---

## Code

### Approach 1 – Brute Force

```java
public static int longestSubarray(int[] nums, int limit) {
    int best = 0;
    for (int start = 0; start < nums.length; start++) {
        int max = nums[start];
        int min = nums[start];
        for (int end = start; end < nums.length; end++) {
            max = Math.max(max, nums[end]);
            min = Math.min(min, nums[end]);
            if (max - min > limit) {
                break;
            }
            best = Math.max(best, end - start + 1);
        }
    }
    return best;
}
```

### Approach 2 – Sliding Window + Two Monotonic Deques

```java
public static int longestSubarray(int[] nums, int limit) {
    Deque<Integer> minDeque = new ArrayDeque<>(); // increasing, front = min
    Deque<Integer> maxDeque = new ArrayDeque<>(); // decreasing, front = max
    int left = 0;
    int result = 0;

    for (int right = 0; right < nums.length; right++) {
        while (!minDeque.isEmpty() && minDeque.peekLast() > nums[right]) {
            minDeque.pollLast();
        }
        minDeque.addLast(nums[right]);

        while (!maxDeque.isEmpty() && maxDeque.peekLast() < nums[right]) {
            maxDeque.pollLast();
        }
        maxDeque.addLast(nums[right]);

        while (maxDeque.peekFirst() - minDeque.peekFirst() > limit) {
            if (minDeque.peekFirst() == nums[left]) {
                minDeque.pollFirst();
            }
            if (maxDeque.peekFirst() == nums[left]) {
                maxDeque.pollFirst();
            }
            left++;
        }

        result = Math.max(result, right - left + 1);
    }
    return result;
}
```

### Output of the demo

Test cases in order: `[8,2,4,7]`/4, `[10,1,2,4,7,2]`/5, `[4,2,2,2,4,4,2,2]`/0, `[5]`/0, `[1,5,6,7,8,10,6,5,6]`/4.

```text
[8, 2, 4, 7], limit=4 -> 2 (approaches agree: true)
[10, 1, 2, 4, 7, 2], limit=5 -> 4 (approaches agree: true)
[4, 2, 2, 2, 4, 4, 2, 2], limit=0 -> 3 (approaches agree: true)
[5], limit=0 -> 1 (approaches agree: true)
[1, 5, 6, 7, 8, 10, 6, 5, 6], limit=4 -> 5 (approaches agree: true)
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| Brute force | `O(n^2)` | `O(1)` |
| Sliding window + two deques | `O(n)` | `O(n)` |

In the deque solution, `right` moves `n` times and `left` moves at most `n` times. Each value is added to and removed from each deque at most once, so the total work is `O(n)`. In the worst case (for example a sorted array with a huge `limit`) a deque can hold all `n` values.

---

## Tips & Tricks

- "Longest subarray with a condition on max and min" → **sliding window + two monotonic deques**.
- Use a **decreasing** deque for the maximum and an **increasing** deque for the minimum.
- Keep the deques in order **before** reading their fronts.
- Pop with strict comparisons (`<` and `>`) so duplicates remain; removing `nums[left]` then removes exactly one copy.
- Window size is `right - left + 1`.
- Sliding window recipe: expand → check → shrink while invalid → update the answer.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 239 – Sliding Window Maximum | one monotonic deque |
| LeetCode 739 – Daily Temperatures | monotonic stack |
| LeetCode 496 – Next Greater Element I | monotonic stack + map |
| LeetCode 862 – Shortest Subarray with Sum at Least K | monotonic deque on prefix sums |
| LeetCode 1004 – Max Consecutive Ones III | sliding window with a condition |
| LeetCode 2762 – Continuous Subarrays | two monotonic deques (max − min ≤ 2) |

---

## Common Mistakes to Avoid

- **Checking every pair of elements** – only `max - min` is needed.
- **Using one deque** – both the maximum and the minimum are required.
- **Wrong deque order** – the max deque is decreasing, the min deque is increasing.
- **Reading the fronts before inserting `nums[right]`** – insert first, then check.
- **Shrinking only once** – use a `while` loop, as several elements may need to leave.
- **Popping equal values from the back** – with duplicates, this makes the left removal drop the wrong number of copies.
- **Using `if` instead of `while` on the validity check** – the window can need more than one step to become valid.

---

## Summary

- A subarray is valid when `max - min <= limit`.
- Use a sliding window; track max with a decreasing deque and min with an increasing deque.
- Expand with `right`, shrink from `left` while invalid (removing `nums[left]` from a deque front if it matches), then update the best size.
- Time `O(n)`, space `O(n)`.

