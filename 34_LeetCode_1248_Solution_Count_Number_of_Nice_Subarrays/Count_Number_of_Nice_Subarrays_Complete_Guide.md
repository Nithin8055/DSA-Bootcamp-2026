# LeetCode 1248 – Count Number of Nice Subarrays

**Video Link:** https://www.youtube.com/watch?v=obueB6niKaE
**Video Title:** LeetCode 1248 Solution in Hindi | Count Number of Nice Subarrays Solution in Hindi

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept](#core-concept)
4. [Algorithm](#algorithm)
5. [Worked Example](#worked-example)
6. [Code](#code)
7. [Complexity](#complexity)
8. [Tips & Tricks](#tips--tricks)
9. [Practice Problems](#practice-problems)
10. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
11. [Summary](#summary)

**Files in this module**
- `Count_Number_of_Nice_Subarrays_Complete_Guide.md` – this guide
- `CountNiceSubarrays.java` – runnable solution with `main`

---

## Introduction
This problem is the previous one (*Subarray Sum Equals K*, LeetCode 560) in disguise. The restriction is again **"exactly k"**, so the sliding-window template doesn't apply. Use **prefix counts + HashMap**.

---

## Problem Statement
Given an integer array `nums` and an integer `k`, a subarray is **nice** if it contains **exactly `k` odd numbers**. Return the number of nice subarrays.

| Input | k | Output |
|---|---|---|
| `[1,1,2,1,1]` | 3 | 2 → `[1,1,2,1]`, `[1,2,1,1]` |
| `[2,4,6]` | 1 | 0 |
| `[2,2,2,1,2,2,1,2,2,2]` | 2 | 16 |

---

## Core Concept
Instead of a running **sum**, keep a running **count of odd numbers**:

```java
cur += num % 2;   // +1 if odd, +0 if even
```

`cur` = number of odd values from index 0 to the current index.
A subarray ending here with exactly `k` odds starts right after an earlier prefix whose odd-count was `cur - k`.

```mermaid
graph LR
    A["earlier prefix: cur - k odds"] --> B["subarray: exactly k odds"] --> C["now: cur odds"]
```

The map stores **how many times each odd-count has occurred** as a prefix, seeded with `{0: 1}` (the empty prefix).

---

## Algorithm

```mermaid
flowchart TD
    S["map = {0: 1}, cur = 0, result = 0"] --> L{"More elements?"}
    L -- No --> R["return result"]
    L -- Yes --> A["cur += num % 2"]
    A --> B["result += map.getOrDefault(cur - k, 0)"]
    B --> C["map[cur] += 1"]
    C --> L
```

---

## Worked Example
`nums = [1, 1, 2, 1, 1]`, `k = 3`, start `map = {0:1}`.

| Index | num | cur (odds) | cur − k | hits | result | map after |
|---|---|---|---|---|---|---|
| 0 | 1 | 1 | −2 | 0 | 0 | {0:1, 1:1} |
| 1 | 1 | 2 | −1 | 0 | 0 | {0:1, 1:1, 2:1} |
| 2 | 2 | 2 | −1 | 0 | 0 | {0:1, 1:1, 2:2} |
| 3 | 1 | 3 | 0 | 1 | 1 | {0:1, 1:1, 2:2, 3:1} |
| 4 | 1 | 4 | 1 | 1 | 2 | {0:1, 1:1, 2:2, 3:1, 4:1} |

Answer: **2**.

---

## Code

```java
public static int numberOfSubarrays(int[] nums, int k) {
    Map<Integer, Integer> map = new HashMap<>();
    map.put(0, 1);
    int cur = 0, result = 0;
    for (int num : nums) {
        cur += num % 2;
        result += map.getOrDefault(cur - k, 0);
        map.put(cur, map.getOrDefault(cur, 0) + 1);
    }
    return result;
}
```

Run:
```bash
javac CountNiceSubarrays.java
java CountNiceSubarrays
```
Expected output:
```
2
0
16
```

---

## Complexity
| | Complexity |
|---|---|
| Time | **O(n)** – single pass, O(1) average map operations |
| Space | **O(n)** – map holds up to n + 1 distinct odd-counts |

---

## Tips & Tricks
- "Exactly k of something" → map each element to 0/1 and reuse the prefix-sum + map pattern.
- Since the prefix is a non-decreasing count in `[0, n]`, an `int[n + 1]` array can replace the HashMap.
- `num % 2` works for non-negative values (LeetCode 1248 guarantees `nums[i] ≥ 1`); use `num & 1` to be safe with negatives.

---

## Practice Problems
- LeetCode 560 – Subarray Sum Equals K
- LeetCode 930 – Binary Subarrays With Sum
- LeetCode 525 – Contiguous Array
- LeetCode 992 – Subarrays with K Different Integers

---

## Common Mistakes to Avoid
- Forgetting the seed `map.put(0, 1)` – misses subarrays starting at index 0.
- Updating the map before the lookup.
- Trying to use a standard sliding window for "exactly k".
- Counting odd *values* instead of odd *occurrences*.

---

## Summary
- Convert each number to 1 (odd) or 0 (even) and take running totals.
- For each position, add the count of earlier prefixes equal to `cur − k`.
- Same code as LeetCode 560 with `cur += num % 2`.
- Time O(n), space O(n).

