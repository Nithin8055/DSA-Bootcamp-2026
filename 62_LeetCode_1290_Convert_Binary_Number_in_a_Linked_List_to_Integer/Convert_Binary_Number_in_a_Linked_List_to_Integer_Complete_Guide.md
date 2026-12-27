# LeetCode 1290 - Convert Binary Number in a Linked List to Integer

**Video Link:** https://www.youtube.com/watch?v=FQfFO2EY2lw
**Video Title:** LeetCode 1290: Convert Binary Number in a Linked List to Integer

---

## Table of Contents
1. [Introduction](#introduction)
2. [Files in this Module](#files-in-this-module)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Two Passes](#approach-1-two-passes)
5. [Approach 2: One Pass (Optimal)](#approach-2-one-pass-optimal)
6. [Examples](#examples)
7. [Complexity Analysis](#complexity-analysis)
8. [Tips & Tricks](#tips--tricks)
9. [Practice Problems](#practice-problems)
10. [Summary](#summary)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)

---

## Introduction

A singly linked list holds a binary number, one bit per node. The **head is the most significant bit (MSB)**. Return the decimal value.

Example: `1 -> 0 -> 1` represents binary `101`, which is decimal `5`.

---

## Files in this Module

| File | Purpose |
|------|---------|
| `ConvertBinaryLinkedListToInteger.java` | Combined demo running both approaches |
| `TwoPassBinaryToInteger.java` | Standalone: length pass + powers of 2 |
| `OnePassBinaryToInteger.java` | Standalone: `result = result * 2 + bit` |

Run any file:

```powershell
javac OnePassBinaryToInteger.java
java OnePassBinaryToInteger
```

---

## Core Concepts

### Binary to decimal

Each bit is multiplied by `2^position` (position counted from the right, starting at 0) and summed.

```mermaid
graph LR
    A["1 x 2^2 = 4"] --> B["0 x 2^1 = 0"] --> C["1 x 2^0 = 1"]
    C --> D["Sum = 5"]
```

### The difficulty

With an array we could loop from the end. With a singly linked list we only have `head` (the MSB), so we do not know which power of 2 the first node needs - it depends on the length.

```mermaid
flowchart LR
    H["head: 1"] --> N1["0"] --> N2["1"] --> NULL["null"]
```

---

## Approach 1: Two Passes

1. Traverse once to find the length `n`.
2. Traverse again; the first node uses power `n - 1`, then decreases down to `0`.

```mermaid
flowchart TD
    A["Count length n"] --> B["power = n - 1, result = 0"]
    B --> C{"node != null?"}
    C -->|yes| D["result += val * 2^power"]
    D --> E["power--, move next"]
    E --> C
    C -->|no| F["return result"]
```

```java
public static int getDecimalValue(ListNode head) {
    int length = 0;
    ListNode current = head;
    while (current != null) { length++; current = current.next; }

    int power = length - 1;
    int result = 0;
    current = head;
    while (current != null) {
        result += current.val * (1 << power);
        power--;
        current = current.next;
    }
    return result;
}
```

---

## Approach 2: One Pass (Optimal)

**Idea:** Assume the node you are on is the only (last) node, so it contributes `2^0 * val = val`. When another node shows up, everything computed so far was one position too low, so multiply it by 2 first.

```text
result = result * 2 + head.val
```

```mermaid
flowchart TD
    A["result = 0"] --> B{"head != null?"}
    B -->|yes| C["result = result * 2 + head.val"]
    C --> D["head = head.next"]
    D --> B
    B -->|no| E["return result"]
```

```java
public static int getDecimalValue(ListNode head) {
    int result = 0;
    while (head != null) {
        result = result * 2 + head.val;
        head = head.next;
    }
    return result;
}
```

No separate `current` pointer is needed; `head` itself is advanced.

---

## Examples

### Dry run: `1 -> 0 -> 1`

| Step | Node value | Old result | Calculation | New result |
|------|-----------|------------|-------------|------------|
| 1 | 1 | 0 | 0 * 2 + 1 | 1 |
| 2 | 0 | 1 | 1 * 2 + 0 | 2 |
| 3 | 1 | 2 | 2 * 2 + 1 | 5 |

Expanded: `(2^2 * 1) + (2^1 * 0) + (2^0 * 1) = 5`.

```mermaid
graph TD
    S0["result = 0"] -->|"bit 1"| S1["result = 1"]
    S1 -->|"bit 0"| S2["result = 2"]
    S2 -->|"bit 1"| S3["result = 5"]
```

### Expected output

```text
[1, 0, 1] -> two-pass: 5, one-pass: 5
[0] -> two-pass: 0, one-pass: 0
[1] -> two-pass: 1, one-pass: 1
[1, 1, 1, 1] -> two-pass: 15, one-pass: 15
[1, 0, 0, 1, 0] -> two-pass: 18, one-pass: 18
```

---

## Complexity Analysis

| Approach | Time | Space |
|----------|------|-------|
| Two passes | O(n) | O(1) |
| One pass | O(n) | O(1) |

Both are linear time with constant extra space; the one-pass version does half the traversals.

---

## Tips & Tricks

- Left shift is equivalent: `result = (result << 1) | head.val`.
- The problem guarantees at most 30 nodes, so the value fits in an `int`.
- The same "shift and add" idea converts any base-b string: `result = result * b + digit`.

---

## Practice Problems

1. Reverse the problem: convert an integer to a linked list of bits.
2. Add two binary numbers stored as linked lists (head = MSB).
3. LeetCode 2: Add Two Numbers (digits stored in reverse order).
4. LeetCode 67: Add Binary.

---

## Summary

- Head is the MSB, so powers of 2 are unknown without the length.
- Two-pass: find length, then apply decreasing powers.
- One-pass: `result = result * 2 + head.val` - each new node shifts earlier bits left.
- Time O(n), space O(1).

---

## Common Mistakes to Avoid

- Treating the head as the least significant bit.
- Forgetting to multiply the previous result by 2 before adding the new bit.
- Using `Math.pow` (returns double) instead of shifts.
- Losing the head pointer when it is still needed later (fine here, but copy it if the list must be reused).

