# LeetCode 933 – Number of Recent Calls

**Video Link:** https://www.youtube.com/watch?v=zLsgo7CQtu8
**Video Title:** LeetCode 933: Number of Recent Calls

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: List and Sliding Window](#approach-1-list-and-sliding-window)
5. [Approach 2: Queue](#approach-2-queue)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Number_of_Recent_Calls_Complete_Guide.md` – this guide
- `NumberOfRecentCalls.java` – combined demo running both approaches side by side
- `ListSlidingWindow.java` – standalone solution with an `ArrayList` and a start index
- `QueueSlidingWindow.java` – standalone solution with a `Queue`

```powershell
javac QueueSlidingWindow.java
java QueueSlidingWindow
```

---

## Introduction

This is a **class design** problem: instead of one method, a class with a constructor and a `ping` method must be implemented, and the same object receives many calls over time. State (the previous requests) therefore lives in **fields**, not in local variables.

Think of counting how many slaps someone received in the last 3 seconds: every time a new slap lands, you remember its time and ask, "how many of my remembered slaps happened within the last 3 seconds?"

---

## Problem Statement

Implement `RecentCounter`:

- `RecentCounter()` – starts with **zero** requests.
- `int ping(int t)` – records a new request at time `t` (in milliseconds) and returns the number of requests in the inclusive range `[t - 3000, t]`, including the new one.

It is guaranteed that every call to `ping` uses a strictly larger `t` than the previous call.

| Calls | Returns |
|---|---|
| `ping(1)` | `1` |
| `ping(100)` | `2` |
| `ping(3001)` | `3` |
| `ping(3002)` | `3` |

```mermaid
sequenceDiagram
    participant C as Caller
    participant R as RecentCounter
    C->>R: new RecentCounter()
    C->>R: ping(1)
    R-->>C: 1
    C->>R: ping(100)
    R-->>C: 2
    C->>R: ping(3001)
    R-->>C: 3
    C->>R: ping(3002)
    R-->>C: 3
```

---

## Core Concepts

### Concept 1: State lives in fields
The constructor creates the storage (list or queue). Each `ping` call adds to the same storage. Counters such as `i` and `j` declared **inside** `ping` would be reset on every call, so they must be class fields.

### Concept 2: The inclusive 3000 ms window
For a request at time `t`, a past request at time `x` counts if `t - 3000 <= x <= t`. A request exactly 3000 ms earlier **is** included; anything older is dropped.

```mermaid
flowchart LR
    A["old requests"] --> B["x < t - 3000: too old, excluded"]
    A --> C["t - 3000 <= x <= t: counted"]
```

### Concept 3: A window that only moves forward
Times strictly increase, so once a request is too old for one `ping`, it is too old for every later `ping`. The window start only moves right, which is a **sliding window**.

For `ping(3002)` the limit is `3002 - 3000 = 2`, so times `1` is dropped and `100`, `3001`, `3002` remain: answer `3`.

```mermaid
graph LR
    subgraph "Before ping 3002"
    A["1"] --- B["100"] --- C["3001"]
    end
    subgraph "After ping 3002 (limit = 2)"
    D["100"] --- E["3001"] --- F["3002"]
    end
```

### Concept 4: Why a queue fits
The request leaving the window is always the **oldest** one, which is First In, First Out. A queue gives exactly that: `add` at the tail, `poll` from the head.

| Queue method | Purpose |
|---|---|
| `add(x)` | add the new request at the end |
| `peek()` | look at the oldest request |
| `poll()` | remove the oldest request |
| `isEmpty()` | check before peeking or polling |
| `size()` | number of requests in the window |

---

## Approach 1: List and Sliding Window

Fields: a `List<Integer> times` and an index `start` (first request still inside the window).

On `ping(t)`:
1. Append `t` to the list.
2. While `times[start] < t - 3000`, do `start++`.
3. Return the window size `(times.size() - 1) - start + 1`.

The start index never needs to move back and is never reset, because it is a field. The list keeps old requests forever, so memory grows with the number of calls.

```mermaid
flowchart TD
    A["ping(t)"] --> B["times.add(t)"]
    B --> C{"times[start] < t - 3000?"}
    C -- Yes --> D["start++"]
    D --> C
    C -- No --> E["return size - start"]
```

---

## Approach 2: Queue

Field: a `Queue<Integer> window`.

On `ping(t)`:
1. `add(t)` to the queue.
2. While the queue is not empty and `peek() < t - 3000`, `poll()`.
3. Return `size()`.

No index counters are needed, and old requests are removed, so the queue never holds more than 3001 values.

```mermaid
flowchart TD
    A["ping(t)"] --> B["window.add(t)"]
    B --> C{"peek() < t - 3000?"}
    C -- Yes --> D["poll()"]
    D --> C
    C -- No --> E["return window.size()"]
```

---

## Worked Examples

### Example 1: `ping(1)`, `ping(100)`, `ping(3001)`, `ping(3002)`

| Call | Limit `t - 3000` | Removed | Window (queue) | Returns |
|---|---|---|---|---|
| `ping(1)` | -2999 | – | `[1]` | 1 |
| `ping(100)` | -2900 | – | `[1, 100]` | 2 |
| `ping(3001)` | 1 | none (`1 < 1` is false) | `[1, 100, 3001]` | 3 |
| `ping(3002)` | 2 | `1` | `[100, 3001, 3002]` | 3 |

At `ping(3001)` the request at time `1` is exactly 3000 ms old and is still counted (inclusive range).

### Example 2: `ping(10)`, `ping(3010)`, `ping(3011)`

| Call | Limit | Removed | Window | Returns |
|---|---|---|---|---|
| `ping(10)` | -2990 | – | `[10]` | 1 |
| `ping(3010)` | 10 | none (boundary included) | `[10, 3010]` | 2 |
| `ping(3011)` | 11 | `10` | `[3010, 3011]` | 2 |

---

## Code

### Approach 1 – List and Sliding Window

```java
static class RecentCounter {
    private final List<Integer> times = new ArrayList<>();
    private int start = 0; // first index still inside the window

    public int ping(int t) {
        times.add(t);
        while (times.get(start) < t - 3000) {
            start++;
        }
        int end = times.size() - 1;
        return end - start + 1;
    }
}
```

### Approach 2 – Queue

```java
static class RecentCounter {
    private final Queue<Integer> window = new LinkedList<>();

    public int ping(int t) {
        window.add(t);
        while (!window.isEmpty() && window.peek() < t - 3000) {
            window.poll();
        }
        return window.size();
    }
}
```

### Output of the demo

Two sequences are run: `1, 100, 3001, 3002` and `10, 3010, 3011`.

```text
ping(1) = 1
ping(100) = 2
ping(3001) = 3
ping(3002) = 3
--
ping(10) = 1
ping(3010) = 2
ping(3011) = 2
```

---

## Complexity

| Approach | Time per `ping` | Space |
|---|---|---|
| List + start index | `O(1)` amortized | `O(n)` (list keeps all requests) |
| Queue | `O(1)` amortized | `O(1)` |

For the queue, at most 3001 values (times from `t - 3000` to `t`) can be inside the window, because times are strictly increasing integers. That is a constant, so both time and space are constant. Each request is added once and removed at most once, which gives the amortized `O(1)` time.

---

## Tips & Tricks

- When a question asks to implement a **class**, decide first what state must survive between calls and make it a field.
- "Oldest leaves first" → queue; "newest leaves first" → stack.
- Use `Queue` methods consistently: `add`/`offer` at the tail, `peek` for the head, `poll` to remove the head.
- Always guard `peek`/`poll` with `isEmpty()` unless the structure is guaranteed to be non-empty (in this problem the newest item always stays, so it never empties).

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 346 – Moving Average from Data Stream | fixed-size window with a queue |
| LeetCode 362 – Design Hit Counter | same 300-second window |
| LeetCode 225 – Implement Stack using Queues | queue operations |
| LeetCode 232 – Implement Queue using Stacks | stack operations |
| LeetCode 239 – Sliding Window Maximum | deque as a window |

---

## Common Mistakes to Avoid

- **Declaring window counters inside `ping`** – they reset on every call; use fields.
- **Excluding the boundary** – the range is inclusive, so remove only when `x < t - 3000`, not `<=`.
- **Forgetting to initialize the collection in the constructor/field**, which causes a `NullPointerException`.
- **Peeking or polling an empty queue** without an `isEmpty()` check.
- **Mixing `add` at one end and `poll` at the same end** – requests must enter at the tail and leave from the head.

---

## Summary

- `ping(t)` must count requests in `[t - 3000, t]`, including the new one.
- Times only increase, so the window slides forward: oldest requests leave first.
- A list with a start index works, but a queue is cleaner and keeps memory constant.
- Per call time `O(1)` amortized; queue space `O(1)`.

