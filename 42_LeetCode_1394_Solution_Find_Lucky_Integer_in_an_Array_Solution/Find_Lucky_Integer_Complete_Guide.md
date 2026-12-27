# LeetCode 1394 – Find Lucky Integer in an Array

**Video Link:** https://www.youtube.com/watch?v=7x-J_jZPQWQ
**Video Title:** LeetCode 1394 Solution in Hindi | Find Lucky Integer in an Array

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept](#core-concept)
4. [Approach 1: HashMap Frequency](#approach-1-hashmap-frequency)
5. [Approach 2: Count Array + Reverse Scan](#approach-2-count-array--reverse-scan)
6. [Worked Example](#worked-example)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Find_Lucky_Integer_Complete_Guide.md` – this guide
- `FindLuckyInteger.java` – runnable solution with `main` (both approaches)
- `FindLuckyIntegerHashMap.java` – standalone HashMap frequency approach
- `FindLuckyIntegerCountArray.java` – standalone count-array + reverse-scan approach

---

## Introduction
A "lucky integer" is a number whose value equals its own frequency in the array — for example, if `2` appears exactly `2` times, `2` is lucky. The array can have multiple lucky integers, and the task is to return the **largest** one, or `-1` if none exist. Since this value range is small (`1` to `500`), a frequency array indexed by the number itself solves it neatly, in addition to the general `HashMap` approach.

---

## Problem Statement
Given an array of integers `arr`, a **lucky integer** is one whose value equals its frequency in the array. Return the **largest** lucky integer, or `-1` if there is none.

| Input | Output | Why |
|---|---|---|
| `[2,2,3,4]` | `2` | `2` appears 2 times (value == frequency) → lucky; `3` and `4` each appear once but aren't equal to a frequency of `1` matching them... (see below) |
| `[1,2,2,3,3,3]` | `3` | `1`→freq 1 (lucky), `2`→freq 2 (lucky), `3`→freq 3 (lucky) → largest is `3` |
| `[2,2,2,3,3]` | `-1` | `2` appears 3 times (not 2), `3` appears 2 times (not 3) → no lucky integer |

Typical constraint: `1 <= arr[i] <= 500`, small enough for a direct count array.

---

## Core Concept
For every distinct value `v` in the array, check whether `frequency(v) == v`. Collect all values that satisfy this and return the maximum; if none qualify, return `-1`.

```mermaid
graph LR
    A["arr = [1,2,2,3,3,3]"] --> F["freq: 1→1, 2→2, 3→3"]
    F --> L["lucky: 1, 2, 3 (all match)"]
    L --> M["return max = 3"]
```

---

## Approach 1: HashMap Frequency
1. Build `Map<Integer, Integer> freq` with one pass over `arr` (key = value, value = count).
2. Scan the map's keys; whenever `freq.get(key) == key`, it's a candidate lucky integer.
3. Track the maximum candidate seen; return it, or `-1` if none found.

```mermaid
flowchart TD
    S["freq = new HashMap()"] --> L1{"more elements in arr?"}
    L1 -- Yes --> I["freq.put(x, freq.getOrDefault(x,0)+1)"]
    I --> L1
    L1 -- No --> R["res = -1"]
    R --> L2{"more keys in freq?"}
    L2 -- Yes --> Q{"freq.get(key) == key?"}
    Q -- Yes --> U["res = max(res, key)"]
    Q -- No --> L2
    U --> L2
    L2 -- No --> E["return res"]
```

---

## Approach 2: Count Array + Reverse Scan
Because `1 <= arr[i] <= 500`, a plain array can directly track frequencies without hashing overhead — and since the answer must be the **largest** lucky value, scanning **from the top down** lets us return immediately on the first match.

1. Create `count` of size `501` (indices `0..500`, where index `0` is unused since values start at `1`).
2. Fill it: for every `x` in `arr`, do `count[x]++`. Now `count[v]` holds the frequency of value `v`.
3. Scan `i` from `500` down to `1`. The first `i` where `count[i] == i` is the answer — return it immediately, since we are scanning from the largest value downward.
4. If the loop finishes with no match, return `-1`.

```mermaid
flowchart TD
    S["count = new int[501]"] --> L1{"more elements in arr?"}
    L1 -- Yes --> I["count[x]++"]
    I --> L1
    L1 -- No --> L2["i = 500"]
    L2 --> Q{"i > 0?"}
    Q -- No --> N["return -1"]
    Q -- Yes --> C{"count[i] == i?"}
    C -- Yes --> T["return i"]
    C -- No --> D["i--"]
    D --> Q
```

Scanning backward guarantees that the **first** match found is automatically the **largest** lucky integer — no need to compare candidates or track a running maximum.

---

## Worked Example
`arr = [1, 2, 2, 3, 3, 3]` — tracing **Approach 2**:

1. Fill the count array (showing only relevant indices): `count[1] = 1`, `count[2] = 2`, `count[3] = 3`.
2. Scan backward from `i = 500` down to `4`: all `count[i] == 0`, no match (`0 != i` for `i > 0`).
3. `i = 3`: `count[3] == 3` → match found → **return `3`** immediately.

For `arr = [2, 2, 2, 3, 3]`:
1. `count[2] = 3`, `count[3] = 2`.
2. Scan backward: `i = 3` → `count[3] = 2 != 3`, no match. `i = 2` → `count[2] = 3 != 2`, no match.
3. Loop reaches `i = 0` → **return `-1`**.

---

## Code

### Approach 1 – HashMap frequency
```java
public static int findLuckyHashMap(int[] arr) {
    Map<Integer, Integer> freq = new HashMap<>();
    for (int x : arr) {
        freq.put(x, freq.getOrDefault(x, 0) + 1);
    }
    int res = -1;
    for (int key : freq.keySet()) {
        if (freq.get(key) == key) {
            res = Math.max(res, key);
        }
    }
    return res;
}
```

### Approach 2 – count array + reverse scan
```java
public static int findLuckyCountArray(int[] arr) {
    int[] count = new int[501]; // 1 <= arr[i] <= 500
    for (int x : arr) {
        count[x]++;
    }
    for (int i = count.length - 1; i > 0; i--) {
        if (count[i] == i) {
            return i;
        }
    }
    return -1;
}
```

Run:
```bash
javac FindLuckyInteger.java
java FindLuckyInteger
```
Expected output:
```
2
3
-1
```

---

## Complexity
| | Approach 1 (HashMap) | Approach 2 (count array) |
|---|---|---|
| Time | **O(n)** | **O(n + k)**, k = fixed value range (500) |
| Space | **O(n)** for the map | **O(k)** fixed-size array (constant, since k = 500) |

Approach 2 is effectively `O(n)` with constant extra space in practice, since `k` is a fixed constant bounded by the problem's constraints.

---

## Tips & Tricks
- When a problem states a **small, fixed value range** (e.g. `1 <= arr[i] <= 500`), a plain array indexed by value is usually faster and simpler than a `HashMap`.
- If you need the **largest** qualifying value, scanning **from the top down** and returning on the first match avoids tracking a separate "best so far" variable.
- Index `0` of the count array is wasted space here since values start at `1`, but keeping the array size `501` (instead of `500`) lets the value itself be used directly as the index — a worthwhile trade-off for simpler code.
- `Math.max(res, key)` is a concise way to track the largest valid candidate when iterating in no particular order (as with a `HashMap`'s key set).

---

## Practice Problems
- LeetCode 1512 – Number of Good Pairs
- LeetCode 1207 – Unique Number of Occurrences
- LeetCode 1748 – Sum of Unique Elements
- LeetCode 2248 – Intersection of Multiple Arrays

---

## Common Mistakes to Avoid
- Returning the **first** lucky integer found instead of the **largest** — iterating a `HashMap`'s keys in insertion/hash order (not sorted) can give the wrong answer unless you explicitly track the maximum or scan an ordered structure from the top.
- Off-by-one errors when sizing the count array — use size `501` so that index `500` (the maximum possible value) is valid.
- Forgetting the backward-scan direction in Approach 2 — scanning forward would require tracking the maximum manually instead of returning immediately.
- Confusing "value equals frequency" with "value equals index" in unrelated contexts — here they are the same because the count array is indexed directly by value.

---

## Summary
- A lucky integer is a value whose frequency in the array equals the value itself.
- With a `HashMap`, build a frequency table and track the maximum key whose frequency matches it.
- With a bounded value range, a count array indexed by value is simpler and faster; scanning it **backward** finds the largest lucky integer immediately.
- Both approaches run in O(n) time; return `-1` if no lucky integer exists.

