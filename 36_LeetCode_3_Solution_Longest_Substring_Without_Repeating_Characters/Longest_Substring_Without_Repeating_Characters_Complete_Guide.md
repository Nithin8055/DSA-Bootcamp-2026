# LeetCode 3 – Longest Substring Without Repeating Characters

**Video Link:** https://www.youtube.com/watch?v=BKy7H8rEmco
**Video Title:** LeetCode 3 Solution in Hindi | Longest Substring Without Repeating Characters | LeetCode Playlist

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept](#core-concept)
4. [Algorithm](#algorithm)
5. [Worked Example](#worked-example)
6. [Code](#code)
7. [Building the Solution Step by Step](#building-the-solution-step-by-step)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Longest_Substring_Without_Repeating_Characters_Complete_Guide.md` – this guide
- `LongestSubstringWithoutRepeating.java` – runnable solution with `main`

---

## Introduction
A classic medium-level problem that combines a **sliding window** with a **HashMap of last-seen indices**. The map lets the left pointer jump straight past a duplicate instead of shrinking one step at a time.

---

## Problem Statement
Given a string `s`, return the **length of the longest substring in which all characters are unique**.

| Input | Output | Longest unique substring |
|---|---|---|
| `"abcabcbb"` | 3 | `"abc"` |
| `"bbbbb"` | 1 | `"b"` |
| `"pwwkew"` | 3 | `"wke"` |
| `"abcadabb"` | 4 | `"bcad"` |

(`"pwke"` is a subsequence, not a substring.)

---

## Core Concept
Walk the string with a `right` pointer. Keep:
- `left` – start of the current all-unique window.
- `lastSeen` – map from character to the **last index** where it appeared.

When `arr[right]` was already seen **inside the current window** (`lastSeen index >= left`), the window must restart just after that earlier occurrence:

```java
left = lastSeen[arr[right]] + 1;
```

```mermaid
graph LR
    A["a b c a ..."] --> B["right hits second 'a'"]
    B --> C["old 'a' at index 0"]
    C --> D["left = 0 + 1 = 1"]
```

The window length after each step is `right - left + 1`; the answer is the maximum.

---

## Algorithm

```mermaid
flowchart TD
    S["left = 0, result = 0, map = empty"] --> L{"right < n?"}
    L -- No --> R["return result"]
    L -- Yes --> A{"char seen at idx >= left?"}
    A -- Yes --> B["left = idx + 1"]
    A -- No --> C["keep left"]
    B --> D["map[char] = right"]
    C --> D
    D --> E["result = max(result, right - left + 1)"]
    E --> F["right++"]
    F --> L
```

---

## Worked Example
`s = "abcabcbb"`

| right | char | seen idx | left | window | length | result |
|---|---|---|---|---|---|---|
| 0 | a | – | 0 | a | 1 | 1 |
| 1 | b | – | 0 | ab | 2 | 2 |
| 2 | c | – | 0 | abc | 3 | 3 |
| 3 | a | 0 | 1 | bca | 3 | 3 |
| 4 | b | 1 | 2 | cab | 3 | 3 |
| 5 | c | 2 | 3 | abc | 3 | 3 |
| 6 | b | 4 | 5 | cb | 2 | 3 |
| 7 | b | 6 | 7 | b | 1 | 3 |

Answer: **3**.

The `idx >= left` check matters for `"abba"`:

| right | char | seen idx | left | length | result |
|---|---|---|---|---|---|
| 0 | a | – | 0 | 1 | 1 |
| 1 | b | – | 0 | 2 | 2 |
| 2 | b | 1 | 2 | 1 | 2 |
| 3 | a | 0 (< left 2, ignore) | 2 | 2 | 2 |

Without the check, `left` would move back to 1 and give a wrong answer of 3.

---

## Code

```java
public static int lengthOfLongestSubstring(String s) {
    Map<Character, Integer> lastSeen = new HashMap<>();
    char[] arr = s.toCharArray();
    int result = 0, left = 0;
    for (int right = 0; right < arr.length; right++) {
        Integer idx = lastSeen.get(arr[right]);
        if (idx != null && idx >= left) {
            left = idx + 1;
        }
        lastSeen.put(arr[right], right);
        result = Math.max(result, right - left + 1);
    }
    return result;
}
```

Run:
```bash
javac LongestSubstringWithoutRepeating.java
java LongestSubstringWithoutRepeating
```
Expected output:
```
3
1
3
4
2
0
```

---

## Building the Solution Step by Step
The video develops the code through failing cases:

1. **First attempt** – on a duplicate, update `result` and move `left`. Passes samples but fails single-character input, because `result` was only updated on a duplicate.
2. **Fix 1** – update `result = max(result, right - left + 1)` on **every** iteration, not just on duplicates (so `right` must be declared outside the loop or the update done inside it).
3. **Failing case `"abba"`** – expected 2, got 3: an old index of `a` lies **before** `left`, so it must be ignored.
4. **Fix 2** – only react to a duplicate when `idx >= left`.

---

## Complexity
| | Complexity |
|---|---|
| Time | **O(n)** – `right` moves once; `left` only jumps forward |
| Space | **O(min(n, charset))** – the map holds at most one entry per distinct character (bounded by n) |

---

## Tips & Tricks
- Storing the **last index** (not a count) lets `left` jump directly instead of shrinking one step at a time.
- For ASCII input, an `int[128]` (or `int[256]`) array initialised to `-1` replaces the HashMap and is faster.
- Alternative: a `HashSet` with a `while` loop that removes `s[left++]` until the duplicate is gone.

---

## Practice Problems
- LeetCode 159 – Longest Substring with At Most Two Distinct Characters
- LeetCode 340 – Longest Substring with At Most K Distinct Characters
- LeetCode 1695 – Maximum Erasure Value
- LeetCode 904 – Fruit Into Baskets

---

## Common Mistakes to Avoid
- Moving `left` backwards when the stored index is outside the window (the `"abba"` bug).
- Updating the result only when a duplicate is found – misses the final window and single-character inputs.
- Using `left = idx` instead of `idx + 1`.
- Forgetting to update the map with the current index after handling a duplicate.
- Mixing up substring (contiguous) with subsequence.

---

## Summary
- Sliding window plus a last-seen-index map.
- On a duplicate inside the window, set `left = idx + 1`.
- Always record `result = max(result, right - left + 1)`.
- Time O(n), space O(min(n, charset)).

