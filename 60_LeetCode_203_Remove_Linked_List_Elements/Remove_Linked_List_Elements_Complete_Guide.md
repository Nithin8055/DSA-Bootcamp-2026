# LeetCode 203 – Remove Linked List Elements

**Video Link:** https://www.youtube.com/watch?v=WskxWADk6T4
**Video Title:** LeetCode 203. Remove Linked List Elements

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept: Same Idea as Remove Duplicates II](#core-concept-same-idea-as-remove-duplicates-ii)
4. [Approach 1: Previous / Current Pointers (as taught)](#approach-1-previous--current-pointers-as-taught)
5. [Approach 2: Dummy Node (Bonus)](#approach-2-dummy-node-bonus)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Remove_Linked_List_Elements_Complete_Guide.md` – this guide
- `RemoveLinkedListElements.java` – runnable solution with `main` (both approaches)
- `RemoveElementsPreviousCurrent.java` – standalone previous/current approach
- `RemoveElementsDummyNode.java` – standalone dummy-node approach

---

## Introduction
This problem is a simplified cousin of **Remove Duplicates from Sorted List II (LeetCode 82)**. There, the value to remove had to be **discovered** (a run of equal neighbours). Here the value to remove is **given** as an input, so the same "skip a run and reconnect" logic applies without comparing a node to its neighbour.

---

## Problem Statement
Given the `head` of a linked list and an integer `val`, remove **all** nodes whose value equals `val`, and return the new head.

| head | val | Output |
|---|---|---|
| `1 → 2 → 6 → 3 → 4 → 5 → 6` | 6 | `1 → 2 → 3 → 4 → 5` |
| `[]` | 1 | `[]` |
| `7 → 7 → 7 → 7` | 7 | `[]` |
| `1 → 2 → 3` | 4 | `1 → 2 → 3` (nothing to remove) |

```mermaid
graph LR
    subgraph Before
    A1["1"] --> A2["2"] --> A3["6"] --> A4["3"] --> A5["4"] --> A6["5"] --> A7["6"]
    end
```

```mermaid
graph LR
    subgraph "After (val = 6)"
    B1["1"] --> B2["2"] --> B3["3"] --> B4["4"] --> B5["5"]
    end
```

---

## Core Concept: Same Idea as Remove Duplicates II
Remove Duplicates II asked: "is `current.val` equal to `current.next.val`?" Here the question becomes simply: **"is `current.val` equal to `val`?"** Everything else stays the same:

- If the node matches, **skip** it (and any matching nodes that follow), then reconnect the last kept node (`previous`) to the first non-matching node.
- If it does not match, it is kept: advance `previous` and `current` together.
- If the removed nodes are at the front, the **head changes**.

No `current.next` null check is needed for the comparison any more, because only `current.val` is read.

---

## Approach 1: Previous / Current Pointers (as taught)
1. Set `current = head` and `previous = null` (`previous` is the last kept node).
2. Loop **while** `current != null`:
   - If `current.val == val`:
     - Inner loop: **while** `current != null && current.val == val`, set `current = current.next`.
     - Reconnect: if `previous != null`, `previous.next = current`; otherwise `head = current`.
   - Else: `previous = current`, `current = current.next`.
3. Return `head`.

```mermaid
flowchart TD
    A["current != null?"] -- No --> Z["return head"]
    A -- Yes --> Q{"current.val == val?"}
    Q -- Yes --> S["skip all nodes while current.val == val"]
    S --> R{"previous != null?"}
    R -- Yes --> L["previous.next = current"]
    R -- No --> H["head = current"]
    L --> A
    H --> A
    Q -- No --> K["previous = current; current = current.next"]
    K --> A
```

---

## Approach 2: Dummy Node (Bonus)
A common alternative removes the special case for the head. Create a **dummy node** whose `next` is `head`, and let `previous` start on the dummy:

1. `dummy = new ListNode(0)`, `dummy.next = head`, `previous = dummy`.
2. Loop **while** `previous.next != null`:
   - If `previous.next.val == val`, unlink it: `previous.next = previous.next.next` (do **not** advance `previous`).
   - Else advance: `previous = previous.next`.
3. Return `dummy.next`.

Because `previous` always has a real node to attach to (the dummy, at worst), removing the head needs no separate branch.

---

## Worked Examples
**Approach 1**, list `1 → 2 → 6 → 3 → 4 → 5 → 6`, `val = 6`:

| Step | previous | current | `current.val == 6`? | Action |
|---|---|---|---|---|
| 1 | null | 1 | no | `previous = 1`, `current = 2` |
| 2 | 1 | 2 | no | `previous = 2`, `current = 6` |
| 3 | 2 | 6 | yes | skip `6`, `current = 3`; `2.next = 3` |
| 4 | 2 | 3 | no | `previous = 3`, `current = 4` |
| 5 | 3 | 4 | no | `previous = 4`, `current = 5` |
| 6 | 4 | 5 | no | `previous = 5`, `current = 6` |
| 7 | 5 | 6 | yes | skip `6`, `current = null`; `5.next = null` |

Result: `1 → 2 → 3 → 4 → 5`.

**Approach 1**, list `7 → 7 → 7 → 7`, `val = 7`:

| Step | previous | current | Action |
|---|---|---|---|
| 1 | null | 7 | match; skip all four `7`s, `current = null`; `previous` is null, so `head = null` |

Result: empty list.

**Approach 2** (dummy node), list `6 → 1 → 2`, `val = 6`:

| Step | previous | previous.next | Match? | Action |
|---|---|---|---|---|
| 1 | dummy | 6 | yes | `dummy.next = 1` |
| 2 | dummy | 1 | no | `previous = 1` |
| 3 | 1 | 2 | no | `previous = 2` |
| 4 | 2 | null | loop ends | return `dummy.next` = `1` |

Result: `1 → 2`.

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

### Approach 1 – Previous / Current
```java
public static ListNode removeElementsPreviousCurrent(ListNode head, int val) {
    ListNode current = head;
    ListNode previous = null;

    while (current != null) {
        if (current.val == val) {
            while (current != null && current.val == val) {
                current = current.next;
            }
            if (previous != null) {
                previous.next = current;
            } else {
                head = current;
            }
        } else {
            previous = current;
            current = current.next;
        }
    }
    return head;
}
```

### Approach 2 – Dummy Node
```java
public static ListNode removeElementsDummyNode(ListNode head, int val) {
    ListNode dummy = new ListNode(0);
    dummy.next = head;
    ListNode previous = dummy;

    while (previous.next != null) {
        if (previous.next.val == val) {
            previous.next = previous.next.next;
        } else {
            previous = previous.next;
        }
    }
    return dummy.next;
}
```

Run:
```bash
javac RemoveLinkedListElements.java
java RemoveLinkedListElements
```
Expected output:
```
1 2 3 4 5
(empty)
(empty)
1 2 3
1 2
1 1
```

---

## Complexity
Let `n` = number of nodes.

| | Previous / Current | Dummy Node |
|---|---|---|
| Time | **O(n)** — each node is visited once | **O(n)** — each node is visited once |
| Space | **O(1)** — a few pointers | **O(1)** — one extra dummy node |

---

## Tips & Tricks
- If you already solved Remove Duplicates II, reuse its code: replace the duplicate check with `current.val == val`.
- When the removed nodes are at the start of the list, the head must change (or use a dummy node so it never needs special handling).
- Do not move `previous` forward after unlinking a node: the next node may also need removing.
- An empty list needs no special case; both loops simply never run.

---

## Practice Problems
- LeetCode 82 – Remove Duplicates from Sorted List II
- LeetCode 83 – Remove Duplicates from Sorted List
- LeetCode 237 – Delete Node in a Linked List
- LeetCode 19 – Remove Nth Node From End of List

---

## Common Mistakes to Avoid
- Forgetting to update `head` when the first node(s) match `val`.
- Advancing `previous` after a removal, which can leave consecutive matching nodes in the list.
- Using `current.next.val` for the check (a leftover from the duplicates problem); here the comparison is with the given `val`.
- Returning the original `head` after it was removed.

---

## Summary
- Remove Linked List Elements deletes every node equal to a given value.
- It is the Remove Duplicates II technique with `current.val == val` as the test.
- Use `previous` / `current` pointers (changing `head` if needed), or a dummy node to avoid the head special case.
- Time: **O(n)**, Space: **O(1)**.

