# LeetCode 58: Length of Last Word — Complete Guide

**Video Link:** https://www.youtube.com/watch?v=vabSXKCe0yI

## Files in this module

| File | Description | Run it |
|---|---|---|
| `LengthOfLastWord.java` | Complete solution (single backward scan) | `javac LengthOfLastWord.java && java LengthOfLastWord` |

This problem has a single, natural solution, so one self-contained file serves as both the combined demo and the standalone runnable program.

---

## Table of Contents

1. [Problem Statement](#problem-statement)
2. [Building Up the Approach](#building-up-the-approach)
3. [Final Algorithm](#final-algorithm)
4. [Worked Example](#worked-example)
5. [Java Implementation](#java-implementation)
6. [Complexity Analysis](#complexity-analysis)
7. [Tips for Interviews](#tips-for-interviews)
8. [Common Mistakes](#common-mistakes)
9. [Practice Problems](#practice-problems)
10. [Summary](#summary)

---

## Problem Statement

Given a string `s` consisting of words and spaces, return the length of the **last word** in the string.

A word is a maximal substring consisting of non-space characters only. `s` contains only English letters and spaces, and it is guaranteed to contain at least one word.

**Example 1**
```
Input:  s = "Hello World"
Output: 5   ("World")
```

**Example 2**
```
Input:  s = "   fly me   to   the moon  "
Output: 4   ("moon")
```

**Example 3**
```
Input:  s = "luffy is still joyboy"
Output: 6   ("joyboy")
```

Note that `s` may have leading, trailing, or multiple consecutive spaces between words.

---

## Building Up the Approach

A forward scan (left to right) works, but requires resetting a counter to zero every time a space is seen, and the very last word's count must survive to the end of the loop — meaning trailing spaces at the very end need special-case handling after the loop finishes.

```mermaid
flowchart TD
    A["Forward scan: count chars, reset counter on every space"] --> B["Must special-case what happens after the loop ends"]
    B --> C["Trailing spaces after last word complicate bookkeeping"]
    C --> D["Simpler idea: scan from the END instead"]
```

Scanning backward is simpler: walk in from the end, skip trailing spaces (they just haven't reached the last word yet), start counting as soon as real characters appear, and stop the moment a space is hit **after** counting has started — that space marks the boundary right before the last word.

---

## Final Algorithm

```mermaid
flowchart TD
    A["Start: result = 0, i = s.length() - 1"] --> B{"i >= 0?"}
    B -- No --> F["Return result"]
    B -- Yes --> C{"s.charAt(i) != ' '?"}
    C -- Yes --> D["result++"]
    C -- No --> E{"result > 0?"}
    E -- Yes --> G["Return result (last word complete)"]
    E -- No --> H["Still trailing whitespace - keep skipping"]
    D --> I["i--"]
    H --> I
    I --> B
```

Two cases when a space is encountered:
- `result == 0`: this space is trailing whitespace after the end of the string — ignore it and keep moving left.
- `result > 0`: we were in the middle of counting the last word, and this space marks where it begins — the word is complete, return immediately.

---

## Worked Example

`s = "   fly me   to   the moon  "` (trailing spaces included)

```mermaid
graph TD
    A["i starts at the last index (a trailing space)"] --> B["result=0, space seen, result==0 -> skip (still trailing whitespace)"]
    B --> C["Another trailing space -> still skip"]
    C --> D["'n' -> result=1"]
    D --> E["'o' -> result=2"]
    E --> F["'o' -> result=3"]
    F --> G["'m' -> result=4"]
    G --> H["space hit, result=4 > 0 -> return 4"]
```

Result: `4` (length of `"moon"`), matching the expected output even with 2 trailing spaces at the end of the input.

---

## Java Implementation

```java
private static int lengthOfLastWord(String s) {
    int result = 0;

    for (int i = s.length() - 1; i >= 0; i--) {
        if (s.charAt(i) != ' ') {
            result++;
        } else if (result > 0) {
            return result;
        }
    }

    return result;
}
```

**Expected output (from `LengthOfLastWord.java`):**
```
lengthOfLastWord("Hello World") = 5
lengthOfLastWord("   fly me   to   the moon  ") = 4
lengthOfLastWord("luffy is still joyboy") = 6
```

---

## Complexity Analysis

| Case | Time | Space |
|---|---|---|
| Best case (last word is short, near the end) | O(k) where k = last word length + trailing spaces | O(1) |
| Worst case (entire string is a single word, no spaces) | O(n) | O(1) |

Only one pass is ever made, and it stops as soon as the last word's length is known — there's no need to scan the rest of the string.

---

## Tips for Interviews

- Lead with the observation that scanning from the **end** avoids resetting a counter on every space, which a naive forward scan requires.
- Explicitly call out the two different meanings of hitting a space during the backward scan: "still trailing whitespace" (`result == 0`) vs "last word just ended" (`result > 0`). This distinction is the crux of the solution.
- Mention that the loop can `return` immediately once the last word is found — no need to continue to the front of the string, which is a nice early-exit optimization.
- Be ready to explain the worst case: if `s` is a single word with no spaces at all, the loop runs the full length of `s` before the loop naturally ends and returns `result`.

## Common Mistakes

- Returning as soon as *any* space is found while scanning backward, without checking `result > 0` first — this breaks on strings with trailing spaces (the first "space" encountered from the end might just be trailing whitespace, not a real word boundary).
- Forgetting the final `return result;` after the loop — needed for inputs with no trailing spaces at all (loop runs to `i == -1` without ever returning inside the loop).
- Attempting `s.trim().split(" ")` and taking the last element — this works but is less efficient (creates multiple intermediate strings/arrays) than the O(1)-space single pass shown here; still worth knowing as an alternative for quick coding-interview answers.
- Off-by-one with `s.length() - 1` as the starting index for the backward loop.

## Practice Problems

1. **LeetCode 58** — Length of Last Word (this problem).
2. **LeetCode 151** — Reverse Words in a String (similar word-boundary handling, more involved).
3. **LeetCode 557** — Reverse Words in a String III (word-boundary detection within a string).
4. **LeetCode 8** — String to Integer (atoi) (another single-pass string-scanning problem with multiple edge cases).

## Summary

- Scanning from the end avoids juggling a reset-on-space counter needed by a forward scan.
- Trailing spaces are naturally skipped because `result` stays `0` until real characters are found.
- The loop can return immediately the instant a space is hit after counting has started — no need to scan further.
- This is an O(n) worst-case, O(1) extra space, single-pass solution with an elegant two-case space-handling rule.
