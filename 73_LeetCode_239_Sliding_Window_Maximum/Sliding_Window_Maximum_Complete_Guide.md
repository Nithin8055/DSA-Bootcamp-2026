# LeetCode 239 – Sliding Window Maximum

**Video Link:** https://www.youtube.com/watch?v=ZiZWg0gjJhE
**Video Title:** LeetCode 239: Sliding Window Maximum

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Brute Force](#approach-1-brute-force)
5. [Approach 2: Monotonic Deque](#approach-2-monotonic-deque)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Sliding_Window_Maximum_Complete_Guide.md` – this guide
- `SlidingWindowMaximum.java` – combined demo running both approaches
- `BruteForceWindows.java` – standalone brute force solution
- `MonotonicDeque.java` – standalone `O(n)` solution with a monotonic deque

```powershell
javac MonotonicDeque.java
java MonotonicDeque
```

---

## Introduction

A window of size `k` slides over an array one step at a time, and the **maximum of every window** is needed. Recomputing the maximum for each window is slow. The fast solution stores only the elements that can still become a maximum, in a **monotonic decreasing deque**, the queue version of the monotonic stack idea from the earlier stack problems.

---

## Problem Statement

Given an integer array `nums` and a window size `k`, the window moves from the far left to the far right by one position each time. Return an array holding the maximum of each window.

| `nums` | `k` | Result |
|---|---|---|
| `[1, 3, -1, -3, 5, 3, 6, 7]` | 3 | `[3, 3, 5, 5, 6, 7]` |
| `[1]` | 1 | `[1]` |
| `[4, 3, 2, 0, 5, 9, 1, 2]` | 3 | `[4, 3, 5, 9, 9, 9]` |

```mermaid
graph LR
    subgraph "nums = 1 3 -1 -3 5 3 6 7, k = 3"
    W1["[1 3 -1] max 3"] --> W2["[3 -1 -3] max 3"] --> W3["[-1 -3 5] max 5"] --> W4["[-3 5 3] max 5"] --> W5["[5 3 6] max 6"] --> W6["[3 6 7] max 7"]
    end
```

### Result size
The first window uses `k` elements; the remaining `n - k` elements each create one more window. So the result has **`n - k + 1`** values.

```mermaid
flowchart LR
    A["n elements"] --> B["first window uses k"]
    B --> C["n - k slides left"]
    C --> D["windows = n - k + 1"]
```

---

## Core Concepts

### Concept 1: One variable is not enough
When the window slides from `[4, 3, 2]` to `[3, 2, 0]`, the maximum `4` leaves. The new maximum, `3`, must have been **remembered** from before, so more than just the current maximum has to be stored.

### Concept 2: Store, compare, and remove from the front
Three needs appear:
1. **Store** candidate elements.
2. **Compare** every new element with the stored ones.
3. **Remove** elements that fell out of the window, oldest first.

An `ArrayList` is slow for removing the first element (everything shifts, `O(n)`). A queue removes from the front in `O(1)`, and because stored elements must also be removed from the **back**, a **double-ended queue (deque)** is used.

### Concept 3: Which elements are useless?
Suppose the deque holds `10, 5` and `9` arrives:
- `5` is smaller than `9` **and** older than `9`. It leaves the window before `9` does, and `9` is always bigger, so `5` can never be a maximum again → remove it from the **back**.
- `10` is larger, so it stays.

```mermaid
flowchart LR
    A["deque: 10, 5"] -- "9 arrives, 5 < 9: remove 5" --> B["deque: 10"]
    B -- "add 9" --> C["deque: 10, 9"]
```

So the deque is always in **decreasing order** (monotonic decreasing) and the **front is the maximum of the window**.

### Concept 4: Store indices, not values
When the window slides, the front may be the element that just left the window. With only values, you cannot tell (values can repeat or be arbitrary). With **indices**, the check is simple:

> If the front index equals `i - k`, it has left the window → remove it from the front.

```mermaid
flowchart TD
    A["Current index i, window = i-k+1 .. i"] --> B{"front index == i - k?"}
    B -- Yes --> C["pollFirst (expired)"]
    B -- No --> D["keep front"]
```

### Concept 5: When to record an answer
The first `k - 1` elements do not yet form a window. Record the maximum only when `i >= k - 1`.

### Full loop per element

```mermaid
flowchart TD
    S["for each index i"] --> P{"deque not empty and nums[last] < nums[i]?"}
    P -- Yes --> R["pollLast"]
    R --> P
    P -- No --> A["addLast(i)"]
    A --> E{"first == i - k?"}
    E -- Yes --> F["pollFirst"]
    E -- No --> G{"i >= k - 1?"}
    F --> G
    G -- Yes --> H["result = nums[first]"]
    G -- No --> N["next i"]
    H --> N
```

---

## Approach 1: Brute Force

For each of the `n - k + 1` windows, scan its `k` elements and keep the largest. It is correct but repeats work: each element is read up to `k` times.

---

## Approach 2: Monotonic Deque

1. Create `result` of size `n - k + 1` and an empty `Deque<Integer>` of indices.
2. For each index `i`:
   - While the deque is not empty and `nums[last] < nums[i]`, remove the last index.
   - Add `i` at the back.
   - If the first index equals `i - k`, remove it from the front.
   - If `i >= k - 1`, store `nums[first]` into the result.
3. Return `result`.

Equal values are kept (the comparison is strictly `<`), which is harmless because the older equal value leaves first and the newer one takes over.

---

## Worked Examples

### Example 1: `nums = [1, 3, -1, -3, 5, 3, 6, 7]`, `k = 3`

The deque shows **indices** with their values in brackets.

| `i` | `nums[i]` | Removed from back | Deque after adding | Front expired? | Output |
|---|---|---|---|---|---|
| 0 | 1 | – | `0(1)` | no | – |
| 1 | 3 | `0(1)` | `1(3)` | no | – |
| 2 | -1 | – | `1(3), 2(-1)` | no | 3 |
| 3 | -3 | – | `1(3), 2(-1), 3(-3)` | `1 == 0`? no | 3 |
| 4 | 5 | `3, 2, 1` | `4(5)` | `4 == 1`? no | 5 |
| 5 | 3 | – | `4(5), 5(3)` | `4 == 2`? no | 5 |
| 6 | 6 | `5, 4` | `6(6)` | no | 6 |
| 7 | 7 | `6` | `7(7)` | no | 7 |

Result: `[3, 3, 5, 5, 6, 7]` ✅

### Example 2: the front expires, `nums = [5, 4, 3, 2, 1]`, `k = 3`

| `i` | `nums[i]` | Deque after adding | Front expired? | Output |
|---|---|---|---|---|
| 0 | 5 | `0(5)` | no | – |
| 1 | 4 | `0(5), 1(4)` | no | – |
| 2 | 3 | `0(5), 1(4), 2(3)` | `0 == -1`? no | 5 |
| 3 | 2 | `0(5), 1(4), 2(3), 3(2)` → after expiry `1(4), 2(3), 3(2)` | `0 == 0` yes → remove | 4 |
| 4 | 1 | `1(4), 2(3), 3(2), 4(1)` → after expiry `2(3), 3(2), 4(1)` | `1 == 1` yes → remove | 3 |

Result: `[5, 4, 3]` ✅ (the maximum `5` left the window, so it had to be removed from the front).

### Example 3: `nums = [4, 3, 2, 0, 5, 9, 1, 2]`, `k = 3`

| Window | Maximum |
|---|---|
| `[4, 3, 2]` | 4 |
| `[3, 2, 0]` | 3 |
| `[2, 0, 5]` | 5 |
| `[0, 5, 9]` | 9 |
| `[5, 9, 1]` | 9 |
| `[9, 1, 2]` | 9 |

Result: `[4, 3, 5, 9, 9, 9]` ✅. Note how `5` is dropped as soon as `9` arrives, and `0` and `2` are dropped when `5` arrives.

---

## Code

### Approach 1 – Brute Force

```java
public static int[] maxSlidingWindow(int[] nums, int k) {
    int[] result = new int[nums.length - k + 1];
    for (int start = 0; start < result.length; start++) {
        int max = nums[start];
        for (int i = start + 1; i < start + k; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
        }
        result[start] = max;
    }
    return result;
}
```

### Approach 2 – Monotonic Deque

```java
public static int[] maxSlidingWindow(int[] nums, int k) {
    int[] result = new int[nums.length - k + 1];
    Deque<Integer> deque = new ArrayDeque<>();
    int next = 0; // next free slot in result

    for (int i = 0; i < nums.length; i++) {
        while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
            deque.pollLast();
        }
        deque.addLast(i);

        if (deque.peekFirst() == i - k) {
            deque.pollFirst();
        }

        if (i >= k - 1) {
            result[next++] = nums[deque.peekFirst()];
        }
    }
    return result;
}
```

### Output of the demo

Test cases in order: `[4,3,2,0,5,9,1,2]`/3, `[1,3,-1,-3,5,3,6,7]`/3, `[1]`/1, `[9,11]`/2, `[5,4,3,2,1]`/3, `[1,2,3,4,5]`/3, `[-7,-8,7,5,7,1,6,0]`/4.

```text
[4, 3, 2, 0, 5, 9, 1, 2], k=3 -> [4, 3, 5, 9, 9, 9]
[1, 3, -1, -3, 5, 3, 6, 7], k=3 -> [3, 3, 5, 5, 6, 7]
[1], k=1 -> [1]
[9, 11], k=2 -> [11]
[5, 4, 3, 2, 1], k=3 -> [5, 4, 3]
[1, 2, 3, 4, 5], k=3 -> [3, 4, 5]
[-7, -8, 7, 5, 7, 1, 6, 0], k=4 -> [7, 7, 7, 7, 7]
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| Brute force | `O(n * k)` | `O(1)` extra |
| Monotonic deque | `O(n)` | `O(k)` |

In the deque solution every index is added once and removed at most once, so the loop does `O(n)` work in total even though there is an inner `while`. The deque holds at most `k` indices. The output array of size `n - k + 1` is not counted as extra space.

---

## Tips & Tricks

- "Maximum/minimum of every window" → think **monotonic deque**.
- Store **indices** in the deque; the value is always `nums[index]`.
- The **front** is the answer; the **back** is where smaller elements get discarded.
- Expiry test: `front == i - k`.
- Record answers only from `i = k - 1` onward.
- A monotonic **stack** answers "next greater element"; a monotonic **deque** answers sliding window questions.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 933 – Number of Recent Calls | queue as a sliding window |
| LeetCode 1438 – Longest Continuous Subarray With Absolute Diff ≤ Limit | two monotonic deques (max and min) |
| LeetCode 1696 – Jump Game VI | DP + monotonic deque |
| LeetCode 862 – Shortest Subarray with Sum at Least K | monotonic deque on prefix sums |
| LeetCode 739 – Daily Temperatures | monotonic stack |

---

## Common Mistakes to Avoid

- **Storing values instead of indices** – you cannot tell whether the front has left the window.
- **Using an `ArrayList` and removing index 0** – each removal shifts all elements (`O(n)`).
- **Recording the answer before the first window is complete** – start at `i >= k - 1`.
- **Wrong result size** – it must be `n - k + 1`, not `n`.
- **Only removing from the front** – smaller elements must also be removed from the back to keep the deque decreasing.
- **Reading `peekFirst()` on an empty deque** – the current index is always added before the front is read, so it is never empty at that point.

---

## Summary

- There are `n - k + 1` windows, one answer each.
- Keep a deque of indices with decreasing values; the front is the current maximum.
- Remove smaller values from the back, expired indices (`i - k`) from the front.
- Time `O(n)`, space `O(k)`.


