# LeetCode 383: Ransom Note — Complete Guide

**Video Link:** https://www.youtube.com/watch?v=HVrvmfIH5qY
**Video Title:** LeetCode 383 Solution in Hindi (Ransome Note)

---

## Table of Contents
1. [Problem Statement](#problem-statement)
2. [Core Concept: Compare Letter Counts](#core-concept-compare-letter-counts)
3. [Approach 1: HashMap](#approach-1-hashmap)
4. [Approach 2: Fixed-Size Count Array](#approach-2-fixed-size-count-array)
5. [Worked Example](#worked-example)
6. [Complexity Analysis](#complexity-analysis)
7. [Edge Cases](#edge-cases)
8. [Code](#code)
9. [Tips & Tricks](#tips--tricks)
10. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
11. [Practice Problems](#practice-problems)
12. [Summary](#summary)

---

## Problem Statement

Given two strings `ransomNote` and `magazine`, return `true` if `ransomNote` can be constructed using the letters from `magazine`, and `false` otherwise. **Each letter in `magazine` can only be used once.**

```
Example 1:
Input:  ransomNote = "a", magazine = "b"
Output: false

Example 2:
Input:  ransomNote = "aa", magazine = "ab"
Output: false
Explanation: Only one 'a' exists in magazine, but two are needed.

Example 3:
Input:  ransomNote = "aa", magazine = "aab"
Output: true
```

---

## Core Concept: Compare Letter Counts

Order does not matter; only **how many of each letter** matters. `ransomNote` can be built exactly when, for **every letter**, its count in `ransomNote` is **less than or equal to** its count in `magazine`.

```mermaid
flowchart TD
    A["Count letters in ransomNote"] --> C{"For every letter: need <= have?"}
    B["Count letters in magazine"] --> C
    C -->|yes| T["return true"]
    C -->|no| F["return false"]
```

Two ways to track counts are shown below: a `HashMap` and a fixed-size array.

---

## Approach 1: HashMap

1. Count each letter of `ransomNote` into a `Map<Character, Integer>`.
2. Walk through `magazine`; for every letter present in the map, **decrement** its count.
3. If any count is still **positive**, `magazine` ran out of that letter → `false`. Otherwise `true`.

An equivalent variant counts `magazine` first and then consumes letters for `ransomNote`, returning `false` the moment a letter is unavailable.

---

## Approach 2: Fixed-Size Count Array

Since only lowercase letters appear, use an `int[26]` where index `i` stands for letter `'a' + i`.

1. For each letter `c` in `ransomNote`: `arr[c - 'a']++`.
2. For each letter `c` in `magazine`: `arr[c - 'a']--`.
3. Scan `arr`. If any slot is **positive**, that letter was needed more often than supplied → `false`. If every slot is `0` or negative → `true`.

`c - 'a'` converts a letter to its alphabet position (`'a'→0`, `'b'→1`, …, `'z'→25`) because characters are stored as numeric codes.

```mermaid
flowchart TD
    S["arr = new int[26]"] --> R["for c in ransomNote: arr[c-'a']++"]
    R --> M["for c in magazine: arr[c-'a']--"]
    M --> Q{"any arr[i] > 0 ?"}
    Q -->|yes| F["return false"]
    Q -->|no| T["return true"]
```

Reading the final array:
- **positive** → shortage of that letter (bad)
- **zero** → exactly enough
- **negative** → magazine has spare letters (fine)

---

## Worked Example

`ransomNote = "aa"`, `magazine = "ab"` (Approach 2)

After processing `ransomNote`:

| index | 0 (`a`) | 1 (`b`) | 2..25 |
|---|---|---|---|
| arr | 2 | 0 | 0 |

After processing `magazine` (`a` → `arr[0]--`, `b` → `arr[1]--`):

| index | 0 (`a`) | 1 (`b`) | 2..25 |
|---|---|---|---|
| arr | 1 | -1 | 0 |

`arr[0] = 1 > 0` → one `'a'` is missing → **return `false`**.

For `ransomNote = "aa"`, `magazine = "aab"`, the final array is `arr[0] = 0`, `arr[1] = -1`: no positive slot → **`true`**.

```mermaid
graph LR
    A["note aa: a=2"] --> B["magazine ab: a=2-1=1, b=0-1=-1"]
    B --> C["a is still positive"]
    C --> D["return false"]
```

---

## Complexity Analysis

| Aspect | Complexity | Explanation |
|---|---|---|
| Time | **O(n + m)** | One pass over `ransomNote` (`n`), one over `magazine` (`m`), plus a constant 26-slot scan. |
| Space | **O(1)** | At most 26 distinct lowercase letters are tracked, regardless of input size. |

---

## Edge Cases

- **`ransomNote` longer than `magazine`**: impossible; the counts will always show a shortage (could be returned early as an optimization).
- **Empty `ransomNote`**: nothing needs to be built → `true`.
- **Letters in `magazine` not needed by `ransomNote`**: harmless extras (negative slots in the array).
- **A letter in `ransomNote` that never appears in `magazine`**: its count stays positive → `false`.

---

## Code

See `RansomNote.java` in this module (methods `canConstructMap` and `canConstructArray`), with all three worked examples printed from `main` for both approaches.

```
javac RansomNote.java
java RansomNote
```

---

## Tips & Tricks

- "Can A be built from B's pieces?" is almost always a **count-comparison** problem.
- For lowercase-only input, `int[26]` with `c - 'a'` is simpler and faster than a `HashMap`.
- Increment-then-decrement leaves a signed "balance" per letter, which makes the final check a single scan for positive values.

---

## Common Mistakes to Avoid

❌ Checking only whether each letter **exists** in `magazine` — counts matter, since each magazine letter can be used once.
❌ Treating negative array slots as failures — extra magazine letters are fine; only positive slots indicate shortage.
❌ Mixing up the two strings (counting up on `magazine` and down on `ransomNote` flips the meaning of the final check).
❌ Forgetting `- 'a'` when indexing, which causes an `ArrayIndexOutOfBoundsException`.

---

## Practice Problems

1. **LeetCode 242 — Valid Anagram**: compare letter counts for exact equality.
2. **LeetCode 387 — First Unique Character in a String**: count letters, then find the first with count 1.
3. **LeetCode 1832 — Check if the Sentence Is Pangram**: the same fixed 26-slot technique.

---

## Summary

- `ransomNote` is constructible only if every letter's count in it is **≤** its count in `magazine`.
- Use a `HashMap` or an `int[26]`: increment for `ransomNote`, decrement for `magazine`, then ensure no value remains positive.
- Runs in **O(n + m)** time and **O(1)** space.
- Worked examples give `false`, `false`, `true`.

