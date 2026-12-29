# LeetCode 739 – Daily Temperatures

**Video Link:** https://www.youtube.com/watch?v=nFIUPfClaG4
**Video Title:** LeetCode 739: Daily Temperatures

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Brute Force](#approach-1-brute-force)
5. [Approach 2: Monotonic Stack](#approach-2-monotonic-stack)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Daily_Temperatures_Complete_Guide.md` – this guide
- `DailyTemperatures.java` – combined demo running both approaches
- `BruteForceScan.java` – standalone brute force solution
- `MonotonicStackIndices.java` – standalone `O(n)` monotonic stack solution

```powershell
javac MonotonicStackIndices.java
java MonotonicStackIndices
```

---

## Introduction

For every day, how many days must you wait until a **warmer** temperature? Scanning forward from every day works but is too slow (`O(n^2)` gives "Time Limit Exceeded" on LeetCode). The fast solution remembers the days that are still waiting for an answer in a **monotonic decreasing stack of indices**. It is the classic "next greater element" pattern, and the basis for the earlier stack problems.

---

## Problem Statement

Given an array `temperatures`, return an array `answer` where `answer[i]` is the number of days after day `i` until a **warmer** temperature. If no future day is warmer, `answer[i] = 0`.

| `temperatures` | `answer` |
|---|---|
| `[73, 74, 75, 71, 69, 72, 76, 73]` | `[1, 1, 4, 2, 1, 1, 0, 0]` |
| `[30, 40, 50, 60]` | `[1, 1, 1, 0]` |
| `[30, 60, 90]` | `[1, 1, 0]` |

How the first example is read:

```mermaid
flowchart LR
    A["73 (day 0)"] -- "74 after 1 day" --> A1["1"]
    B["74 (day 1)"] -- "75 after 1 day" --> B1["1"]
    C["75 (day 2)"] -- "76 after 4 days" --> C1["4"]
    D["71 (day 3)"] -- "72 after 2 days" --> D1["2"]
    E["69 (day 4)"] -- "72 after 1 day" --> E1["1"]
    F["72 (day 5)"] -- "76 after 1 day" --> F1["1"]
    G["76 (day 6)"] -- "none" --> G1["0"]
    H["73 (day 7)"] -- "none" --> H1["0"]
```

---

## Core Concepts

### Concept 1: The answer is a distance between indices
If day `i` finds its warmer day at index `j`, then `answer[i] = j - i`.

### Concept 2: The default `0` is the "no warmer day" answer
A new `int[]` is filled with `0`. Days that never get a warmer day simply never get overwritten.

### Concept 3: Some days must wait
While scanning from left to right, a day often cannot be answered yet. For `75`, the warmer day `76` is far ahead. These **pending days** have to be stored somewhere until their answer appears.

### Concept 4: Pending days form a stack
Store pending days in a stack. When a new temperature arrives:
- If it is **warmer than the top**, the top has found its answer: pop it and write the answer.
- Keep popping while the new temperature is warmer than the new top.
- Then push the new day, which is itself waiting.

```mermaid
flowchart TD
    S["day i arrives"] --> P{"stack not empty and temp[top] < temp[i]?"}
    P -- Yes --> R["pop top, answer[top] = i - top"]
    R --> P
    P -- No --> U["push i"]
    U --> N["next day"]
```

### Concept 5: Why the stack is monotonic decreasing
If the new temperature is **not** warmer than the top, it is not warmer than anything below the top either, because below the top the temperatures are even higher. So checking only the top is enough, and the temperatures in the stack always **decrease from bottom to top** (a *monotonic decreasing stack*).

```mermaid
flowchart LR
    A["stack bottom: 75"] --> B["71"] --> C["69 (top)"]
    D["new day: 72"] -. "72 > 69, 72 > 71, 72 < 75" .-> C
```

### Concept 6: Store indices, not temperatures
The answer is a number of days, so the stack must hold **indices**. The temperature is always `temperatures[index]`. This also handles repeated temperatures correctly.

---

## Approach 1: Brute Force

For each day `i`, scan days `i + 1, i + 2, ...` until a warmer one is found at `j`; set `answer[i] = j - i` and `break`.

It is correct and simple, but a decreasing array makes every scan run to the end, so the time is `O(n^2)`. This version gets **Time Limit Exceeded** on large inputs.

---

## Approach 2: Monotonic Stack

1. Create `result` (all zeros) and an empty stack of indices.
2. For each index `i`:
   - While the stack is not empty and `temperatures[stack.peek()] < temperatures[i]`:
     - `popped = stack.pop()`
     - `result[popped] = i - popped`
   - Push `i`.
3. Return `result`. Indices left in the stack keep `0`.

---

## Worked Examples

### Example 1: `temperatures = [73, 74, 75, 71, 69, 72, 76, 73]`

The stack lists indices from bottom to top, with temperatures in brackets.

| `i` | Temp | Pops (`result[popped] = i - popped`) | Stack after push |
|---|---|---|---|
| 0 | 73 | – | `0(73)` |
| 1 | 74 | pop `0` → `result[0] = 1` | `1(74)` |
| 2 | 75 | pop `1` → `result[1] = 1` | `2(75)` |
| 3 | 71 | – | `2(75), 3(71)` |
| 4 | 69 | – | `2(75), 3(71), 4(69)` |
| 5 | 72 | pop `4` → `result[4] = 1`, pop `3` → `result[3] = 2` (75 stops it) | `2(75), 5(72)` |
| 6 | 76 | pop `5` → `result[5] = 1`, pop `2` → `result[2] = 4` | `6(76)` |
| 7 | 73 | – | `6(76), 7(73)` |

Indices `6` and `7` stay on the stack, so `result[6] = result[7] = 0`.

Result: `[1, 1, 4, 2, 1, 1, 0, 0]` ✅

The key step is `i = 5`:

```mermaid
sequenceDiagram
    participant Day as day 5 (72)
    participant Stack as stack 2, 3, 4
    participant Result as result
    Day->>Stack: top is 4 (69), 69 < 72
    Stack->>Result: result[4] = 5 - 4 = 1
    Day->>Stack: top is 3 (71), 71 < 72
    Stack->>Result: result[3] = 5 - 3 = 2
    Day->>Stack: top is 2 (75), 75 < 72 is false
    Note over Day,Stack: stop popping, push 5
```

### Example 2: `temperatures = [30, 40, 50, 60]`

Every day is colder than the next one, so each new day pops exactly the previous one: `result[0] = result[1] = result[2] = 1`. Day `3` stays in the stack, so `result[3] = 0`.

Result: `[1, 1, 1, 0]` ✅

### Example 3: `temperatures = [90, 80, 70]`

Each new day is colder, so nothing is popped and all indices stay in the stack. Result: `[0, 0, 0]` ✅ (the stack grows to size `n`, the worst case for space).

---

## Code

### Approach 1 – Brute Force

```java
public static int[] dailyTemperatures(int[] temperatures) {
    int[] result = new int[temperatures.length];
    for (int i = 0; i < temperatures.length; i++) {
        int current = temperatures[i];
        for (int j = i + 1; j < temperatures.length; j++) {
            if (temperatures[j] > current) {
                result[i] = j - i;
                break;
            }
        }
    }
    return result;
}
```

### Approach 2 – Monotonic Stack

```java
public static int[] dailyTemperatures(int[] temperatures) {
    int[] result = new int[temperatures.length];
    Deque<Integer> stack = new ArrayDeque<>();

    for (int i = 0; i < temperatures.length; i++) {
        while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
            int popped = stack.pop();
            result[popped] = i - popped;
        }
        stack.push(i);
    }
    return result;
}
```

### Output of the demo

Test cases in order: `[73,74,75,71,69,72,76,73]`, `[30,40,50,60]`, `[30,60,90]`, `[90,80,70]`, `[50]`.

```text
[73, 74, 75, 71, 69, 72, 76, 73] -> [1, 1, 4, 2, 1, 1, 0, 0] (approaches agree: true)
[30, 40, 50, 60] -> [1, 1, 1, 0] (approaches agree: true)
[30, 60, 90] -> [1, 1, 0] (approaches agree: true)
[90, 80, 70] -> [0, 0, 0] (approaches agree: true)
[50] -> [0] (approaches agree: true)
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| Brute force | `O(n^2)` | `O(1)` extra |
| Monotonic stack | `O(n)` | `O(n)` |

The stack solution has a loop inside a loop, yet it is `O(n)`: each index is pushed **once** and popped **at most once**. The inner `while` loop only does work that is paid for by earlier pushes, so the total is at most `2n` operations. Space is `O(n)` in the worst case (a strictly decreasing array keeps every index in the stack). The result array is not counted as extra space.

---

## Tips & Tricks

- "How many days until a warmer/greater value" → **monotonic decreasing stack**.
- Do the brute force first to see what has to be remembered; it makes the stack idea natural.
- Push **indices**; read temperatures with `temperatures[index]`.
- Pop **before** pushing the current index.
- Compare only with the **top** of the stack.
- For "next smaller", flip the comparison and use an increasing stack.
- A nested loop is not automatically `O(n^2)`; count how often each element is touched.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 496 – Next Greater Element I | monotonic stack + map |
| LeetCode 503 – Next Greater Element II | circular array, iterate twice |
| LeetCode 901 – Online Stock Span | monotonic stack, previous greater |
| LeetCode 84 – Largest Rectangle in Histogram | monotonic stack on heights |
| LeetCode 239 – Sliding Window Maximum | monotonic deque |
| LeetCode 1438 – Longest Continuous Subarray With Absolute Diff ≤ Limit | two monotonic deques |

---

## Common Mistakes to Avoid

- **Submitting the brute force** – it exceeds the time limit on large inputs.
- **Storing temperatures instead of indices** – the day distance cannot be computed.
- **Using `<=` in the comparison** – an equal temperature is not warmer and must not be popped.
- **Pushing before popping** – first pop all colder days, then push.
- **Answering `i - popped` the wrong way round** – it is the current index minus the popped index.
- **Resetting leftover indices manually** – the array already holds `0` for them.
- **Believing the nested loop is `O(n^2)`** – each element is pushed and popped once.

---

## Summary

- `answer[i]` is the distance to the next warmer day, or `0`.
- Brute force scans forward for each day in `O(n^2)`.
- A monotonic decreasing stack of indices keeps the days still waiting; a warmer day pops them and fills in their answers.
- Time `O(n)`, space `O(n)`.

