# LeetCode 1063 – Number of Valid Subarrays

**Video Link:** https://www.youtube.com/watch?v=XnAJZspv7e8
**Video Title:** LeetCode 1063: Number of Valid Subarrays

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Brute Force](#approach-1-brute-force)
5. [Approach 2: Increasing Monotonic Stack](#approach-2-increasing-monotonic-stack)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Number_of_Valid_Subarrays_Complete_Guide.md` – this guide
- `ValidSubarrays.java` – combined demo running both approaches
- `BruteForceSubarrays.java` – standalone `O(n^2)` solution
- `MonotonicStackSubarrays.java` – standalone `O(n)` stack solution

```powershell
javac MonotonicStackSubarrays.java
java MonotonicStackSubarrays
```

---

## Introduction

Count the non-empty subarrays whose **first element is the smallest** (not larger than any other element in the subarray). Counting per starting index turns this into a **next smaller element** problem, solved in linear time with a monotonic stack.

---

## Problem Statement

Given an integer array `nums`, return the number of **non-empty subarrays** whose leftmost element is **not larger** than every other element in the subarray. A subarray is a contiguous part of the array.

| `nums` | Result |
|---|---|
| `[1,4,2,5,3]` | `11` |
| `[3,2,1]` | `3` |
| `[2,2,2]` | `6` |

Another example used to walk through the idea: `[0,3,4,1,5]` → `11`.

Valid subarrays of `[0,3,4,1,5]`, grouped by starting element:

| Start | Valid subarrays | Count |
|---|---|---|
| `0` | `[0]`, `[0,3]`, `[0,3,4]`, `[0,3,4,1]`, `[0,3,4,1,5]` | 5 |
| `3` | `[3]`, `[3,4]` (`[3,4,1]` is invalid, `1 < 3`) | 2 |
| `4` | `[4]` (`[4,1]` is invalid) | 1 |
| `1` | `[1]`, `[1,5]` | 2 |
| `5` | `[5]` | 1 |

Total: `5 + 2 + 1 + 2 + 1 = 11`.

---

## Core Concepts

### Concept 1: Count by starting index
Every subarray has exactly one first element, so the answer is the sum over all start indices `k` of the number of valid subarrays that start at `k`.

### Concept 2: A smaller element ends the run
For a start at `k`, the subarray `nums[k..j]` stays valid while no element in it is smaller than `nums[k]`. The first time a **strictly smaller** value appears at index `p`, every longer subarray contains it and is invalid. Equal values are allowed.

```mermaid
flowchart LR
    A["start k"] --> B["extend right while nums[j] >= nums[k]"]
    B --> C["first smaller element at p"]
    C --> D["valid subarrays: k..k, k..k+1, ..., k..p-1"]
```

### Concept 3: The count is a simple difference
The valid subarrays starting at `k` end at `k, k + 1, ..., p - 1`, so there are

`p - k`

of them, where `p` is the index of the **next smaller element** of `nums[k]`. If no smaller element exists, treat `p` as `n` (just past the end of the array). For `0` in `[0,3,4,1,5]`: `p = 5`, so `5 - 0 = 5`.

```mermaid
graph LR
    A["[0, 3, 4, 1, 5]"] --> B["0: next smaller index 5, count 5"]
    A --> C["3: next smaller index 3, count 2"]
    A --> D["4: next smaller index 3, count 1"]
    A --> E["1: next smaller index 5, count 2"]
    A --> F["5: next smaller index 5, count 1"]
```

### Concept 4: Next smaller element with a monotonic stack
Keep a stack of **indices** whose values are in non-decreasing order. When a new value arrives that is smaller than the value at the top, that new index is the next smaller element of the top: finish the top and pop it. Repeat while the top is larger.

Store **indices**, not values, because the answer needs the distance `p - k`.

### Concept 5: Leftover indices
After the last element, indices still on the stack never met a smaller element, so their next smaller index is `n`. Each of them contributes `n - index`.

```mermaid
flowchart TD
    A["new index i"] --> B{"stack not empty and nums[top] > nums[i]?"}
    B -- Yes --> C["result += i - top, pop"]
    C --> B
    B -- No --> D["push i"]
```

---

## Approach 1: Brute Force

1. For every start index `i`, move `j` from `i` to the end.
2. If `nums[i] <= nums[j]`, the subarray `nums[i..j]` is valid: `result++`.
3. Otherwise `break`: a smaller element was found, so longer subarrays are invalid too.

It works, but every start may scan to the end of the array: `O(n^2)` in the worst case, for example on a sorted array.

---

## Approach 2: Increasing Monotonic Stack

1. Create an empty stack of indices and `result = 0`.
2. For each `i` from `0` to `n - 1`:
   - While the stack is not empty and `nums[stack.peek()] > nums[i]`: pop `j` and add `i - j` to `result`.
   - Push `i`.
3. After the loop, pop every remaining index `j` and add `n - j`.
4. Return `result`.

The `>` comparison keeps equal values in the stack, which is correct because equal elements do not invalidate a subarray.

---

## Worked Examples

### Example 1: `[0, 3, 4, 1, 5]` (Approach 2)

| `i` | `nums[i]` | Pops (index → added) | Push | Stack (indices) | `result` |
|---|---|---|---|---|---|
| 0 | 0 | none | 0 | `[0]` | 0 |
| 1 | 3 | none (`0 <= 3`) | 1 | `[0, 1]` | 0 |
| 2 | 4 | none (`3 <= 4`) | 2 | `[0, 1, 2]` | 0 |
| 3 | 1 | `2 → 3 - 2 = 1`, `1 → 3 - 1 = 2`; `0 <= 1` stop | 3 | `[0, 3]` | 3 |
| 4 | 5 | none (`1 <= 5`) | 4 | `[0, 3, 4]` | 3 |

Remaining indices, with `n = 5`: `4 → 1`, `3 → 2`, `0 → 5`, adding `8`.

Result: `3 + 8 = 11` ✅

```mermaid
sequenceDiagram
    participant I as new index i
    participant S as stack of indices
    I->>S: 0, 1, 2 pushed (values 0, 3, 4)
    I->>S: 3 arrives (value 1)
    S-->>I: pop 2 adds 1, pop 1 adds 2
    I->>S: 3 pushed, stack 0 3
    I->>S: 4 pushed (value 5)
    Note over S: end of array, n = 5
    S-->>I: pop 4 adds 1, pop 3 adds 2, pop 0 adds 5
    Note over I: total 11
```

### Example 2: `[1, 4, 2, 5, 3]`

| `i` | `nums[i]` | Pops | Stack after | `result` |
|---|---|---|---|---|
| 0 | 1 | none | `[0]` | 0 |
| 1 | 4 | none | `[0, 1]` | 0 |
| 2 | 2 | `1 → 2 - 1 = 1` | `[0, 2]` | 1 |
| 3 | 5 | none | `[0, 2, 3]` | 1 |
| 4 | 3 | `3 → 4 - 3 = 1` | `[0, 2, 4]` | 2 |

Remaining, `n = 5`: `4 → 1`, `2 → 3`, `0 → 5`, adding `9`.

Result: `2 + 9 = 11` ✅

### Example 3: `[3, 2, 1]`
Each new value is smaller than everything before it:
- `i = 1` pops index `0`: `+1`.
- `i = 2` pops index `1`: `+1`.
- End: index `2` is left: `3 - 2 = 1`.

Result: `3` ✅ (only the single elements).

### Example 4: `[2, 2, 2]`
Nothing is ever popped during the loop because equal values are not "larger". The stack ends as `[0, 1, 2]`: `3 + 2 + 1 = 6` ✅ (every subarray is valid).

### Example 5: `[5]`
One element, pushed and then popped at the end: `1 - 0 = 1` ✅

---

## Code

### Approach 1 – Brute force

```java
public static int validSubarrays(int[] nums) {
    int result = 0;
    for (int i = 0; i < nums.length; i++) {
        for (int j = i; j < nums.length; j++) {
            if (nums[i] <= nums[j]) {
                result++;
            } else {
                break; // a smaller element ends every longer subarray
            }
        }
    }
    return result;
}
```

### Approach 2 – Monotonic stack

```java
public static int validSubarrays(int[] nums) {
    Stack<Integer> stack = new Stack<>(); // indices, values non-decreasing
    int n = nums.length;
    int result = 0;
    for (int i = 0; i < n; i++) {
        while (!stack.isEmpty() && nums[stack.peek()] > nums[i]) {
            result += i - stack.pop();
        }
        stack.push(i);
    }
    while (!stack.isEmpty()) {
        result += n - stack.pop();   // no smaller element: next smaller is n
    }
    return result;
}
```

### Output of the demo

```text
[0, 3, 4, 1, 5] -> 11 (approaches agree: true)
[1, 4, 2, 5, 3] -> 11 (approaches agree: true)
[3, 2, 1] -> 3 (approaches agree: true)
[2, 2, 2] -> 6 (approaches agree: true)
[5] -> 1 (approaches agree: true)
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| Brute force | `O(n^2)` | `O(1)` |
| Monotonic stack | `O(n)` | `O(n)` |

- Every index is pushed once and popped once, so the nested `while` loop does `O(n)` work in total.
- The stack can hold all `n` indices, for example for a non-decreasing array.

---

## Tips & Tricks

- "Count subarrays where the first (or minimum) element satisfies a property" → count per start index using the **next smaller / greater element**.
- The result for index `k` is `nextSmaller(k) - k`, with `n` when no such element exists.
- Store **indices** in the stack when the answer depends on distances.
- The stack is **increasing** (non-decreasing) here; the "next greater element" problem uses a decreasing one.
- Use `>` when popping so equal values stay, since equal elements are allowed.
- Do not forget the leftover indices after the loop.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 496 – Next Greater Element I | monotonic stack |
| LeetCode 739 – Daily Temperatures | next greater, distance in indices |
| LeetCode 901 – Online Stock Span | previous greater element, spans |
| LeetCode 907 – Sum of Subarray Minimums | previous and next smaller, count contribution |
| LeetCode 84 – Largest Rectangle in Histogram | next smaller on both sides |
| LeetCode 2104 – Sum of Subarray Ranges | monotonic stacks for max and min |

---

## Common Mistakes to Avoid

- **Popping on `>=`** – equal values would be removed and the count for runs like `[2,2,2]` would be wrong.
- **Storing values instead of indices** – the distance `i - j` cannot be computed.
- **Forgetting the leftover stack** – indices that never meet a smaller element must add `n - index`.
- **Treating the next smaller element as the end of the subarray** – it is the first *excluded* index, so the count is `p - k`, not `p - k + 1`.
- **Not breaking in the brute force** – without `break`, the loop would count subarrays that contain a smaller element later.
- **Confusing the direction** – a **smaller** element ends the run here, not a greater one.

---

## Summary

- A subarray is valid when its first element is not larger than the others.
- For start index `k`, valid subarrays reach up to just before the next strictly smaller element `p`: `p - k` subarrays.
- An increasing monotonic stack of indices finds every `p` in one pass; leftover indices use `p = n`.
- Brute force is `O(n^2)` time and `O(1)` space; the stack solution is `O(n)` time and `O(n)` space.

