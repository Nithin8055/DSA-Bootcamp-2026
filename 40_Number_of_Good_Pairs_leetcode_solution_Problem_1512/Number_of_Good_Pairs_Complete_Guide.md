# LeetCode 1512 – Number of Good Pairs

**Video Link:** https://www.youtube.com/watch?v=S-NGf0yWXN8
**Video Title:** Number of Good Pairs LeetCode Solution | Problem 1512

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept](#core-concept)
4. [Approach 1: Combinatorics Formula (nC2 per frequency)](#approach-1-combinatorics-formula-nc2-per-frequency)
5. [Approach 2: Running Count While Scanning](#approach-2-running-count-while-scanning)
6. [Worked Example](#worked-example)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Number_of_Good_Pairs_Complete_Guide.md` – this guide
- `NumberOfGoodPairs.java` – runnable solution with `main` (both approaches)
- `NumberOfGoodPairsFormula.java` – standalone combinatorics-formula approach
- `NumberOfGoodPairsRunningCount.java` – standalone running-count (one-pass) approach

---

## Introduction
A pair `(i, j)` is called "good" when `nums[i] == nums[j]` and `i < j`. Counting every such pair by brute force is `O(n²)`, but since equal values are what matter, a frequency array (or map) lets us count all good pairs for each distinct value using simple combinatorics — in a single linear pass.

---

## Problem Statement
Given an array of integers `nums`, return the number of **good pairs**. A pair `(i, j)` is good if `nums[i] == nums[j]` and `i < j`.

| Input | Output | Why |
|---|---|---|
| `[1, 2, 3, 1, 1, 3]` | `4` | pairs: `(0,3)`, `(0,4)`, `(3,4)` for value `1`; `(2,5)` for value `3` → total `4` |
| `[1, 1, 1, 1]` | `6` | every pair among four `1`s is good → `C(4,2) = 6` |
| `[1, 2, 3]` | `0` | no repeated values at all |

---

## Core Concept
Instead of comparing every pair of indices, focus on **how many times each value repeats**. If a value appears `c` times in the array, then the number of good pairs formed purely from those `c` occurrences is the number of ways to choose 2 indices out of `c`:

```
good pairs for that value = C(c, 2) = c * (c - 1) / 2
```

Summing this over every distinct value in the array gives the total answer.

```mermaid
graph LR
    A["nums = [1,2,3,1,1,3]"] --> F["freq: 1→3, 2→1, 3→2"]
    F --> C1["1 occurs 3x → C(3,2) = 3"]
    F --> C2["2 occurs 1x → C(1,2) = 0"]
    F --> C3["3 occurs 2x → C(2,2) = 1"]
    C1 --> S["total = 3 + 0 + 1 = 4"]
    C2 --> S
    C3 --> S
```

Why `c * (c - 1) / 2`? Each of the `c` occurrences can be paired with every other occurrence that comes before it, without double counting — exactly the classic "choose 2 from n" combinatorics formula.

---

## Approach 1: Combinatorics Formula (nC2 per frequency)
1. Build a frequency array/map: `count[value] = number of times value appears in nums`.
2. For every distinct value with frequency `c`, add `c * (c - 1) / 2` to the result.
3. Return the total.

Since `nums[i] <= 100` is a typical constraint for this problem, a simple `int[101]` frequency array works (no need for a `HashMap`).

```mermaid
flowchart TD
    S["count = new int[101]"] --> L1{"more elements in nums?"}
    L1 -- Yes --> I["count[nums[k]]++"]
    I --> L1
    L1 -- No --> L2{"more values v in count?"}
    L2 -- Yes --> F["res += count[v] * (count[v] - 1) / 2"]
    F --> L2
    L2 -- No --> E["return res"]
```

---

## Approach 2: Running Count While Scanning
A single pass can also solve this directly, without a second loop over the frequency array:

- Keep a `count` array, where `count[num]` tracks how many times `num` has been seen **so far**.
- For every element `num` in `nums` (left to right): **before** incrementing, add `count[num]` to the result — this is exactly the number of earlier equal elements it can pair with. **Then** increment `count[num]`.

```mermaid
flowchart TD
    S["count = new int[101]; res = 0"] --> L{"for each num in nums"}
    L --> A["res += count[num]"]
    A --> B["count[num]++"]
    B --> L
    L -- done --> E["return res"]
```

This works because when `num` is encountered for the `k`-th time, there are already `k - 1` earlier equal elements recorded in `count[num]`, each forming one new good pair with the current index.

---

## Worked Example
`nums = [1, 2, 3, 1, 1, 3]` — tracing **Approach 2** (running count):

| index | num | count[num] before | res += count[num] | count[num] after |
|---|---|---|---|---|
| 0 | 1 | 0 | res = 0 | count[1] = 1 |
| 1 | 2 | 0 | res = 0 | count[2] = 1 |
| 2 | 3 | 0 | res = 0 | count[3] = 1 |
| 3 | 1 | 1 | res = 1 | count[1] = 2 |
| 4 | 1 | 2 | res = 3 | count[1] = 3 |
| 5 | 3 | 1 | res = 4 | count[3] = 2 |

Final `res = 4` — matches the expected answer and **Approach 1**'s result (`C(3,2) + C(1,2) + C(2,2) = 3 + 0 + 1 = 4`).

---

## Code

### Approach 1 – combinatorics formula
```java
public static int numIdenticalPairsFormula(int[] nums) {
    int[] count = new int[101]; // nums[i] <= 100
    for (int num : nums) {
        count[num]++;
    }
    int res = 0;
    for (int c : count) {
        res += c * (c - 1) / 2;
    }
    return res;
}
```

### Approach 2 – running count, single pass
```java
public static int numIdenticalPairsRunningCount(int[] nums) {
    int[] count = new int[101]; // nums[i] <= 100
    int res = 0;
    for (int num : nums) {
        res += count[num]; // pairs with every equal value already seen
        count[num]++;
    }
    return res;
}
```

Run:
```bash
javac NumberOfGoodPairs.java
java NumberOfGoodPairs
```
Expected output:
```
4
6
0
```

---

## Complexity
| | Approach 1 (formula) | Approach 2 (running count) |
|---|---|---|
| Time | **O(n)** build + **O(k)** scan of the frequency array (k = value range) | **O(n)** single pass |
| Space | **O(k)** frequency array | **O(k)** frequency array |

Both are linear in the size of the input; a `HashMap<Integer,Integer>` can replace the fixed-size array if values aren't bounded by a small range.

---

## Tips & Tricks
- `C(c, 2) = c * (c - 1) / 2` is the standard "choose 2 items from c" formula — memorize it, it shows up in many counting problems.
- When a problem's values are bounded (e.g. `0 <= nums[i] <= 100`), prefer a fixed-size array over a `HashMap` — it's faster and simpler.
- The running-count trick (`res += count[num]` **before** incrementing) is a common pattern for counting pairs/triplets while scanning once; it avoids a second pass entirely.
- Brute force (`O(n²)`, compare every `i < j`) also solves this problem for small inputs and is a good first step to validate correctness before optimizing.

---

## Practice Problems
- LeetCode 1 – Two Sum
- LeetCode 15 – 3Sum
- LeetCode 2248 – Intersection of Multiple Arrays
- LeetCode 1748 – Sum of Unique Elements (same frequency-map idea)

---

## Common Mistakes to Avoid
- Forgetting the `/2` in `c * (c - 1) / 2`, which double counts each pair (counting `(i, j)` and `(j, i)` separately).
- Using `count[num]` **after** incrementing in the running-count approach — this would count the current element paired with itself.
- Assuming values can be negative or unbounded and indexing an array out of range; use a `HashMap` if the value range isn't guaranteed small and non-negative.
- Mixing up "number of good pairs" with "number of distinct good values" — the answer counts pairs of indices, not distinct repeated values.

---

## Summary
- A good pair is simply two indices holding the same value, with `i < j`.
- Build a frequency count of each value, then sum `c * (c - 1) / 2` over all frequencies — the classic combinatorics approach.
- Equivalently, scan once and add the running count of each value seen so far before incrementing it — a clean single-pass trick.
- Both run in O(n) time; the bounded value range keeps extra space at O(1) relative to typical constraints (O(101) array).

