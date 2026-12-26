# LeetCode 1189: Maximum Number of Balloons — Complete Guide

**Video Link:** https://www.youtube.com/watch?v=fyST-_s97QU
**Video Title:** LeetCode 1189 Solution in Hindi | Maximum Number of Balloons | LeetCode Playlist

---

## Table of Contents
1. [Problem Statement](#problem-statement)
2. [Core Concept: The Scarcest Ingredient Decides](#core-concept-the-scarcest-ingredient-decides)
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

Given a string `text`, form as many copies of the word **"balloon"** as possible using its characters. Each character of `text` can be used **at most once**. Return the maximum number of copies.

```
Example 1:
Input:  text = "nlaebolko"
Output: 1

Example 2:
Input:  text = "loonbalxballpoon"
Output: 2

Example 3:
Input:  text = "leetcode"
Output: 0
```

---

## Core Concept: The Scarcest Ingredient Decides

The word `b a l l o o n` needs:

| Letter | b | a | l | o | n |
|---|---|---|---|---|---|
| Needed per balloon | 1 | 1 | **2** | **2** | 1 |

Letters are split into two groups:
- **Needed once** (`b`, `a`, `n`): their count is the number of balloons they allow.
- **Needed twice** (`l`, `o`): each balloon uses two, so they allow `count / 2` balloons (integer division).

The final answer is limited by the **minimum** of all these values — just like having many sockets but only one washing machine: the scarcest resource decides how much work gets done.

```mermaid
flowchart TD
    A["Count b, a, l, o, n in text"] --> B["Singles: b, a, n"]
    A --> C["Doubles: l/2, o/2"]
    B --> D["min of all five values"]
    C --> D
    D --> E["Answer"]
```

---

## Algorithm Walkthrough

1. Create `Map<Character, Integer> count`.
2. Loop over `text`; for each character that is one of `b, a, l, o, n`, increment its count with `getOrDefault(c, 0) + 1`. Other characters are ignored.
3. Compute:
   - `singles = min(count[b], count[a], count[n])`
   - `doubles = min(count[l] / 2, count[o] / 2)`
4. Return `min(singles, doubles)`.

Always read counts with `getOrDefault(c, 0)`: if a letter never appears, `get` would return `null` and fail, while a missing letter should mean `0` balloons.

---

## Worked Example

`text = "loonbalxballpoon"`

Counting only the letters of "balloon":

| letter | b | a | l | o | n |
|---|---|---|---|---|---|
| count | 2 | 2 | 4 | 4 | 2 |

- Singles: `min(b=2, a=2, n=2) = 2`
- Doubles: `min(l/2 = 2, o/2 = 2) = 2`
- Answer: `min(2, 2) =` **`2`**

For `text = "nlaebolko"`: `b=1, a=1, l=2, o=2, n=1` → singles `1`, doubles `min(1, 1) = 1` → **`1`**.

For `text = "leetcode"`: `b`, `a`, `n` are missing (`0`) → singles `0` → **`0`**.

```mermaid
graph LR
    A["b=2, a=2, n=2 -> 2"] --> D["min = 2"]
    B["l=4 -> 2"] --> D
    C["o=4 -> 2"] --> D
    D --> E["Answer: 2"]
```

---

## Complexity Analysis

| Aspect | Complexity | Explanation |
|---|---|---|
| Time | **O(n)** | One pass over `text` (`n` characters), plus a constant number of lookups. |
| Space | **O(1)** | The map stores at most 5 letters, regardless of input length. |

---

## Edge Cases

- **A required letter is missing** (`"leetcode"`): its count is `0`, so the answer is `0`.
- **Odd count of `l` or `o`**: integer division discards the leftover (e.g. `l = 3` allows only `1` balloon).
- **Extra unrelated letters** (`x`, `p`, `e`, …): ignored, they never affect the result.
- **Many singles but few doubles** (or vice versa): the smaller group decides the answer.

---

## Code

See `MaximumNumberOfBalloons.java` in this module (method `maxNumberOfBalloons`), with all three worked examples printed from `main`.

```
javac MaximumNumberOfBalloons.java
java MaximumNumberOfBalloons
```

---

## Tips & Tricks

- "How many copies of a pattern can I build?" → for each ingredient compute `available / needed`, then take the **minimum**.
- Only store letters you care about; it keeps the map tiny and the code simple.
- A fixed `int[26]` array indexed by `c - 'a'` works equally well and avoids `getOrDefault`.
- Test the case where a letter is absent — it must act as `0`, not crash.

---

## Common Mistakes to Avoid

❌ Forgetting that `l` and `o` are needed **twice** — using their raw counts overestimates the answer.
❌ Using `map.get(c)` for a letter that may be absent → `NullPointerException`; use `getOrDefault`.
❌ Adding the counts together instead of taking the **minimum**.
❌ Dividing `b`, `a` or `n` by 2 — only `l` and `o` appear twice in "balloon".

---

## Practice Problems

1. **LeetCode 383 — Ransom Note**: check whether letter counts suffice to build a word.
2. **LeetCode 1941 — Check if All Characters Have Equal Number of Occurrences**: frequency counting.
3. **LeetCode 2287 — Rearrange Characters to Make Target String**: the generalized version of this problem for any target word.

---

## Summary

- Count the letters of "balloon" in `text`.
- Letters needed once contribute their count; `l` and `o` contribute `count / 2`.
- The answer is the **minimum** of all five contributions.
- Runs in **O(n)** time and **O(1)** space.
- Worked examples give `1`, `2` and `0`.

