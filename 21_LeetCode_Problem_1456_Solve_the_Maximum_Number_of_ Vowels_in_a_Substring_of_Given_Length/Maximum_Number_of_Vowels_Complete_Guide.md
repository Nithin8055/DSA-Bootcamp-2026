# LeetCode 1456: Maximum Number of Vowels in a Substring of Given Length — Complete Guide

**Video Link:** https://www.youtube.com/watch?v=TNch2GxGsdE
**Video Title:** LeetCode Problem 1456: Solve the 'Maximum Number of Vowels in a Substring of Given Length'

---

## Table of Contents
1. [Problem Statement](#problem-statement)
2. [Core Concept: Fixed-Size Sliding Window](#core-concept-fixed-size-sliding-window)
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

Given a string `s` and an integer `k`, return the **maximum number of vowel letters** (`'a'`, `'e'`, `'i'`, `'o'`, `'u'`) in any substring of `s` with length `k`.

```
Example 1:
Input:  s = "abciiidef", k = 3
Output: 3
Explanation: The substring "iii" has 3 vowels.

Example 2:
Input:  s = "aeiou", k = 2
Output: 2
Explanation: Every substring of length 2 contains 2 vowels.

Example 3:
Input:  s = "leetcode", k = 3
Output: 2
Explanation: "lee", "eet" and "ode" contain 2 vowels.

Example 4:
Input:  s = "rhythms", k = 4
Output: 0
Explanation: "rhythms" doesn't contain any vowel letters.

Example 5:
Input:  s = "tryhard", k = 4
Output: 1
```

In plain words: imagine listing out **every** substring of length `k` — slide a `k`-length window across the whole string one position at a time. For each window, count how many of its characters are vowels. The answer is the **largest** such count across all windows.

---

## Core Concept: Fixed-Size Sliding Window

This is the **third flavor** of sliding-window problem in this series (after the classic *grow/shrink* window and the *two-pointer* window): a window with a **fixed, constant length `k`** that simply slides forward one step at a time, never growing or shrinking.

The brute-force idea is to literally build every length-`k` substring and count its vowels from scratch — but that recomputes almost the same count over and over, wasting work. The sliding-window trick avoids this: when the window slides by one position, only **one character leaves** (the old left edge) and **only one character enters** (the new right edge). Everything else in the window stays the same, so the vowel count can be updated with simple addition/subtraction instead of a full recount.

```mermaid
flowchart TD
    A["Build first window s[0..k-1]: count its vowels -> window"] --> B["result = window (seed with the first window, not 0)"]
    B --> C{"More positions to slide? (right < s.length())"}
    C -->|no| F["Return result"]
    C -->|yes| D["Remove s[left] from window if it was a vowel"]
    D --> E["Add s[right] to window if it is a vowel"]
    E --> G["result = max(result, window)"]
    G --> H["left++, right++"]
    H --> C
```

Checking "is this character a vowel?" is a simple equality check against the five vowel letters `a, e, i, o, u`; returning `1`/`0` directly (instead of a `boolean`) lets the caller add or subtract it from `window` without a separate `if` statement.

---

## Algorithm Walkthrough

1. **Build the first window.** Loop `right` from `0` to `k - 1`, adding `1` to `window` for every vowel found in `s[0..k-1]`.
2. **Seed the result.** Set `result = window` right away — this guarantees that even if the rest of the string has *fewer* vowels than the first window, the first window's count is never lost. (Seeding with `0` instead would be wrong for a string with zero vowels: the answer would incorrectly stay `0` even though every window legitimately has `0` vowels — in that specific case it's harmless, but seeding with `window` is the general-purpose correct pattern used in every fixed-window problem.)
3. **Slide the window.** With `left = 0`, loop `right` from `k` to `s.length() - 1`:
   - Check `s.charAt(left)` (the character about to leave the window) — if it was a vowel, **subtract 1** from `window`.
   - Check `s.charAt(right)` (the character about to enter the window) — if it is a vowel, **add 1** to `window`.
   - Update `result = Math.max(result, window)`.
   - Advance `left++` (and `right` advances automatically via the `for`-loop).
4. **Return `result`** once the loop finishes — it holds the maximum vowel count seen across every length-`k` window.

```mermaid
flowchart TD
    S["window = 0; for right in 0..k-1: window += isVowel(s[right])"] --> R0["result = window"]
    R0 --> L["left = 0"]
    L --> C{"right < s.length() ?"}
    C -->|no| RET["return result"]
    C -->|yes| REM["window -= isVowel(s[left])  (old left edge leaves)"]
    REM --> ADD["window += isVowel(s[right])  (new right edge enters)"]
    ADD --> UPD["result = max(result, window)"]
    UPD --> INC["left++, right++"]
    INC --> C
```

Notice there's no nested loop and no substring is ever created — only the running integer `window` is updated at each step.

---

## Worked Example

`s = "abciiidef"`, `k = 3`

```
idx:   0  1  2  3  4  5  6  7  8
char:  a  b  c  i  i  i  d  e  f
```

**Step 1 — build the first window** `s[0..2] = "abc"`: `a` is a vowel (+1), `b` is not, `c` is not → `window = 1`. Seed `result = 1`.

**Step 2 — slide**, `left = 0`:

| right | entering char | leaving char (s[left]) | window update | window | result |
|---|---|---|---|---|---|
| 3 | `i` (vowel, +1) | `s[0]='a'` (vowel, -1) | -1 +1 | 1 | 1 |
| 4 | `i` (vowel, +1) | `s[1]='b'` (not, -0) | +0 +1 | 2 | 2 |
| 5 | `i` (vowel, +1) | `s[2]='c'` (not, -0) | +0 +1 | 3 | **3** |
| 6 | `d` (not, +0) | `s[3]='i'` (vowel, -1) | -1 +0 | 2 | 3 |
| 7 | `e` (vowel, +1) | `s[4]='i'` (vowel, -1) | -1 +1 | 2 | 3 |
| 8 | `f` (not, +0) | `s[5]='i'` (vowel, -1) | -1 +0 | 1 | 3 |

The window `window = 3` is reached right when the window has slid to cover `"iii"` (indices 3–5) — and that is indeed the highest vowel count any length-3 window achieves. **Final answer: `3`.**

```mermaid
graph LR
    W0["abc -> window=1 (seed result=1)"] --> W1["bci -> window=1"]
    W1 --> W2["cii -> window=2"]
    W2 --> W3["iii -> window=3 (new best!)"]
    W3 --> W4["iid -> window=2"]
    W4 --> W5["ide -> window=2"]
    W5 --> W6["def -> window=1"]
```

---

## Complexity Analysis

| Aspect | Complexity | Explanation |
|---|---|---|
| Time | **O(n)** | Building the first window costs O(k); sliding across the rest costs O(n - k). Every character of `s` is visited a constant number of times total (once as it enters the window, once as it leaves) — no nested loops, no substring rebuilding, so the whole algorithm is a single linear pass. |
| Space | **O(1)** | Only a handful of `int` variables (`window`, `result`, `left`, `right`) are used — no arrays, no substrings, and no extra data structures are allocated. |

---

## Edge Cases

- **`k` equal to `s.length()`**: the "first window" covers the entire string, the sliding `for` loop never executes (since `right` starts at `k == s.length()`), and `result` (seeded from the first window) is returned directly — still correct.
- **No vowels anywhere** (e.g. `"rhythms"`): every window scores `0`, so `result` stays `0` throughout — correctly reflects that there's no vowel-rich substring to find.
- **All vowels** (e.g. `"aeiou"` with `k = 2`): every window of length `k` scores exactly `k`, so `result` equals `k` for every slide — the running window update still works since adding/removing a vowel always nets to the same value when every character is a vowel.
- **`k = 1`**: each "window" is a single character — the count is `1` if that character is a vowel, else `0`; the maximum across the whole string is just "does `s` contain at least one vowel?" (as `0` or `1`).

---

## Code

See `MaximumVowelsInSubstring.java` in this module for the full, runnable solution (method `maxVowels`, plus the `isVowel` helper), including all five worked examples above printed from `main`.

```
javac MaximumVowelsInSubstring.java
java MaximumVowelsInSubstring
```

---

## Tips & Tricks

- Whenever a problem asks about **"every substring/subarray of a fixed length k,"** reach for a fixed-size sliding window instead of generating substrings one by one — update the running total by removing the character leaving on the left and adding the character entering on the right.
- **Seed `result` with the first window's count**, not `0` — this is the general-purpose correct pattern for fixed-window problems, since the first window is a valid candidate too and must be considered.
- Returning `1`/`0` from a helper (like `isVowel`) instead of `true`/`false` lets you write `window += isVowel(c)` and `window -= isVowel(c)` directly, skipping a separate `if` check — a small but handy simplification once the helper's contract is set up this way.
- This exact "remove-the-old-left, add-the-new-right, track-the-max" skeleton reappears in many fixed-size sliding-window problems (e.g. maximum/minimum sum of any `k`-length subarray) — recognizing the pattern once makes all of them fast to solve.

---

## Common Mistakes to Avoid

❌ Seeding `result = 0` and then only updating it inside the sliding loop — this silently drops the first window from consideration if it happens to be the best one.
❌ Rebuilding a substring (e.g. `s.substring(left, right + 1)`) and recounting its vowels from scratch on every slide — this turns an O(n) solution into O(n·k), defeating the purpose of the sliding window.
❌ Forgetting to update `window` for the character **leaving** the window — only adding the new character without removing the old one will make `window` grow without bound instead of staying a fixed-size count.
❌ Off-by-one when choosing the loop bounds for the first window (`0` to `k - 1`) versus the sliding loop (`k` to `s.length() - 1`) — mixing these up either double-counts or skips a character.

---

## Practice Problems

1. **LeetCode 643 — Maximum Average Subarray I**: the same fixed-size sliding-window skeleton, but tracking a running **sum** instead of a vowel count, then dividing by `k` at the end.
2. **LeetCode 2090 — K Radius Subarray Averages**: a fixed window of size `2k + 1` centered on each index, reusing the same remove-left/add-right sliding technique.
3. **LeetCode 1052 — Grumpy Bookstore Owner**: a fixed-size window used to find the best `k`-length segment to "fix," combined with a running total outside the window.

---

## Summary

- A **fixed-size sliding window** of length `k` scans every length-`k` substring of `s` in a single linear pass, without ever rebuilding a substring.
- Build the first window's vowel count directly, then **seed `result`** with that count before sliding.
- On each slide: subtract the vowel status of the character **leaving** on the left, add the vowel status of the character **entering** on the right, then update `result` with the new `window` value.
- Representing "is this a vowel?" as `1`/`0` (instead of `boolean`) lets the window count be updated with plain addition/subtraction.
- Runs in **O(n) time** and **O(1) space** — all five worked examples (`"abciiidef"`, `"aeiou"`, `"leetcode"`, `"rhythms"`, `"tryhard"`) confirm the implementation's output matches the expected answers (`3`, `2`, `2`, `0`, `1`).

