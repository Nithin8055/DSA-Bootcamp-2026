# LeetCode 844 – Backspace String Compare

**Video Link:** https://www.youtube.com/watch?v=439b3PZx9WA
**Video Title:** LeetCode_844_Backspace_String_Compare

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Stack](#approach-1-stack)
5. [Approach 2: Two Pointers From the End](#approach-2-two-pointers-from-the-end)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Backspace_String_Compare_Complete_Guide.md` – this guide
- `BackspaceStringCompare.java` – combined demo running both approaches
- `StackApproach.java` – standalone stack solution
- `TwoPointersFromEnd.java` – standalone `O(1)` space solution

```powershell
javac TwoPointersFromEnd.java
java TwoPointersFromEnd
```

---

## Introduction

Two strings are typed on a keyboard where `#` is the **backspace** key. The task is to decide whether both end up with the same text. The natural stack solution works, but the follow-up asks for `O(n)` time and **`O(1)` space**, which needs scanning from the back.

---

## Problem Statement

Given two strings `s` and `t`, return `true` if they are equal when both are typed into empty text editors. `#` means a backspace character. Backspacing on empty text keeps the text empty.

| `s` | `t` | Result | Explanation |
|---|---|---|---|
| `ab#c` | `ad#c` | `true` | both become `ac` |
| `ab##` | `c#d#` | `true` | both become empty |
| `a#c` | `b` | `false` | `c` vs `b` |
| `a##c` | `#a#c` | `true` | both become `c` |

```mermaid
graph LR
    subgraph "Typing ab#c"
    A["a"] --> B["b"] --> C["# erases b"] --> D["c"] --> E["Final: ac"]
    end
```

---

## Core Concepts

### Concept 1: What `#` does
- A normal character is added to the text.
- `#` removes the last character, if any. On empty text it does nothing.

### Concept 2: "Real" characters
Only characters that **survive** all backspaces matter. Comparing erased characters is pointless, so the goal is to find the real characters of both strings and compare only those.

### Concept 3: Why scanning from the back works
Going left to right, you cannot tell how many `#` will follow a character. Going **right to left**, every `#` is seen **before** the characters it erases, so a counter of "characters still to erase" is enough.

```mermaid
flowchart TD
    A["Scan from the end"] --> B{"Current char is #?"}
    B -- Yes --> C["skip++, move left"]
    B -- No --> D{"skip > 0?"}
    D -- Yes --> E["skip--, move left (char erased)"]
    D -- No --> F["Real character found"]
```

---

## Approach 1: Stack

1. Build a stack for each string: push normal characters; on `#` pop if the stack is not empty.
2. Compare both stacks with `equals`.

The empty check matters: `"##a"` must not pop from an empty stack.

```mermaid
flowchart TD
    S["For each char"] --> H{"char == #?"}
    H -- No --> P["push char"]
    H -- Yes --> E{"stack empty?"}
    E -- No --> O["pop"]
    E -- Yes --> N["do nothing"]
```

It is accepted, but it uses `O(n + m)` extra space, which the follow-up asks to avoid.

---

## Approach 2: Two Pointers From the End

Use pointers `i` (in `s`) and `j` (in `t`) starting at the last index, and counters `skipS` and `skipT`.

1. While either pointer is still inside its string:
   - Move `i` left until it rests on a real character of `s` (or leaves the string):
     - `s[i] == '#'` → `skipS++`, `i--`
     - else if `skipS > 0` → `skipS--`, `i--`
     - else stop.
   - Do the same for `j` in `t`.
2. Compare:
   - both in range → characters must match, otherwise return `false`.
   - only one in range → one string has an extra real character, return `false`.
   - neither in range → both are exhausted, continue.
3. `i--`, `j--` and repeat.
4. Return `true`.

```mermaid
flowchart TD
    L["while i >= 0 or j >= 0"] --> A["Find real char at i"]
    A --> B["Find real char at j"]
    B --> C{"Both i >= 0 and j >= 0?"}
    C -- Yes --> D{"s[i] == t[j]?"}
    D -- No --> F["return false"]
    D -- Yes --> N["i--, j--"]
    C -- No --> E{"Exactly one still >= 0?"}
    E -- Yes --> F
    E -- No --> N
    N --> L
```

### Why the final "one string left over" check is needed
A string can run out while the other still holds a real character. Without the `else if (i >= 0 || j >= 0)` check, those leftover characters would never be compared and the answer would wrongly be `true`.

---

## Worked Examples

### Example 1: `s = "ab#c"`, `t = "ad#c"`

| Step | `s` pointer | `t` pointer | Real chars | Match? |
|---|---|---|---|---|
| 1 | `c` (index 3) | `c` (index 3) | `c`, `c` | yes |
| 2 | `#` → skip 1, `b` erased → index 0 `a` | `#` → skip 1, `d` erased → index 0 `a` | `a`, `a` | yes |
| 3 | out of range | out of range | – | done |

Result: `true` ✅

### Example 2: `s = "a#c"`, `t = "b"`

Real characters: `c` (from `s`) and `b` (from `t`) → mismatch → `false` ✅

### Example 3: `s = "a##c"`, `t = "#a#c"`

| String | Scan from the end | Real characters |
|---|---|---|
| `a##c` | `c` real; `#`,`#` skip 2; `a` erased | `c` |
| `#a#c` | `c` real; `#` skip 1; `a` erased; `#` skip 1 (nothing left) | `c` |

Result: `true` ✅

### Example 4: leftover characters, `s = "abc"`, `t = "ab"`

`c` vs (out of range): `t` is exhausted but `s` still has a real character → `false` ✅

### Example 5: `s = ""`, `t = "a#"`

`t` erases its only character; both are empty → `true` ✅

---

## Code

### Approach 1 – Stack

```java
public static boolean backspaceCompare(String s, String t) {
    return build(s).equals(build(t));
}

private static Stack<Character> build(String text) {
    Stack<Character> stack = new Stack<>();
    for (char ch : text.toCharArray()) {
        if (ch == '#') {
            if (!stack.isEmpty()) {
                stack.pop();
            }
        } else {
            stack.push(ch);
        }
    }
    return stack;
}
```

### Approach 2 – Two Pointers From the End

```java
public static boolean backspaceCompare(String s, String t) {
    int i = s.length() - 1;
    int j = t.length() - 1;
    int skipS = 0;
    int skipT = 0;

    while (i >= 0 || j >= 0) {
        while (i >= 0) {
            if (s.charAt(i) == '#') {
                skipS++;
                i--;
            } else if (skipS > 0) {
                skipS--;
                i--;
            } else {
                break;
            }
        }

        while (j >= 0) {
            if (t.charAt(j) == '#') {
                skipT++;
                j--;
            } else if (skipT > 0) {
                skipT--;
                j--;
            } else {
                break;
            }
        }

        if (i >= 0 && j >= 0) {
            if (s.charAt(i) != t.charAt(j)) {
                return false;
            }
        } else if (i >= 0 || j >= 0) {
            return false;
        }

        i--;
        j--;
    }
    return true;
}
```

### Output of the demo

Test cases in order: `ab#c / ad#c`, `ab## / c#d#`, `a#c / b`, `a##c / #a#c`, `xywrrmp / xywrrmu#p`, `bxj##tw / bxo#j##tw`, `abc / ab`, `"" / a#`.

```text
true
true
false
true
true
true
false
true
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| Stack | `O(n + m)` | `O(n + m)` |
| Two pointers from the end | `O(n + m)` | `O(1)` |

The two pointer solution uses nested `while` loops, yet every character is visited only once, so the time stays linear.

---

## Tips & Tricks

- When the first idea is the stack, ask whether scanning from the opposite end removes the need for it.
- A skip counter replaces the stack's memory of "what was erased".
- Put the `i >= 0` check before every `charAt(i)` to avoid index errors when a string ends in `#` characters.
- When stuck for a couple of minutes, write small examples on paper and trace them by hand.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 1047 – Remove All Adjacent Duplicates In String | stack simulation |
| LeetCode 1544 – Make The String Great | stack simulation |
| LeetCode 2390 – Removing Stars From a String | `*` acts as backspace |
| LeetCode 392 – Is Subsequence | two pointers on two strings |
| LeetCode 917 – Reverse Only Letters | two pointers skipping characters |

---

## Common Mistakes to Avoid

- **Popping from an empty stack** – backspace on empty text must do nothing.
- **Forgetting to decrement the pointer** when skipping a `#` or an erased character.
- **Reading `charAt(i)` with `i < 0`** after the inner loop ends – check the index first.
- **Ignoring leftover characters** when one string is exhausted – for example `"abc"` vs `"ab"` would wrongly return `true`.
- **Comparing characters that will be erased** instead of only the real characters.

---

## Summary

- `#` erases the previous character; empty text stays empty.
- A stack solves it in `O(n + m)` time and space.
- Scanning from the back with two skip counters solves it in `O(n + m)` time and `O(1)` space.
- After the loops, a string that still has a real character while the other is exhausted means the strings differ.


