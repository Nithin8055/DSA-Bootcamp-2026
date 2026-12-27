# LeetCode 141 – Linked List Cycle

**Video Link:** https://www.youtube.com/watch?v=ZOoSl72MBfY
**Video Title:** Linked List Cycle - Floyd's Tortoise and Hare - Leetcode 141

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Approach 1: HashSet (Visited Nodes)](#approach-1-hashset-visited-nodes)
4. [Approach 2: Floyd's Tortoise and Hare](#approach-2-floyds-tortoise-and-hare)
5. [Why Floyd's Algorithm Works (Proof)](#why-floyds-algorithm-works-proof)
6. [Worked Example](#worked-example)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Linked_List_Cycle_Complete_Guide.md` – this guide
- `LinkedListCycle.java` – runnable solution with `main` (both approaches)
- `LinkedListCycleHashSet.java` – standalone HashSet approach
- `LinkedListCycleFloyd.java` – standalone Floyd's Tortoise and Hare approach

---

## Introduction
A normal (acyclic) linked list always ends at `null`. In a **cyclic** linked list, some node's `next` pointer loops back to an earlier node instead of terminating, so a naive traversal would run forever. This problem asks us to simply **detect** whether such a cycle exists — without needing to find where it starts.

---

## Problem Statement
Given the `head` of a linked list, determine if the linked list has a **cycle** in it.

There is a cycle if, by continuously following the `next` pointer, you eventually reach a node that was already visited.

- Return `true` if the linked list has a cycle.
- Return `false` otherwise.

```mermaid
graph LR
    N1["1"] --> N2["2"] --> N3["3"] --> N4["4"] --> N5["5"] --> N2
```
*A cyclic list: node `5` points back to node `2` instead of `null`.*

```mermaid
graph LR
    A1["1"] --> A2["2"] --> A3["3"] --> A4["4"] --> A5["5"] --> A6["null"]
```
*An acyclic list: the last node correctly points to `null`.*

---

## Approach 1: HashSet (Visited Nodes)
The most intuitive idea: remember every node you have already visited. If you ever land on a node you've seen before, a cycle exists.

1. Create an empty `Set<ListNode> visited`.
2. Walk the list with a pointer `curr = head`.
3. At each step, if `visited` already **contains** `curr`, a cycle is confirmed → return `true`.
4. Otherwise, add `curr` to `visited` and move `curr = curr.next`.
5. If `curr` becomes `null`, the list ended cleanly → return `false`.

```mermaid
flowchart TD
    S["curr = head"] --> Q{"curr == null?"}
    Q -- Yes --> F["return false"]
    Q -- No --> C{"visited contains curr?"}
    C -- Yes --> T["return true"]
    C -- No --> A["visited.add(curr); curr = curr.next"]
    A --> Q
```

This works correctly, but an interviewer will usually reject it for using **O(n) extra space** — storing a reference to every node visited. The goal is to solve it with **O(1) space**.

---

## Approach 2: Floyd's Tortoise and Hare
Also called **Floyd's Cycle Detection Algorithm**, this technique uses two pointers moving at different speeds instead of extra memory:

- **Slow pointer** (tortoise): moves **one** step at a time (`slow = slow.next`).
- **Fast pointer** (hare): moves **two** steps at a time (`fast = fast.next.next`).

Both start at `head` and move simultaneously:

1. If `fast` or `fast.next` becomes `null` while moving, the list has an end → **no cycle**, return `false`.
2. If at any point `slow == fast` (they point to the exact same node), the faster pointer has **lapped** the slower one inside a loop → **cycle exists**, return `true`.

```mermaid
flowchart TD
    S["slow = head, fast = head"] --> Q{"fast != null AND fast.next != null?"}
    Q -- No --> F["return false (no cycle)"]
    Q -- Yes --> M["slow = slow.next; fast = fast.next.next"]
    M --> E{"slow == fast?"}
    E -- Yes --> T["return true (cycle found)"]
    E -- No --> Q
```

No extra data structure is used — only two pointer variables — giving **O(1) space**.

---

## Why Floyd's Algorithm Works (Proof)
Imagine the cycle as a loop of `k` nodes that the slow and fast pointers have both entered. At every iteration:

- `slow` advances by **1** step.
- `fast` advances by **2** steps.

So the **gap** between `fast` and `slow` (measured going forward around the loop) shrinks by exactly **1** node per iteration, because `fast` closes in on `slow` at a relative speed of `2 - 1 = 1`.

```mermaid
graph LR
    subgraph "Iteration 1"
    A1["slow"] --- B1["... gap = 4 ..."] --- C1["fast"]
    end
```

```mermaid
graph LR
    subgraph "Iteration 2 (gap shrinks by 1)"
    A2["slow"] --- B2["... gap = 3 ..."] --- C2["fast"]
    end
```

Since the gap starts as some finite number and strictly decreases by 1 each iteration (while both pointers stay inside the bounded cycle), it **must eventually reach 0** — meaning `slow` and `fast` land on the exact same node. This guarantees that if a cycle exists, the two pointers are mathematically certain to meet; they can never "jump past" each other because the gap only ever changes by 1 at a time.

If there is **no** cycle, `fast` simply reaches the real end of the list (`null`) before any meeting can happen, which is exactly the terminating condition checked in the loop.

---

## Worked Example
List: `1 → 2 → 3 → 4 → 5 → 2` (node `5` points back to node `2`, forming a cycle of length 4: `2→3→4→5→2`).

| Step | slow | fast | slow == fast? |
|---|---|---|---|
| start | 1 | 1 | — |
| 1 | 2 | 3 | no |
| 2 | 3 | 5 | no |
| 3 | 4 | 4 (3 → 4 → 5 → 2 → 3 → 4) | **yes → cycle found** |

Acyclic list: `1 → 2 → 3 → 4 → 5 → null`.

| Step | slow | fast | fast / fast.next null? |
|---|---|---|---|
| start | 1 | 1 | no |
| 1 | 2 | 3 | no |
| 2 | 3 | 5 | no |
| 3 | 4 | fast.next is null | **yes → return false** |

---

## Code

### ListNode definition
```java
class ListNode {
    int val;
    ListNode next;
    ListNode(int x) {
        val = x;
        next = null;
    }
}
```

### Approach 1 – HashSet
```java
public static boolean hasCycleHashSet(ListNode head) {
    Set<ListNode> visited = new HashSet<>();
    ListNode curr = head;
    while (curr != null) {
        if (visited.contains(curr)) {
            return true;
        }
        visited.add(curr);
        curr = curr.next;
    }
    return false;
}
```

### Approach 2 – Floyd's Tortoise and Hare
```java
public static boolean hasCycleFloyd(ListNode head) {
    ListNode slow = head;
    ListNode fast = head;

    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
        if (slow == fast) {
            return true;
        }
    }
    return false;
}
```

Run:
```bash
javac LinkedListCycle.java
java LinkedListCycle
```
Expected output:
```
true
false
true
false
```

---

## Complexity
Let `n` = number of nodes in the list.

| | Approach 1 (HashSet) | Approach 2 (Floyd's) |
|---|---|---|
| Time | **O(n)** — each node visited once | **O(n)** — fast pointer covers the list (and at most one extra lap inside the cycle) before meeting slow |
| Space | **O(n)** — stores a reference to every visited node | **O(1)** — only two pointer variables, regardless of list size |

Floyd's algorithm is strictly better on space while matching the HashSet approach on time, which is why it's the preferred interview answer.

---

## Tips & Tricks
- Always check `fast != null && fast.next != null` **before** calling `fast.next.next` — in that order — to avoid a `NullPointerException`.
- Starting both pointers at `head` is fine (unlike finding the cycle's *start node*, which needs a slightly different setup after detection).
- Comparing nodes with `==` is correct here — we want **reference equality** (same node object), not value equality.
- This exact two-pointer idea generalizes to other problems: finding the middle of a linked list, detecting duplicate numbers via an implicit "linked list" over array indices (LeetCode 287), and more.

---

## Practice Problems
- LeetCode 142 – Linked List Cycle II (find where the cycle begins)
- LeetCode 287 – Find the Duplicate Number
- LeetCode 876 – Middle of the Linked List
- LeetCode 234 – Palindrome Linked List

---

## Common Mistakes to Avoid
- Checking `fast.next != null` **before** `fast != null` — this order causes a `NullPointerException` when `fast` is already `null`.
- Using `.equals()` instead of `==` to compare `slow` and `fast` — node equality here should be by reference.
- Moving `fast` by two steps without first checking that both `fast` and `fast.next` exist.
- Using the HashSet approach in an interview without acknowledging that Floyd's algorithm achieves the same result with O(1) space.

---

## Summary
- A linked list has a cycle if following `next` pointers never reaches `null`.
- **HashSet approach:** track every visited node; seeing a repeat means a cycle — O(n) time, O(n) space.
- **Floyd's Tortoise and Hare:** a slow pointer (1 step) and a fast pointer (2 steps) are guaranteed to meet inside a cycle because their gap shrinks by exactly 1 node every iteration — O(n) time, **O(1) space**.
- If `fast` (or `fast.next`) reaches `null` first, there is no cycle.

