# LeetCode 771: Jewels and Stones — Complete Guide

**Video Link:** https://www.youtube.com/watch?v=oX924KnQTic
**Video Title:** LeetCode 771 Solution in Hindi (Jewels and Stones)

---

## Table of Contents
1. [Problem Statement](#problem-statement)
2. [Core Concept: Fast Membership Check with a Set](#core-concept-fast-membership-check-with-a-set)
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

You are given two strings:
- `jewels` — each character is a **type of stone that counts as a jewel**.
- `stones` — each character is a **stone you own**.

Return how many of the stones you own are also jewels. Letters are **case sensitive**: `'a'` and `'A'` are different types.

```
Example 1:
Input:  jewels = "aA", stones = "aAAbbbb"
Output: 3
Explanation: The stones a, A, A are jewels; the four b's are not.

Example 2:
Input:  jewels = "z", stones = "ZZ"
Output: 0
Explanation: 'Z' and 'z' are different types.
```

---

## Core Concept: Fast Membership Check with a Set

For every stone we only need to answer: **"Is this stone type a jewel?"**

Scanning the whole `jewels` string for each stone would cost O(n) per stone. A `HashSet` answers the same question in **O(1)** on average, so the work becomes one pass to build the set and one pass over `stones`.

```mermaid
flowchart TD
    A["Put every char of jewels into a Set"] --> B["result = 0"]
    B --> C{"More stones?"}
    C -->|no| F["return result"]
    C -->|yes| D{"set.contains(stone) ?"}
    D -->|yes| E["result++"]
    D -->|no| G["skip"]
    E --> C
    G --> C
```

---

## Algorithm Walkthrough

1. Create `Set<Character> jewelSet` and add every character of `jewels`.
2. Set `result = 0`.
3. Loop over each character of `stones`; if `jewelSet.contains(c)`, do `result++`.
4. Return `result`.

---

## Worked Example

`jewels = "aA"`, `stones = "aAAbbbb"`

Set after step 1: `{a, A}`

| i | stone | in set? | result |
|---|---|---|---|
| 0 | `a` | yes | 1 |
| 1 | `A` | yes | 2 |
| 2 | `A` | yes | 3 |
| 3 | `b` | no | 3 |
| 4 | `b` | no | 3 |
| 5 | `b` | no | 3 |
| 6 | `b` | no | 3 |

**Answer: `3`.**

```mermaid
graph LR
    A["Set = {a, A}"] --> B["a, A, A match -> 3"]
    B --> C["b, b, b, b do not match"]
    C --> D["Answer: 3"]
```

---

## Complexity Analysis

| Aspect | Complexity | Explanation |
|---|---|---|
| Time | **O(n + m)** | `n = jewels.length()` to build the set, `m = stones.length()` to scan the stones. Each lookup is O(1) on average. |
| Space | **O(1)** | The set holds distinct letters only. With lowercase and uppercase letters, it never exceeds 26 + 26 = 52 entries. |

---

## Edge Cases

- **No jewel appears in stones** (`"z"` vs `"ZZ"`): result is `0`; case sensitivity matters.
- **Empty `stones`**: the loop never runs → `0`.
- **Repeated characters in `jewels`**: the set ignores duplicates, which is harmless.
- **Every stone is a jewel**: the result equals `stones.length()`.

---

## Code

See `JewelsAndStones.java` in this module (method `numJewelsInStones`), with both worked examples printed from `main`.

```
javac JewelsAndStones.java
java JewelsAndStones
```

---

## Tips & Tricks

- A `Set` is the right tool whenever the question is only "is X in this collection?".
- Build the set from the **smaller / lookup** string (`jewels`) and scan the other (`stones`).
- A `boolean[128]` array indexed by character is a faster alternative with the same complexity.

---

## Common Mistakes to Avoid

❌ Using nested loops (O(n · m)) instead of a set.
❌ Ignoring case sensitivity (e.g. converting everything to lowercase).
❌ Counting **distinct** stone types instead of every stone you own — duplicates in `stones` each count.
❌ Swapping the strings so the set is built from `stones` and scanned with `jewels`.

---

## Practice Problems

1. **LeetCode 2351 — First Letter to Appear Twice**: set-based "seen before?" checks.
2. **LeetCode 1832 — Check if the Sentence Is Pangram**: set / fixed-array letter tracking.
3. **LeetCode 383 — Ransom Note**: counting letters rather than just testing membership.

---

## Summary

- Store the jewel types in a `HashSet`, then count the stones that are found in it.
- Each lookup is O(1), giving **O(n + m)** time overall.
- Space is **O(1)** because the alphabet is bounded (at most 52 letters).
- Letters are case sensitive.
- Worked examples give `3` and `0`.

