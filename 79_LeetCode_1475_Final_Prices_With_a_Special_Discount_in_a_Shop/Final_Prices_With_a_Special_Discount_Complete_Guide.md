# LeetCode 1475 – Final Prices With a Special Discount in a Shop

**Video Link:** https://www.youtube.com/watch?v=_U4u8uc6yns
**Video Title:** LeetCode 1475: Final Prices With a Special Discount in a Shop

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Monotonic Stack of Indices](#approach-1-monotonic-stack-of-indices)
5. [Approach 2: Brute Force (Bonus)](#approach-2-brute-force-bonus)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Final_Prices_With_a_Special_Discount_Complete_Guide.md` – this guide
- `FinalPrices.java` – combined demo running both approaches
- `MonotonicStackIndices.java` – standalone monotonic stack solution
- `BruteForce.java` – standalone nested loop solution

```powershell
javac MonotonicStackIndices.java
java MonotonicStackIndices
```

---

## Introduction

Each item gets a discount equal to the price of the **first item to its right that costs the same or less**. This is the **next smaller (or equal) element** problem, the mirror image of "Next Greater Element". A **monotonic stack** solves it in a single pass.

---

## Problem Statement

Given an array `prices`, where `prices[i]` is the price of the `i`-th item. For item `i`, find the smallest index `j > i` such that `prices[j] <= prices[i]`. The discount is `prices[j]`, so the final price is `prices[i] - prices[j]`. If no such `j` exists, there is no discount.

Return an array with the final price of every item.

| `prices` | Result |
|---|---|
| `[8,4,6,2,3]` | `[4,2,4,2,3]` |
| `[1,2,3,4,5]` | `[1,2,3,4,5]` |
| `[10,1,1,6]` | `[9,0,1,6]` |

```mermaid
flowchart LR
    A["8"] -- "first <= 8 on the right is 4" --> B["8 - 4 = 4"]
    C["4"] -- "first <= 4 on the right is 2" --> D["4 - 2 = 2"]
    E["6"] -- "first <= 6 on the right is 2" --> F["6 - 2 = 4"]
    G["2"] -- "nothing <= 2 on the right" --> H["2"]
    I["3"] -- "last item" --> J["3"]
```

---

## Core Concepts

### Concept 1: Next smaller or equal element
Not the smallest element to the right, but the **nearest** one that is `<=` the current price. In `[4, 6, 2, 3]`, both `2` and `3` are smaller than `4`, but `2` comes first, so the discount for `4` is `2`.

### Concept 2: Items waiting for an answer
Scanning left to right, an item whose discount is not found yet must be remembered. When a new price arrives that is `<=` such an item, **that item's answer is found**.

```mermaid
flowchart TD
    A["new price p arrives"] --> B{"p <= price at stack top?"}
    B -- Yes --> C["top found its discount: pop it"]
    C --> D["result[top] = price[top] - p"]
    D --> B
    B -- No --> E["push index of p"]
```

### Concept 3: The waiting items form an increasing stack
Items stay on the stack only while no smaller-or-equal price has appeared. So from bottom to top, prices are **increasing**: a **monotonic increasing stack**. A new price pops everything greater than or equal to it, then is pushed itself.

### Concept 4: Store indices, not prices
When an item is popped we must write into `result[index]` and also read its price. The index gives both: `result[idx]` and `prices[idx]`. Storing the price alone would lose the position.

### Concept 5: Leftovers keep their price
Items still on the stack after the scan never saw a smaller-or-equal price. They get no discount: `result[idx] = prices[idx]`.

---

## Approach 1: Monotonic Stack of Indices

1. Create an empty stack of indices and `result` of the same length as `prices`.
2. For each index `i`:
   - While the stack is not empty and `prices[i] <= prices[stack.peek()]`: pop `idx` and set `result[idx] = prices[idx] - prices[i]`.
   - Push `i`.
3. After the loop, pop every remaining `idx` and set `result[idx] = prices[idx]`.
4. Return `result`.

Every index is pushed once and popped once, which gives linear time.

---

## Approach 2: Brute Force (Bonus)

For each `i`, scan `j = i + 1, i + 2, ...` and stop at the first `prices[j] <= prices[i]`. Subtract that price, or keep `prices[i]` if no such `j` exists. Simple, but `O(n^2)` in the worst case (for example a strictly increasing array).

---

## Worked Examples

### Example 1: `prices = [8, 4, 6, 2, 3]` (stack holds indices)

| `i` | Price | Pops (idx → result) | Stack after (indices) | Stack prices |
|---|---|---|---|---|
| 0 | 8 | none | [0] | 8 |
| 1 | 4 | 4 <= 8 → idx 0: 8 − 4 = **4** | [1] | 4 |
| 2 | 6 | 6 <= 4? no | [1, 2] | 4, 6 |
| 3 | 2 | 2 <= 6 → idx 2: 6 − 2 = **4**; 2 <= 4 → idx 1: 4 − 2 = **2** | [3] | 2 |
| 4 | 3 | 3 <= 2? no | [3, 4] | 2, 3 |

End of loop: indices 3 and 4 remain → `result[3] = 2`, `result[4] = 3`.

Result: `[4, 2, 4, 2, 3]` ✅

```mermaid
sequenceDiagram
    participant P as prices
    participant S as stack (indices)
    P->>S: 8 pushed
    P->>S: 4 arrives, pops 8, result 4
    P->>S: 4 pushed
    P->>S: 6 pushed
    P->>S: 2 arrives, pops 6 (4) and 4 (2)
    P->>S: 2 pushed
    P->>S: 3 pushed
    Note over S: 2 and 3 left, no discount
```

### Example 2: `prices = [1, 2, 3, 4, 5]`
Prices only increase, so nothing is ever popped during the scan. All five indices remain and keep their price: `[1, 2, 3, 4, 5]` ✅

### Example 3: `prices = [10, 1, 1, 6]`
- `1 <= 10` → pop index 0: `10 − 1 = 9`. Push 1.
- `1 <= 1` (equal counts) → pop index 1: `1 − 1 = 0`. Push 2.
- `6 <= 1`? No. Push 3.
- Leftovers: index 2 → `1`, index 3 → `6`.

Result: `[9, 0, 1, 6]` ✅

### Example 4: other cases
- `[5]` → `[5]`.
- `[3, 3, 3]` → `[0, 0, 3]` (equal prices count as a discount; the last item has nothing to its right).

---

## Code

### Approach 1 – Monotonic Stack of Indices

```java
public static int[] finalPrices(int[] prices) {
    Stack<Integer> stack = new Stack<>(); // indices waiting for a discount
    int[] result = new int[prices.length];

    for (int i = 0; i < prices.length; i++) {
        while (!stack.isEmpty() && prices[i] <= prices[stack.peek()]) {
            int idx = stack.pop();
            result[idx] = prices[idx] - prices[i];
        }
        stack.push(i);
    }

    // No discount for the remaining items
    while (!stack.isEmpty()) {
        int idx = stack.pop();
        result[idx] = prices[idx];
    }
    return result;
}
```

### Approach 2 – Brute Force

```java
public static int[] finalPrices(int[] prices) {
    int[] result = new int[prices.length];
    for (int i = 0; i < prices.length; i++) {
        result[i] = prices[i];
        for (int j = i + 1; j < prices.length; j++) {
            if (prices[j] <= prices[i]) {
                result[i] = prices[i] - prices[j];
                break;
            }
        }
    }
    return result;
}
```

### Output of the demo

Test inputs in order: `[8,4,6,2,3]`, `[1,2,3,4,5]`, `[10,1,1,6]`, `[5]`, `[3,3,3]`.

```text
[8, 4, 6, 2, 3] -> [4, 2, 4, 2, 3] (approaches agree: true)
[1, 2, 3, 4, 5] -> [1, 2, 3, 4, 5] (approaches agree: true)
[10, 1, 1, 6] -> [9, 0, 1, 6] (approaches agree: true)
[5] -> [5] (approaches agree: true)
[3, 3, 3] -> [0, 0, 3] (approaches agree: true)
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| Monotonic stack | `O(n)` | `O(n)` |
| Brute force | `O(n^2)` | `O(n)` |

The stack version pushes and pops each index at most once. The extra space is the stack plus the result array. The brute force version needs only the result array beyond the input, but it can compare every pair of items.

---

## Tips & Tricks

- "Nearest element to the right that is smaller/greater" → **monotonic stack**.
- Next Greater Element and Next Smaller Element differ only in the comparison direction.
- Store **indices** when you need both the value and the position.
- Use `<=` here: an equal price also counts as a discount.
- Handle leftovers after the loop; they keep their original value.
- Alternatively, start with `result = prices.clone()` and only subtract when popping; then no leftover loop is needed.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 496 – Next Greater Element I | monotonic stack + map |
| LeetCode 739 – Daily Temperatures | stack of indices, distance to warmer day |
| LeetCode 901 – Online Stock Span | stack of spans |
| LeetCode 503 – Next Greater Element II | circular array, stack |
| LeetCode 84 – Largest Rectangle in Histogram | next smaller on both sides |
| LeetCode 907 – Sum of Subarray Minimums | previous/next smaller with stack |

---

## Common Mistakes to Avoid

- **Using `<` instead of `<=`** – an equal price must give a discount (`[10,1,1,6]` → `[9,0,1,6]`).
- **Pushing prices instead of indices** – the position needed for `result[idx]` is lost.
- **Comparing against the wrong value** – compare `prices[i]` with `prices[stack.peek()]`, not with `stack.peek()` itself, which is an index.
- **Forgetting the leftover items** – their `result` entries stay `0` instead of the original price.
- **Using `if` instead of `while`** – one new price may resolve several waiting items (`6` and `4` both resolved by `2`).
- **Taking the smallest element to the right** – the answer is the first qualifying element, not the minimum.

---

## Summary

- The discount of an item is the nearest price to its right that is `<=` it: a next smaller (or equal) element problem.
- Keep indices of items still waiting in an increasing monotonic stack.
- A new price pops every waiting item it is `<=` to and subtracts itself from them.
- Items left on the stack get no discount.
- Time `O(n)`, space `O(n)`; brute force is `O(n^2)`.


