# LeetCode 451 – Sort Characters By Frequency

**Video Link:** https://www.youtube.com/watch?v=eXVAO4dqiSo
**Video Title:** LeetCode 451 Solution in Hindi | Sort Characters By Frequency

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept](#core-concept)
4. [Approach 1: HashMap + Sort (O(n log n))](#approach-1-hashmap--sort-on-log-n)
5. [Approach 2: Bucket Sort by Frequency (O(n))](#approach-2-bucket-sort-by-frequency-on)
6. [Worked Example](#worked-example)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Sort_Characters_By_Frequency_Complete_Guide.md` – this guide
- `SortCharactersByFrequency.java` – runnable solution with `main` (both approaches)
- `SortCharactersByFrequencyMapSort.java` – standalone HashMap + sort approach
- `SortCharactersByFrequencyBucketSort.java` – standalone bucket-sort approach

---

## Introduction
Given a string, rearrange its characters so that the most frequent character appears first, down to the least frequent character last. The straightforward way is to count frequencies and sort by them, but since character frequencies are bounded by the string's own length, a clever **bucket sort** (indexing an array by frequency itself) solves it in linear time without any comparison-based sorting.

---

## Problem Statement
Given a string `s`, sort it in **decreasing order** based on the frequency of its characters, and return the sorted string. If multiple characters share the same frequency, their relative order among themselves doesn't matter — any valid arrangement is accepted.

| Input | A Valid Output | Why |
|---|---|---|
| `"tree"` | `"eert"` | `e` appears 2×, `t` and `r` each appear 1× → `e`s come first, then `t`/`r` in any order |
| `"cccaaa"` | `"aaaccc"` or `"cccaaa"` | both `c` and `a` appear 3× → either order of the two groups is valid |
| `"Aabb"` | `"bbAa"` or `"bbaA"` | `b` appears 2× (most frequent); `A` and `a` are different characters (case-sensitive), each appearing once |

---

## Core Concept
1. Count how many times each character appears using a `HashMap<Character, Integer>`.
2. Reorganize the string so characters with higher frequency appear before characters with lower frequency.
3. Build the final string by repeating each character exactly as many times as its frequency, grouped together.

```mermaid
graph LR
    A["s = 'tree'"] --> F["freq: t→1, r→1, e→2"]
    F --> S["sort descending by freq: e(2), t(1), r(1)"]
    S --> R["build result: 'ee' + 't' + 'r' = 'eetr'"]
```

---

## Approach 1: HashMap + Sort (O(n log n))
The direct approach:

1. Build the frequency map.
2. Collect the distinct characters into a list and **sort** that list by frequency, descending (`map.get(b) - map.get(a)`).
3. Walk the sorted list and append each character to a `StringBuilder`, repeated according to its frequency.

```mermaid
flowchart TD
    S["map = frequency of each char in s"] --> L["chars = list of map.keySet()"]
    L --> SRT["sort chars by map.get(char) descending"]
    SRT --> B["for each char in sorted chars: append it map.get(char) times"]
    B --> E["return built string"]
```

This is simple to write, but the sort step costs `O(k log k)` where `k` is the number of distinct characters — acceptable, but not optimal.

---

## Approach 2: Bucket Sort by Frequency (O(n))
Instead of sorting, this approach uses **the frequency itself as an array index** — a technique known as **bucket sort**. Since no character can appear more than `n` times (the length of the string), frequencies range from `0` to `n`, which is small and bounded.

1. Build the frequency map as before.
2. Create an array of buckets, `List<Character>[] buckets = new List[n + 1]` — index `i` will hold every character whose frequency is exactly `i`.
3. For every distinct character `c` in the map, look up its frequency `f = map.get(c)` and add `c` to `buckets[f]` (creating the list if it's the first character to land there).
4. **Walk the buckets backward**, from index `n` down to `1`. This naturally visits the highest frequencies first — no sorting required!
5. For each character found in a bucket, append it to the result `f` times (where `f` is the bucket's index, i.e. the frequency).

```mermaid
flowchart TD
    S["buckets = new List[s.length() + 1]"] --> L1{"more chars in map?"}
    L1 -- Yes --> P["f = map.get(c); buckets[f].add(c)"]
    P --> L1
    L1 -- No --> L2["i = s.length()"]
    L2 --> Q{"i > 0?"}
    Q -- No --> E["return built string"]
    Q -- Yes --> B{"buckets[i] has characters?"}
    B -- Yes --> App["for each char in buckets[i]: append it i times"]
    App --> D["i--"]
    B -- No --> D
    D --> Q
```

Why does walking backward avoid sorting? Because the **array index already encodes the frequency order** — visiting indices from `n` down to `1` is equivalent to visiting frequencies from highest to lowest, for free.

---

## Worked Example
`s = "tree"` — tracing **Approach 2 (bucket sort)**:

1. Frequency map: `t → 1`, `r → 1`, `e → 2`.
2. `buckets` has size `5` (string length `4` + `1`). Distribute characters by frequency:
   - `buckets[1] = ['t', 'r']`
   - `buckets[2] = ['e']`
3. Walk backward from `i = 4` to `1`:
   - `i = 4`: empty.
   - `i = 3`: empty.
   - `i = 2`: `buckets[2] = ['e']` → append `"e"` twice → result so far: `"ee"`.
   - `i = 1`: `buckets[1]` holds `'t'` and `'r'` (order depends on `HashMap` iteration) → append each once → result: `"ee" + "t" + "r"` or `"ee" + "r" + "t"`.
4. Final result: `"eetr"` or `"eert"` — both are valid since `t` and `r` are tied at frequency 1.

---

## Code

### Approach 1 – HashMap + sort
```java
public static String frequencySortMapSort(String s) {
    Map<Character, Integer> map = new HashMap<>();
    for (char c : s.toCharArray()) {
        map.put(c, map.getOrDefault(c, 0) + 1);
    }

    List<Character> chars = new ArrayList<>(map.keySet());
    chars.sort((a, b) -> map.get(b) - map.get(a)); // descending by frequency

    StringBuilder sb = new StringBuilder();
    for (char c : chars) {
        for (int i = 0; i < map.get(c); i++) {
            sb.append(c);
        }
    }
    return sb.toString();
}
```

### Approach 2 – bucket sort by frequency
```java
@SuppressWarnings("unchecked")
public static String frequencySortBucketSort(String s) {
    Map<Character, Integer> map = new HashMap<>();
    for (char c : s.toCharArray()) {
        map.put(c, map.getOrDefault(c, 0) + 1);
    }

    List<Character>[] buckets = new List[s.length() + 1]; // index = frequency
    for (char c : map.keySet()) {
        int freq = map.get(c);
        if (buckets[freq] == null) {
            buckets[freq] = new ArrayList<>();
        }
        buckets[freq].add(c);
    }

    StringBuilder sb = new StringBuilder();
    for (int freq = buckets.length - 1; freq > 0; freq--) {
        if (buckets[freq] == null) {
            continue;
        }
        for (char c : buckets[freq]) {
            for (int i = 0; i < freq; i++) {
                sb.append(c);
            }
        }
    }
    return sb.toString();
}
```

Run:
```bash
javac SortCharactersByFrequency.java
java SortCharactersByFrequency
```
Expected output (one valid ordering per line; ties among equal frequencies may appear in either order):
```
eert
aaaccc
bbAa
```

---

## Complexity
| | Approach 1 (HashMap + Sort) | Approach 2 (Bucket Sort) |
|---|---|---|
| Time | **O(n + k log k)**, k = number of distinct characters | **O(n)** — each character is visited a constant number of times (build map, fill buckets, append to result) |
| Space | **O(n)** — map + sorted list + result | **O(n)** — map, `n + 1` buckets, and the result |

Since every character in the string is examined only a handful of constant-time steps (never compared against another via sorting), Approach 2's `n + n + n = 3n` work simplifies to `O(n)` overall.

---

## Tips & Tricks
- Whenever a quantity being sorted (like frequency) is **bounded by the input size** (here, frequency can't exceed `n`), consider **bucket sort**: use the quantity itself as an array index instead of calling a general-purpose sort.
- This exact "array indexed by frequency, buckets holding items" pattern is also the key idea behind LeetCode 347 (Top K Frequent Elements) — the same technique generalizes nicely.
- Walking the bucket array **backward** (from the maximum possible frequency down to `1`) naturally produces a descending-frequency order without any sorting step.
- A `StringBuilder` is preferred over repeated string concatenation (`result += ...`) because strings are immutable in Java — repeated concatenation would create a new string object on every append, costing `O(n²)` in the worst case.

---

## Practice Problems
- LeetCode 347 – Top K Frequent Elements (same bucket-sort technique)
- LeetCode 1636 – Sort Array by Increasing Frequency
- LeetCode 692 – Top K Frequent Words
- LeetCode 1207 – Unique Number of Occurrences (same frequency-counting foundation)

---

## Common Mistakes to Avoid
- Sizing the bucket array as `new List[s.length()]` instead of `new List[s.length() + 1]` — frequency can be as large as `n`, so index `n` must be valid.
- Forgetting the `null` check before iterating a bucket — most indices will have no characters assigned to them.
- Using a regular `String` with `+=` inside a loop instead of `StringBuilder`, which can make the solution much slower for large inputs.
- Expecting a single "correct" output string — since the problem allows any valid ordering among characters with equal frequency, multiple different outputs are all acceptable.

---

## Summary
- Count each character's frequency with a `HashMap`, then group characters so the most frequent ones appear first.
- Approach 1 sorts the distinct characters by frequency — simple but `O(n log n)`-ish due to the sort.
- Approach 2 (**bucket sort**) uses frequency itself as an array index and walks the bucket array backward, achieving `O(n)` time without any comparison-based sorting.
- This bucket-sort pattern — "index array by frequency, scan buckets from highest to lowest" — generalizes to many "sort/rank by frequency" problems like Top K Frequent Elements.

