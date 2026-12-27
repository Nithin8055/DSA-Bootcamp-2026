# LeetCode 20 – Valid Parentheses

**Video Link:** https://www.youtube.com/watch?v=FRT6vkVcj9c
**Video Title:** Valid Parentheses LeetCode Java in Hindi

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept: Stack (LIFO Matching)](#core-concept-stack-lifo-matching)
4. [Approach: Push Openers, Pop-and-Match Closers](#approach-push-openers-pop-and-match-closers)
5. [Worked Example](#worked-example)
6. [Code](#code)
7. [Complexity](#complexity)
8. [Tips & Tricks](#tips--tricks)
9. [Practice Problems](#practice-problems)
10. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
11. [Summary](#summary)

**Files in this module**
- `Valid_Parentheses_Complete_Guide.md` – this guide
- `ValidParentheses.java` – runnable solution with `main`
- `ValidParenthesesStack.java` – standalone Stack-based approach

---

## Introduction
**Valid Parentheses** is the canonical introductory problem for the **Stack** data structure. A string is only valid if every opening bracket is closed by the **same type** of bracket, and brackets close in the **correct (nested) order** — exactly the Last-In-First-Out (LIFO) behavior a stack provides naturally.

---

## Problem Statement
Given a string `s` containing just the characters `'('`, `')'`, `'{'`, `'}'`, `'['`, and `']'`, determine if the input string is **valid**.

A string is valid if:
1. Open brackets are closed by the **same type** of bracket.
2. Open brackets are closed in the **correct order**.
3. Every closing bracket has a corresponding **open** bracket of the same type.

| Input | Output | Why |
|---|---|---|
| `"()"` | true | matched pair |
| `"()[]{}"` | true | three independent matched pairs |
| `"(]"` | false | `(` closed by the wrong bracket type `]` |
| `"([)]"` | false | brackets close out of order — `)` tries to close `(` before `[` is closed |
| `"{[]}"` | true | properly nested: innermost `[]` closes first, then outer `{}` |

---

## Core Concept: Stack (LIFO Matching)
Every time we see an **opening** bracket, we don't know yet what will close it — so we temporarily "remember" it. Every time we see a **closing** bracket, it must match the **most recently remembered** unclosed opening bracket (the innermost, most recent one) — never an older one. This "most recent first" behavior is exactly what a **stack** gives us:

- **Push** an opening bracket when encountered.
- **Pop** and compare when a closing bracket is encountered.

```mermaid
graph TD
    A["push ("] --> B["push {"]
    B --> C["push ["]
    C --> D["see ] -> pop and match ["]
    D --> E["see } -> pop and match {"]
    E --> F["see ) -> pop and match ("]
    F --> G["stack empty -> valid"]
```

---

## Approach: Push Openers, Pop-and-Match Closers
1. Create an empty `Stack<Character> stack` and a map of closing→opening pairs: `) → (`, `} → {`, `] → [`.
2. Iterate over each character `c` in `s`:
   - If `c` is an **opening** bracket (`(`, `{`, `[`): push it onto the stack.
   - If `c` is a **closing** bracket (`)`, `}`, `]`):
     - If the stack is **empty**, there is nothing to match → return `false`.
     - Otherwise, **pop** the top of the stack and check it equals the corresponding opening bracket for `c`. If it doesn't match → return `false`.
3. After processing the whole string, the string is valid **only if the stack is empty** — any unclosed opening brackets left on the stack mean the string is invalid.

```mermaid
flowchart TD
    S["for each character c in s"] --> Q1{"c is an opening bracket?"}
    Q1 -- Yes --> P["stack.push(c)"]
    P --> N["next character"]
    Q1 -- No --> Q2{"stack is empty?"}
    Q2 -- Yes --> F["return false"]
    Q2 -- No --> M{"stack.pop() matches opener for c?"}
    M -- No --> F
    M -- Yes --> N
    N --> S
    N -- loop done --> E{"stack is empty?"}
    E -- Yes --> T["return true"]
    E -- No --> F
```

---

## Worked Example
`s = "{[]}"`

| i | c | Action | Stack (top → right) |
|---|---|---|---|
| 0 | `{` | opener → push | `{` |
| 1 | `[` | opener → push | `{ [` |
| 2 | `]` | closer → pop `[`, matches `]`'s opener `[` → ok | `{` |
| 3 | `}` | closer → pop `{`, matches `}`'s opener `{` → ok | *(empty)* |

Loop ends, stack is empty → **return true**.

`s = "([)]"`

| i | c | Action | Stack |
|---|---|---|---|
| 0 | `(` | opener → push | `(` |
| 1 | `[` | opener → push | `( [` |
| 2 | `)` | closer → pop `[`, but `[` != opener for `)` (`(`) → **mismatch → return false** |

`s = "(]"`

| i | c | Action | Stack |
|---|---|---|---|
| 0 | `(` | opener → push | `(` |
| 1 | `]` | closer → pop `(`, but `(` != opener for `]` (`[`) → **mismatch → return false** |

---

## Code

### Approach – Stack-Based Matching
```java
public static boolean isValid(String s) {
    Map<Character, Character> pairs = new HashMap<>();
    pairs.put(')', '(');
    pairs.put('}', '{');
    pairs.put(']', '[');

    Deque<Character> stack = new ArrayDeque<>();
    for (char c : s.toCharArray()) {
        if (pairs.containsValue(c)) {
            // c is an opening bracket
            stack.push(c);
        } else {
            // c is a closing bracket
            if (stack.isEmpty() || stack.pop() != pairs.get(c)) {
                return false;
            }
        }
    }
    return stack.isEmpty();
}
```

Run:
```bash
javac ValidParentheses.java
java ValidParentheses
```
Expected output:
```
true
true
false
false
true
```

---

## Complexity
Let `n` = length of the string `s`.

| | Stack-Based Approach |
|---|---|
| Time | **O(n)** — every character is pushed or popped at most once |
| Space | **O(n)** — worst case (all opening brackets, e.g. `"((((("`) pushes every character onto the stack |

---

## Tips & Tricks
- A `Deque<Character>` (via `ArrayDeque`) is the idiomatic, efficient choice for a stack in Java — prefer it over the legacy `Stack` class.
- Checking `stack.isEmpty()` **before** calling `stack.pop()` (or using short-circuit `||`) avoids an `EmptyStackException` / `NoSuchElementException` when a closing bracket appears with nothing open to match.
- An **odd-length** string can never be valid (every valid string must be in perfectly matched pairs) — this can be used as a quick early-exit optimization, though it's not strictly necessary since the algorithm handles it naturally.
- The final `stack.isEmpty()` check is essential — a string like `"((("` would otherwise pass the per-character checks without ever returning `false`, even though it has unclosed brackets.

---

## Practice Problems
- LeetCode 32 – Longest Valid Parentheses
- LeetCode 22 – Generate Parentheses
- LeetCode 1047 – Remove All Adjacent Duplicates In String
- LeetCode 921 – Minimum Add to Make Parentheses Valid

---

## Common Mistakes to Avoid
- Popping from the stack without first checking if it's empty, causing a runtime exception on inputs like `")"`.
- Forgetting the final check that the stack must be **empty** at the end — otherwise strings with leftover unmatched openers (e.g. `"((("`) wrongly return `true`.
- Mixing up the direction of the map (mapping opener→closer instead of closer→opener) and then comparing incorrectly.
- Assuming any even-length string with equal bracket counts is automatically valid — order matters too (e.g. `"([)]"` has balanced counts but invalid order).

---

## Summary
- Valid Parentheses is solved by treating opening brackets as items to **push** and closing brackets as a signal to **pop and match**.
- A stack's LIFO nature mirrors how nested brackets must close — innermost first.
- The string is valid only if every closing bracket matches the most recent unmatched opener **and** the stack ends up completely empty.
- Time: **O(n)**, Space: **O(n)**.

