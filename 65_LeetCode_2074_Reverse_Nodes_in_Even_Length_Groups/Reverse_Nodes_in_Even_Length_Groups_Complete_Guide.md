# LeetCode 2074 – Reverse Nodes in Even Length Groups

**Video Link:** https://www.youtube.com/watch?v=kvQU4RUw9v0
**Video Title:** LeetCode 2074: Reverse Nodes in Even Length Groups

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Group Number + Fix-up](#approach-1-group-number--fix-up)
5. [Approach 2: Measure Each Group (Bonus)](#approach-2-measure-each-group-bonus)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Reverse_Nodes_in_Even_Length_Groups_Complete_Guide.md` – this guide
- `ReverseNodesInEvenLengthGroups.java` – combined demo running both approaches
- `GroupNumberFixup.java` – standalone Approach 1 (group-number rule + fix-up)
- `ActualLengthPerGroup.java` – standalone Approach 2 (measure each group)

```powershell
javac GroupNumberFixup.java
java GroupNumberFixup
```

---

## Introduction

The list is cut into **imaginary groups** of natural-number sizes: 1, 2, 3, 4, … Every group whose **length is even** must be reversed in place. The only twist is the **last group**, which may be shorter than its natural size.

---

## Problem Statement

Given the `head` of a linked list, split it into consecutive groups where the `k`-th group has `k` nodes (the final group may have fewer). Reverse the nodes of every group that has an **even number of nodes** and return the head.

| Input | Output | Why |
|---|---|---|
| `5 → 2 → 6 → 3 → 9 → 1 → 7 → 3 → 8 → 4` | `5 → 6 → 2 → 3 → 9 → 1 → 4 → 8 → 3 → 7` | groups `[5] [2 6] [3 9 1] [7 3 8 4]`; sizes 2 and 4 reversed |
| `1 → 1 → 0 → 6` | `1 → 0 → 1 → 6` | groups `[1] [1 0] [6]` |
| `1 → 1 → 0 → 6 → 5` | `1 → 0 → 1 → 5 → 6` | groups `[1] [1 0] [6 5]`; last group has 2 nodes |
| `2 → 1` | `2 → 1` | groups `[2] [1]` |

```mermaid
graph LR
    subgraph G1["Group 1 (1 node)"]
    A["5"]
    end
    subgraph G2["Group 2 (2 nodes)"]
    B["2"] --> C["6"]
    end
    subgraph G3["Group 3 (3 nodes)"]
    D["3"] --> E["9"] --> F["1"]
    end
    subgraph G4["Group 4 (4 nodes)"]
    H["7"] --> I["3"] --> J["8"] --> K["4"]
    end
    A --> B
    C --> D
    F --> H
```

---

## Core Concepts

### Concept 1: Group number tells the parity
Group `k` normally holds `k` nodes. So an **even group number means an even length** and an odd group number means an odd length — as long as the group is complete.

### Concept 2: Only the last group is unreliable
Every group except the last is complete. The last group can be shorter, so its **real size** may have a different parity than its group number.

```mermaid
flowchart TD
    A["Group number k"] --> B{"Is it the last group?"}
    B -- No --> C["Real size = k, parity of k is trusted"]
    B -- Yes --> D["Real size may be less than k"]
    D --> E["Compare real size parity with k parity"]
```

| Last group | Real size | Rule would do | Correct action |
|---|---|---|---|
| number 3, size 3 | odd | no reverse | no reverse |
| number 3, size 2 | even | no reverse | **reverse it** |
| number 4, size 4 | even | reverse | reverse |
| number 4, size 3 | odd | reverse | **undo: reverse again** |

### Concept 3: Reverse "n nodes after a node"
A helper that reverses the `n` nodes following a node `before` handles both ends of the group in one call.

```mermaid
flowchart TD
    A["first = before.next"] --> B["Reverse n nodes with prev / curr / next"]
    B --> C["before.next = new head of block"]
    C --> D["first.next = node after the block"]
    D --> E["Return first (new tail of block)"]
```

Reverse of `2 → 3` between `1` and `4`:

```mermaid
graph LR
    subgraph Before
    A1["1"] --> A2["2"] --> A3["3"] --> A4["4"]
    end
    subgraph After
    B1["1"] --> B2["3"] --> B3["2"] --> B4["4"]
    end
```

The returned tail (`2`) becomes the "node before" the next group, so the walk continues naturally.

---

## Approach 1: Group Number + Fix-up

Idea: reverse groups by **group number parity** while walking the list once, then correct the last group if needed.

1. `groupNumber = 0`, `current = head`, `lastOfPreviousGroup = null`.
2. Loop while `current != null`:
   - `groupNumber++`; remember `beforeLastGroup = lastOfPreviousGroup`.
   - Walk up to `groupNumber` nodes, counting real nodes (`count`) and remembering where the group ends.
   - If `groupNumber` is even → `lastOfPreviousGroup = reverse(lastOfPreviousGroup, count)`.
   - Else → `lastOfPreviousGroup` = last node of this group.
   - Store `elementsInPreviousGroup = count`; move `current` to the first node of the next group.
3. After the loop compare:
   - reversed by rule = `groupNumber` is even
   - should be reversed = `elementsInPreviousGroup` is even
   - If they differ → call `reverse(beforeLastGroup, elementsInPreviousGroup)` once more (this reverses an unreversed even group, or undoes a wrongly reversed odd group).
4. Return `head` (group 1 is never reversed, so the head never changes).

```mermaid
flowchart TD
    S["groupNumber++"] --> W["Walk up to groupNumber nodes, count them"]
    W --> E{"groupNumber even?"}
    E -- Yes --> R["reverse(before, count)"]
    E -- No --> K["Just remember the last node"]
    R --> N["current = first node of next group"]
    K --> N
    N --> L{"current != null?"}
    L -- Yes --> S
    L -- No --> F{"Rule parity differs from real size parity?"}
    F -- Yes --> X["reverse last group again"]
    F -- No --> Z["Done"]
    X --> Z
```

---

## Approach 2: Measure Each Group (Bonus)

Skip the fix-up: **measure the real size** of every group right before deciding.

1. `before = head` (group 1 is a single node and is never reversed), `groupNumber = 2`.
2. While `before.next != null`:
   - Walk up to `groupNumber` nodes ahead to get `count`.
   - If `count` is even → `before = reverse(before, count)`.
   - Else → advance `before` by `count` nodes.
   - `groupNumber++`.

Each node is visited about twice (once to measure, once to reverse/skip), still linear.

---

## Worked Examples

### Example 1: `1 → 2 → 3 → 4 → 5` (edge case: last group is short)

Groups: `[1] [2 3] [4 5]`. Group 3 has only 2 nodes.

| Group number | Nodes | Real size | Approach 1 action | List after |
|---|---|---|---|---|
| 1 | `1` | 1 | skip (odd) | `1 2 3 4 5` |
| 2 | `2 3` | 2 | reverse (even) | `1 3 2 4 5` |
| 3 | `4 5` | 2 | skip (odd) | `1 3 2 4 5` |
| fix-up | last group | 2 | rule did not reverse, size is even → reverse | `1 3 2 5 4` |

Result: `1 → 3 → 2 → 5 → 4` ✅

### Example 2: `1 → 1 → 0 → 6` (last group size 1)

Groups: `[1] [1 0] [6]` → only group 2 is reversed → `1 → 0 → 1 → 6` ✅

### Example 3: `1 → 2 → … → 10` (last group is full)

Groups: `[1] [2 3] [4 5 6] [7 8 9 10]`; sizes 2 and 4 reversed.

Result: `1 3 2 4 5 6 10 9 8 7` ✅

### Example 4: a short even-numbered group

For `[1] [2 3] [4 5 6] [7 8 9]`, group 4 has 3 nodes (odd). Approach 1 reverses it by rule (group number is even), and the fix-up reverses it back, so the output is `1 3 2 4 5 6 7 8 9`.

```mermaid
sequenceDiagram
    participant Loop
    participant Group4 as "Group 4 (3 nodes)"
    Loop->>Group4: groupNumber = 4 (even)
    Group4-->>Loop: reversed by rule: 9 8 7
    Loop->>Group4: loop ends, real size = 3 (odd)
    Group4-->>Loop: reverse again: 7 8 9
```

---

## Code

### Approach 1 – Group Number + Fix-up

```java
public static ListNode reverseEvenLengthGroups(ListNode head) {
    int groupNumber = 0;
    ListNode current = head;
    ListNode lastOfPreviousGroup = null;
    ListNode beforeLastGroup = null;
    int elementsInPreviousGroup = 0;

    while (current != null) {
        groupNumber++;
        beforeLastGroup = lastOfPreviousGroup;

        int count = 0;
        ListNode lastInGroup = null;
        ListNode node = current;
        while (node != null && count < groupNumber) {
            lastInGroup = node;
            node = node.next;
            count++;
        }

        if (groupNumber % 2 == 0) {
            lastOfPreviousGroup = reverse(lastOfPreviousGroup, count);
        } else {
            lastOfPreviousGroup = lastInGroup;
        }

        elementsInPreviousGroup = count;
        current = node;
    }

    boolean reversedByRule = groupNumber % 2 == 0;
    boolean shouldReverse = elementsInPreviousGroup % 2 == 0;
    if (reversedByRule != shouldReverse) {
        reverse(beforeLastGroup, elementsInPreviousGroup);
    }
    return head;
}
```

### Helper – reverse `n` nodes after `before`

```java
private static ListNode reverse(ListNode before, int n) {
    ListNode first = before.next;
    ListNode previous = null;
    ListNode current = first;
    while (current != null && n > 0) {
        ListNode next = current.next;
        current.next = previous;
        previous = current;
        current = next;
        n--;
    }
    before.next = previous;
    first.next = current;
    return first;
}
```

### Approach 2 – Measure Each Group

```java
public static ListNode reverseEvenLengthGroups(ListNode head) {
    ListNode before = head;
    int groupNumber = 2;

    while (before.next != null) {
        int count = 0;
        ListNode node = before.next;
        while (node != null && count < groupNumber) {
            node = node.next;
            count++;
        }

        if (count % 2 == 0) {
            before = reverse(before, count);
        } else {
            for (int i = 0; i < count; i++) {
                before = before.next;
            }
        }
        groupNumber++;
    }
    return head;
}
```

### Output of the demo

```text
5 6 2 3 9 1 4 8 3 7
1 0 1 6
1 0 1 5 6
2 1
1 3 2 5 4
1 3 2 4 5 6 10 9 8 7
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| Group number + fix-up | `O(n)` | `O(1)` |
| Measure each group | `O(n)` | `O(1)` |

The last group is processed a second time in Approach 1, but `n + (a fraction of n)` is still `O(n)`.

---

## Tips & Tricks

- Reversing "the `n` nodes after `before`" keeps the links to the previous and next groups correct without special cases.
- The reverse helper returns the **old first node**, which is now the group's tail — exactly the node needed as `before` for the next group.
- Stop the reverse loop on **either** `current == null` **or** `n == 0`; the same two conditions guard the group walk.
- Counting nodes while walking costs nothing extra, so you get the last group's real size for free.
- If reversing a list is not yet comfortable, practise the basic reverse linked list problem first.

---

## Practice Problems

| Problem | Link idea |
|---|---|
| LeetCode 206 – Reverse Linked List | basic reversal |
| LeetCode 92 – Reverse Linked List II | reverse a sub-range |
| LeetCode 25 – Reverse Nodes in k-Group | fixed-size group reversal |
| LeetCode 24 – Swap Nodes in Pairs | groups of size 2 |
| LeetCode 61 – Rotate List | pointer manipulation on lists |

---

## Common Mistakes to Avoid

- **Forgetting to increment the counter** for the group's real size – the final fix-up then uses a stale value.
- **Trusting the group number for the last group** – a short last group may have the opposite parity.
- **Not saving the node before the last group** – without it you cannot reverse the last group again.
- **Forgetting to relink** the tail of a reversed group to the next group, which cuts the list.
- **Reversing group 1** – it has a single node, so it never changes; the head stays the same.

---

## Summary

- Groups have sizes 1, 2, 3, …; reverse each group whose real size is even.
- Group-number parity works for every group except possibly the last one.
- Approach 1: reverse even-numbered groups, then fix the last group if the group-number parity and real-size parity disagree.
- Approach 2: measure each group first, so no fix-up is needed.
- Both run in `O(n)` time with `O(1)` extra space.

