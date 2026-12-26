# LeetCode 560 – Subarray Sum Equals K

**Video Link:** https://www.youtube.com/watch?v=eUNDQ6SAJcE
**Video Title:** LeetCode 560 Solution in Hindi | Subarray Sum Equals K | Leetcode Solutions Playlist

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Why Sliding Window Fails](#why-sliding-window-fails)
4. [Core Concept: Prefix Sum + HashMap](#core-concept-prefix-sum--hashmap)
5. [Algorithm](#algorithm)
6. [Worked Example](#worked-example)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Subarray_Sum_Equals_K_Complete_Guide.md` – this guide
- `SubarraySumEqualsK.java` – runnable solution with `main`

---

## Introduction
Count the subarrays whose elements add up to exactly `k`. Earlier problems used sliding windows; this one needs a different tool: **prefix sums stored in a HashMap**.

---

## Problem Statement
Given an integer array `nums` and an integer `k`, return the **total number of non-empty, contiguous subarrays** whose sum equals `k`.

| Input | k | Output | Subarrays |
|---|---|---|---|
| `[1,1,1]` | 2 | 2 | `[1,1]` (indices 0–1), `[1,1]` (indices 1–2) |
| `[1,2,3]` | 3 | 2 | `[1,2]`, `[3]` |
| `[1,-1,0]` | 0 | 3 | `[1,-1]`, `[0]`, `[1,-1,0]` |

---

## Why Sliding Window Fails
Sliding window works when the condition is **loose** (e.g. "sum at least k", "longest with sum ≤ k"), because growing or shrinking the window moves the sum in a predictable direction.

Here the constraint is **strict (sum exactly k)**, and values may be **negative**, so moving a pointer can raise or lower the sum unpredictably. A different approach is required.

```mermaid
flowchart TD
    A["Subarray problem"] --> B{"Loose constraint?<br/>at least / at most"}
    B -- Yes --> C["Sliding window"]
    B -- "No: exactly k" --> D["Prefix sum + HashMap"]
```

---

## Core Concept: Prefix Sum + HashMap

Let `cur` be the running prefix sum up to the current index.
If a subarray ending here has sum `k`, then the prefix sum before it started was `cur - k`.

```mermaid
graph LR
    A["prefix before start: cur - k"] --> B["subarray sum = k"] --> C["prefix now: cur"]
```

So, at each index:
- Count how many earlier prefixes equal `cur - k` – each one gives one valid subarray.
- Then record `cur` in the map.

The brute-force alternative (for every end, subtract each earlier prefix) is O(n²). The map turns the inner loop into an O(1) lookup.

### Why store counts?
The same prefix sum can occur several times (e.g. with zeros or negatives). Each occurrence is a different start position, so we store **frequencies**.

### Why seed `map[0] = 1`?
A subarray starting at index 0 has prefix `cur = k`, so we look up `cur - k = 0`. The empty prefix (sum 0) must already be counted, else `[1]`, `k = 1` returns 0.

---

## Algorithm

```mermaid
flowchart TD
    S["map = {0: 1}, cur = 0, result = 0"] --> L{"More elements?"}
    L -- No --> R["return result"]
    L -- Yes --> A["cur += num"]
    A --> B["result += map.getOrDefault(cur - k, 0)"]
    B --> C["map[cur] += 1"]
    C --> L
```

---

## Worked Example
`nums = [1, 1, 1]`, `k = 2`, start `map = {0:1}`.

| Index | num | cur | cur − k | map hit | result | map after |
|---|---|---|---|---|---|---|
| 0 | 1 | 1 | −1 | 0 | 0 | {0:1, 1:1} |
| 1 | 1 | 2 | 0 | 1 | 1 | {0:1, 1:1, 2:1} |
| 2 | 1 | 3 | 1 | 1 | 2 | {0:1, 1:1, 2:1, 3:1} |

Answer: **2**.

Example with `nums = [1, 2, 3]`, `k = 3`:
- Prefixes: 1, 3, 6.
- At cur = 3: `3 − 3 = 0` exists (1) → `[1,2]`.
- At cur = 6: `6 − 3 = 3` exists (1) → `[3]`.
- Answer: **2**.

---

## Code

```java
public static int subarraySum(int[] nums, int k) {
    Map<Integer, Integer> map = new HashMap<>();
    map.put(0, 1);
    int cur = 0, result = 0;
    for (int num : nums) {
        cur += num;
        result += map.getOrDefault(cur - k, 0);
        map.put(cur, map.getOrDefault(cur, 0) + 1);
    }
    return result;
}
```

Run:
```bash
javac SubarraySumEqualsK.java
java SubarraySumEqualsK
```
Expected output:
```
2
2
3
0
```

---

## Complexity
| | Complexity |
|---|---|
| Time | **O(n)** – one pass, O(1) average map operations |
| Space | **O(n)** – map holds up to n distinct prefix sums |

---

## Tips & Tricks
- Strict "exactly k" subarray count (especially with negatives) → think **prefix sum + map**.
- Look up `cur - k` **before** inserting `cur`; this matters when `k = 0`.
- The same pattern solves "subarray sum divisible by k" and "binary subarrays with sum".

---

## Practice Problems
- LeetCode 525 – Contiguous Array
- LeetCode 974 – Subarray Sums Divisible by K
- LeetCode 930 – Binary Subarrays With Sum
- LeetCode 1 – Two Sum (same complement idea)

---

## Common Mistakes to Avoid
- Forgetting `map.put(0, 1)` – misses subarrays starting at index 0 (fails `[1]`, `k = 1`).
- Inserting `cur` into the map before the lookup – counts empty subarrays when `k = 0`.
- Storing only presence (a set) instead of frequencies.
- Using sliding window with negative numbers.

---

## Summary
- Exact-sum subarrays can't use sliding window; use prefix sums.
- Count earlier prefixes equal to `cur − k` via a frequency HashMap.
- Seed the map with `{0: 1}`.
- Time O(n), space O(n).

