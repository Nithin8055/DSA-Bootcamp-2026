# LeetCode 1544 – Make The String Great

**Video Link:** https://www.youtube.com/watch?v=whZrSlAfe8c
**Video Title:** LeetCode 1544 | Make the String Great

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: StringBuilder Stack with ASCII Difference](#approach-1-stringbuilder-stack-with-ascii-difference)
5. [Approach 2: Explicit Stack with Case Comparison](#approach-2-explicit-stack-with-case-comparison)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Make_the_String_Great_Complete_Guide.md` – this guide
- `MakeTheStringGreat.java` – combined demo running both approaches
- `AsciiDifferenceStack.java` – standalone solution using `StringBuilder` and the ASCII difference of 32
- `CaseInsensitiveStack.java` – standalone solution using a `Deque` and `Character.toLowerCase`

```powershell
javac AsciiDifferenceStack.java
java AsciiDifferenceStack
```

---

## Introduction

A string is "bad" when two adjacent characters are the **same letter in different cases** (for example `eE` or `Bb`). Such pairs must be removed repeatedly until the string is "good". As in the previous stack problems, removing a pair can create a new adjacent pair, so the latest kept character must be compared first.

---

## Problem Statement

Given a string `s` of lower and upper case English letters, repeatedly remove two adjacent characters `s[i]` and `s[i + 1]` when they are the same letter with different cases. Return the final good string (the answer is unique; it can be empty).

| `s` | Result | Explanation |
|---|---|---|
| `leEeetcode` | `leetcode` | remove `eE`, then `Ee`, leaving `leetcode` |
| `abBAcC` | `` (empty) | remove `bB` → `aAcC`, remove `aA` → `cC`, remove `cC` |
| `s` | `s` | nothing to remove |

Not a bad pair:
- `cc` – same letter, **same** case.
- `ab` – different letters.

```mermaid
graph LR
    A["abBAcC"] -- "remove bB" --> B["aAcC"] -- "remove aA" --> C["cC"] -- "remove cC" --> D["empty"]
```

---

## Core Concepts

### Concept 1: Why looking one step ahead is not enough
When standing on a character, the next character alone does not tell the whole story. In `abBA`, after `bB` is removed the `a` and `A` become neighbours, and no simple "check `i + 1`" can see that coming.

### Concept 2: Use a stack
When a new letter arrives, compare it with the **top** of the stack (the latest kept character):
- If they form a bad pair → pop the top (both disappear).
- Otherwise → push the new letter.

```mermaid
flowchart TD
    S["Read next character"] --> Q{"Stack not empty and top forms a bad pair with it?"}
    Q -- Yes --> P["pop top (remove both)"]
    Q -- No --> U["push character"]
    P --> N["Next character"]
    U --> N
```

### Concept 3: Detecting "same letter, different case" with ASCII
Upper case and lower case versions of the same letter always differ by exactly **32** in ASCII:

| Letters | ASCII codes | Absolute difference |
|---|---|---|
| `a` / `A` | 97 / 65 | 32 |
| `m` / `M` | 109 / 77 | 32 |
| `z` / `Z` | 122 / 90 | 32 |

Two equal characters (same case) have a difference of 0, and different letters have a difference that is not 32. Because the input only contains letters, a difference of 32 means exactly the bad pair we look for.

```mermaid
flowchart LR
    A["top = 'b' (98)"] --> C["|98 - 66| = 32"]
    B["current = 'B' (66)"] --> C
    C --> D["bad pair: pop"]
```

---

## Approach 1: StringBuilder Stack with ASCII Difference

A `StringBuilder` can act as the stack:

| Stack operation | `StringBuilder` equivalent |
|---|---|
| peek | `charAt(length - 1)` |
| pop | `deleteCharAt(length - 1)` |
| push | `append(ch)` |

Steps:
1. Create an empty `StringBuilder`.
2. For each character `c`: if the builder is not empty and `|top - c| == 32`, delete the last character; otherwise append `c`.
3. Return `toString()`.

The builder length check comes first, so the top is never read from an empty builder. (The video peeks with a dummy value such as `1` on an empty stack; checking the length directly is cleaner and equivalent.)

---

## Approach 2: Explicit Stack with Case Comparison

Use a `Deque<Character>` as the stack and test the pair without numbers:

```text
a != b  &&  Character.toLowerCase(a) == Character.toLowerCase(b)
```

`a != b` guarantees the cases differ, and the lower-case comparison guarantees the same letter. At the end the stack is drained from bottom to top (`descendingIterator`) into a `StringBuilder` to keep the original order.

---

## Worked Examples

### Example 1: `s = "leEeetcode"`

| Step | Char | Stack before | Action | Stack after |
|---|---|---|---|---|
| 1 | `l` | `` | push | `l` |
| 2 | `e` | `l` | push | `le` |
| 3 | `E` | `le` | `e`/`E` differ by 32, pop | `l` |
| 4 | `e` | `l` | push | `le` |
| 5 | `e` | `le` | same case, push | `lee` |
| 6 | `t` | `lee` | push | `leet` |
| 7 | `c` | `leet` | push | `leetc` |
| 8 | `o` | `leetc` | push | `leetco` |
| 9 | `d` | `leetco` | push | `leetcod` |
| 10 | `e` | `leetcod` | push | `leetcode` |

Result: `leetcode` ✅

### Example 2: `s = "abBAcC"`

| Step | Char | Action | Stack after |
|---|---|---|---|
| 1 | `a` | push | `a` |
| 2 | `b` | push | `ab` |
| 3 | `B` | `b`/`B` bad pair, pop | `a` |
| 4 | `A` | `a`/`A` bad pair, pop | `` |
| 5 | `c` | push | `c` |
| 6 | `C` | `c`/`C` bad pair, pop | `` |

Result: empty string ✅

### Example 3: strings that stay unchanged

| `s` | Reason | Result |
|---|---|---|
| `s` | single character | `s` |
| `cc` | same letter, same case | `cc` |
| `abAB` | `b` and `A` are different letters, no adjacent bad pair | `abAB` |

---

## Code

### Approach 1 – StringBuilder Stack with ASCII Difference

```java
public static String makeGood(String s) {
    StringBuilder stack = new StringBuilder();
    for (int i = 0; i < s.length(); i++) {
        char current = s.charAt(i);
        if (stack.length() > 0
                && Math.abs(stack.charAt(stack.length() - 1) - current) == 32) {
            stack.deleteCharAt(stack.length() - 1);
        } else {
            stack.append(current);
        }
    }
    return stack.toString();
}
```

### Approach 2 – Explicit Stack with Case Comparison

```java
private static boolean isBadPair(char a, char b) {
    return a != b && Character.toLowerCase(a) == Character.toLowerCase(b);
}

public static String makeGood(String s) {
    Deque<Character> stack = new ArrayDeque<>();
    for (int i = 0; i < s.length(); i++) {
        char current = s.charAt(i);
        if (!stack.isEmpty() && isBadPair(stack.peek(), current)) {
            stack.pop();
        } else {
            stack.push(current);
        }
    }
    StringBuilder result = new StringBuilder();
    Iterator<Character> it = stack.descendingIterator();
    while (it.hasNext()) {
        result.append(it.next());
    }
    return result.toString();
}
```

### Output of the demo

Test cases in order: `leEeetcode`, `abBAcC`, `s`, `aA`, `Aa`, `abAB`, `cCbBaA`, `""`.

```text
"leEeetcode" -> "leetcode"
"abBAcC" -> ""
"s" -> "s"
"aA" -> ""
"Aa" -> ""
"abAB" -> "abAB"
"cCbBaA" -> ""
"" -> ""
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| `StringBuilder` stack, ASCII difference | `O(n)` | `O(n)` |
| `Deque` stack, case comparison | `O(n)` | `O(n)` |

Each character is pushed at most once and popped at most once. The `StringBuilder` doubles as the result, and since Java strings are immutable the final string has to be built anyway, so the extra stack storage is the output itself.

---

## Tips & Tricks

- "Remove neighbours, and new neighbours may form" almost always means a stack.
- `Math.abs(a - b) == 32` works only because the input is guaranteed to contain letters; with other symbols, use `Character.toLowerCase`.
- A `StringBuilder` is a convenient character stack and returns the answer directly.
- Check the stack is non-empty **before** peeking at its top.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 1047 – Remove All Adjacent Duplicates In String | stack, cancel equal neighbours |
| LeetCode 844 – Backspace String Compare | stack simulation of typing |
| LeetCode 71 – Simplify Path | stack of folder names |
| LeetCode 2390 – Removing Stars From a String | `*` pops the previous character |
| LeetCode 1209 – Remove All Adjacent Duplicates in String II | stack with counts |

---

## Common Mistakes to Avoid

- **Removing same-case pairs** such as `cc` – only different cases cancel.
- **Checking only `s[i + 1]`** – newly adjacent characters after a removal are missed.
- **Peeking an empty stack** – guard with a length or `isEmpty` check.
- **Comparing with a hard-coded wrong difference** – the case gap is exactly 32, not 26 or 31.
- **Reading the explicit stack top-to-bottom** when building the answer, which reverses the string.

---

## Summary

- A bad pair is the same letter in different cases; its ASCII codes differ by 32.
- Scan once with a stack: pop on a bad pair with the top, otherwise push.
- A `StringBuilder` works as the stack and holds the final answer.
- Time `O(n)`, space `O(n)`.

