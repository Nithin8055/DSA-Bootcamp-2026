# LeetCode 328 – Odd Even Linked List

**Video Link:** https://www.youtube.com/watch?v=XKe_sGzZRm
**Video Title:** LeetCode 328: Odd Even Linked List

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach: Two Pointers In Place](#approach-two-pointers-in-place)
5. [Worked Examples](#worked-examples)
6. [Code](#code)
7. [Complexity](#complexity)
8. [Tips & Tricks](#tips--tricks)
9. [Practice Problems](#practice-problems)
10. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
11. [Summary](#summary)

**Files in this module**
- `Odd_Even_Linked_List_Complete_Guide.md` – this guide
- `OddEvenLinkedList.java` – combined demo with all test cases
- `OddEvenTwoPointers.java` – standalone two-pointer solution

```powershell
javac OddEvenTwoPointers.java
java OddEvenTwoPointers
```

---

## Introduction

Reorder a linked list so that all nodes at **odd positions** come first, followed by all nodes at **even positions**. The relative order inside each group must stay the same, and it has to be done **in place**.

Note: "odd/even" refers to the **position** (1st, 2nd, 3rd, …), not the node's value.

---

## Problem Statement

Given the `head` of a singly linked list, group all nodes with odd positions together followed by the nodes with even positions, and return the reordered list.

| Input | Output |
|---|---|
| `1 → 2 → 3 → 4 → 5` | `1 → 3 → 5 → 2 → 4` |
| `2 → 1 → 3 → 5 → 6 → 4 → 7` | `2 → 3 → 6 → 7 → 1 → 5 → 4` |

```mermaid
graph LR
    subgraph Input
    A1["1 (pos 1)"] --> A2["2 (pos 2)"] --> A3["3 (pos 3)"] --> A4["4 (pos 4)"] --> A5["5 (pos 5)"]
    end
```

```mermaid
graph LR
    subgraph Output
    B1["1"] --> B3["3"] --> B5["5"] --> B2["2"] --> B4["4"]
    end
```

---

## Core Concepts

### Concept 1: Two pointers, two chains
- `odd` always sits on a node at an odd position.
- `even` always sits on a node at an even position.
- `evenHead` remembers the first even node, since it is needed at the end to join the two chains.

```mermaid
graph LR
    O["odd"] -.-> N1["1"]
    E["even / evenHead"] -.-> N2["2"]
    N1 --> N2 --> N3["3"] --> N4["4"] --> N5["5"]
```

### Concept 2: Four statements per iteration
Each iteration "leapfrogs" both pointers by two nodes:

| Step | Statement | Meaning |
|---|---|---|
| 1 | `odd.next = even.next` | odd skips the even node |
| 2 | `odd = odd.next` | odd moves to the next odd position |
| 3 | `even.next = odd.next` | even skips the new odd node |
| 4 | `even = even.next` | even moves to the next even position |

```mermaid
flowchart TD
    A["odd.next = even.next"] --> B["odd = odd.next"]
    B --> C["even.next = odd.next"]
    C --> D["even = even.next"]
```

### Concept 3: Join the chains at the end
After the loop there are two separate lists: the odd chain and the even chain. Link `odd.next = evenHead` to concatenate them. Returning `head` is enough because the first node is always odd.

---

## Approach: Two Pointers In Place

1. If `head == null` or `head.next == null`, return `head` (nothing to reorder).
2. `odd = head`, `even = head.next`, `evenHead = even`.
3. While `even != null && even.next != null`:
   - run the four statements from Concept 2.
4. `odd.next = evenHead`.
5. Return `head`.

### Termination condition
`even` moves two nodes ahead each time, and `even.next` is dereferenced inside the loop, so both must be checked:
- `even != null` – avoids a null pointer when `even` has run off the end.
- `even.next != null` – there must be one more odd node to pick up.

```mermaid
flowchart TD
    S["Start: odd = head, even = head.next"] --> C{"even != null and even.next != null?"}
    C -- Yes --> B["Run the four pointer statements"]
    B --> C
    C -- No --> J["odd.next = evenHead"]
    J --> R["return head"]
```

---

## Worked Examples

### Example 1: `1 → 2 → 3 → 4 → 5`

Start: `odd = 1`, `even = 2`, `evenHead = 2`.

| Iteration | odd.next = even.next | odd moves | even.next = odd.next | even moves | Odd chain | Even chain |
|---|---|---|---|---|---|---|
| 1 | `1 → 3` | `odd = 3` | `2 → 4` | `even = 4` | `1 3` | `2 4` |
| 2 | `3 → 5` | `odd = 5` | `4 → null` | `even = null` | `1 3 5` | `2 4` |

The loop stops (`even == null`). Join: `5.next = evenHead (2)`.

Result: `1 → 3 → 5 → 2 → 4` ✅

```mermaid
graph LR
    subgraph After_loop
    O1["1"] --> O3["3"] --> O5["5"]
    E2["2"] --> E4["4"]
    end
    O5 -. "odd.next = evenHead" .-> E2
```

### Example 2: `2 → 1 → 3 → 5 → 6 → 4 → 7`

| Position | 1 | 2 | 3 | 4 | 5 | 6 | 7 |
|---|---|---|---|---|---|---|---|
| Value | 2 | 1 | 3 | 5 | 6 | 4 | 7 |

Odd positions: `2, 3, 6, 7`. Even positions: `1, 5, 4`.

Result: `2 → 3 → 6 → 7 → 1 → 5 → 4` ✅

### Example 3: even length `1 → 2 → 3 → 4 → 5 → 6`

The loop ends with `even.next == null` (even sits on `6`). Odd chain `1 3 5`, even chain `2 4 6`.

Result: `1 → 3 → 5 → 2 → 4 → 6` ✅

### Edge cases
- `[]` or `[1]` → returned as is.
- `[1, 2]` → loop never runs (`even.next == null`), join gives `1 → 2`.

---

## Code

```java
public static ListNode oddEvenList(ListNode head) {
    if (head == null || head.next == null) {
        return head;
    }

    ListNode odd = head;
    ListNode even = head.next;
    ListNode evenHead = even;

    while (even != null && even.next != null) {
        odd.next = even.next;
        odd = odd.next;
        even.next = odd.next;
        even = even.next;
    }

    odd.next = evenHead;
    return head;
}
```

### Output of the demo

```text
1 3 5 2 4
2 3 6 7 1 5 4
1 3 5 2 4 6
1 2
1
```

---

## Complexity

| Time | Space |
|---|---|
| `O(n)` | `O(1)` |

Each node is visited once and no extra data structure is used; only a few pointers.

---

## Tips & Tricks

- Save `evenHead` **before** the loop — once the links are rewired the start of the even chain is otherwise lost.
- Think "odd chain" and "even chain": the loop builds two lists, the last line stitches them.
- Draw the list and perform the four statements by hand for one iteration; the pattern becomes obvious.
- The same split-and-merge pattern appears in partition-style list problems.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 86 – Partition List | split into two chains, then join |
| LeetCode 143 – Reorder List | split, reverse, merge |
| LeetCode 725 – Split Linked List in Parts | cut a list by sizes |
| LeetCode 2074 – Reverse Nodes in Even Length Groups | group-wise list manipulation |

---

## Common Mistakes to Avoid

- **Confusing node values with positions** – the grouping is by position.
- **Losing `evenHead`** – the even chain becomes unreachable.
- **Checking only `even != null`** – `even.next` can then be dereferenced on a null `even.next`, or the last odd node is skipped; check both.
- **Forgetting the final `odd.next = evenHead`** – only the odd chain is returned.
- **Skipping the base case** – `head.next` throws for an empty list.

---

## Summary

- Use `odd` and `even` pointers, and remember `evenHead`.
- Loop while `even != null && even.next != null`, doing the four rewiring statements.
- Finish with `odd.next = evenHead` and return `head`.
- `O(n)` time, `O(1)` space.

