# LeetCode 2342: Max Sum of a Pair With Equal Sum of Digits — Complete Guide

**Video Link:** https://www.youtube.com/watch?v=p7vLJUfP2Wg
**Video Title:** LeetCode 2342 Solution: Max Sum of a Pair With Equal Sum of Digits

---

## Table of Contents
1. [Problem Statement](#problem-statement)
2. [Core Concept: Map of Digit Sum to Best Number](#core-concept-map-of-digit-sum-to-best-number)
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

Given an array `nums` of **positive integers**, choose two different indices `i` and `j` such that the **sum of digits** of `nums[i]` equals the sum of digits of `nums[j]`. Return the **maximum** value of `nums[i] + nums[j]` over all valid pairs, or `-1` if no such pair exists.

```
Example 1:
Input:  nums = [18,43,36,13,7]
Output: 54
Explanation: Digit sums are 9, 7, 9, 4, 7.
  Pairs with equal digit sums: (18, 36) -> 54 and (43, 7) -> 50.
  The maximum is 54.

Example 2:
Input:  nums = [10,12,19,14]
Output: -1
Explanation: Digit sums are 1, 3, 10, 5 - all different, so no pair exists.
```

---

## Core Concept: Map of Digit Sum to Best Number

Many pairs may satisfy the equal-digit-sum condition, but only the **largest total** matters. For a given digit sum, the best pair always uses the **two largest numbers** with that digit sum.

So instead of storing every number, keep a `Map<Integer, Integer>`:
- **key** = digit sum
- **value** = the largest number seen so far with that digit sum

When a new number arrives, its best partner is exactly the stored value for its digit sum.

```mermaid
flowchart TD
    A["Next number x"] --> B["s = digitSum(x)"]
    B --> C{"s in map?"}
    C -->|no| D["map.put(s, x)"]
    C -->|yes| E["result = max(result, x + map.get(s))"]
    E --> F["map.put(s, max(map.get(s), x))"]
    D --> G["Next number"]
    F --> G
```

---

## Algorithm Walkthrough

1. Create `Map<Integer, Integer> map` and `result = -1` (valid because all inputs are positive, so any real pair sum is greater than `-1`).
2. For each number `x` in `nums`, compute `s = digitSum(x)`.
3. If `s` is already a key:
   - Compute the candidate `x + map.get(s)` and update `result` with the maximum.
   - Replace the stored value with `x` only if `x` is larger.
4. Otherwise store `map.put(s, x)`.
5. Return `result`.

**Digit sum helper:**

```java
int sum = 0;
while (n > 0) {
    sum += n % 10;   // last digit
    n /= 10;         // drop last digit
}
```

---

## Worked Example

`nums = [18, 43, 36, 13, 7]` → digit sums: `9, 7, 9, 4, 7`

| i | x | digit sum | in map? | candidate | result | map after |
|---|---|---|---|---|---|---|
| 0 | 18 | 9 | no | — | -1 | `{9:18}` |
| 1 | 43 | 7 | no | — | -1 | `{9:18, 7:43}` |
| 2 | 36 | 9 | yes (18) | 36+18=54 | **54** | `{9:36, 7:43}` |
| 3 | 13 | 4 | no | — | 54 | `{9:36, 7:43, 4:13}` |
| 4 | 7 | 7 | yes (43) | 7+43=50 | 54 | `{9:36, 7:43, 4:13}` |

**Answer: `54`.**

```mermaid
graph LR
    A["18 -> sum 9, store"] --> B["43 -> sum 7, store"]
    B --> C["36 -> sum 9, pair with 18 = 54, keep 36"]
    C --> D["13 -> sum 4, store"]
    D --> E["7 -> sum 7, pair with 43 = 50, no improvement"]
    E --> F["Answer: 54"]
```

---

## Complexity Analysis

| Aspect | Complexity | Explanation |
|---|---|---|
| Time | **O(n · d)** | `d` is the number of digits per number (at most 10 for an `int`), so effectively **O(n)**. Map operations are O(1) on average. |
| Space | **O(n)** worst case | The map has one entry per distinct digit sum. Digit sums of values up to 10⁹ are at most 81, so in practice it is effectively **O(1)**. |

---

## Edge Cases

- **No equal digit sums** (`[10,12,19,14]`): the map is never hit, so `result` stays `-1`.
- **Duplicate values** (`[4,6,10,6]`): the two `6`s share digit sum 6, giving `12` — different indices with equal values are allowed.
- **Single element**: no pair possible → `-1`.
- **Three or more numbers share a digit sum**: keeping only the maximum per digit sum guarantees the two largest are paired eventually, because each new number is compared against the largest so far.

---

## Code

See `MaxSumOfPairWithEqualDigitSum.java` in this module (methods `maximumSum` and `digitSum`), with all three worked examples printed from `main`.

```
javac MaxSumOfPairWithEqualDigitSum.java
java MaxSumOfPairWithEqualDigitSum
```

---

## Tips & Tricks

- When "best pair in a group" is asked, keep only the **best element per group** in a map.
- Compute the digit sum **once** per number and reuse it (for the lookup and the update).
- Using `-1` as the initial result works because all values are positive.

---

## Common Mistakes to Avoid

❌ Storing the **first** number per digit sum and never updating it — a later, larger number would be missed as a partner.
❌ Updating the map **before** computing the candidate sum — the number would pair with itself.
❌ Initializing `result` to `0` — a "no pair" case would return `0` instead of `-1`.
❌ Comparing numbers directly instead of their digit sums.

---

## Practice Problems

1. **LeetCode 1 — Two Sum**: map from value to index, looking up a complement.
2. **LeetCode 2260 — Minimum Consecutive Cards to Pick Up**: map from value to most recent index.
3. **LeetCode 1636 — Sort Array by Increasing Frequency**: group numbers by a computed key.

---

## Summary

- Group numbers by **digit sum** using a `HashMap`, storing only the **largest** number per group.
- On each number, pair it with the stored maximum for its digit sum, update `result`, then refresh the stored maximum.
- Return `-1` if no pair was ever formed.
- Runs in effectively **O(n)** time; space is bounded by the small number of possible digit sums.
- Worked examples give `54`, `-1`, and `12`.

