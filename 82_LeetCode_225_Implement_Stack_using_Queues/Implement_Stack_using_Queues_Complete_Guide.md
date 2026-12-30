# LeetCode 225 – Implement Stack using Queues

**Video Link:** https://www.youtube.com/watch?v=nf6USdMMzjo
**Video Title:** LeetCode 225: Implement Stack using Queues

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Two Queues](#approach-1-two-queues)
5. [Approach 2: One Queue (Follow-up)](#approach-2-one-queue-follow-up)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Implement_Stack_using_Queues_Complete_Guide.md` – this guide
- `StackUsingQueues.java` – combined demo running both designs
- `TwoQueueStack.java` – standalone two-queue solution
- `OneQueueStack.java` – standalone single-queue solution

```powershell
javac OneQueueStack.java
java OneQueueStack
```

---

## Introduction

This is the mirror image of "Implement Queue using Stacks". A **stack** is LIFO (last in, first out) but a **queue** is FIFO (first in, first out). To make a queue behave like a stack, every new element must be placed so that it is the **first** one to come out. This is done by reordering the queue during `push`. First a two-queue version is built, then the follow-up: the same idea with **one** queue.

---

## Problem Statement

Implement a LIFO stack using **only queues** and only standard queue operations (add to the back, remove from the front, peek at the front, size, is-empty). The class must support:

| Method | Description |
|---|---|
| `push(x)` | push `x` on top of the stack |
| `pop()` | remove and return the top element |
| `top()` | return the top element without removing it |
| `empty()` | return `true` if the stack is empty |

Follow-up: implement it with **only one queue**.

Example:

```text
push(1), push(2), top() -> 2, pop() -> 2, empty() -> false
```

---

## Core Concepts

### Concept 1: A queue gives the oldest element first
In a queue holding `1, 2` (front to back), removing from the front returns `1`. A stack must return `2`, the newest. So the newest element must be at the **front**.

### Concept 2: Keep the stack order inside the queue
Decide that the **front of the queue is the top of the stack**. Then:

| Stack operation | Queue operation |
|---|---|
| `pop` | remove from the front (`poll`) |
| `top` | look at the front (`peek`) |
| `empty` | `isEmpty` |

All the work happens in `push`.

### Concept 3: Put the new element behind, then move the old ones behind it
To get the new element `x` to the front, add `x` first and then re-add all the older elements after it.

```mermaid
flowchart LR
    A["queue front to back: 2, 1"] -- "push 3" --> B["place 3 first, then 2, 1"]
    B --> C["queue front to back: 3, 2, 1"]
```

### Concept 4: A helper queue holds the old elements temporarily
In the two-queue version, the old elements wait in `q1` while `x` enters the empty `q2`. Then they are moved back behind `x`.

### Concept 5: A single queue can rotate itself
Instead of a helper, remove each old element from the front and add it to the back again. After rotating exactly as many elements as were there **before** adding `x`, `x` is at the front.

---

## Approach 1: Two Queues

Use `q2` as the stack (front = top) and `q1` as a helper.

**push(x):**
1. While `q2` is not empty: `q1.add(q2.poll())`.
2. `q2.add(x)`.
3. While `q1` is not empty: `q2.add(q1.poll())`.

**pop:** `q2.poll()`. **top:** `q2.peek()`. **empty:** `q2.isEmpty()`.

```mermaid
flowchart TD
    A["push x"] --> B["move all of q2 to q1"]
    B --> C["add x to empty q2"]
    C --> D["move all of q1 back to q2"]
    D --> E["q2 front is x, then older elements"]
```

`pop` and `top` could do the reordering instead of `push`, but it works the same way and gives no better complexity.

---

## Approach 2: One Queue (Follow-up)

Remove the helper queue.

**push(x):**
1. `size = queue.size()` (the number of **old** elements, saved **before** adding `x`).
2. `queue.add(x)`.
3. Repeat `size` times: `queue.add(queue.poll())`.

**pop:** `queue.poll()`. **top:** `queue.peek()`. **empty:** `queue.isEmpty()`.

The size must be saved first. If it were read after adding `x`, the loop would also rotate `x` and the order would be wrong. Using a fixed count (instead of looping until the queue is empty) also prevents an infinite loop, because every removed element is added straight back.

```mermaid
sequenceDiagram
    participant Q as queue (front to back)
    Note over Q: 2, 1  (size saved = 2)
    Q->>Q: add 3
    Note over Q: 2, 1, 3
    Q->>Q: rotate front to back (1st time)
    Note over Q: 1, 3, 2
    Q->>Q: rotate front to back (2nd time)
    Note over Q: 3, 2, 1
```

---

## Worked Examples

### Example 1: `push(1), push(2), top(), pop(), empty()` (one queue)

| Operation | Saved size | Queue before rotation | Queue after (front → back) | Returns |
|---|---|---|---|---|
| `push(1)` | 0 | [1] | [1] | – |
| `push(2)` | 1 | [1, 2] | rotate once → [2, 1] | – |
| `top()` | – | [2, 1] | [2, 1] | `2` |
| `pop()` | – | [2, 1] | [1] | `2` |
| `empty()` | – | [1] | [1] | `false` |

Result: `[null, null, 2, 2, false]` ✅

### Example 2: building the stack `3, 2, 1` (two queues)
Push `1`, `2`, `3` in order.

| Step | `q2` before | Move to `q1` | Add `x` to `q2` | Move back | `q2` after (front → back) |
|---|---|---|---|---|---|
| `push(1)` | [] | – | [1] | – | [1] |
| `push(2)` | [1] | [1] | [2] | [2, 1] | [2, 1] |
| `push(3)` | [2, 1] | [2, 1] | [3] | [3, 2, 1] | [3, 2, 1] |

The front is always the most recently pushed value, so `pop()` returns `3`, then `2`, then `1`: LIFO ✅

### Example 3: longer sequence
Operations: `push(1), push(2), push(3), pop(), push(4), top(), pop(), pop(), top(), pop(), empty()`

| Operation | Queue after (front = top) | Returns |
|---|---|---|
| `push(1)` | [1] | – |
| `push(2)` | [2, 1] | – |
| `push(3)` | [3, 2, 1] | – |
| `pop()` | [2, 1] | `3` |
| `push(4)` | [4, 2, 1] | – |
| `top()` | [4, 2, 1] | `4` |
| `pop()` | [2, 1] | `4` |
| `pop()` | [1] | `2` |
| `top()` | [1] | `1` |
| `pop()` | [] | `1` |
| `empty()` | [] | `true` |

Result: `[null, null, null, 3, null, 4, 4, 2, 1, 1, true]` ✅

---

## Code

### Approach 1 – Two Queues

```java
static class MyStack {
    private final Queue<Integer> q1 = new LinkedList<>(); // helper
    private final Queue<Integer> q2 = new LinkedList<>(); // behaves like the stack

    public void push(int x) {
        while (!q2.isEmpty()) {
            q1.add(q2.poll());
        }
        q2.add(x);
        while (!q1.isEmpty()) {
            q2.add(q1.poll());
        }
    }

    public int pop() {
        return q2.poll();
    }

    public int top() {
        return q2.peek();
    }

    public boolean empty() {
        return q2.isEmpty();
    }
}
```

### Approach 2 – One Queue

```java
static class MyStack {
    private final Queue<Integer> queue = new LinkedList<>();

    public void push(int x) {
        int size = queue.size();   // number of OLD elements
        queue.add(x);
        while (size > 0) {
            queue.add(queue.poll());
            size--;
        }
    }

    public int pop() {
        return queue.poll();
    }

    public int top() {
        return queue.peek();
    }

    public boolean empty() {
        return queue.isEmpty();
    }
}
```

### Output of the demo

Scenario 1 is `push(1), push(2), top(), pop(), empty()`. Scenario 2 is `push(1), push(2), push(3), pop(), push(4), top(), pop(), pop(), top(), pop(), empty()`.

```text
Scenario 1: [null, null, 2, 2, false] (approaches agree: true)
Scenario 2: [null, null, null, 3, null, 4, 4, 2, 1, 1, true] (approaches agree: true)
```

---

## Complexity

| Operation | Approach 1 (two queues) | Approach 2 (one queue) |
|---|---|---|
| `push` | `O(n)` | `O(n)` |
| `pop` | `O(1)` | `O(1)` |
| `top` | `O(1)` | `O(1)` |
| `empty` | `O(1)` | `O(1)` |
| Space | `O(n)` | `O(n)` |

- Both approaches move or rotate every existing element once per `push`, so `push` is `O(n)`, where `n` is the number of elements already in the stack.
- Both have the same time complexity; the one-queue version simply saves the helper queue and the extra moves between queues.
- Space is `O(n)` for storing the elements. The helper queue in approach 1 is empty between operations, so it adds no lasting extra storage.

---

## Tips & Tricks

- Make the **front of the queue** the top of the stack, then do all the reordering in `push`.
- A queue plus "rotate all older elements behind the newest one" gives LIFO.
- Save `size` **before** adding the new element.
- Loop a fixed number of times, not "while not empty", in the one-queue version.
- Mirror problem: "Queue using Stacks" uses the opposite trick, with reversal and lazy transfer.
- A stack/queue conversion is a common interview question; be ready for the one-queue follow-up.
- In Java, use `LinkedList` as the `Queue` implementation; use `add`, `poll` and `peek`.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 232 – Implement Queue using Stacks | the reverse of this problem |
| LeetCode 155 – Min Stack | stack with extra tracking |
| LeetCode 622 – Design Circular Queue | array-based queue |
| LeetCode 933 – Number of Recent Calls | queue of timestamps |
| LeetCode 641 – Design Circular Deque | double-ended queue |
| LeetCode 716 – Max Stack | stack with maximum queries |

---

## Common Mistakes to Avoid

- **Reading `queue.size()` after adding `x`** – `x` gets rotated too and ends at the back.
- **Using `while (!queue.isEmpty())` for the rotation** – it never ends, since each removed element is re-added.
- **Rotating `size - 1` or `size + 1` times** – the order of the stack breaks by one position.
- **Popping from the wrong queue** – in approach 1, `pop`, `top` and `empty` must use `q2` (the stack queue), not the helper `q1`.
- **Forgetting to move the old elements back** – the old values are lost if they stay in `q1`.
- **Using `remove()` or `element()` on an empty queue** – these throw exceptions; the problem guarantees valid calls, but `poll()` and `peek()` return `null` on empty.

---

## Summary

- A queue is FIFO; to act as a stack, the newest element must sit at the front.
- Make the front of the queue the top of the stack and put all reordering into `push`.
- Two queues: move old elements to a helper, add the new one, move the old ones back.
- One queue (follow-up): add the new element, then rotate the old elements behind it, using the size saved before adding.
- `push` is `O(n)`; `pop`, `top` and `empty` are `O(1)`; space is `O(n)`.

