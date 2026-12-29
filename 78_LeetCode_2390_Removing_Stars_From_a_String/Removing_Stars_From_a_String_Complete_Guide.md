# LeetCode 2390 – Removing Stars From a String

**Video Link:** https://www.youtube.com/watch?v=xXFl9Y9NdUs
**Video Title:** LeetCode 2390: Removing Stars From a String

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: StringBuilder as a Stack](#approach-1-stringbuilder-as-a-stack)
5. [Approach 2: Character Array with Two Pointers](#approach-2-character-array-with-two-pointers)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Removing_Stars_From_a_String_Complete_Guide.md` – this guide
- `RemovingStars.java` – combined demo running both approaches
- `StringBuilderStack.java` – standalone `StringBuilder` (stack) solution
- `CharArrayPointers.java` – standalone char array + write pointer solution

```powershell
javac CharArrayPointers.java
java CharArrayPointers
```

---

## Introduction

Every `*` in the string deletes itself and the closest normal character to its left. Rather than modifying the string repeatedly, scan once from left to right and keep the characters that survive. Because the next star is unknown until it arrives, the survivors behave like a **stack**: push normal characters, pop on a star. Two ways to build that stack are shown: a `StringBuilder` and a plain `char[]` with a write pointer.

---

## Problem Statement

A string `s` contains lowercase letters and stars `*`. In one operation you:
1. Choose a star in `s`.
2. Remove the **closest non-star character to its left**, together with the star itself.

Return the string after **all** stars have been removed. The input guarantees that every star has a non-star character to its left.

| `s` | Result |
|---|---|
| `"leet**cod*e"` | `"lecoe"` |
| `"erase*****"` | `""` |

```mermaid
flowchart LR
    A["leet**cod*e"] -- "star 1 removes t" --> B["lee*cod*e"]
    B -- "star 2 removes e" --> C["lecod*e"]
    C -- "star 3 removes d" --> D["lecoe"]
```

---

## Core Concepts

### Concept 1: A star only affects what came before it
A star removes the **nearest** surviving normal character on its **left**. Nothing to the right matters.

### Concept 2: We cannot decide early
While scanning, the next character might be another star that removes a character we just kept. So kept characters must stay **removable**, and the one removed is always the **most recent** one: last in, first out.

### Concept 3: That is a stack
| Input character | Stack action |
|---|---|
| normal letter | push |
| `*` | pop |

```mermaid
flowchart TD
    S["read next character c"] --> Q{"c is '*'?"}
    Q -- Yes --> P["pop the top"]
    Q -- No --> U["push c"]
    P --> N["next character"]
    U --> N
```

### Concept 4: `StringBuilder` can act as a stack
`StringBuilder` is mutable and supports the needed operations:

| Stack operation | `StringBuilder` call |
|---|---|
| push `c` | `append(c)` |
| pop | `deleteCharAt(length() - 1)` |

### Concept 5: A char array with a pointer can act as one too
Keep a `char[]` of the same length as `s` and a write pointer `i` (the next free slot):

| Stack operation | Array version |
|---|---|
| push `c` | `chars[i] = c; i++` |
| pop | `i--` |

Popping just moves the pointer back; the old character is overwritten later or ignored. At the end the answer is the first `i` characters.

```mermaid
flowchart LR
    A["chars: l e e t _ _ _"] -- "star: i-- (4 to 3)" --> B["valid part: l e e"]
    B -- "star: i-- (3 to 2)" --> C["valid part: l e"]
    C -- "c arrives: chars[2] = c" --> D["valid part: l e c"]
```

---

## Approach 1: StringBuilder as a Stack

1. Create an empty `StringBuilder`.
2. For each character `c` of `s`:
   - If `c == '*'`, call `deleteCharAt(length() - 1)`.
   - Otherwise `append(c)`.
3. Return `toString()`.

Typical drawback: when the string is mostly letters followed by many stars (for example `"aaaa****"`), the builder first grows to hold all the letters and then deletes them one by one. The repeated deletions also carry a small overhead.

---

## Approach 2: Character Array with Two Pointers

1. Create `char[] chars` of size `s.length()` and write pointer `i = 0`.
2. For each index `j` of `s` (the main pointer):
   - If `s.charAt(j) == '*'`, do `i--`.
   - Otherwise `chars[i] = s.charAt(j)` and `i++`.
3. Return `new String(chars, 0, i)`.

No deletion is ever performed, so it is slightly faster in practice. Only the first `i` slots are meaningful; the rest may hold stale characters, which is why the result is built from `0` to `i` only.

---

## Worked Examples

### Example 1: `s = "leet**cod*e"` (array approach)

| `j` | Char | Action | `i` after | Valid part (`chars[0..i)`) |
|---|---|---|---|---|
| 0 | `l` | write, `i++` | 1 | `l` |
| 1 | `e` | write, `i++` | 2 | `le` |
| 2 | `e` | write, `i++` | 3 | `lee` |
| 3 | `t` | write, `i++` | 4 | `leet` |
| 4 | `*` | `i--` | 3 | `lee` |
| 5 | `*` | `i--` | 2 | `le` |
| 6 | `c` | write at 2, `i++` | 3 | `lec` |
| 7 | `o` | write, `i++` | 4 | `leco` |
| 8 | `d` | write, `i++` | 5 | `lecod` |
| 9 | `*` | `i--` | 4 | `leco` |
| 10 | `e` | write at 4, `i++` | 5 | `lecoe` |

Result: `"lecoe"` ✅ (the same steps with a `StringBuilder` push and pop give the same string).

```mermaid
sequenceDiagram
    participant S as input
    participant K as kept characters
    S->>K: l, e, e, t pushed
    S->>K: * pops t
    S->>K: * pops e
    S->>K: c, o, d pushed
    S->>K: * pops d
    S->>K: e pushed
    Note over K: lecoe
```

### Example 2: `s = "erase*****"`

Five letters `e r a s e` are kept, then five stars pop them all one by one. The result is the empty string `""` ✅. With the `StringBuilder`, the builder grows to size 5 before the stars delete everything.

### Example 3: other cases
- `"abc"` has no stars → `"abc"`.
- `"a*b*c*"` → each star cancels the letter before it → `""`.
- `"ab**c"` → two stars remove `b` and `a` → `"c"`.

---

## Code

### Approach 1 – StringBuilder as a Stack

```java
public static String removeStars(String s) {
    StringBuilder stack = new StringBuilder();
    for (int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);
        if (c == '*') {
            stack.deleteCharAt(stack.length() - 1);
        } else {
            stack.append(c);
        }
    }
    return stack.toString();
}
```

### Approach 2 – Character Array with Two Pointers

```java
public static String removeStars(String s) {
    char[] chars = new char[s.length()];
    int i = 0; // next free slot (write pointer)

    for (int j = 0; j < s.length(); j++) {
        char c = s.charAt(j);
        if (c == '*') {
            i--;
        } else {
            chars[i] = c;
            i++;
        }
    }
    return new String(chars, 0, i);
}
```

### Output of the demo

Test inputs in order: `"leet**cod*e"`, `"erase*****"`, `"abc"`, `"a*b*c*"`, `"ab**c"`.

```text
"leet**cod*e" -> "lecoe" (approaches agree: true)
"erase*****" -> "" (approaches agree: true)
"abc" -> "abc" (approaches agree: true)
"a*b*c*" -> "" (approaches agree: true)
"ab**c" -> "c" (approaches agree: true)
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| `StringBuilder` stack | `O(n)` | `O(n)` |
| Char array + pointers | `O(n)` | `O(n)` |

Both make a single pass. Deleting the last character of a `StringBuilder` is `O(1)`. The space is `O(n)` in both: the builder can grow to `n` characters before the stars remove them (for example `"aaaa****"`), and the array has `n` slots. The array version avoids the delete operations, which makes it a little faster in practice even though the big-O is the same.

---

## Tips & Tricks

- "Remove the closest previous element" or "cancel with the most recent one" → **stack**.
- When the future is unknown, store survivors and undo the latest one.
- `StringBuilder` doubles as a character stack; `deleteCharAt(length() - 1)` is the pop.
- A write pointer that only moves back is a stack without deletions.
- Build the result from `chars[0..i)`, not the whole array.
- The same idea solves other "cancel adjacent" string problems.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 844 – Backspace String Compare | stack or two pointers, `#` as backspace |
| LeetCode 1047 – Remove All Adjacent Duplicates In String | stack of characters |
| LeetCode 1544 – Make The String Great | stack, cancel opposite-case pairs |
| LeetCode 20 – Valid Parentheses | stack of brackets |
| LeetCode 71 – Simplify Path | stack of path parts |
| LeetCode 1209 – Remove All Adjacent Duplicates in String II | stack with counts |

---

## Common Mistakes to Avoid

- **Removing the first or a random character** – it must be the most recent surviving one.
- **Returning the whole `chars` array** – only the first `i` slots are valid.
- **Moving `i` back before checking it is positive** – the problem guarantees a left character exists, so `i > 0` on every star, but unguarded code would break on other inputs.
- **Creating a new string on every star** – this makes the solution `O(n^2)`.
- **Using `s.length()` for the answer size** – the answer length is `i`.
- **Forgetting `length() - 1`** when deleting from the `StringBuilder`.

---

## Summary

- Each star removes itself and the nearest surviving letter to its left.
- Survivors form a stack: push letters, pop on a star.
- Implement the stack with a `StringBuilder` (`append` and `deleteCharAt`) or with a `char[]` and a write pointer (`i++` and `i--`).
- Both run in `O(n)` time and `O(n)` space; the array version skips deletions and is a bit faster.

