# LeetCode 946 – Validate Stack Sequences

**Video Link:** https://www.youtube.com/watch?v=iogZsPHPxNM
**Video Title:** LeetCode 946: Validate Stack Sequences

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Simulate with a Stack](#approach-1-simulate-with-a-stack)
5. [Approach 2: Array and Pointer Instead of a Stack](#approach-2-array-and-pointer-instead-of-a-stack)
6. [Approach 3: Reuse `pushed` as the Stack](#approach-3-reuse-pushed-as-the-stack)
7. [Worked Examples](#worked-examples)
8. [Code](#code)
9. [Complexity](#complexity)
10. [Tips & Tricks](#tips--tricks)
11. [Practice Problems](#practice-problems)
12. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
13. [Summary](#summary)

**Files in this module**
- `Validate_Stack_Sequences_Complete_Guide.md` – this guide
- `ValidateStackSequences.java` – combined demo running all three approaches
- `StackSimulation.java` – standalone solution with a `Stack`
- `ArrayAsStack.java` – standalone solution with an array and a pointer
- `InPlaceStack.java` – standalone `O(1)` space solution

```powershell
javac StackSimulation.java
java StackSimulation
```

---

## Introduction

Given the order in which values are pushed onto an empty stack and an order in which they are popped, decide whether the popped order could really have happened. The solution is a direct **simulation**: push values one by one, and pop whenever the top of the stack matches the value that is expected next.

---

## Problem Statement

You are given two integer arrays `pushed` and `popped`, each with **distinct** values. Return `true` if they could be the result of a sequence of push and pop operations on an initially empty stack; otherwise return `false`.

Constraints: both arrays have the same length, and `popped` is a permutation of `pushed`.

| `pushed` | `popped` | Result |
|---|---|---|
| `[1,2,3,4,5]` | `[4,5,3,2,1]` | `true` |
| `[1,2,3,4,5]` | `[4,3,5,1,2]` | `false` |

---

## Core Concepts

### Concept 1: Values are pushed in the given order
`pushed` fixes the order of pushes. We may pop at any moment in between, but we can never push out of order.

### Concept 2: Only the top can be popped
A value can be popped only when it is on top of the stack. If `popped` expects a value that is buried under another one, the sequence is impossible.

### Concept 3: Pop as soon as the top matches
Keep pushing until the top equals the next expected popped value. The moment it matches, pop it immediately (and keep popping while the next top also matches). Delaying a matching pop never helps, because later pushes would cover it.

```mermaid
flowchart TD
    A["push pushed[i]"] --> B{"stack not empty and top == popped[j]?"}
    B -- Yes --> C["pop and j++"]
    C --> B
    B -- No --> D["go to the next i"]
```

### Concept 4: Valid means the stack ends empty
Every value is pushed once. If every value was also popped at the right moment, the stack is empty at the end. A non-empty stack means some value could not be popped in the required order.

```mermaid
flowchart LR
    A["all pushes done"] --> B{"stack empty?"}
    B -- Yes --> C["return true"]
    B -- No --> D["return false"]
```

---

## Approach 1: Simulate with a Stack

1. Create an empty stack and a pointer `j = 0` into `popped`.
2. For each value in `pushed`: push it.
3. While the stack is not empty and `stack.peek() == popped[j]`: pop it and do `j++`.
4. Return `stack.isEmpty()`.

The `isEmpty` check before `peek` prevents reading from an empty stack.

---

## Approach 2: Array and Pointer Instead of a Stack

The stack object is not really needed. An `int[]` of the same length plus an index `k` that marks the top does the same job:

- push: `stack[++k] = value`
- peek: `stack[k]`
- pop: `k--`
- empty: `k == -1`

This avoids the overhead of boxing and the `Stack` class, but still uses `O(n)` extra space.

---

## Approach 3: Reuse `pushed` as the Stack

The values of `pushed` that have already been read are no longer needed, so that same array can serve as the stack.

At step `i`, the stack holds at most `i` values before the push, so the top index `k` satisfies `k <= i` after pushing. Writing `pushed[++k] = pushed[i]` therefore only overwrites positions that were already read. No extra array is needed: `O(1)` extra space.

```mermaid
graph LR
    A["pushed array"] --> B["indices 0..k: stack"]
    A --> C["indices k+1..i: already read, free"]
    A --> D["indices i+1..end: not read yet"]
```

Note: this approach **modifies** the input array.

---

## Worked Examples

### Example 1: `pushed = [1,2,3,4,5]`, `popped = [4,5,3,2,1]`

| Step | Action | Stack (bottom → top) | Next expected | Result |
|---|---|---|---|---|
| 1 | push 1 | 1 | 4 | `1 != 4` |
| 2 | push 2 | 1 2 | 4 | `2 != 4` |
| 3 | push 3 | 1 2 3 | 4 | `3 != 4` |
| 4 | push 4 | 1 2 3 4 | 4 | `4 == 4` → pop 4, `j = 1` |
| 5 | check | 1 2 3 | 5 | `3 != 5` |
| 6 | push 5 | 1 2 3 5 | 5 | `5 == 5` → pop 5, `j = 2` |
| 7 | check | 1 2 3 | 3 | pop 3, `j = 3` |
| 8 | check | 1 2 | 2 | pop 2, `j = 4` |
| 9 | check | 1 | 1 | pop 1, `j = 5` |

The stack is empty → **`true`** ✅

```mermaid
sequenceDiagram
    participant P as pushed
    participant S as stack
    participant O as popped
    P->>S: push 1, 2, 3, 4
    S->>O: pop 4
    P->>S: push 5
    S->>O: pop 5
    S->>O: pop 3
    S->>O: pop 2
    S->>O: pop 1
    Note over S: empty, so true
```

### Example 2: `pushed = [1,2,3,4,5]`, `popped = [4,3,5,1,2]`

| Step | Action | Stack (bottom → top) | Next expected | Result |
|---|---|---|---|---|
| 1–4 | push 1, 2, 3, 4 | 1 2 3 4 | 4 | pop 4, `j = 1` |
| 5 | check | 1 2 3 | 3 | pop 3, `j = 2` |
| 6 | check | 1 2 | 5 | `2 != 5` |
| 7 | push 5 | 1 2 5 | 5 | pop 5, `j = 3` |
| 8 | check | 1 2 | 1 | `2 != 1`, nothing left to push |

The stack still holds `[1, 2]` → **`false`** ✅

Reason: after `5` is popped, the next required value is `1`, but `2` sits on top of it. `1` can never be popped before `2`.

### Example 3: edge cases
- `pushed = [1]`, `popped = [1]` → push 1, it matches, pop → empty → `true`.
- `pushed = [1,2,3]`, `popped = [3,1,2]` → push 1, 2, 3; pop 3; top is `2` but `1` is expected → `false`.
- `pushed = [2,1,0]`, `popped = [1,2,0]` → push 2, push 1, pop 1; pop 2; push 0, pop 0 → `true`.

---

## Code

### Approach 1 – Stack

```java
public static boolean validateStackSequences(int[] pushed, int[] popped) {
    Stack<Integer> stack = new Stack<>();
    int j = 0; // next value expected in popped
    for (int i = 0; i < pushed.length; i++) {
        stack.push(pushed[i]);
        while (!stack.isEmpty() && stack.peek() == popped[j]) {
            stack.pop();
            j++;
        }
    }
    return stack.isEmpty();
}
```

### Approach 2 – Array and pointer

```java
public static boolean validateStackSequences(int[] pushed, int[] popped) {
    int[] stack = new int[pushed.length];
    int k = -1; // index of the top; -1 means empty
    int j = 0;
    for (int i = 0; i < pushed.length; i++) {
        stack[++k] = pushed[i];                 // push
        while (k >= 0 && stack[k] == popped[j]) {
            k--;                                // pop
            j++;
        }
    }
    return k == -1;
}
```

### Approach 3 – Reuse `pushed`

```java
public static boolean validateStackSequences(int[] pushed, int[] popped) {
    int k = -1;
    int j = 0;
    for (int i = 0; i < pushed.length; i++) {
        pushed[++k] = pushed[i];                // k <= i, so unread values are safe
        while (k >= 0 && pushed[k] == popped[j]) {
            k--;
            j++;
        }
    }
    return k == -1;
}
```

### Output of the demo

```text
[1, 2, 3, 4, 5] / [4, 5, 3, 2, 1] -> true (approaches agree: true)
[1, 2, 3, 4, 5] / [4, 3, 5, 1, 2] -> false (approaches agree: true)
[1] / [1] -> true (approaches agree: true)
[1, 2, 3] / [3, 1, 2] -> false (approaches agree: true)
[2, 1, 0] / [1, 2, 0] -> true (approaches agree: true)
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| Stack | `O(n)` | `O(n)` |
| Array and pointer | `O(n)` | `O(n)` |
| Reuse `pushed` | `O(n)` | `O(1)` |

- Each value is pushed once and popped at most once, so the loops do `O(n)` work in total, although the `while` is nested inside the `for`.
- The in-place version needs only the integers `i`, `j` and `k`.

---

## Tips & Tricks

- "Is this pop order possible?" → simulate the stack; no need to enumerate orders.
- Pop greedily: whenever the top equals `popped[j]`, pop at once.
- Check the stack is non-empty before reading the top.
- Replace a stack by an array and a pointer when you only need push, pop and peek.
- If the input array is not needed afterwards, it can double as the stack (`O(1)` space). Clone it first if the caller still needs it.
- Distinct values are what make the greedy pop safe; with duplicates the same idea would need more care.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 1047 – Remove All Adjacent Duplicates In String | stack simulation |
| LeetCode 844 – Backspace String Compare | stack or two pointers |
| LeetCode 2390 – Removing Stars From a String | stack simulation |
| LeetCode 71 – Simplify Path | stack of path parts |
| LeetCode 232 – Implement Queue using Stacks | two stacks |
| LeetCode 2434 – Using a Robot to Print the Lexicographically Smallest String | greedy stack |

---

## Common Mistakes to Avoid

- **Calling `peek()` on an empty stack** – always test `!stack.isEmpty()` (or `k >= 0`) first.
- **Popping only once** – use a `while`, not an `if`; several pops may follow one push.
- **Forgetting `j++`** – the expected value must advance after each pop.
- **Comparing `Integer` objects with `==`** – `stack.peek() == popped[j]` is fine because `popped[j]` is a primitive `int` and unboxing happens; comparing two `Integer` objects should use `equals`.
- **Returning `true` without checking the stack** – the answer depends on the stack being empty at the end.
- **Using the in-place version when `pushed` must stay unchanged** – it overwrites the array.

---

## Summary

- Push values in the given order; after each push, pop while the top matches the next expected popped value.
- The sequence is valid exactly when the stack is empty at the end.
- The stack can be replaced by an array and a pointer, and even by the `pushed` array itself.
- Time `O(n)`; space `O(n)` with a stack or array, `O(1)` in place.

