# LeetCode 1208: Get Equal Substrings Within Budget — Complete Guide

**Video Link:** https://www.youtube.com/watch?v=cfVKHnkd7CI
**Video Title:** LeetCode 1208: Get Equal Substrings Within Budget Solution

---

## Table of Contents
1. [Problem Statement](#problem-statement)
2. [Core Concept: Variable-Size Sliding Window](#core-concept-variable-size-sliding-window)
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

You are given two strings `s` and `t` of the **same length**, and an integer `maxCost`. You want to change `s` into `t`. Changing the `i`-th character of `s` to the `i`-th character of `t` costs `|s[i] - t[i]|` (the absolute difference between their ASCII values).

Return the **maximum length** of a substring of `s` that can be changed into the corresponding substring of `t` with a total cost **less than or equal to** `maxCost`. If no substring can be changed at all, return `0`.

```
Example 1:
Input:  s = "abcd", t = "bcdf", maxCost = 3
Output: 3
Explanation: "abc" of s can change to "bcd" of t; cost = 1 + 1 + 1 = 3 <= maxCost.

Example 2:
Input:  s = "abcd", t = "cdef", maxCost = 3
Output: 1
Explanation: Each single character costs 2, so even one character is
affordable; but any two consecutive characters cost >= 4 > maxCost.

Example 3:
Input:  s = "abcd", t = "acde", maxCost = 0
Output: 1
Explanation: With a budget of 0, only positions where s[i] == t[i]
(here, s[0] = t[0] = 'a') can be included - any changed character costs
more than 0.
```

In plain words: find the **longest window** of aligned positions in `s` and `t` whose total character-change cost stays within the budget `maxCost`.

---

## Core Concept: Variable-Size Sliding Window

This is the same **grow-then-shrink** sliding-window pattern seen in *Minimum Size Subarray Sum* — but inverted: instead of looking for the **shortest** window meeting a lower-bound condition (sum `>= target`), this problem looks for the **longest** window meeting an upper-bound condition (cost `<= maxCost`).

Grow the window by moving `right` forward, adding the cost `|s[right] - t[right]|` to a running total (`window`). If that total ever exceeds `maxCost`, the window has become "too expensive" — shrink it from the left (removing `|s[left] - t[left]|` and advancing `left`) until it's affordable again. After every step (grow or shrink), the window represents the **longest valid window ending at the current `right`**, so its length is always a legitimate candidate for the answer.

```mermaid
flowchart TD
    A["window = 0; maxLen = 0; left = 0"] --> B{"More characters? (right < n)"}
    B -->|no| F["Return maxLen"]
    B -->|yes| C["window += |s[right]-t[right]| (grow)"]
    C --> D{"window > maxCost ?"}
    D -->|yes| E["window -= |s[left]-t[left]|; left++ (shrink)"]
    E --> D
    D -->|no| G["maxLen = max(maxLen, right - left + 1)"]
    G --> B
```

Because `|s[i] - t[i]|` is always **non-negative**, removing a character from the window can only ever **decrease** (or leave unchanged) the running cost — this guarantees that shrinking from the left is always moving in the right direction, and the window never has to be rebuilt from scratch.

---

## Algorithm Walkthrough

1. **Initialize:** `window = 0` (running cost of the current substring), `left = 0` (left edge of the window), `maxLen = 0` (best length found so far), `n = s.length()`.
2. **Grow:** loop `right` from `0` to `n - 1`, adding `Math.abs(s.charAt(right) - t.charAt(right))` to `window`.
3. **Shrink while over budget:** **while** `window > maxCost`:
   - Remove `Math.abs(s.charAt(left) - t.charAt(left))` from `window` and advance `left++`.
4. **Record:** after the window is affordable again (or was never over budget), update `maxLen = Math.max(maxLen, right - left + 1)` — the current window is the **longest affordable window ending at `right`**.
5. **Return `maxLen`** once the loop finishes.

```mermaid
flowchart TD
    S["n = s.length(); window=0; maxLen=0; left=0"] --> C{"right < n ?"}
    C -->|no| RET["return maxLen"]
    C -->|yes| ADD["window += abs(s[right]-t[right])"]
    ADD --> W{"window > maxCost ?"}
    W -->|yes| SUB["window -= abs(s[left]-t[left]); left++"]
    SUB --> W
    W -->|no| UPD["maxLen = max(maxLen, right-left+1)"]
    UPD --> INC["right++"]
    INC --> C
```

Notice the `maxLen` update happens **once per outer iteration**, after the shrink loop has finished (if it ran at all) — the window at that point is guaranteed affordable, so its current length is always safe to record.

---

## Worked Example

`s = "abcd"`, `t = "bcdf"`, `maxCost = 3` (`n = 4`)

Per-position costs: `|a-b|=1`, `|b-c|=1`, `|c-d|=1`, `|d-f|=2`.

Initialize `window = 0`, `left = 0`, `maxLen = 0`.

| right | add cost | window | window > 3 ? | action | maxLen |
|---|---|---|---|---|---|
| 0 | +1 | 1 | no | — | `max(0, 0-0+1)=1` |
| 1 | +1 | 2 | no | — | `max(1, 1-0+1)=2` |
| 2 | +1 | 3 | no | — | `max(2, 2-0+1)=3` |
| 3 | +2 | 5 | **yes** | shrink: `-1` (remove `s[0]`) → `window=4`, `left=1`; still `>3`: `-1` (remove `s[1]`) → `window=3`, `left=2`; stop | `max(3, 3-2+1)=3` |

Loop ends. **Final answer: `3`**, matching the substring `"abc" -> "bcd"` (cost `1+1+1=3`).

```mermaid
graph LR
    A["window grows: 1 -> 2 -> 3 (len 1,2,3)"] --> B["add cost 2 -> window=5 (over budget!)"]
    B --> C["shrink: remove s[0] -> window=4 (still over)"]
    C --> D["shrink: remove s[1] -> window=3 (affordable)"]
    D --> E["len = right(3)-left(2)+1 = 2; maxLen stays 3"]
    E --> F["Final answer: 3"]
```

---

## Complexity Analysis

| Aspect | Complexity | Explanation |
|---|---|---|
| Time | **O(n)** | `left` only ever moves forward and never resets; across the entire run, `left` and `right` together advance at most `2n` times total — the classic amortized sliding-window analysis, not O(n²) despite the nested `while` loop. |
| Space | **O(1)** | Only a handful of `int` variables (`window`, `maxLen`, `left`, `right`, `n`) are used — no extra arrays or data structures are allocated. |

---

## Edge Cases

- **`maxCost = 0`**: only positions where `s[i] == t[i]` can ever be part of a valid window (any mismatch immediately exceeds the budget), so the answer becomes "the longest run of already-matching characters" (here, just the single matching character at index 0: answer `1`).
- **Every single character is already too expensive** (`maxCost` smaller than the cheapest single-position cost): the shrink loop pushes `left` past `right` in the worst case, making the window length `right - left + 1` equal to `0` for that position — `maxLen` simply never updates past `0` for those positions, correctly contributing nothing to the answer.
- **The entire strings are already equal** (`s.equals(t)`): every per-position cost is `0`, so `window` never exceeds `maxCost` (even `maxCost = 0`), and the window grows to cover the whole string — answer equals `n`.
- **No shrinking ever needed** (budget large enough for the whole string): the `while` condition is simply never true, and `maxLen` ends up equal to `n`.

---

## Code

See `GetEqualSubstringsWithinBudget.java` in this module for the full, runnable solution (method `equalSubstring`), including all three worked examples above printed from `main`.

```
javac GetEqualSubstringsWithinBudget.java
java GetEqualSubstringsWithinBudget
```

---

## Tips & Tricks

- Whenever a problem asks for the **longest substring/subarray satisfying an upper-bound cost/sum/count condition**, think "variable-size sliding window": grow from the right, and whenever the condition is violated, shrink from the left until it's satisfied again — then record the current window's length as a candidate.
- This is the **mirror image** of the "shortest subarray with sum `>= target`" pattern: there, you shrink *while still valid* to find the shortest; here, you shrink *only while invalid* to find the longest. Recognizing which direction the condition points (lower bound vs. upper bound) tells you exactly when to update the answer (inside vs. after the shrink loop).
- `Math.abs(s.charAt(i) - t.charAt(i))` directly computes the ASCII-value distance between two characters without needing any lookup table or extra data structure.
- Updating `maxLen` **after** the shrink loop (not inside it) guarantees the window being measured is always currently affordable.

---

## Common Mistakes to Avoid

❌ Updating `maxLen` **before** checking whether the window is over budget — this can record an invalid (too-expensive) window's length as if it were a valid answer.
❌ Using `if (window > maxCost)` instead of `while (window > maxCost)` — a single excessively expensive character addition might require shrinking by more than one position to become affordable again.
❌ Forgetting that `|s[i] - t[i]|` requires `Math.abs(...)` — char subtraction in Java can be negative, and an un-absolute-valued "cost" could incorrectly reduce the running total instead of adding to it.
❌ Assuming `s` and `t` might have different lengths — the problem guarantees equal lengths, so no bounds-checking against two different lengths is needed inside the loop.

---

## Practice Problems

1. **LeetCode 209 — Minimum Size Subarray Sum**: the mirror-image variable-size window — shrink *while the condition holds* to find the shortest valid window, instead of shrinking *while it's violated* to find the longest.
2. **LeetCode 3 — Longest Substring Without Repeating Characters**: same "grow, then shrink while invalid" skeleton, but the condition is about a character-frequency set instead of a running numeric cost.
3. **LeetCode 1493 — Longest Subarray of 1's After Deleting One Element**: a variable-size window bounded by "at most one zero allowed," directly analogous to a budget of "at most 1."

---

## Summary

- A **variable-size sliding window** grows from the right (accumulating a running cost) and shrinks from the left whenever the cost exceeds `maxCost`, recording the window's length as a candidate answer right after every shrink (or non-shrink) step.
- The shrink step is only correct because per-position costs are **non-negative** — removing a character can only ever decrease the running cost.
- This is the mirror image of problems that look for the **shortest** window meeting a lower-bound condition — here the goal is the **longest** window meeting an upper-bound condition, so the answer is updated **after**, not during, the shrink loop.
- Runs in **O(n) amortized time** (both pointers move forward a total of at most `2n` steps) and **O(1) space**.
- All three worked examples (`maxCost=3` on `"abcd"->"bcdf"`, `maxCost=3` on `"abcd"->"cdef"`, `maxCost=0` on `"abcd"->"acde"`) confirm the implementation's output matches the expected answers (`3`, `1`, `1`).

