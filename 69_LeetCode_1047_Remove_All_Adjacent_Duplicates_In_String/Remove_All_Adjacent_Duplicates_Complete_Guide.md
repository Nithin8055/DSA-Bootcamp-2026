# LeetCode 1047 – Remove All Adjacent Duplicates In String

**Video Link:** https://www.youtube.com/watch?v=YTAK21fl1EM
**Video Title:** LeetCode 1047: Remove All Adjacent Duplicates In String

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: StringBuilder as a Stack](#approach-1-stringbuilder-as-a-stack)
5. [Approach 2: Explicit Character Stack](#approach-2-explicit-character-stack)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Remove_All_Adjacent_Duplicates_Complete_Guide.md` – this guide
- `RemoveAllAdjacentDuplicates.java` – combined demo running both approaches
- `StringBuilderStack.java` – standalone solution using `StringBuilder` as the stack
- `CharacterStack.java` – standalone solution using an explicit `Deque<Character>`

```powershell
javac StringBuilderStack.java
java StringBuilderStack
```

---

## Introduction

Adjacent equal characters are removed repeatedly until no more can be removed. Removing a pair can make two new characters adjacent, so a single naive pass is not enough. Noticing that the **most recent** character is always the first to be removed leads to a simple one-pass stack solution.

---

## Problem Statement

Given a string `s`, repeatedly remove two **adjacent and equal** characters until none are left. Return the final string (the answer is unique).

| `s` | Result | Explanation |
|---|---|---|
| `abbaca` | `ca` | remove `bb` → `aaca`, remove `aa` → `ca` |
| `azxxzy` | `ay` | remove `xx` → `azzy`, remove `zz` → `ay` |
| `abccba` | `` (empty) | `cc`, then `bb`, then `aa` |

```mermaid
graph LR
    A["abbaca"] -- "remove bb" --> B["aaca"] -- "remove aa" --> C["ca"]
```

---

## Core Concepts

### Concept 1: Removals cascade
After removing a pair, the characters on both sides become neighbours and may form a new pair.

```mermaid
graph LR
    A["abccba"] -- "remove cc" --> B["abba"] -- "remove bb" --> C["aa"] -- "remove aa" --> D["empty"]
```

### Concept 2: When to keep a character
While scanning, a character cannot be judged immediately. For `abccba`, the first `a` is kept until the very end, when the last `a` finally meets it.

### Concept 3: LIFO pattern
In `abccba` the order of removal is `c`, then `b`, then `a`: the **most recently added** character is removed first, the oldest last. That is Last In, First Out, which is exactly a **stack**.

```mermaid
flowchart TD
    A["Stack: a b c"] --> B["next char c equals top c"]
    B --> C["pop c: stack a b"]
    C --> D["next char b equals top b"]
    D --> E["pop b: stack a"]
    E --> F["next char a equals top a"]
    F --> G["pop a: stack empty"]
```

### Concept 4: Decision per character

```mermaid
flowchart TD
    S["Read next character"] --> Q{"Stack not empty and top == character?"}
    Q -- Yes --> P["pop (remove the pair)"]
    Q -- No --> U["push (keep the character)"]
    P --> N["Next character"]
    U --> N
```

---

## Approach 1: StringBuilder as a Stack

A `StringBuilder` already behaves like a stack:

| Stack operation | `StringBuilder` equivalent |
|---|---|
| push | `append(ch)` |
| pop | `deleteCharAt(length - 1)` |
| peek | `charAt(length - 1)` |
| result | `toString()` |

Steps:
1. Create an empty `StringBuilder`.
2. For each character: if the builder is not empty and its last character equals the current one, delete the last character; otherwise append the current one.
3. Return `toString()`.

Using the builder directly avoids a final conversion step: the stack **is** the answer.

---

## Approach 2: Explicit Character Stack

Use a `Deque<Character>` (or `Stack<Character>`) with the same logic: `peek` the top, `pop` on a match, `push` otherwise. The drawback is that the stack must be drained into a temporary `StringBuilder` at the end to build the result string, which needs an extra loop and extra storage. Iterating with `descendingIterator()` yields the characters from bottom to top, i.e. in the original order.

---

## Worked Examples

### Example 1: `s = "abbaca"`

| Step | Char | Stack before | Action | Stack after |
|---|---|---|---|---|
| 1 | `a` | `` | push | `a` |
| 2 | `b` | `a` | top `a` ≠ `b`, push | `ab` |
| 3 | `b` | `ab` | top `b` = `b`, pop | `a` |
| 4 | `a` | `a` | top `a` = `a`, pop | `` |
| 5 | `c` | `` | push | `c` |
| 6 | `a` | `c` | top `c` ≠ `a`, push | `ca` |

Result: `ca` ✅

### Example 2: `s = "azxxzy"`

| Step | Char | Action | Stack after |
|---|---|---|---|
| 1 | `a` | push | `a` |
| 2 | `z` | push | `az` |
| 3 | `x` | push | `azx` |
| 4 | `x` | top `x`, pop | `az` |
| 5 | `z` | top `z`, pop | `a` |
| 6 | `y` | push | `ay` |

Result: `ay` ✅

### Example 3: `s = "abccba"`

| Step | Char | Action | Stack after |
|---|---|---|---|
| 1–3 | `a`, `b`, `c` | push | `abc` |
| 4 | `c` | match, pop | `ab` |
| 5 | `b` | match, pop | `a` |
| 6 | `a` | match, pop | `` |

Result: empty string ✅

### Example 4: runs of the same character

| `s` | Behaviour | Result |
|---|---|---|
| `aaa` | pair `aa` removed, last `a` pushed again | `a` |
| `aaaa` | two pairs removed | `` |

---

## Code

### Approach 1 – StringBuilder as a Stack

```java
public static String removeDuplicates(String s) {
    StringBuilder stack = new StringBuilder();
    for (int i = 0; i < s.length(); i++) {
        char current = s.charAt(i);
        int top = stack.length() - 1;
        if (top >= 0 && stack.charAt(top) == current) {
            stack.deleteCharAt(top);
        } else {
            stack.append(current);
        }
    }
    return stack.toString();
}
```

### Approach 2 – Explicit Character Stack

```java
public static String removeDuplicates(String s) {
    Deque<Character> stack = new ArrayDeque<>();
    for (int i = 0; i < s.length(); i++) {
        char current = s.charAt(i);
        if (!stack.isEmpty() && stack.peek() == current) {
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

Test cases in order: `abbaca`, `azxxzy`, `abccba`, `a`, `aaa`, `aaaa`, `""`.

```text
"abbaca" -> "ca"
"azxxzy" -> "ay"
"abccba" -> ""
"a" -> "a"
"aaa" -> "a"
"aaaa" -> ""
"" -> ""
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| `StringBuilder` as stack | `O(n)` | `O(n)` |
| Explicit character stack | `O(n)` | `O(n)` |

Each character is pushed at most once and popped at most once. In the worst case, when all characters are distinct, nothing is removed and the stack holds all `n` characters.

---

## Tips & Tricks

- When removals depend on the most recent item, think **stack**.
- A `StringBuilder` is a convenient stack for characters and avoids a final conversion.
- Write a few examples by hand and look at the order in which characters disappear to spot the LIFO pattern.
- The same template solves many "cancel neighbours" problems; only the match condition changes.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 844 – Backspace String Compare | stack simulation of typing |
| LeetCode 1544 – Make The String Great | stack, cancel letter and its opposite case |
| LeetCode 2390 – Removing Stars From a String | `*` pops the previous character |
| LeetCode 1209 – Remove All Adjacent Duplicates in String II | stack with counts |
| LeetCode 20 – Valid Parentheses | stack matching |

---

## Common Mistakes to Avoid

- **Peeking an empty stack** – check that the stack is not empty (`top >= 0`) before comparing.
- **Doing a single pass with `replace` or index jumping** – new pairs formed after a removal are missed.
- **Pushing the current character after a pop** – a matched pair disappears completely.
- **Reversing the result** when reading an explicit stack in the wrong direction.
- **Removing only the first pair** instead of repeating until nothing is left.

---

## Summary

- Repeated removal of adjacent equal characters follows a LIFO pattern.
- For each character: if it equals the top, pop; otherwise push.
- `StringBuilder` serves as the stack and is the answer at the end.
- Time `O(n)`, space `O(n)`.

