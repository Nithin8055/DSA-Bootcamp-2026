# LeetCode 2248: Intersection of Multiple Arrays — Complete Guide

**Video Link:** https://www.youtube.com/watch?v=8HBKBP8o7yE
**Video Title:** LeetCode 2248 Solution in Hindi | Intersection of Multiple Arrays Solution | LeetCode Playlist

---

## Table of Contents
1. [Problem Statement](#problem-statement)
2. [Core Concept: Count Occurrences, Compare with Number of Arrays](#core-concept-count-occurrences-compare-with-number-of-arrays)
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

Given a 2D integer array `nums`, where each `nums[i]` is a non-empty array of **distinct** positive integers, return the integers that appear in **every** array, sorted in **ascending** order.

```
Example 1:
Input:  nums = [[3,1,2,4,5],[1,2,3,4],[3,4,5,6]]
Output: [3,4]
Explanation: Only 3 and 4 appear in all three arrays.

Example 2:
Input:  nums = [[1,2,3],[4,5,6]]
Output: []
Explanation: No number appears in both arrays.
```

---

## Core Concept: Count Occurrences, Compare with Number of Arrays

Because the numbers **inside each array are distinct**, a value can be counted at most once per array. So the total count of a value across the whole 2D array equals **how many arrays contain it**.

A value is in the intersection exactly when:

```
count(value) == number of arrays
```

```mermaid
flowchart TD
    A["n = number of arrays"] --> B["Count every element of every array in a map"]
    B --> C["Pick keys whose count == n"]
    C --> D["Sort ascending"]
    D --> E["Return list"]
```

---

## Algorithm Walkthrough

1. Let `n = nums.length` (number of inner arrays).
2. Create `Map<Integer, Integer> count`.
3. For each inner array and each `value` in it: `count.put(value, count.getOrDefault(value, 0) + 1)`.
4. Loop over the map entries and add each key with `count == n` to a result list.
5. Sort the list in ascending order and return it.

`getOrDefault(value, 0)` handles the "first time seen" case, treating a missing key as `0` (other languages need an equivalent default).

---

## Worked Example

`nums = [[3,1,2,4,5],[1,2,3,4],[3,4,5,6]]`, so `n = 3`.

Counts after processing all arrays:

| value | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| count | 2 | 2 | 3 | 3 | 2 | 1 |

Keys with `count == 3`: `3` and `4`. After sorting: **`[3, 4]`**.

```mermaid
graph LR
    A["Counts: 1:2, 2:2, 3:3, 4:3, 5:2, 6:1"] --> B["Keep count == 3"]
    B --> C["3, 4"]
    C --> D["Sort -> [3, 4]"]
```

For `[[1,2,3],[4,5,6]]`, `n = 2` and every value has count `1`, so the result is **`[]`**.

---

## Complexity Analysis

| Aspect | Complexity | Explanation |
|---|---|---|
| Time | **O(T + k log k)** | `T` = total elements across all arrays (one counting pass); `k` = size of the answer (sorting). Since `k ≤ T`, the worst case is O(T log T). |
| Space | **O(U)** | `U` = number of distinct values across all arrays. Worst case (no overlaps) is every element, so O(T). |

Using the video's notation: with `n` arrays of size up to `m`, counting costs O(n · m), and filtering plus sorting `k` surviving elements costs O(n · m + k log k).

---

## Edge Cases

- **Only one array**: `n = 1`, so every value has count `1` → the answer is that whole array, sorted.
- **No common values**: the result is an empty list.
- **Identical arrays**: every value has count `n` → the answer is all values, sorted.
- **Duplicates inside a single array**: not allowed by the problem. If they were, this counting trick would give wrong results (see Common Mistakes).

---

## Code

See `IntersectionOfMultipleArrays.java` in this module (method `intersection`), with both worked examples printed from `main`.

```
javac IntersectionOfMultipleArrays.java
java IntersectionOfMultipleArrays
```

---

## Tips & Tricks

- "Appears in **all** collections" → count occurrences and compare with the number of collections.
- This only works because values are **distinct within each array**, so counts map directly to "number of arrays".
- A `TreeMap` keeps keys sorted automatically and removes the separate sort step.
- In Java the filter-sort-collect step can be done as a stream, e.g. `count.keySet().stream().filter(k -> count.get(k) == n).sorted().collect(Collectors.toList())`; a plain loop is equivalent.

---

## Common Mistakes to Avoid

❌ Forgetting to **sort** the result — the problem requires ascending order.
❌ Comparing the count with the size of an inner array instead of the **number of arrays**.
❌ Applying the same trick when an array may contain duplicates — a repeated value would inflate its count.
❌ Forgetting a default for the first occurrence (`getOrDefault`), leading to a `NullPointerException` on unboxing.

---

## Practice Problems

1. **LeetCode 349 — Intersection of Two Arrays**: the two-array version using a set.
2. **LeetCode 350 — Intersection of Two Arrays II**: keep duplicates by comparing counts.
3. **LeetCode 1002 — Find Common Characters**: common letters across many strings using count arrays.

---

## Summary

- Count every value across all arrays in a `HashMap`.
- A value is common to all arrays exactly when its count equals the number of arrays (valid because values are distinct inside each array).
- Collect those values and sort them ascending.
- Runs in **O(T + k log k)** time with **O(U)** space.
- Worked examples give `[3, 4]` and `[]`.

