# LeetCode 232 – Implement Queue using Stacks

**Video Link:** https://www.youtube.com/watch?v=IvFnLnXv7wo
**Video Title:** LeetCode 232: Implement Queue using Stacks

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Costly Push](#approach-1-costly-push)
5. [Approach 2: Lazy Transfer (Amortized O(1))](#approach-2-lazy-transfer-amortized-o1)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Implement_Queue_using_Stacks_Complete_Guide.md` – this guide
- `QueueUsingStacks.java` – combined demo running both designs
- `PushCostlyQueue.java` – standalone solution where `push` does the reversing
- `AmortizedQueue.java` – standalone solution with lazy transfer

```powershell
javac AmortizedQueue.java
java AmortizedQueue
```

---

## Introduction

A **queue** is FIFO (first in, first out) and a **stack** is LIFO (last in, first out). Reversing a stack's contents by moving every element into a second stack turns LIFO order into FIFO order. This module builds a queue from two stacks in two ways: one that reverses on every `push`, and a smarter one that reverses only when needed, giving **amortized `O(1)`** operations.

---

## Problem Statement

Implement a FIFO queue using **only two stacks** and only standard stack operations (`push`, `pop`, `peek`, `size`, `isEmpty`). The class must support:

| Method | Description |
|---|---|
| `push(x)` | add `x` to the back of the queue |
| `pop()` | remove and return the element at the front |
| `peek()` | return the front element without removing it |
| `empty()` | return `true` if the queue is empty |

Example:

```text
push(1), push(2), peek() -> 1, pop() -> 1, empty() -> false
```

---

## Core Concepts

### Concept 1: Moving elements between stacks reverses them
Popping from one stack and pushing onto another reverses the order.

```mermaid
flowchart LR
    A["stack1, top to bottom: 4, 3, 2, 1"] -- "pop and push each" --> B["stack2, top to bottom: 1, 2, 3, 4"]
```

After the move, the oldest element (`1`) is on top and is the first to come out, exactly like a queue.

### Concept 2: One stack acts as the queue
Call the stack whose top holds the **front of the queue** `stack2`. Then:

| Queue operation | Uses |
|---|---|
| `pop` | `stack2.pop()` |
| `peek` | `stack2.peek()` |
| `empty` | `stack2.isEmpty()` (plus `stack1` in approach 2) |

### Concept 3: The other stack is a helper
`stack1` is a temporary holding area, like a helper variable used to swap two values. The question is only **when** to do the reversing: on every `push`, or lazily on `pop` / `peek`.

### Concept 4: Amortized complexity
If one expensive operation is followed by many cheap ones, the cost can be averaged over all of them. The total work of `m` operations divided by `m` gives the **amortized** cost per operation.

---

## Approach 1: Costly Push

Keep `stack2` always in queue order (front on top).

**push(x):**
1. Move every element from `stack2` to `stack1` (this reverses them).
2. Push `x` onto the now empty `stack2`; it will be the bottom.
3. Move every element from `stack1` back to `stack2` (reversed again, so the old elements are back in the original order above `x`).

**pop / peek / empty:** work directly on `stack2`.

```mermaid
flowchart TD
    A["push 5 into queue 1,2,3,4"] --> B["move stack2 to stack1"]
    B --> C["push 5 on empty stack2"]
    C --> D["move stack1 back to stack2"]
    D --> E["stack2 top to bottom: 1, 2, 3, 4, 5"]
```

Every `push` moves all `n` existing elements twice, so `push` is `O(n)`. That is the drawback.

---

## Approach 2: Lazy Transfer (Amortized O(1))

Do the reversal only when the front element is actually needed.

- `stack1` is the **input stack**: every `push` goes here in `O(1)`.
- `stack2` is the **output stack**: every `pop` and `peek` reads from here.
- **Transfer rule:** if `stack2` is empty when `pop` or `peek` is called, move **all** elements from `stack1` to `stack2`.
- If `stack2` is not empty, its top is already the oldest element, so just use it.
- `empty()` is `true` only when **both** stacks are empty.

```mermaid
flowchart TD
    A["pop or peek called"] --> B{"stack2 empty?"}
    B -- Yes --> C["move all of stack1 into stack2"]
    B -- No --> D["use stack2 top"]
    C --> D
```

Why this is correct: elements already in `stack2` were pushed **before** every element currently in `stack1`, so they must come out first. Only when `stack2` runs out do the newer elements in `stack1` take over, in the right order after the transfer.

Why this is fast: each element is moved from `stack1` to `stack2` **at most once** in its lifetime.

---

## Worked Examples

### Example 1: `push(1), push(2), peek(), pop(), empty()` (approach 2)

| Operation | `stack1` (bottom → top) | `stack2` (bottom → top) | Returns |
|---|---|---|---|
| `push(1)` | [1] | [] | – |
| `push(2)` | [1, 2] | [] | – |
| `peek()` | [] (transferred) | [2, 1] | `1` |
| `pop()` | [] | [2] | `1` |
| `empty()` | [] | [2] | `false` |

Result: `[null, null, 1, 1, false]` ✅

### Example 2: lazy transfer with interleaved pushes (approach 2)
Operations: `push(1), push(2), push(3), pop(), push(4), pop(), pop(), peek(), pop(), empty()`

| Operation | `stack1` | `stack2` | Returns |
|---|---|---|---|
| `push(1)`, `push(2)`, `push(3)` | [1, 2, 3] | [] | – |
| `pop()` | [] | [3, 2] after popping 1 | `1` |
| `push(4)` | [4] | [3, 2] | – |
| `pop()` | [4] | [3] | `2` |
| `pop()` | [4] | [] | `3` |
| `peek()` | [] | [4] | `4` |
| `pop()` | [] | [] | `4` |
| `empty()` | [] | [] | `true` |

Result: `[null, null, null, 1, null, 2, 3, 4, 4, true]` ✅

Notice that `4` stayed in `stack1` while older elements were still in `stack2`. It was moved only when `stack2` ran dry, preserving FIFO order.

```mermaid
sequenceDiagram
    participant S1 as stack1 (input)
    participant S2 as stack2 (output)
    Note over S1: push 1, 2, 3
    S1->>S2: pop() with empty output: move 3, 2, 1
    Note over S2: top is 1, pop returns 1
    Note over S1: push 4 waits here
    Note over S2: pop returns 2, then 3
    S1->>S2: peek() with empty output: move 4
    Note over S2: top is 4
```

### Example 3: why amortized `O(1)`
Do `m` pushes, then `m` pops.
- The `m` pushes cost `m` operations.
- The first pop moves `m` elements once: cost `m`.
- The remaining `m - 1` pops each cost `1`.

Total about `2m` operations for `m` pops, so about `2` per operation on average: constant, i.e. amortized `O(1)`. Only the first pop is `O(m)`.

---

## Code

### Approach 1 – Costly Push

```java
static class MyQueue {
    private final Stack<Integer> stack1 = new Stack<>(); // helper
    private final Stack<Integer> stack2 = new Stack<>(); // front of the queue on top

    public void push(int x) {
        while (!stack2.isEmpty()) {
            stack1.push(stack2.pop());
        }
        stack2.push(x);
        while (!stack1.isEmpty()) {
            stack2.push(stack1.pop());
        }
    }

    public int pop() {
        return stack2.pop();
    }

    public int peek() {
        return stack2.peek();
    }

    public boolean empty() {
        return stack2.isEmpty();
    }
}
```

### Approach 2 – Lazy Transfer

```java
static class MyQueue {
    private final Stack<Integer> stack1 = new Stack<>(); // input stack
    private final Stack<Integer> stack2 = new Stack<>(); // output stack

    public void push(int x) {
        stack1.push(x);
    }

    public int pop() {
        peek(); // makes sure stack2 holds the front element
        return stack2.pop();
    }

    public int peek() {
        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }
        return stack2.peek();
    }

    public boolean empty() {
        return stack1.isEmpty() && stack2.isEmpty();
    }
}
```

### Output of the demo

Scenario 1 is `push(1), push(2), peek(), pop(), empty()`. Scenario 2 is `push(1), push(2), push(3), pop(), push(4), pop(), pop(), peek(), pop(), empty()`.

```text
Scenario 1: [null, null, 1, 1, false] (approaches agree: true)
Scenario 2: [null, null, null, 1, null, 2, 3, 4, 4, true] (approaches agree: true)
```

---

## Complexity

| Operation | Approach 1 (costly push) | Approach 2 (lazy transfer) |
|---|---|---|
| `push` | `O(n)` | `O(1)` |
| `pop` | `O(1)` | `O(1)` amortized (worst single call `O(n)`) |
| `peek` | `O(1)` | `O(1)` amortized (worst single call `O(n)`) |
| `empty` | `O(1)` | `O(1)` |
| Space | `O(n)` | `O(n)` |

- Approach 1 pays on every `push` because all elements are moved twice.
- Approach 2 moves each element at most once from `stack1` to `stack2`, so any sequence of `m` operations costs `O(m)` in total.
- The space is `O(n)` in both: all `n` elements are stored across the two stacks.

---

## Tips & Tricks

- Two LIFO structures chained together give FIFO behavior.
- Decide where the reversal should happen: on `push` (simple, slow) or on `pop`/`peek` (lazy, fast).
- **Never** transfer while `stack2` is non-empty; that would break the order.
- Always transfer **all** elements of `stack1`, not only some.
- `empty()` must look at both stacks in the lazy design.
- Let `pop()` call `peek()` to avoid duplicating the transfer code.
- Interviews often ask for the amortized `O(1)` version; mention the term "amortized" and explain with the "each element moves once" argument.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 225 – Implement Stack using Queues | the reverse of this problem |
| LeetCode 155 – Min Stack | stack with extra tracking |
| LeetCode 622 – Design Circular Queue | array-based queue |
| LeetCode 933 – Number of Recent Calls | queue of timestamps |
| LeetCode 346 – Moving Average from Data Stream | queue as sliding window |
| LeetCode 641 – Design Circular Deque | double-ended queue |

---

## Common Mistakes to Avoid

- **Transferring when `stack2` is not empty** – newer elements would end up on top of older ones.
- **Moving only part of `stack1`** – the order of the remaining elements becomes wrong.
- **Checking only `stack2` in `empty()`** in the lazy design – elements waiting in `stack1` are missed.
- **Forgetting to restore the elements in approach 1** – after pushing `x`, the old elements must be moved back above it.
- **Using a `Queue` or a list internally** – the problem allows only stack operations.
- **Claiming `O(1)` worst case for the lazy design** – a single `pop` or `peek` can be `O(n)`; only the amortized cost is `O(1)`.

---

## Summary

- Moving elements from one stack to another reverses their order; this converts LIFO into FIFO.
- Approach 1 keeps the output stack in queue order by rebuilding it on every `push`: `push` is `O(n)`, the rest `O(1)`.
- Approach 2 uses an input stack and an output stack and transfers only when the output stack is empty.
- Each element moves at most once, so all operations are amortized `O(1)`.
- Space is `O(n)` in both approaches.

