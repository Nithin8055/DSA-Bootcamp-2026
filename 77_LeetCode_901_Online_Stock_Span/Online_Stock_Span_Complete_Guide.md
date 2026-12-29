# LeetCode 901 – Online Stock Span

**Video Link:** https://www.youtube.com/watch?v=k8ysKhBpXj4
**Video Title:** LeetCode 901: Online Stock Span

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Brute Force](#approach-1-brute-force)
5. [Approach 2: Monotonic Stack with Spans](#approach-2-monotonic-stack-with-spans)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Online_Stock_Span_Complete_Guide.md` – this guide
- `OnlineStockSpan.java` – combined demo running both designs side by side
- `BruteForceStockSpanner.java` – standalone brute force `StockSpanner`
- `MonotonicStackStockSpanner.java` – standalone monotonic stack `StockSpanner`

```powershell
javac MonotonicStackStockSpanner.java
java MonotonicStackStockSpanner
```

---

## Introduction

This is a **design** problem: a `StockSpanner` class receives one price at a time through `next(price)` and must immediately return that day's **span**. There is no input array; the prices arrive independently, which is why it is called "online". The efficient solution keeps a **monotonic decreasing stack** that stores each price **together with its span**, so earlier answers are reused instead of recounted.

---

## Problem Statement

Implement `StockSpanner`:
- `StockSpanner()` initializes the object.
- `int next(int price)` takes today's price and returns the **span**: the number of **consecutive days** ending today (including today) whose price was **less than or equal to** today's price.

Example prices `100, 80, 60, 70, 60, 75, 85`:

| Call | Price | Consecutive days with price ≤ it | Span |
|---|---|---|---|
| 1 | 100 | `100` | 1 |
| 2 | 80 | `80` (100 is larger) | 1 |
| 3 | 60 | `60` | 1 |
| 4 | 70 | `70, 60` | 2 |
| 5 | 60 | `60` (70 is larger) | 1 |
| 6 | 75 | `75, 60, 70, 60` | 4 |
| 7 | 85 | `85, 75, 60, 70, 60, 80` | 6 |

```mermaid
flowchart LR
    A["next(100)"] --> A1["1"]
    B["next(80)"] --> B1["1"]
    C["next(60)"] --> C1["1"]
    D["next(70)"] --> D1["2"]
    E["next(60)"] --> E1["1"]
    F["next(75)"] --> F1["4"]
    G["next(85)"] --> G1["6"]
```

### How the class is used

```mermaid
sequenceDiagram
    participant Test as Caller
    participant S as StockSpanner
    Test->>S: new StockSpanner()
    Test->>S: next(100)
    S-->>Test: 1
    Test->>S: next(80)
    S-->>Test: 1
    Test->>S: next(60)
    S-->>Test: 1
    Test->>S: next(70)
    S-->>Test: 2
```

---

## Core Concepts

### Concept 1: The span counts backwards, only through consecutive days
Starting from today, go back while prices are `<= today`. Stop at the first **larger** price. Days further back do not count, even if they are smaller.

### Concept 2: Today always counts
A day is always `<=` itself, so the span is **at least 1**.

### Concept 3: Reuse previous answers
Suppose day `46` has span `5` (it covers four smaller days before it). A later price `51` is larger than `46`, so it automatically covers all of those 5 days. It does **not** have to look at them again; it can simply **add 5**.

> If the new price is `>=` a previous day, the new span includes that day's whole span.

```mermaid
flowchart LR
    A["50, 45, 40, 35, 30 each span 1"] --> B["46 arrives: covers 45, 40, 35, 30 + itself"]
    B --> C["46 has span 5"]
    C --> D["51 arrives: covers 46 (span 5), 50 (span 1) + itself"]
    D --> E["51 has span 7"]
```

### Concept 4: Stack of `{price, span}`
Store each pending day in a stack as a pair `{price, span}`. When a new price comes:
1. `span = 1` (today).
2. While the top price is `<=` the new price: pop it and **add its span**.
3. Push `{price, span}`.

Popped entries are not needed again: any future price that is larger than the new price also covers them, and any smaller one stops at the new entry.

```mermaid
flowchart TD
    S["next(price)"] --> I["span = 1"]
    I --> P{"stack not empty and top.price <= price?"}
    P -- Yes --> R["span += top.span, pop"]
    R --> P
    P -- No --> U["push {price, span}"]
    U --> E["return span"]
```

### Concept 5: The stack is monotonic decreasing
Smaller or equal prices are removed before pushing, so prices in the stack decrease from bottom to top. Equal prices are popped too, since their spans are already folded into the new one.

### Concept 6: Always check for an empty stack
Popping can empty the stack, so test `!stack.isEmpty()` before looking at the top.

---

## Approach 1: Brute Force

Keep a list of all prices. On each `next(price)`, add the price and walk backwards while `prices[i] <= price`, counting the days.

It works, but a rising price walks over the entire history every time.

---

## Approach 2: Monotonic Stack with Spans

Keep a stack of `{price, span}` pairs as described in Concept 4. Each call pops smaller or equal entries (adding their spans), then pushes the new entry.

---

## Worked Examples

### Example 1: prices `100, 80, 60, 70, 60, 75, 85`

Stack entries are `{price, span}`, listed bottom → top.

| Call | Pops (adds span) | Stack after push | Returned span |
|---|---|---|---|
| `next(100)` | – | `{100,1}` | 1 |
| `next(80)` | – | `{100,1} {80,1}` | 1 |
| `next(60)` | – | `{100,1} {80,1} {60,1}` | 1 |
| `next(70)` | pop `{60,1}` → `1 + 1 = 2` (80 stops it) | `{100,1} {80,1} {70,2}` | 2 |
| `next(60)` | – | `{100,1} {80,1} {70,2} {60,1}` | 1 |
| `next(75)` | pop `{60,1}` → 2, pop `{70,2}` → 4 (80 stops it) | `{100,1} {80,1} {75,4}` | 4 |
| `next(85)` | pop `{75,4}` → 5, pop `{80,1}` → 6 (100 stops it) | `{100,1} {85,6}` | 6 |

Spans: `[1, 1, 1, 2, 1, 4, 6]` ✅

The last call in detail:

```mermaid
sequenceDiagram
    participant C as next(85)
    participant S as stack
    C->>C: span = 1
    C->>S: top {75,4}, 75 <= 85
    S-->>C: pop, span = 1 + 4 = 5
    C->>S: top {80,1}, 80 <= 85
    S-->>C: pop, span = 5 + 1 = 6
    C->>S: top {100,1}, 100 <= 85 is false
    C->>S: push {85,6}
```

### Example 2: prices `50, 45, 40, 35, 30, 46, 51`

| Call | Pops | Stack after push | Returned span |
|---|---|---|---|
| 50 | – | `{50,1}` | 1 |
| 45 | – | `{50,1} {45,1}` | 1 |
| 40 | – | `{50,1} {45,1} {40,1}` | 1 |
| 35 | – | `{50,1} ... {35,1}` | 1 |
| 30 | – | `{50,1} ... {30,1}` | 1 |
| 46 | pops `30, 35, 40, 45` (each span 1) → `1 + 4 = 5` | `{50,1} {46,5}` | 5 |
| 51 | pops `{46,5}` → 6, `{50,1}` → 7 | `{51,7}` | 7 |

Spans: `[1, 1, 1, 1, 1, 5, 7]` ✅

### Example 3: increasing and equal prices

- `10, 20, 30, 40` → each price pops the one before it and adds its span: `[1, 2, 3, 4]`.
- `5, 5, 5` → equal prices are `<=`, so each pops the previous: `[1, 2, 3]`.
- `40, 30, 20, 10` → nothing is ever popped: `[1, 1, 1, 1]` (worst case for stack size).

---

## Code

### Approach 1 – Brute Force

```java
private final List<Integer> prices = new ArrayList<>();

public int next(int price) {
    prices.add(price);
    int span = 0;
    for (int i = prices.size() - 1; i >= 0 && prices.get(i) <= price; i--) {
        span++;
    }
    return span;
}
```

### Approach 2 – Monotonic Stack with Spans

```java
private final Deque<int[]> stack = new ArrayDeque<>(); // {price, span}

public int next(int price) {
    int span = 1;
    while (!stack.isEmpty() && stack.peek()[0] <= price) {
        span += stack.pop()[1];
    }
    stack.push(new int[]{price, span});
    return span;
}
```

A new `StockSpanner` object starts with an empty stack, which is what the constructor must guarantee.

### Output of the demo

Test sequences in order: `100,80,60,70,60,75,85`, `50,45,40,35,30,46,51`, `10,20,30,40`, `40,30,20,10`, `5,5,5`.

```text
[100, 80, 60, 70, 60, 75, 85] -> [1, 1, 1, 2, 1, 4, 6] (approaches agree: true)
[50, 45, 40, 35, 30, 46, 51] -> [1, 1, 1, 1, 1, 5, 7] (approaches agree: true)
[10, 20, 30, 40] -> [1, 2, 3, 4] (approaches agree: true)
[40, 30, 20, 10] -> [1, 1, 1, 1] (approaches agree: true)
[5, 5, 5] -> [1, 2, 3] (approaches agree: true)
```

---

## Complexity

| Approach | Time per `next` | Time for `n` calls | Space |
|---|---|---|---|
| Brute force | `O(n)` | `O(n^2)` | `O(n)` |
| Monotonic stack | `O(1)` amortized | `O(n)` | `O(n)` |

A single `next` call in the stack solution can pop many entries, but every price is pushed once and popped at most once over the whole sequence. Across `n` calls the total work is `O(n)`, so the **average (amortized) cost per call is `O(1)`**. The worst case for space is a strictly decreasing sequence, where nothing is ever popped and the stack holds `n` entries.

---

## Tips & Tricks

- "Count consecutive previous days that are smaller or equal" → **monotonic decreasing stack**.
- Store extra information with each entry (here the span) so that popped work is reused.
- Initialise the span with `1` for today.
- Use `<=`, not `<`: equal prices belong to the span.
- Reset state in the constructor; each object needs its own stack (use an instance field).
- Amortized analysis: count pushes and pops across all calls, not inside a single call.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 739 – Daily Temperatures | monotonic stack of indices |
| LeetCode 496 – Next Greater Element I | monotonic stack + map |
| LeetCode 84 – Largest Rectangle in Histogram | monotonic stack on heights |
| LeetCode 1438 – Longest Continuous Subarray With Absolute Diff ≤ Limit | two monotonic deques |
| LeetCode 933 – Number of Recent Calls | queue as a sliding window |
| LeetCode 155 – Min Stack | design with extra stored info |

---

## Common Mistakes to Avoid

- **Counting days that are not consecutive** – the span stops at the first larger price.
- **Forgetting today** – start the span at `1`.
- **Using `<` instead of `<=`** – equal prices would be left out of the span.
- **Not adding the popped span** – adding `1` per pop undercounts the days those entries covered.
- **Peeking an empty stack** – check `!stack.isEmpty()` first.
- **Making the stack `static`** – spanners would share state; use an instance field.
- **Judging `next` as `O(n)` in every case** – it is `O(1)` amortized.

---

## Summary

- `next(price)` returns the count of consecutive days, ending today, with price `<=` today's.
- Brute force counts backwards on every call: `O(n)` per call.
- A monotonic decreasing stack of `{price, span}` pops smaller or equal entries and adds their spans, reusing earlier answers.
- Time `O(1)` amortized per call, space `O(n)`.

