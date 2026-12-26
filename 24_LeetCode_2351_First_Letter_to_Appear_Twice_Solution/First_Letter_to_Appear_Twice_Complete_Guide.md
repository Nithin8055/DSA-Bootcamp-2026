# LeetCode 2351: First Letter to Appear Twice — Complete Guide

**Video Link:** https://www.youtube.com/watch?v=gGdZuxeCZok
**Video Title:** LeetCode 2351: First Letter to Appear Twice Solution

---

## Table of Contents
1. [Problem Statement](#problem-statement)
2. [Core Concept: HashSet of Seen Characters](#core-concept-hashset-of-seen-characters)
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

Given a string `s` consisting of **lowercase English letters**, return the **first letter to appear twice**. It is guaranteed that the input will have a letter that appears twice.

```
Example 1:
Input:  s = "abccbaacz"
Output: 'c'
Explanation: Scanning left to right: a, b, c, c (second occurrence here!),
b, a, a, c, z. The first character whose SECOND occurrence is reached
is 'c' - even though 'b' and 'a' also repeat later, their second
occurrences happen after c's.

Example 2:
Input:  s = "abcdd"
Output: 'd'
```

In plain words: walk through the string from left to right and find the **first** character that you encounter **for a second time** — not the alphabetically first repeated letter, and not the letter with the most repeats, but whichever repeat happens **earliest in the scan**.

---

## Core Concept: HashSet of Seen Characters

This is the **first non-sliding-window** problem in this series — it introduces **hash-based lookups** as a new technique after several videos focused purely on sliding windows.

The key insight: "has this character been seen before?" is exactly the question a **`Set`** answers in O(1) average time. A `Set` stores only **unique** values, so adding the same character twice has no effect on its *contents* — but checking `contains()` **before** adding lets the code detect the exact moment a character is encountered for a second time.

```mermaid
flowchart TD
    A["seen = empty Set"] --> B{"More characters? (i < s.length())"}
    B -->|no| F["Unreachable: problem guarantees a repeat exists"]
    B -->|yes| C{"seen.contains(s[i]) ?"}
    C -->|yes| R["Return s[i] - first repeated letter found!"]
    C -->|no| D["seen.add(s[i])"]
    D --> E["i++"]
    E --> B
```

Note the **order of operations**: the `contains()` check always happens **before** the `add()` call. If the check happened after, every character would immediately "contain itself" and the function would incorrectly return the very first character of the string.

---

## Algorithm Walkthrough

1. **Initialize** an empty `Set<Character> seen`.
2. **Loop** `i` from `0` to `s.length() - 1`, reading `c = s.charAt(i)`:
   - **Check first:** if `seen.contains(c)` is `true`, this character has appeared before — **return `c` immediately**, since it's the first repeat encountered while scanning left to right.
   - **Otherwise:** `seen.add(c)` — record that this character has now been seen once, and continue to the next index.
3. **Unreachable fallback:** the problem guarantees a repeated letter always exists, so the loop always returns from inside; a trailing `return` statement after the loop exists only to satisfy Java's compiler (every method must have a reachable `return` on every code path), and is never actually executed in practice.

```mermaid
flowchart TD
    S["seen = new HashSet<>()"] --> C{"i < s.length() ?"}
    C -->|no| X["unreachable fallback return"]
    C -->|yes| CH["c = s.charAt(i)"]
    CH --> CHK{"seen.contains(c) ?"}
    CHK -->|yes| RET["return c"]
    CHK -->|no| ADD["seen.add(c)"]
    ADD --> INC["i++"]
    INC --> C
```

---

## Worked Example

`s = "abccbaacz"`

```
idx:   0  1  2  3  4  5  6  7  8
char:  a  b  c  c  b  a  a  c  z
```

| i | char | seen (before check) | already in seen? | action |
|---|---|---|---|---|
| 0 | `a` | `{}` | no | add → `{a}` |
| 1 | `b` | `{a}` | no | add → `{a,b}` |
| 2 | `c` | `{a,b}` | no | add → `{a,b,c}` |
| 3 | `c` | `{a,b,c}` | **yes** | **return `'c'`** |

Even though `b` and `a` also repeat later in the string (at indices 4 and 5–6), the scan never reaches those positions — it stops and returns as soon as the **first** second-occurrence is found, which happens at index 3 with `'c'`. **Final answer: `'c'`.**

```mermaid
graph LR
    A["seen={} -> add 'a'"] --> B["seen={a} -> add 'b'"]
    B --> C["seen={a,b} -> add 'c'"]
    C --> D["seen={a,b,c} -> 'c' already in seen!"]
    D --> E["Return 'c'"]
```

---

## Complexity Analysis

| Aspect | Complexity | Explanation |
|---|---|---|
| Time | **O(n)** | `n = s.length()`. Every character is visited exactly once (the function returns as soon as the first repeat is found, so in the worst case it visits all `n` characters), and both `contains()` and `add()` run in O(1) average time on a `HashSet`. |
| Space | **O(1)** | Since `s` contains only **lowercase English letters**, the set can hold at most **26 distinct entries**, no matter how long `s` is — a fixed constant upper bound, not one that grows with input size. (Equivalently described as "O(26)," which simplifies to O(1).) |

---

## Edge Cases

- **The repeated letter is the very last unique letter before its repeat appears early** (e.g. `"abcdd"`): the set grows to include every distinct letter encountered, and the function returns as soon as any letter's *second* occurrence is found — here, `'d'` repeats immediately at index 4, right after being added at index 3.
- **Multiple different letters repeat in the string**: only the letter whose **second occurrence appears earliest** in left-to-right order matters — later repeats of other letters are irrelevant since the function returns before ever reaching them.
- **A letter's second occurrence happens right next to its first** (e.g. `"cc..."`): the set correctly detects this immediately — `contains()` doesn't care about adjacency, only about "has this value been added before."
- **Guaranteed input**: per the problem statement, there's always at least one repeated letter, so the "unreachable fallback" return after the loop is never actually hit — it exists purely because Java requires a `return` on every code path, even ones the problem's guarantee rules out.

---

## Code

See `FirstLetterToAppearTwice.java` in this module for the full, runnable solution (method `repeatedCharacter`), including both worked examples above printed from `main`.

```
javac FirstLetterToAppearTwice.java
java FirstLetterToAppearTwice
```

---

## Tips & Tricks

- Whenever a problem asks **"have I seen this value before?"**, reach for a `Set` — it gives O(1) average `add`/`contains` and stores only unique values, which is exactly the semantics needed.
- **Check `contains()` before calling `add()`** — this ordering is what lets the code distinguish "first occurrence" from "second occurrence" of the same character.
- When the alphabet is bounded (here, 26 lowercase English letters), a `Set`'s size — and therefore its space cost — is bounded too, even if the input string itself is very long. This is a common way an algorithm ends up with **O(1) space** despite using an auxiliary data structure.
- An alternative to a `Set<Character>` is a fixed-size `boolean[26]` array indexed by `c - 'a'` — functionally equivalent here, and can be marginally faster since it avoids the overhead of boxing `Character` objects and hashing.

---

## Common Mistakes to Avoid

❌ Calling `seen.add(c)` **before** checking `seen.contains(c)` — this makes every character "already seen" the instant it's added, breaking the entire approach.
❌ Looking for the **alphabetically smallest** repeated letter, or the letter with the **most** repeats — the problem asks for the first repeat **in scan order**, which is a different (and simpler) question entirely.
❌ Forgetting that Java requires a `return` statement reachable on every code path — even though the problem guarantees a repeat always exists, the compiler doesn't know that, so a fallback return after the loop is required to compile.
❌ Assuming the input could contain uppercase letters, digits, or symbols — the problem restricts `s` to lowercase English letters only, which is exactly what makes the O(1)/"26 entries max" space bound valid.

---

## Practice Problems

1. **LeetCode 387 — First Unique Character in a String**: a close cousin — instead of a `Set`, use a frequency map (or fixed-size count array) to find the first character whose count is exactly `1`.
2. **LeetCode 217 — Contains Duplicate**: the same `Set`-based "have I seen this before?" check, but only needs a `true`/`false` answer rather than identifying which specific value repeated.
3. **LeetCode 3 — Longest Substring Without Repeating Characters**: combines a `Set` (or map) of "seen" characters with a sliding window, extending this lesson's hash-lookup technique into the sliding-window problems from earlier in this series.

---

## Summary

- A **`HashSet<Character>`** tracks which characters have already been seen while scanning `s` from left to right.
- Checking `contains()` **before** `add()` on each character is what lets the first "second occurrence" be detected and returned immediately.
- Because `s` is restricted to lowercase English letters, the set never holds more than 26 entries — giving **O(1) space** despite using an auxiliary data structure, alongside **O(n) time** for the single linear scan.
- This module marks a shift from the sliding-window problems earlier in the series toward **hash-based lookups** as a new problem-solving tool.
- Both worked examples (`"abccbaacz"` and `"abcdd"`) confirm the implementation's output matches the expected answers (`'c'` and `'d'`).

