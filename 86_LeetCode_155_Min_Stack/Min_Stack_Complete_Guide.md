# LeetCode 155 – Min Stack

**Video Link:** https://www.youtube.com/watch?v=yEbnMaBYB5w
**Video Title:** LeetCode 155: Min Stack

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Min Stack with an Entry per Push](#approach-1-min-stack-with-an-entry-per-push)
5. [Approach 2: Compact Min Stack](#approach-2-compact-min-stack)
6. [Approach 3: Min Stack with Counts](#approach-3-min-stack-with-counts)
7. [Worked Examples](#worked-examples)
8. [Code](#code)
9. [Complexity](#complexity)
10. [Tips & Tricks](#tips--tricks)
11. [Practice Problems](#practice-problems)
12. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
13. [Summary](#summary)

**Files in this module**
- `Min_Stack_Complete_Guide.md` – this guide
- `MinStackAll.java` – combined demo running all three designs
- `MinStackEveryPush.java` – standalone design with an entry per push
- `MinStackCompact.java` – standalone design that stores only new minimums
- `MinStackWithCounts.java` – standalone design with `(value, count)` entries

```powershell
javac MinStackEveryPush.java
java MinStackEveryPush
```

---

## Introduction

Design a stack that supports `push`, `pop`, `top` and also returns the **minimum** element, with every operation in **constant time**. The key idea is a second stack that remembers the minimum at every depth of the main stack.

---

## Problem Statement

Implement the `MinStack` class:

- `MinStack()` – creates an empty stack.
- `void push(int val)` – pushes `val`.
- `void pop()` – removes the top element.
- `int top()` – returns the top element.
- `int getMin()` – returns the minimum element in the stack.

Every function must run in `O(1)` time.

Example:

```text
push(-2), push(0), push(-3)
getMin() -> -3
pop()
top()    -> 0
getMin() -> -2
```

---

## Core Concepts

### Concept 1: A single variable is not enough
Keeping one variable `min` works until the minimum is popped. Then the previous minimum is needed, and after that the one before it, and so on. There is no fixed number of variables that can remember all of them.

### Concept 2: The minimum depends on how deep the stack is
The minimum of the stack only changes when elements are pushed or popped. For every state of the stack there is one minimum, and popping returns the stack to an earlier state, whose minimum was already known.

```mermaid
graph LR
    A["push 1: min 1"] --> B["push 2: min 1"]
    B --> C["push 3: min 1"]
    C --> D["push -1: min -1"]
    D --> E["push 10: min -1"]
    E --> F["pop 10: min -1"]
    F --> G["pop -1: min 1"]
```

### Concept 3: Two stacks
- `stack` holds the data.
- `minStack` holds minimums, so that `minStack.peek()` is the minimum of everything currently in `stack`.

Then:
- `top()` returns `stack.peek()`.
- `getMin()` returns `minStack.peek()`.
- `push` and `pop` update both stacks consistently.

```mermaid
flowchart LR
    A["push / pop"] --> B["stack: data"]
    A --> C["minStack: minimums"]
    B --> D["top() = stack.peek()"]
    C --> E["getMin() = minStack.peek()"]
```

### Concept 4: Everything is `O(1)`
Each operation does a constant number of stack operations, so there is no scanning of the stack.

---

## Approach 1: Min Stack with an Entry per Push

For every push, `minStack` also gets exactly one entry: the minimum so far.

- **push(val):** push `val` on `stack`. If `minStack` is empty or `val < minStack.peek()`, push `val` on `minStack`; otherwise push `minStack.peek()` again.
- **pop():** pop from **both** stacks.

The two stacks always have the same size, so popping them together is always safe. The drawback is repetition: pushing `20, 30, 40, 50, 60` on top of a minimum of `-1` writes `-1` five more times.

---

## Approach 2: Compact Min Stack

Only store a value in `minStack` when it is a **new minimum**.

- **push(val):** push `val` on `stack`. If `minStack` is empty or `val <= minStack.peek()`, push `val` on `minStack`.
- **pop():** pop from `stack`. If the popped value equals `minStack.peek()`, pop `minStack` too.

Two details matter:

1. **Use `<=`, not `<`.** If a duplicate of the minimum is not stored, popping one copy would remove the minimum while another copy is still in the stack.
2. **Compare with `equals`.** The stacks hold `Integer` objects, and `==` on objects compares references, which breaks for values outside the small cached range.

```mermaid
flowchart TD
    A["pop from stack"] --> B{"popped equals minStack.peek()?"}
    B -- Yes --> C["pop minStack too"]
    B -- No --> D["leave minStack unchanged"]
```

---

## Approach 3: Min Stack with Counts

Instead of storing duplicates of the minimum, store each minimum **once** together with the number of copies currently in the stack: entries are `{value, count}`.

- **push(val):**
  - `minStack` empty or `val < minValue` → push `{val, 1}`.
  - `val == minValue` → `count++`.
  - otherwise → do nothing.
- **pop():** if the popped value equals `minValue`, do `count--`; when the count reaches `0`, remove the entry.

This is the improvement the video suggests for the duplicate case.

---

## Worked Examples

### Example 1: `push(-2), push(0), push(-3), getMin, pop, top, getMin` (Approach 2)

| Operation | `stack` (bottom → top) | `minStack` (bottom → top) | Result |
|---|---|---|---|
| `push(-2)` | -2 | -2 | |
| `push(0)` | -2 0 | -2 | `0 <= -2`? no |
| `push(-3)` | -2 0 -3 | -2 -3 | `-3 <= -2` yes |
| `getMin()` | | | `-3` |
| `pop()` | -2 0 | -2 | popped `-3` equals min top, remove it |
| `top()` | | | `0` |
| `getMin()` | | | `-2` |

```mermaid
sequenceDiagram
    participant S as stack
    participant M as minStack
    S->>M: push -2, new minimum, stored
    S->>M: push 0, not a minimum, skipped
    S->>M: push -3, new minimum, stored
    Note over M: getMin returns -3
    S->>M: pop -3, equals min, removed
    Note over M: getMin returns -2
```

### Example 2: duplicates of the minimum, `push(1), push(-1), push(-1), getMin, pop, getMin, pop, getMin`

With `<` the second `-1` would not be stored. Popping one `-1` would then remove the only `-1` from `minStack`, and `getMin` would wrongly return `1` while a `-1` is still in the stack.

With `<=` (Approach 2):

| Operation | `stack` | `minStack` | Result |
|---|---|---|---|
| `push(1)` | 1 | 1 | |
| `push(-1)` | 1 -1 | 1 -1 | |
| `push(-1)` | 1 -1 -1 | 1 -1 -1 | |
| `getMin()` | | | `-1` |
| `pop()` | 1 -1 | 1 -1 | |
| `getMin()` | | | `-1` ✅ |
| `pop()` | 1 | 1 | |
| `getMin()` | | | `1` |

With counts (Approach 3), `minStack` would be `{1,1}`, `{-1,2}`, then `{-1,1}`, then the `-1` entry is removed.

### Example 3: values above the minimum, `push(5), push(6), push(7), getMin, push(3), getMin, pop, getMin`
- After `5, 6, 7` the minimum is `5`.
- `push(3)` makes `3` the new minimum.
- `pop()` removes `3`, so the minimum is `5` again.

Results: `5`, `3`, `5`.

---

## Code

### Approach 1 – Entry per push

```java
class MinStack {
    private final Stack<Integer> stack = new Stack<>();
    private final Stack<Integer> minStack = new Stack<>();

    public void push(int val) {
        stack.push(val);
        if (minStack.isEmpty() || val < minStack.peek()) {
            minStack.push(val);
        } else {
            minStack.push(minStack.peek()); // repeat the current minimum
        }
    }

    public void pop() {
        stack.pop();
        minStack.pop();
    }

    public int top()    { return stack.peek(); }
    public int getMin() { return minStack.peek(); }
}
```

### Approach 2 – Compact

```java
class MinStack {
    private final Stack<Integer> stack = new Stack<>();
    private final Stack<Integer> minStack = new Stack<>();

    public void push(int val) {
        stack.push(val);
        if (minStack.isEmpty() || val <= minStack.peek()) {
            minStack.push(val);
        }
    }

    public void pop() {
        Integer removed = stack.pop();
        if (removed.equals(minStack.peek())) {
            minStack.pop();
        }
    }

    public int top()    { return stack.peek(); }
    public int getMin() { return minStack.peek(); }
}
```

### Approach 3 – With counts

```java
class MinStack {
    private final Stack<Integer> stack = new Stack<>();
    private final Stack<int[]> minStack = new Stack<>(); // {value, count}

    public void push(int val) {
        stack.push(val);
        if (minStack.isEmpty() || val < minStack.peek()[0]) {
            minStack.push(new int[]{val, 1});
        } else if (val == minStack.peek()[0]) {
            minStack.peek()[1]++;
        }
    }

    public void pop() {
        int removed = stack.pop();
        if (removed == minStack.peek()[0]) {
            minStack.peek()[1]--;
            if (minStack.peek()[1] == 0) {
                minStack.pop();
            }
        }
    }

    public int top()    { return stack.peek(); }
    public int getMin() { return minStack.peek()[0]; }
}
```

### Output of the demo

The three groups of numbers are the three scenarios of the worked examples (`|` separates them).

```text
Every push  : -3 0 -2 | -1 -1 1 | 5 3 5
Compact     : -3 0 -2 | -1 -1 1 | 5 3 5
With counts : -3 0 -2 | -1 -1 1 | 5 3 5
All agree   : true
```

---

## Complexity

| Approach | Each operation | Space |
|---|---|---|
| Entry per push | `O(1)` | `O(n)` |
| Compact | `O(1)` | `O(n)` |
| With counts | `O(1)` | `O(n)` |

- The worst case is `O(n)` extra space for all three, for example when values are pushed in strictly decreasing order, so every value is a new minimum.
- The compact and counting versions use less space when many pushed values are not new minimums, and the counting version also compresses long runs of equal minimums.

---

## Tips & Tricks

- "Get the minimum in `O(1)` while pushing and popping" → keep an auxiliary stack of minimums.
- Think of `minStack.peek()` as "the minimum of everything currently below and including the top of `stack`".
- Start with the simple design (one entry per push), then optimise.
- When duplicates matter, either store them (`<=`) or count them.
- Compare boxed `Integer` values with `equals`.
- The same idea gives a "max stack" by flipping the comparison.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 716 – Max Stack | stack with a maximum tracker |
| LeetCode 232 – Implement Queue using Stacks | two stacks |
| LeetCode 225 – Implement Stack using Queues | queue simulation |
| LeetCode 895 – Maximum Frequency Stack | stack of stacks |
| LeetCode 739 – Daily Temperatures | monotonic stack |
| LeetCode 84 – Largest Rectangle in Histogram | monotonic stack |

---

## Common Mistakes to Avoid

- **Tracking the minimum with one variable** – it cannot be restored after the minimum is popped.
- **Using `<` in the compact design** – a duplicate minimum is lost when one copy is popped, and `pop` or `getMin` can then fail with an empty-stack exception.
- **Using `==` on `Integer` objects** – use `equals` (or unbox to `int`).
- **Popping the min stack unconditionally in the compact design** – only pop it when the removed value equals its top.
- **Popping both stacks conditionally in Approach 1** – there both stacks must always be popped together.
- **Scanning the stack for the minimum** – this makes `getMin` `O(n)` instead of `O(1)`.

---

## Summary

- Use two stacks: one for data and one for minimums.
- `top` reads the data stack, `getMin` reads the min stack.
- Simple design: push a minimum for every element and pop both together.
- Compact design: store only new minimums with `<=`, and pop the min stack only when the removed value equals its top.
- Counting design: store each minimum once with the number of copies.
- Every operation is `O(1)`, space is `O(n)`.


