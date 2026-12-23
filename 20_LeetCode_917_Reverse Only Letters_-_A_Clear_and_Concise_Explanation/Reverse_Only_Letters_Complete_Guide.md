# LeetCode 917: Reverse Only Letters — Complete Guide

**Video Link:** https://www.youtube.com/watch?v=iiogx861st8
**Video Title:** LeetCode 917: Reverse Only Letters - A Clear and Concise Explanation

---

## Table of Contents
1. [Problem Statement](#problem-statement)
2. [Core Concept: Two Pointers That Skip Non-Letters](#core-concept-two-pointers-that-skip-non-letters)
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

Given a string `s`, reverse the string according to the following rules:
- All the characters that are **not** English letters remain in the **same position**.
- All the **English letters** (lowercase or uppercase) should be reversed.

Return `s` after reversing it.

```
Example 1:
Input:  s = "ab-cd"
Output: "dc-ba"

Example 2:
Input:  s = "a-bC-dEf-ghIj"
Output: "j-Ih-gfE-dCba"

Example 3:
Input:  s = "Test1ng-Leet=code-Q!"
Output: "Qedo1ct-eeLg=ntse-T!"
```

---

## Core Concept: Two Pointers That Skip Non-Letters

A plain string reversal just swaps `s[i]` and `s[j]` while walking `i` from the front and `j` from the back toward the middle. This problem adds one twist: **only English letters participate** — digits, hyphens, `=`, `!`, and any other non-letter characters must stay frozen at their original position.

The fix is simple: before swapping, each pointer first "skips over" any character that isn't an English letter, by advancing on its own without pairing up with the other side yet.

```mermaid
flowchart TD
    A["Two pointers: i from the front, j from the back"] --> B{"Is s[i] an English letter?"}
    B -->|No| C["Advance i (skip this position, it must stay put)"]
    B -->|Yes| D{"Is s[j] an English letter?"}
    D -->|No| E["Retreat j (skip this position, it must stay put)"]
    D -->|Yes| F["BOTH are letters: swap s[i] and s[j], then advance i and retreat j together"]
```

Checking "is this an English letter?" uses each character's numeric **ASCII value**: uppercase letters fall in `65`–`90` (`'A'`–`'Z'`), lowercase letters fall in `97`–`122` (`'a'`–`'z'`). Anything outside both ranges — digits, punctuation, symbols — is left untouched.

---

## Algorithm Walkthrough

1. **Convert `s` to a `char[]` array.** Strings are immutable in Java, so swapping characters in place requires a mutable array first.
2. **Set `i = 0`** (front pointer) **and `j = arr.length - 1`** (back pointer).
3. **While `i < j`:**
   - If `arr[i]` is **not** an English letter, it must stay exactly where it is — just `i++` and re-check, no swap yet.
   - Else if `arr[j]` is **not** an English letter, it must stay exactly where it is — just `j--` and re-check, no swap yet.
   - Else (**both** `arr[i]` and `arr[j]` are English letters): swap them, then `i++` and `j--` together.
4. **Return `new String(arr)`** once `i >= j`.

```mermaid
flowchart TD
    S["arr = s.toCharArray(); i=0; j=arr.length-1"] --> C{"i < j ?"}
    C -->|no| R["Return new String(arr)"]
    C -->|yes| L{"arr[i] is NOT an English letter?"}
    L -->|yes| INCI["i++"]
    INCI --> C
    L -->|no| M{"arr[j] is NOT an English letter?"}
    M -->|yes| DECJ["j--"]
    DECJ --> C
    M -->|no| SWAP["swap arr[i] and arr[j]; i++; j--"]
    SWAP --> C
```

Notice the `if` / `else if` / `else` structure (not three independent `if`s) — only **one** of the three actions happens per loop pass. A swap only ever happens once *both* sides have already been confirmed to point at letters.

---

## Worked Example

`s = "a-bC-dEf-ghIj"`

```
idx:   0  1  2  3  4  5  6  7  8  9 10 11 12
char:  a  -  b  C  -  d  E  f  -  g  h  I  j
```

Start: `i=0` (`'a'`), `j=12` (`'j'`). Both are letters → **swap** → `a`/`j` exchange, `i=1`, `j=11`.

```
idx:   0  1  2  3  4  5  6  7  8  9 10 11 12
char:  j  -  b  C  -  d  E  f  -  g  h  I  a
```

`i=1` is `'-'` → not a letter → `i++` → `i=2`.

`i=2` (`'b'`) is a letter. `j=11` (`'I'`) is a letter. **Swap** → `b`/`I` exchange, `i=3`, `j=10`.

```
idx:   0  1  2  3  4  5  6  7  8  9 10 11 12
char:  j  -  I  C  -  d  E  f  -  g  h  b  a
```

`i=3` (`'C'`) is a letter. `j=10` (`'h'`) is a letter. **Swap** → `C`/`h` exchange, `i=4`, `j=9`.

```
idx:   0  1  2  3  4  5  6  7  8  9 10 11 12
char:  j  -  I  h  -  d  E  f  -  g  C  b  a
```

`i=4` is `'-'` → not a letter → `i++` → `i=5`.

`i=5` (`'d'`) is a letter. `j=9` (`'g'`) is a letter. **Swap** → `d`/`g` exchange, `i=6`, `j=8`.

```
idx:   0  1  2  3  4  5  6  7  8  9 10 11 12
char:  j  -  I  h  -  g  E  f  -  d  C  b  a
```

`i=6` (`'E'`) is a letter. `j=8` is `'-'` → not a letter → `j--` → `j=7`.

`i=6` (`'E'`) is a letter. `j=7` (`'f'`) is a letter. **Swap** → `E`/`f` exchange, `i=7`, `j=6`.

```
idx:   0  1  2  3  4  5  6  7  8  9 10 11 12
char:  j  -  I  h  -  g  f  E  -  d  C  b  a
```

Now `i=7`, `j=6` → `i < j` is false → loop ends.

**Result:** `"j-Ih-gfE-dCba"`, matching `reverseOnlyLetters(s2) = "j-Ih-gfE-dCba"`. Every hyphen stayed exactly at its original index (1, 4, 8), while every letter position got reversed.

```mermaid
graph TD
    S["Start: i=0, j=12"] --> SW1["Swap a<->j -> i=1, j=11"]
    SW1 --> SK1["i=1 is '-', skip -> i=2"]
    SK1 --> SW2["Swap b<->I -> i=3, j=10"]
    SW2 --> SW3["Swap C<->h -> i=4, j=9"]
    SW3 --> SK2["i=4 is '-', skip -> i=5"]
    SK2 --> SW4["Swap d<->g -> i=6, j=8"]
    SW4 --> SK3["j=8 is '-', skip -> j=7"]
    SK3 --> SW5["Swap E<->f -> i=7, j=6"]
    SW5 --> DONE["i(7) >= j(6): loop ends"]
    DONE --> F["Final: 'j-Ih-gfE-dCba'"]
```

---

## Complexity Analysis

| Aspect | Complexity | Explanation |
|---|---|---|
| Time | **O(n)** | `i` only ever moves forward and `j` only ever moves backward; together they cross the array at most once, so total work across the whole run is O(n) — never O(n²), despite the `if`/`else if` structure looking like it "re-checks" without progress (it never does: every branch moves exactly one pointer by one position). |
| Space | **O(n)** | The `char[]` copy of `s` is required because Java strings are immutable — there's no way to swap characters in a `String` directly, so a mutable array copy is unavoidable. |

---

## Edge Cases

- **No English letters at all** (e.g. `"123-456"`): `i` and `j` just keep skipping inward past every character until `i >= j`, with no swaps ever performed — the string comes back unchanged.
- **All English letters** (e.g. `"abcdef"`): every character participates, behaving like a plain full-string reversal.
- **Single character or empty string**: `i < j` is immediately false (or there's nothing to index), so the loop body never runs and the original string is returned as-is.
- **Letters only on one side** (e.g. `"ab---"` or `"---ab"`): the non-letter pointer keeps retreating/advancing until it reaches a letter or crosses the other pointer — the loop handles this the same way as any other skip, no special casing needed.

---

## Code

See `ReverseOnlyLetters.java` in this module for the full, runnable solution (method `reverseOnlyLetters`, plus the `isEnglishLetter` helper), including all three worked examples above printed from `main`.

```
javac ReverseOnlyLetters.java
java ReverseOnlyLetters
```

---

## Tips & Tricks

- Whenever a problem says **"reverse X, but leave Y untouched,"** reach for two pointers that independently skip past the "leave untouched" characters before ever considering a swap.
- Use `if` / `else if` / `else` (not three separate `if` statements) so that only **one** pointer action happens per loop iteration — this keeps the logic simple to reason about and avoids accidentally advancing both pointers past a position that hasn't been checked yet.
- Checking "is this an English letter?" via ASCII ranges (`'A'`-`'Z'`, `'a'`-`'z'`) is a cheap, allocation-free check; `Character.isLetter(c)` is a more general alternative (it also accepts non-English Unicode letters), but the ASCII-range check matches exactly what "English letter" means here.

---

## Common Mistakes to Avoid

❌ Swapping before confirming **both** `arr[i]` and `arr[j]` are letters — if only one side is checked, a non-letter could get swapped into a different position.
❌ Using three independent `if` statements instead of `if`/`else if`/`else` — this can cause a single loop pass to advance `i`, then also check and move `j`, then also attempt a swap, all out of sync with the actual pointer positions.
❌ Forgetting that **strings are immutable in Java** — attempting to mutate characters directly within `s` instead of first converting to a `char[]` won't compile.
❌ Off-by-one on the ASCII ranges — remember `'Z'` is `90` and `'a'` is `97` are *not* adjacent (digits/symbols sit between `'Z'` and `'a'` in the ASCII table), so a single combined range check would incorrectly include non-letter characters.

---

## Practice Problems

1. **LeetCode 345 — Reverse Vowels of a String**: same two-pointer skeleton, but only vowels participate in the swap instead of all letters.
2. **LeetCode 125 — Valid Palindrome**: two pointers from both ends, skipping non-alphanumeric characters while comparing (instead of swapping).
3. **LeetCode 541 — Reverse String II**: reverse the first `k` characters of every `2k`-sized chunk — a different flavor of "selectively reverse" using fixed-size chunks instead of a character-type filter.

---

## Summary

- Two pointers (`i` from the front, `j` from the back) walk toward the middle, each independently skipping past non-English-letter characters before participating in a swap.
- A swap only happens once **both** `arr[i]` and `arr[j]` are confirmed English letters — then both pointers advance together.
- Non-letter characters (digits, hyphens, symbols) never move; only the relative order of the letters gets reversed.
- Requires converting the string to a `char[]` first, since Java strings are immutable — O(n) time, O(n) space.
- All three worked examples confirm the implementation output: `"ab-cd" -> "dc-ba"`, `"a-bC-dEf-ghIj" -> "j-Ih-gfE-dCba"`, and `"Test1ng-Leet=code-Q!" -> "Qedo1ct-eeLg=ntse-T!"`.
