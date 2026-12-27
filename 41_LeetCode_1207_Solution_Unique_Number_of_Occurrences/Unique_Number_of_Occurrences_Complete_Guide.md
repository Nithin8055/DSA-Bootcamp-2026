# LeetCode 1207 – Unique Number of Occurrences

**Video Link:** https://www.youtube.com/watch?v=qkuYd2i7NjI
**Video Title:** LeetCode 1207 Solution in Hindi | Unique Number of Occurrences

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept](#core-concept)
4. [Approach 1: HashMap + HashSet](#approach-1-hashmap--hashset)
5. [Approach 2: Offset Count Array + Sort](#approach-2-offset-count-array--sort)
6. [Worked Example](#worked-example)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Unique_Number_of_Occurrences_Complete_Guide.md` – this guide
- `UniqueNumberOfOccurrences.java` – runnable solution with `main` (both approaches)
- `UniqueOccurrencesHashMapSet.java` – standalone HashMap + HashSet approach
- `UniqueOccurrencesCountArraySort.java` – standalone offset count-array + sort approach

---

## Introduction
Given an array, first find how many times each number occurs, then check whether those occurrence counts are themselves all different from one another. This is a frequency-of-frequency problem: once you have the counts, comparing them for duplicates is the real task.

---

## Problem Statement
Given an array of integers `arr`, return `true` if the **number of occurrences** of each distinct value in the array is unique, or `false` otherwise.

| Input | Output | Why |
|---|---|---|
| `[1,2,2,1,1,3]` | `true` | `1` occurs 3×, `2` occurs 2×, `3` occurs 1× → frequencies `{3, 2, 1}` are all different |
| `[1,2]` | `false` | `1` occurs 1×, `2` occurs 1× → both frequencies are `1` (not unique) |
| `[-3,0,1,-3,1,1,1,-3,10,0]` | `true` | `-3`→3, `0`→2, `1`→4, `10`→1 → frequencies `{3, 2, 4, 1}` are all different |

Typical constraint: `-1000 <= arr[i] <= 1000`, which is small enough to use a fixed-size array instead of a `HashMap` if desired.

---

## Core Concept
1. **Step 1 – Build a frequency table:** count how many times each distinct value appears in `arr`.
2. **Step 2 – Check the frequencies for duplicates:** the answer is `true` only if no two distinct values share the same occurrence count.

```mermaid
graph LR
    A["arr = [1,2,2,1,1,3]"] --> F["freq: 1→3, 2→2, 3→1"]
    F --> D{"are all frequency values distinct?"}
    D -- Yes --> T["return true"]
    D -- No --> Fa["return false"]
```

---

## Approach 1: HashMap + HashSet
The simplest and most common solution:

1. Build `Map<Integer, Integer> freq` where key = value, value = its count — one pass over `arr`.
2. Put every frequency value into a `Set<Integer> seen`.
3. If `seen.size() == freq.size()`, every frequency was distinct → `true`; otherwise some frequency repeated → `false`.

```mermaid
flowchart TD
    S["freq = new HashMap()"] --> L1{"more elements in arr?"}
    L1 -- Yes --> I["freq.put(x, freq.getOrDefault(x,0)+1)"]
    I --> L1
    L1 -- No --> B["seen = new HashSet(freq.values())"]
    B --> C{"seen.size() == freq.size()?"}
    C -- Yes --> T["return true"]
    C -- No --> Fa["return false"]
```

A `HashSet` automatically discards duplicates, so if any frequency value repeats, the set ends up **smaller** than the map — that single size comparison tells us everything.

---

## Approach 2: Offset Count Array + Sort
Since the value range is small and bounded (e.g. `-1000` to `1000`), the video solves it the same way as the previous "limited range" problems: using a plain array instead of a map.

1. **Shift values into valid array indices.** Since array indices can't be negative, shift every value by `+1000`: value `-1000` → index `0`, value `0` → index `1000`, value `1000` → index `2000`. This needs a `count` array of length `2001`.
2. **Fill the count array:** for every `x` in `arr`, do `count[x + 1000]++`.
3. **Sort the count array.** After sorting, all the zeros (values that never appeared) end up first, followed by the actual frequencies in ascending order — so any two equal, non-zero frequencies become **adjacent**.
4. **Scan for adjacent duplicates:** loop `i` from `0` to `count.length - 2`. If `count[i] == count[i+1]` **and** `count[i] != 0`, two different values share the same frequency → return `false`.
5. If the loop finishes without finding such a pair, return `true`.

```mermaid
flowchart TD
    S["count = new int[2001]"] --> L1{"more elements in arr?"}
    L1 -- Yes --> I["count[x + 1000]++"]
    I --> L1
    L1 -- No --> SRT["Arrays.sort(count)"]
    SRT --> L2{"i from 0 to count.length - 2"}
    L2 --> Q{"count[i] == count[i+1] and count[i] != 0?"}
    Q -- Yes --> Fa["return false"]
    Q -- No --> L2
    L2 -- loop done --> T["return true"]
```

⚠️ The zero check (`count[i] != 0`) is essential — without it, the many unused slots that stayed at `0` would always look like "duplicate frequencies" and the function would incorrectly return `false` every time.

---

## Worked Example
`arr = [1, 2, 2, 1, 1, 3]` — tracing **Approach 2**:

1. Shift and count (showing only non-zero slots, real index = value + 1000):
   - value `1` → index `1001`, count = `3`
   - value `2` → index `1002`, count = `2`
   - value `3` → index `1003`, count = `1`
2. After `Arrays.sort(count)`, the tail of the 2001-length array looks like: `..., 0, 1, 2, 3`.
3. Scanning adjacent pairs near the tail: `(0,1)` different, `(1,2)` different, `(2,3)` different → no duplicate found.
4. Return `true` — matches the expected output.

For `arr = [1, 2]`:
1. value `1` → count `1`, value `2` → count `1`.
2. After sorting, tail looks like `..., 0, 1, 1`.
3. Scanning: `count[i] == count[i+1] == 1` and `count[i] != 0` → duplicate frequency found → return `false`.

---

## Code

### Approach 1 – HashMap + HashSet
```java
public static boolean uniqueOccurrencesHashMap(int[] arr) {
    Map<Integer, Integer> freq = new HashMap<>();
    for (int x : arr) {
        freq.put(x, freq.getOrDefault(x, 0) + 1);
    }
    Set<Integer> seen = new HashSet<>(freq.values());
    return seen.size() == freq.size();
}
```

### Approach 2 – offset count array + sort
```java
public static boolean uniqueOccurrencesCountArray(int[] arr) {
    int[] count = new int[2001]; // covers -1000..1000 shifted by +1000
    for (int x : arr) {
        count[x + 1000]++;
    }
    Arrays.sort(count);
    for (int i = 0; i < count.length - 1; i++) {
        if (count[i] == count[i + 1] && count[i] != 0) {
            return false;
        }
    }
    return true;
}
```

Run:
```bash
javac UniqueNumberOfOccurrences.java
java UniqueNumberOfOccurrences
```
Expected output:
```
true
false
true
```

---

## Complexity
| | Approach 1 (HashMap/HashSet) | Approach 2 (count array + sort) |
|---|---|---|
| Time | **O(n)** | **O(n + k log k)**, where `k` = value range size (here `2001`) |
| Space | **O(n)** for the map and set | **O(k)** for the fixed-size count array |

For this problem's small, bounded value range, both run effectively in linear time; Approach 2's extra `k log k` sort term is a constant factor since `k` is fixed at `2001`.

---

## Tips & Tricks
- **Shift negative values** by adding the absolute value of the minimum (`+1000` here) to safely use them as array indices.
- Sorting a frequency array is a quick way to bring equal values next to each other, turning a "duplicate check" into a simple adjacent-pair scan.
- Don't forget to **exclude zero** when scanning for adjacent duplicates in a sparse count array — otherwise unused slots will falsely trigger a "duplicate" result.
- `new HashSet<>(freq.values())` is a concise one-liner to deduplicate a map's values and compare sizes.
- Loop bound for adjacent-pair scanning should be `length - 1` (compare `i` with `i + 1`), not `length`, to avoid an `ArrayIndexOutOfBoundsException`.

---

## Practice Problems
- LeetCode 1512 – Number of Good Pairs (same frequency-counting idea)
- LeetCode 1748 – Sum of Unique Elements
- LeetCode 2248 – Intersection of Multiple Arrays
- LeetCode 2260 – Minimum Consecutive Cards to Pick Up

---

## Common Mistakes to Avoid
- Forgetting to shift negative values before indexing into a fixed-size array (causes an `ArrayIndexOutOfBoundsException`).
- Scanning the sorted count array for duplicates without filtering out `0`, which produces a wrong `false` result almost every time.
- Looping to `count.length` instead of `count.length - 1` when comparing `count[i]` with `count[i + 1]`.
- Comparing values instead of frequencies — the check is about whether occurrence **counts** repeat, not whether array **values** repeat.

---

## Summary
- First build a frequency table of each distinct value in the array.
- Then check whether any two values share the same frequency — if so, the occurrences aren't unique.
- A `HashMap` + `HashSet` size comparison is the simplest solution (`O(n)` time, `O(n)` space).
- A fixed-size, offset count array combined with sorting and an adjacent-pair scan works just as well when the value range is small and bounded (`O(n + k log k)` time, `O(k)` space).

