# LeetCode 1941: Check if All Characters Have Equal Number of Occurrences — Complete Guide

**Video Link:** https://www.youtube.com/watch?v=_NEyWeQz1QU
**Video Title:** LeetCode 1941 Solution (Check if All Characters Have Equal Number of Occurrences)

---

## Table of Contents
1. [Problem Statement](#problem-statement)
2. [Core Concept: Frequency Array](#core-concept-frequency-array)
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

Given a string `s` of lowercase letters, return `true` if `s` is a **good** string, i.e. every character that appears in `s` appears the **same number of times**. Otherwise return `false`.

```
Example 1:
Input:  s = "abacbc"
Output: true
Explanation: a, b and c each appear 2 times.

Example 2:
Input:  s = "aaabb"
Output: false
Explanation: a appears 3 times, b appears 2 times.
```

---

## Core Concept: Frequency Array

Count how often each letter appears, then check that all **non-zero** counts are identical. Letters that never appear have a count of `0` and must be ignored.

A fixed array `int[26]` works because only lowercase English letters occur. The index comes from `c - 'a'`: `'a'→0`, `'b'→1`, …, `'z'→25`.

```mermaid
flowchart TD
    A["Count each letter into int[26]"] --> B["Scan the 26 counts"]
    B --> C{"count is 0?"}
    C -->|yes| B
    C -->|no| D{"expected set yet?"}
    D -->|no| E["expected = count"]
    D -->|yes| F{"count == expected?"}
    F -->|no| G["return false"]
    F -->|yes| B
    E --> B
    B -->|scan done| H["return true"]
```

---

## Algorithm Walkthrough

1. Create `int[] count = new int[26]` and loop over `s`, doing `count[c - 'a']++`.
2. Set `expected = 0`, meaning "no non-zero count seen yet".
3. Loop `i` from `0` to `25`:
   - Skip the slot if `count[i] == 0`.
   - If `expected == 0`, this is the first letter that appears: `expected = count[i]`.
   - Otherwise, if `count[i] != expected`, return `false` immediately.
4. If the loop finishes, return `true`.

---

## Worked Example

`s = "abacbc"`

Counts after step 1:

| letter | a | b | c | d … z |
|---|---|---|---|---|
| count | 2 | 2 | 2 | 0 |

Scan:

| i | letter | count | action |
|---|---|---|---|
| 0 | a | 2 | `expected = 2` |
| 1 | b | 2 | equals expected |
| 2 | c | 2 | equals expected |
| 3–25 | d … z | 0 | skipped |

No mismatch → **`true`**.

For `s = "aaabb"`: `a = 3`, `b = 2`. `expected` becomes `3` at `a`; at `b`, `2 != 3` → **`false`**.

```mermaid
graph LR
    A["aaabb: a=3, b=2"] --> B["expected = 3 from a"]
    B --> C["b has 2, not 3"]
    C --> D["return false"]
```

---

## Complexity Analysis

| Aspect | Complexity | Explanation |
|---|---|---|
| Time | **O(n)** | One pass over `s` to count, then a fixed 26-slot scan: O(n + 26) = O(n). |
| Space | **O(1)** | The count array always has 26 slots. |

---

## Edge Cases

- **Single distinct letter** (`"aaaa"`): only one non-zero count → always `true`.
- **All letters appear once** (`"abc"`): every count is `1` → `true`.
- **Missing letters**: zero counts are skipped, so letters absent from `s` never cause a false result.
- **Single character** (`"a"`): `true`.

---

## Code

See `EqualOccurrences.java` in this module (method `areOccurrencesEqual`), with both worked examples printed from `main`.

```
javac EqualOccurrences.java
java EqualOccurrences
```

---

## Tips & Tricks

- "Do all items have the same frequency?" → build frequency counts, then compare them.
- Using `0` as the "not set yet" marker for `expected` is safe, because any real non-zero count is at least `1`.
- A `HashMap<Character, Integer>` also works; compare all `map.values()` to the first value.
- Return early on the first mismatch instead of scanning everything.

---

## Common Mistakes to Avoid

❌ Comparing zero counts too — letters that never appear would make nearly every string "not good".
❌ Setting `expected` from `count[0]` (letter `'a'`), which may be zero.
❌ Forgetting `- 'a'` when computing the index, causing an `ArrayIndexOutOfBoundsException`.
❌ Comparing the **number of distinct letters** instead of their **frequencies**.

---

## Practice Problems

1. **LeetCode 383 — Ransom Note**: frequency array comparison between two strings.
2. **LeetCode 242 — Valid Anagram**: equal frequency counts for two strings.
3. **LeetCode 387 — First Unique Character in a String**: count letters, then find the first with count 1.

---

## Summary

- Count letter frequencies in an `int[26]`.
- Ignore zero counts, take the first non-zero count as the expected frequency, and make sure every other non-zero count matches.
- Runs in **O(n)** time and **O(1)** space.
- Worked examples give `true` for `"abacbc"` and `false` for `"aaabb"`.

