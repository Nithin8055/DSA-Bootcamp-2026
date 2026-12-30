# LeetCode 2006 – Count Number of Pairs With Absolute Difference K

**Video Link:** https://www.youtube.com/watch?v=wGPlcNThxMg
**Video Title:** LeetCode 2006: Count Number of Pairs With Absolute Difference K

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Brute Force](#approach-1-brute-force)
5. [Approach 2: HashMap in One Pass](#approach-2-hashmap-in-one-pass)
6. [Approach 3: Count Array](#approach-3-count-array)
7. [Worked Examples](#worked-examples)
8. [Code](#code)
9. [Complexity](#complexity)
10. [Tips & Tricks](#tips--tricks)
11. [Practice Problems](#practice-problems)
12. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
13. [Summary](#summary)

**Files in this module**
- `Count_Pairs_With_Absolute_Difference_K_Complete_Guide.md` – this guide
- `PairsWithDifferenceK.java` – combined demo running all three approaches
- `BruteForce.java` – standalone nested loop solution
- `HashMapSingleTraversal.java` – standalone one-pass `HashMap` solution
- `CountArray.java` – standalone frequency array solution

```powershell
javac CountArray.java
java CountArray
```

---

## Introduction

Count the pairs `(i, j)` with `i < j` whose values differ by exactly `k`. Checking every pair works but is slow. A pair is fully described by "one value and the value `k` away from it", so remembering how many times each value has appeared turns the search into a lookup. Because the values are small (`1..100`), a plain count array makes it even faster than a `HashMap`.

---

## Problem Statement

Given an integer array `nums` and an integer `k`, return the number of pairs `(i, j)` where `i < j` and `|nums[i] - nums[j]| == k`.

Constraints used in the solutions: `1 <= nums[i] <= 100`, `1 <= k <= 99`.

| `nums` | `k` | Result | Pairs (by value) |
|---|---|---|---|
| `[1,2,2,1]` | 1 | 4 | (1,2) four times |
| `[1,3]` | 3 | 0 | none |
| `[3,2,1,5,4]` | 2 | 3 | (3,1), (3,5), (2,4) |

```mermaid
flowchart LR
    A["nums = 1, 2, 2, 1"] --> B["1 with first 2: diff 1"]
    A --> C["1 with second 2: diff 1"]
    A --> D["first 2 with last 1: diff 1"]
    A --> E["second 2 with last 1: diff 1"]
    B --> F["answer 4"]
    C --> F
    D --> F
    E --> F
```

---

## Core Concepts

### Concept 1: Absolute difference
`|a - b| == k` means either `a - b == k` or `b - a == k`. So for a value `x`, its partner is **either `x + k` or `x - k`**.

### Concept 2: Look back instead of scanning
For the current element `x`, count earlier elements equal to `x + k` or `x - k`. Each earlier element is one pair with `x`. Doing this for every element counts every pair exactly once, because a pair is counted when its **second** element is reached.

```mermaid
flowchart TD
    A["read next number x"] --> B["add seen count of x + k"]
    B --> C["add seen count of x - k"]
    C --> D["record x in seen"]
    D --> A
```

### Concept 3: Check first, record after
Look up the partners **before** inserting `x`. Since `k >= 1`, `x` is never its own partner, but recording after the lookup keeps the logic correct and clear.

### Concept 4: Both directions are needed
When `x` arrives, an earlier larger partner `x + k` or an earlier smaller partner `x - k` may exist. Checking only one direction misses pairs. For example in `[3,2,1,5,4]` with `k = 2`: when `1` arrives, `3` (`1 + 2`) is found; when `5` arrives, `3` (`5 - 2`) is found.

### Concept 5: Multiplicities multiply
If value `a` occurs `p` times and value `a + k` occurs `q` times, they form `p * q` pairs (choose one from each group). The count array approach uses exactly this.

```mermaid
graph LR
    A["value 3 occurs 2 times"] --> C["pairs = 2 x 3 = 6"]
    B["value 1 occurs 3 times"] --> C
```

---

## Approach 1: Brute Force

Two loops: for every `i < j`, check `Math.abs(nums[i] - nums[j]) == k` and increment the result. Simple and a good baseline, but it looks at all `n(n-1)/2` pairs.

---

## Approach 2: HashMap in One Pass

1. Create `result = 0` and an empty `Map<Integer, Integer> seen` (value → how many times seen so far).
2. For each `num`:
   - `result += seen.getOrDefault(num + k, 0)`
   - `result += seen.getOrDefault(num - k, 0)`
   - `seen.put(num, seen.getOrDefault(num, 0) + 1)`
3. Return `result`.

`getOrDefault` avoids a `containsKey` check: a missing value simply counts as `0`.

---

## Approach 3: Count Array

Since `1 <= nums[i] <= 100`, the value itself can be the index of an array.

1. Create `int[] count = new int[101]` (index `0` is unused; size 101 is needed so that index `100` exists).
2. For each `num`, do `count[num]++`.
3. For `i` from `1` while `i + k <= 100`: `result += count[i] * count[i + k]`.
4. Return `result`.

The loop stops at `i + k <= 100` so `count[i + k]` never goes out of bounds. Only one direction (`i + k`) is checked here because every pair is covered once as (smaller, larger).

```mermaid
flowchart LR
    A["nums"] --> B["count array of size 101"]
    B --> C["for i = 1 while i + k <= 100"]
    C --> D["result += count[i] * count[i + k]"]
```

---

## Worked Examples

### Example 1: `nums = [3, 2, 1, 5, 4]`, `k = 2` (HashMap)

| Number | `seen` before | `num + 2` count | `num - 2` count | Result so far | `seen` after |
|---|---|---|---|---|---|
| 3 | {} | 0 | 0 | 0 | {3:1} |
| 2 | {3:1} | 0 (4) | 0 (0) | 0 | {3:1, 2:1} |
| 1 | {3:1, 2:1} | 1 (3 found) | 0 | 1 | {3:1, 2:1, 1:1} |
| 5 | {3:1, 2:1, 1:1} | 0 (7) | 1 (3 found) | 2 | {3:1, 2:1, 1:1, 5:1} |
| 4 | {3:1, 2:1, 1:1, 5:1} | 0 (6) | 1 (2 found) | 3 | {..., 4:1} |

Result: `3` ✅

```mermaid
sequenceDiagram
    participant N as numbers
    participant M as seen map
    N->>M: 3 arrives, nothing found
    N->>M: 2 arrives, nothing found
    N->>M: 1 arrives, finds 3 (1 + 2), result 1
    N->>M: 5 arrives, finds 3 (5 - 2), result 2
    N->>M: 4 arrives, finds 2 (4 - 2), result 3
```

### Example 2: `nums = [1, 2, 2, 1]`, `k = 1`
- `1` → nothing seen. `seen = {1:1}`.
- `2` → `1` (2 − 1) seen once → result 1. `seen = {1:1, 2:1}`.
- `2` → `1` seen once → result 2. `seen = {1:1, 2:2}`.
- `1` → `2` (1 + 1) seen twice → result 4.

Result: `4` ✅

### Example 3: count array, `nums = [3, 1, 3, 1]`, `k = 2`
`count[1] = 2`, `count[3] = 2`. At `i = 1`: `count[1] * count[3] = 2 * 2 = 4`. All other `i` contribute `0`.

Result: `4` ✅ (matches the HashMap and the brute force results).

### Example 4: edge cases
- `[1, 3]`, `k = 3` → `0`.
- `[1, 100]`, `k = 99` → `1` (the loop runs up to `i = 1`, where `i + k = 100`).

---

## Code

### Approach 1 – Brute Force

```java
public static int countKDifference(int[] nums, int k) {
    int result = 0;
    for (int i = 0; i < nums.length; i++) {
        for (int j = i + 1; j < nums.length; j++) {
            if (Math.abs(nums[i] - nums[j]) == k) {
                result++;
            }
        }
    }
    return result;
}
```

### Approach 2 – HashMap in One Pass

```java
public static int countKDifference(int[] nums, int k) {
    int result = 0;
    Map<Integer, Integer> seen = new HashMap<>();
    for (int num : nums) {
        result += seen.getOrDefault(num + k, 0);
        result += seen.getOrDefault(num - k, 0);
        seen.put(num, seen.getOrDefault(num, 0) + 1);
    }
    return result;
}
```

### Approach 3 – Count Array

```java
public static int countKDifference(int[] nums, int k) {
    int[] count = new int[101]; // values are 1..100
    for (int num : nums) {
        count[num]++;
    }
    int result = 0;
    for (int i = 1; i + k <= 100; i++) {
        result += count[i] * count[i + k];
    }
    return result;
}
```

### Output of the demo

Test inputs in order: `[1,2,2,1]` with `k=1`, `[1,3]` with `k=3`, `[3,2,1,5,4]` with `k=2`, `[3,1,3,1]` with `k=2`, `[1,100]` with `k=99`.

```text
[1, 2, 2, 1], k=1 -> 4 (approaches agree: true)
[1, 3], k=3 -> 0 (approaches agree: true)
[3, 2, 1, 5, 4], k=2 -> 3 (approaches agree: true)
[3, 1, 3, 1], k=2 -> 4 (approaches agree: true)
[1, 100], k=99 -> 1 (approaches agree: true)
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| Brute force | `O(n^2)` | `O(1)` |
| HashMap, one pass | `O(n)` | `O(n)` |
| Count array | `O(n)` | `O(1)` |

- The `HashMap` holds at most one entry per distinct value. In general that is `O(n)`; with values limited to `1..100` it is at most 100 entries, so effectively constant, but hashing adds overhead to every operation.
- The count array always has 101 slots, so its space is constant, and array access is faster than hashing.
- The count array loop runs at most 100 times, independent of `n`.

---

## Tips & Tricks

- "Count pairs with a given sum/difference" → remember what you have seen in a map.
- Absolute difference means checking both `x + k` and `x - k`.
- Look up before inserting.
- `getOrDefault` removes the need for `containsKey` checks.
- When values lie in a small range, replace the `HashMap` by an array indexed by value.
- Use `n + 1` slots when the largest value is `n`.
- Counts of equal values multiply: `p` copies and `q` copies give `p * q` pairs.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 1 – Two Sum | map of seen values |
| LeetCode 167 – Two Sum II | two pointers on sorted array |
| LeetCode 1512 – Number of Good Pairs | frequency count |
| LeetCode 532 – K-diff Pairs in an Array | set/map with `x + k` |
| LeetCode 2824 – Count Pairs Whose Sum is Less than Target | sort + two pointers |
| LeetCode 560 – Subarray Sum Equals K | prefix sums + map |

---

## Common Mistakes to Avoid

- **Checking only `num + k` or only `num - k`** – half of the pairs are missed.
- **Inserting before looking up** – harmless for `k >= 1`, but a habit that breaks problems where `k` may be `0`.
- **Counting a pair twice** – in the count array approach, using both `i + k` and `i - k` double counts.
- **Array of size 100** – index `100` is out of bounds; use `101`.
- **Looping `i` up to `100`** – `count[i + k]` goes out of bounds; stop at `i + k <= 100`.
- **Adding instead of multiplying counts** – `p` copies and `q` copies make `p * q` pairs, not `p + q`.
- **Using `get` on a missing key** – returns `null` and causes a `NullPointerException` when unboxed; use `getOrDefault`.

---

## Summary

- Count pairs with `|nums[i] - nums[j]| == k`; the partner of `x` is `x + k` or `x - k`.
- Brute force checks every pair in `O(n^2)`.
- One pass with a frequency `HashMap`: before recording `x`, add the counts of `x + k` and `x - k`. Time `O(n)`.
- Because values are in `1..100`, a count array of size 101 does the same job with constant space and less overhead: sum `count[i] * count[i + k]` for `i + k <= 100`.

