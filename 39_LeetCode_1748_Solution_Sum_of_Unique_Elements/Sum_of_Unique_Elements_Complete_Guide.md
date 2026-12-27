# LeetCode 1748 – Sum of Unique Elements

**Video Link:** https://www.youtube.com/watch?v=QzFKZ_Ia5NI
**Video Title:** LeetCode 1748 Solution in Hindi | Sum of Unique Elements

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept](#core-concept)
4. [Approach 1: Two-Pass with HashMap](#approach-1-two-pass-with-hashmap)
5. [Approach 2: One-Pass with HashMap](#approach-2-one-pass-with-hashmap)
6. [Worked Example](#worked-example)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Sum_of_Unique_Elements_Complete_Guide.md` – this guide
- `SumOfUniqueElements.java` – runnable solution with `main` (both approaches)
- `SumOfUniqueElementsTwoPass.java` – standalone two-pass approach
- `SumOfUniqueElementsOnePass.java` – standalone one-pass approach

---

## Introduction
An array can contain duplicates and elements that appear only once (unique). The task is to pick up only the elements that appear **exactly once** and return their sum. A `HashMap` that stores each number's frequency makes this straightforward to solve, either in two passes or cleverly in a single pass.

---

## Problem Statement
Given an integer array `nums`, return the sum of all elements in `nums` that appear **exactly once**. If no element is unique, return `0`.

| Input | Output | Why |
|---|---|---|
| `[1, 2, 3, 2]` | `4` | `2` is a duplicate; unique elements are `1` and `3` → `1 + 3 = 4` |
| `[1, 1, 0, 1, 1]` | `0` | only `0` is unique, and `0` contributes nothing to the sum |
| `[1, 2, 3, 4, 5]` | `15` | no duplicates at all; every element is unique → sum of all |

---

## Core Concept
1. Use a `HashMap<Integer, Integer>` where **key = number** and **value = its frequency** in the array.
2. Fill the map by scanning the array once and incrementing the count for each number.
3. An element is "unique" exactly when its frequency in the map equals `1`.
4. Sum up the keys whose frequency is `1`.

```mermaid
graph LR
    A["nums = [1,2,3,2]"] --> M["map: 1→1, 2→2, 3→1"]
    M --> U["unique keys: 1, 3"]
    U --> S["sum = 1 + 3 = 4"]
```

---

## Approach 1: Two-Pass with HashMap
This is the straightforward solution:

- **Pass 1:** Build the frequency map by iterating over `nums`.
- **Pass 2:** Iterate over the map's key set; whenever `frequency == 1`, add the key to the running result.

```mermaid
flowchart TD
    S["map = new HashMap()"] --> L1{"more elements in nums?"}
    L1 -- Yes --> I["map.put(i, map.getOrDefault(i, 0) + 1)"]
    I --> L1
    L1 -- No --> L2{"more keys in map?"}
    L2 -- Yes --> C{"frequency == 1?"}
    C -- Yes --> R["res += key"]
    C -- No --> L2
    R --> L2
    L2 -- No --> E["return res"]
```

This runs in **O(n)** time using **two loops** (one to fill the map, one to scan it), which the video calls the "base" / easier solution.

---

## Approach 2: One-Pass with HashMap
The same problem can be solved while scanning `nums` **only once**, using the map both as a frequency counter and as a "have I already resolved this number?" flag.

For every number `i` in `nums`, look up `f = map.getOrDefault(i, -1)`:

| Case | Meaning | Action |
|---|---|---|
| `f == -1` | first time this number is seen | `res += i`; mark it seen once: `map.put(i, 1)` |
| `f > 0` | number was seen exactly once before (now it's a duplicate) | `res -= i` (undo the earlier addition); mark it as **resolved**: `map.put(i, 0)` |
| `f == 0` | number already resolved as a duplicate earlier | do nothing — ignore it from now on |

The key trick is the **sentinel value `0`**. The first time a duplicate is detected, instead of leaving the frequency as `2`, `3`, ... the code stores `0` in the map. This makes sure that:
- It no longer equals `-1`, so it won't be treated as "first time seen" again.
- It no longer is `> 0`, so it won't be subtracted from the result a second time.

```mermaid
flowchart TD
    S["for each i in nums"] --> G["f = map.getOrDefault(i, -1)"]
    G --> Q1{"f == -1 ?"}
    Q1 -- Yes --> A1["res += i; map.put(i, 1)"]
    Q1 -- No --> Q2{"f > 0 ?"}
    Q2 -- Yes --> A2["res -= i; map.put(i, 0)"]
    Q2 -- No --> A3["already resolved: do nothing"]
    A1 --> S
    A2 --> S
    A3 --> S
```

---

## Worked Example
`nums = [1, 2, 3, 2]` — tracing the **one-pass** approach:

| i | f = map.getOrDefault(i, -1) | Action | res | map after |
|---|---|---|---|---|
| 1 | -1 (new) | `res += 1`, `map.put(1, 1)` | 1 | `{1:1}` |
| 2 | -1 (new) | `res += 2`, `map.put(2, 1)` | 3 | `{1:1, 2:1}` |
| 3 | -1 (new) | `res += 3`, `map.put(3, 1)` | 6 | `{1:1, 2:1, 3:1}` |
| 2 | 1 (>0, duplicate) | `res -= 2`, `map.put(2, 0)` | 4 | `{1:1, 2:0, 3:1}` |

Final `res = 4` — matches the two-pass result and the expected answer.

A trickier case, `nums = [1, 2, 3, 2, 6, 6, 2]`, shows why the sentinel matters:

| i | f | Action | res |
|---|---|---|---|
| 1 | -1 | `res += 1` | 1 |
| 2 | -1 | `res += 2` | 3 |
| 3 | -1 | `res += 3` | 6 |
| 2 | 1 | `res -= 2`, map[2] = 0 | 4 |
| 6 | -1 | `res += 6` | 10 |
| 6 | 1 | `res -= 6`, map[6] = 0 | 4 |
| 2 | **0** | already resolved → do nothing | 4 |

Without the `0` sentinel, the third `2` would wrongly be treated as "first time seen" (if left as `-1`) or subtracted again (if left at a positive count), corrupting the result.

---

## Code

### Two-pass approach
```java
public static int sumOfUniqueTwoPass(int[] nums) {
    Map<Integer, Integer> map = new HashMap<>();
    for (int i : nums) {
        map.put(i, map.getOrDefault(i, 0) + 1);
    }
    int res = 0;
    for (int key : map.keySet()) {
        if (map.get(key) == 1) {
            res += key;
        }
    }
    return res;
}
```

### One-pass approach
```java
public static int sumOfUniqueOnePass(int[] nums) {
    Map<Integer, Integer> map = new HashMap<>();
    int res = 0;
    for (int i : nums) {
        int f = map.getOrDefault(i, -1);
        if (f == -1) {
            res += i;
            map.put(i, 1); // seen once
        } else if (f > 0) {
            res -= i;
            map.put(i, 0); // resolved as duplicate, ignore from now on
        }
    }
    return res;
}
```

Run:
```bash
javac SumOfUniqueElements.java
java SumOfUniqueElements
```
Expected output:
```
4
0
15
4
```

---

## Complexity
| | Two-Pass | One-Pass |
|---|---|---|
| Time | **O(n)** (two separate O(n) loops) | **O(n)** (single loop) |
| Space | **O(n)** for the frequency map | **O(n)** for the frequency map |

Both approaches are `O(n)` overall; the one-pass version simply avoids a second traversal by reusing the map's values as state flags.

---

## Tips & Tricks
- `getOrDefault(key, defaultValue)` avoids `null`/`NullPointerException` checks when a key hasn't been seen yet.
- Use a sentinel default (like `-1`) that can never be a real frequency, so "not seen yet" is unambiguous.
- When you need to "undo" a contribution later (like subtracting a duplicate from the running sum), mark the entry with another sentinel (`0`) so it isn't processed a third time.
- `0 > 0` is `false` and `0 == -1` is `false`, so picking `0` as the "already resolved" sentinel safely falls through both checks.

---

## Practice Problems
- LeetCode 2248 – Intersection of Multiple Arrays
- LeetCode 2260 – Minimum Consecutive Cards to Pick Up
- LeetCode 1941 – Check if All Characters Have Equal Number of Occurrences
- LeetCode 387 – First Unique Character in a String

---

## Common Mistakes to Avoid
- Checking `f != -1` (instead of `f > 0`) to decide "subtract" — this would also match the sentinel `0` used for already-resolved duplicates and subtract again incorrectly.
- Forgetting to reset a duplicate's map value after subtracting it, causing it to be subtracted every time it reappears.
- Trying to solve it with the frequency map only in one pass but never updating the map value after detecting a duplicate — leads to wrong results for 3+ repeated occurrences.
- Confusing "sum of unique elements" with "number of unique elements" — the answer is a sum of values, not a count.

---

## Summary
- Count frequencies with a `HashMap`, then sum the keys whose frequency is `1` — simple two-pass solution.
- A cleverer one-pass solution uses sentinel values (`-1` for unseen, `1` for seen once, `0` for already resolved) to add and then "undo" contributions as duplicates appear, all in a single loop.
- Both run in O(n) time and O(n) space.

