# LeetCode 1832: Check if the Sentence Is Pangram — Complete Guide

**Video Link:** https://www.youtube.com/watch?v=Ifg9aksuXps
**Video Title:** LeetCode 1832: Check if the Sentence Is Pangram Solution

---

## Table of Contents
1. [Problem Statement](#problem-statement)
2. [Core Concept: Tracking Which Letters Have Been Seen](#core-concept-tracking-which-letters-have-been-seen)
3. [Approach 1: HashSet of Seen Letters](#approach-1-hashset-of-seen-letters)
4. [Approach 2: Fixed-Size Boolean Array](#approach-2-fixed-size-boolean-array)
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

A **pangram** is a sentence where **every letter of the English alphabet** appears **at least once**. Given a string `sentence` containing only lowercase English letters, return `true` if `sentence` is a pangram, or `false` otherwise.

```
Example 1:
Input:  sentence = "thequickbrownfoxjumpsoverthelazydog"
Output: true
Explanation: sentence contains all 26 letters of the English alphabet.

Example 2:
Input:  sentence = "leetcode"
Output: false
Explanation: sentence only contains a handful of distinct letters
(l, e, t, c, o, d) - most of the alphabet is missing.
```

In plain words: scan the sentence once, keep track of **which distinct letters** have shown up, and at the end check whether **all 26** letters from `'a'` to `'z'` were found.

---

## Core Concept: Tracking Which Letters Have Been Seen

This problem builds directly on the **"have I seen this before?"** idea from the previous module (*First Letter to Appear Twice*) — but instead of asking "which character repeats first?", it asks a simpler question: **"after seeing the whole sentence, how many distinct letters did I collect, and is that count 26?"**

There are two natural ways to track "which letters have I seen":

```mermaid
flowchart TD
    A["Scan every character of sentence"] --> B{"How to remember which letters appeared?"}
    B --> C["Approach 1: HashSet<Character> - add every char; check set.size() == 26"]
    B --> D["Approach 2: boolean[26] array - mark arr[c - 'a'] = true; check every slot is true"]
```

Both approaches do the same conceptual work; the array version is simply a more specialized, lower-overhead tool for the specific case where the "universe" of possible values is a small, fixed, contiguous range (`'a'`–`'z'`, 26 values) — exactly what a plain array index is built for.

---

## Approach 1: HashSet of Seen Letters

1. Create an empty `Set<Character> seen`.
2. Loop over every character of `sentence`, calling `seen.add(c)` for each one. A `Set` automatically discards duplicates, so no matter how many times a letter repeats, it only ever counts once toward the set's size.
3. After the loop, check `seen.size() == 26`. If every one of the 26 possible lowercase letters was added at least once, the set's size reaches the maximum possible value of `26` — return `true`. Otherwise, at least one letter never appeared — return `false`.

```mermaid
flowchart TD
    S["seen = new HashSet<>()"] --> L{"More characters?"}
    L -->|yes| ADD["seen.add(sentence.charAt(i)); i++"]
    ADD --> L
    L -->|no| CHK{"seen.size() == 26 ?"}
    CHK -->|yes| T["return true"]
    CHK -->|no| F["return false"]
```

This is the simplest version to write, relying entirely on `Set`'s built-in uniqueness guarantee and a single size comparison at the end.

---

## Approach 2: Fixed-Size Boolean Array

1. Create a `boolean[26] seen`, all initialized to `false` by default in Java.
2. Loop over every character `c` of `sentence`. Convert the letter directly to an array index with `c - 'a'` — this arithmetic works because characters are stored as numeric codes: `'a' - 'a' = 0`, `'b' - 'a' = 1`, ..., `'z' - 'a' = 25`. Set `seen[c - 'a'] = true`.
3. After the loop, scan all 26 positions of `seen`. The moment any position is still `false`, that letter never appeared — return `false` immediately. If the scan completes without finding any `false`, every letter appeared — return `true`.

```mermaid
flowchart TD
    S["seen = new boolean[26] (all false by default)"] --> L{"More characters?"}
    L -->|yes| MARK["seen[sentence.charAt(i) - 'a'] = true; i++"]
    MARK --> L
    L -->|no| CHK["Loop j from 0 to 25"]
    CHK --> Q{"seen[j] is false?"}
    Q -->|yes| F["return false"]
    Q -->|no, more j| CHK
    Q -->|no, j reached 26| T["return true"]
```

Because the "alphabet" being tracked is a small, fixed, contiguous range, a plain array sidesteps the (small) overhead of hashing and auto-boxing `Character` objects that a `HashSet<Character>` carries — both are O(1) space and O(n) time, but the array version tends to run marginally faster in practice.

---

## Worked Example

`sentence = "leetcode"` (using Approach 2, the boolean array)

```
idx:   0  1  2  3  4  5  6  7
char:  l  e  e  t  c  o  d  e
```

Start with `seen = [false × 26]`.

| i | char | index (`c - 'a'`) | seen after marking |
|---|---|---|---|
| 0 | `l` | 11 | `seen[11] = true` |
| 1 | `e` | 4 | `seen[4] = true` |
| 2 | `e` | 4 | `seen[4] = true` (already true, no change) |
| 3 | `t` | 19 | `seen[19] = true` |
| 4 | `c` | 2 | `seen[2] = true` |
| 5 | `o` | 14 | `seen[14] = true` |
| 6 | `d` | 3 | `seen[3] = true` |
| 7 | `e` | 4 | `seen[4] = true` (already true, no change) |

After the loop, only **6 distinct positions** (`2, 3, 4, 11, 14, 19`) are `true`; the other **20 positions** (including, e.g., index `0` for `'a'` and index `25` for `'z'`) are still `false`. The final scan hits the first `false` position and immediately returns **`false`** — `"leetcode"` is **not** a pangram.

```mermaid
graph LR
    A["Mark l,e,t,c,o,d -> only 6 of 26 letters seen"] --> B["Scan seen[]: index 0 ('a') is false"]
    B --> C["Return false immediately"]
```

---

## Complexity Analysis

| Aspect | Complexity | Explanation |
|---|---|---|
| Time | **O(n)** | `n = sentence.length()`. Both approaches make a single pass over `sentence` to mark/insert every character, followed by a final check over at most 26 entries (`O(26) = O(1)`) — the dominant cost is the one O(n) scan of the input. |
| Space | **O(1)** | Approach 1's `HashSet<Character>` can never exceed 26 entries (lowercase English letters only). Approach 2's `boolean[26]` array is a fixed size regardless of `sentence`'s length. Neither grows with the input size. |

---

## Edge Cases

- **Sentence contains repeated letters** (the normal case, as in `"thequickbrownfoxjumpsoverthelazydog"` which naturally repeats several letters): repetition is harmless — a `Set` silently ignores duplicate `add()` calls, and a `boolean` array simply gets set to `true` again, with no effect.
- **Sentence shorter than 26 characters** (e.g. `"leetcode"`, length 8): it's **mathematically impossible** to be a pangram if `sentence.length() < 26`, since there aren't even enough character positions to cover all 26 distinct letters — both approaches correctly return `false` without needing a special short-circuit for this case (the loop and final check handle it naturally).
- **Sentence containing every letter exactly once, in any order** (not necessarily alphabetical): both approaches are **order-independent** — only "has this letter appeared somewhere, anywhere?" matters, not position.
- **Very long sentence with lots of repetition** (e.g. the same sentence repeated many times): once all 26 letters have been marked, extra repeated characters add no further information — the algorithm's correctness doesn't depend on stopping early, though an optional micro-optimization could exit the main loop as soon as a running distinct-count reaches 26.

---

## Code

See `CheckIfPangram.java` in this module for the full, runnable solution (methods `isPangramSet` and `isPangramArray`), including both worked examples above printed from `main` for both approaches.

```
javac CheckIfPangram.java
java CheckIfPangram
```

---

## Tips & Tricks

- When the "universe" of possible values is a small, fixed, contiguous range (here, 26 lowercase letters), prefer a **fixed-size array** indexed by `c - 'a'` over a general-purpose `Set` or `Map` — it avoids hashing overhead and auto-boxing, while staying just as simple to write.
- `c - 'a'` is the standard idiom for converting a lowercase letter into its 0-based alphabet position; the mirror idiom `(char) ('a' + i)` converts an index back into a letter.
- A quick **impossibility check** (`sentence.length() < 26` → definitely not a pangram) can be added as an early return for a minor optimization, though it's not required for correctness since the main algorithm handles this case naturally.
- Both approaches are **O(1) space**, but it's worth explicitly reasoning through *why*: the space used is bounded by the size of the alphabet (26), not by the length of the input string.

---

## Common Mistakes to Avoid

❌ Forgetting that `seen.size() == 26` (not `>= 26` or any other comparison) is the correct check for Approach 1 — since lowercase English letters are the *only* characters in `sentence` (per the problem's constraints), the set can never exceed 26 distinct entries, making `==` and `>=` equivalent here, but `==` makes the intent clearer.
❌ Off-by-one errors when converting `c - 'a'` to an array index — forgetting the `- 'a'` entirely would attempt to index a 26-element array with the much larger raw ASCII code of a lowercase letter (97–122), causing an `ArrayIndexOutOfBoundsException`.
❌ Re-declaring/reinitializing the `boolean[26]` array inside the loop instead of before it — this would wipe out all previously marked letters on every iteration, so the array would only ever reflect the single most recent character.
❌ Assuming uppercase letters, spaces, or punctuation might appear in `sentence` — the problem guarantees lowercase English letters only, which is exactly what makes the `c - 'a'` indexing scheme safe without additional validation.

---

## Practice Problems

1. **LeetCode 2351 — First Letter to Appear Twice**: the previous module in this series — same "track which letters have been seen" idea, but looking for the first *repeat* instead of counting all distinct letters.
2. **LeetCode 387 — First Unique Character in a String**: uses a frequency count (not just a `boolean` presence flag) over the same fixed 26-letter alphabet to find the first character appearing exactly once.
3. **LeetCode 242 — Valid Anagram**: compares letter-frequency counts (again a fixed-size array indexed by `c - 'a'`) between two strings instead of checking for "all 26 letters present."

---

## Summary

- A sentence is a **pangram** if, after scanning it once, **all 26** lowercase English letters have been seen at least once.
- **Approach 1 (`HashSet<Character>`):** add every character; a pangram is confirmed when the set's final size equals `26`.
- **Approach 2 (`boolean[26]` array):** mark `seen[c - 'a'] = true` for every character; a pangram is confirmed when every one of the 26 positions ends up `true`.
- Both run in **O(n) time** and **O(1) space** — the array version avoids `Set`/`Character` boxing overhead and is the more specialized tool when the universe of possible values is a small, fixed, contiguous range.
- Both worked examples (`"thequickbrownfoxjumpsoverthelazydog"` and `"leetcode"`) confirm both implementations' output matches the expected answers (`true` and `false`).

