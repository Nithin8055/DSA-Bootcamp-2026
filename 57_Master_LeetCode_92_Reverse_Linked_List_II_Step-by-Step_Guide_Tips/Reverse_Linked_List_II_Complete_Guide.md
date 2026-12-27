# LeetCode 92 – Reverse Linked List II

**Video Link:** https://www.youtube.com/watch?v=ykxvY2ZUfM4
**Video Title:** Master LeetCode 92: Reverse Linked List II | Step-by-Step Guide & Tips

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept: Isolate, Reverse, Reconnect](#core-concept-isolate-reverse-reconnect)
4. [Approach: One Pass with Saved Boundary Pointers](#approach-one-pass-with-saved-boundary-pointers)
5. [Edge Cases](#edge-cases)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Reverse_Linked_List_II_Complete_Guide.md` – this guide
- `ReverseLinkedListII.java` – runnable solution with `main`
- `ReverseBetweenPointers.java` – standalone one-pass pointer approach

---

## Introduction
**Reverse Linked List II** extends the basic list reversal: instead of reversing the entire list, only the part **between positions `left` and `right`** (inclusive) is reversed, and the rest stays untouched. The difficulty is not the reversal itself, which is the familiar three-pointer technique, but **reconnecting** the reversed section to the nodes before and after it.

---

## Problem Statement
Given the `head` of a singly linked list and two integers `left` and `right` where `left <= right`, reverse the nodes of the list from position `left` to position `right`, and return the reversed list.

Positions are **1-indexed** (the first node is position 1).

| head | left | right | Output |
|---|---|---|---|
| `1 → 2 → 3 → 4 → 5` | 2 | 4 | `1 → 4 → 3 → 2 → 5` |
| `5` | 1 | 1 | `5` |
| `1 → 2 → 3 → 4 → 5` | 1 | 4 | `4 → 3 → 2 → 1 → 5` |

```mermaid
graph LR
    subgraph Before
    A1["1"] --> A2["2"] --> A3["3"] --> A4["4"] --> A5["5"]
    end
```

```mermaid
graph LR
    subgraph "After (left=2, right=4)"
    B1["1"] --> B4["4"] --> B3["3"] --> B2["2"] --> B5["5"]
    end
```

---

## Core Concept: Isolate, Reverse, Reconnect
Think of the section from `left` to `right` as a **small separate list**:

1. **Walk** to the node at position `left`.
2. **Remember two things** before reversing, because they are needed to stitch the list back together:
   - `pointerToStart` – the node **just before** the window (position `left - 1`), or `null` if the window begins at the head.
   - `start` – the first node of the window (position `left`). After reversal this becomes the **tail** of the reversed section.
3. **Reverse** exactly `right - left + 1` nodes using the standard `previous` / `current` / `next` technique, starting with `previous = null`.
4. **Reconnect**:
   - The node before the window must now point to the **new front** of the reversed section (`previous`).
   - The old first node of the window (`start`, now the tail) must point to the first node **after** the window (`current`).

```mermaid
graph LR
    P["pointerToStart (node before window)"] -.-> S["start (first node of window)"]
    S --> W["... rest of window ..."]
    W --> E["last node of window"]
    E --> N["node after window"]
```

After reversing, the window runs backwards and needs the two reconnections described above:

```mermaid
graph LR
    P["pointerToStart"] -->|"pointerToStart.next = previous"| E["last node of window (new front)"]
    E --> W["... reversed ..."]
    W --> S["start (new tail)"]
    S -->|"start.next = current"| N["node after window"]
```

---

## Approach: One Pass with Saved Boundary Pointers
1. **Early exit:** if `head == null`, `head.next == null`, or `left == right`, there is nothing to reverse → return `head`.
2. Set `current = head` and `previous = null`.
3. **Walk to the window:** move forward `left - 1` times, updating `previous = current` and `current = current.next`. Stop if `current` becomes `null`.
4. Save `pointerToStart = previous` (the node before the window) and `start = current` (first window node).
5. Reset `previous = null` so the reversed section starts fresh, ending in `null` for now.
6. **Reverse** `right - left + 1` nodes: while `current != null` and the counter has not reached the window size:
   - `next = current.next`
   - `current.next = previous`
   - `previous = current`
   - `current = next`
7. **Reconnect:**
   - If `pointerToStart != null`, set `pointerToStart.next = previous` (link the part before the window to the reversed section).
   - Otherwise the window began at the head, so `previous` is the **new head** → `head = previous`.
   - Set `start.next = current` (link the old first window node, now the tail, to the rest of the list).
8. Return `head`.

```mermaid
flowchart TD
    A["if head null or single node or left == right: return head"] --> B["walk left-1 steps, tracking previous"]
    B --> C["pointerToStart = previous, start = current, previous = null"]
    C --> D{"reversed fewer than right-left+1 nodes and current != null?"}
    D -- Yes --> E["next = current.next; current.next = previous; previous = current; current = next"]
    E --> D
    D -- No --> F{"pointerToStart != null?"}
    F -- Yes --> G["pointerToStart.next = previous"]
    F -- No --> H["head = previous"]
    G --> I["start.next = current"]
    H --> I
    I --> J["return head"]
```

---

## Edge Cases
- **Window starts at the head (`left == 1`):** there is no node before the window, so `pointerToStart` is `null`. The reversed section's front (`previous`) becomes the new head of the whole list.
- **Window reaches the end of the list:** after reversing, `current` is `null`, so `start.next = null` correctly ends the list.
- **`left == right`:** reversing a single node changes nothing, so return `head` immediately.
- **Single-node or empty list:** return `head` immediately.

---

## Worked Examples
List `1 → 2 → 3 → 4 → 5`, `left = 2`, `right = 4`.

**Walk to the window** (`left - 1 = 1` step):

| Step | previous | current |
|---|---|---|
| start | null | 1 |
| after 1 step | 1 | 2 |

Save `pointerToStart = 1`, `start = 2`, then reset `previous = null`.

**Reverse 3 nodes** (`right - left + 1 = 3`):

| Iteration | current | next | Action | previous after |
|---|---|---|---|---|
| 1 | 2 | 3 | `2.next = null` | 2 |
| 2 | 3 | 4 | `3.next = 2` | 3 |
| 3 | 4 | 5 | `4.next = 3` | 4 |

Now `current = 5`, `previous = 4`.

**Reconnect:**
- `pointerToStart.next = previous` → `1.next = 4`
- `start.next = current` → `2.next = 5`

Result: `1 → 4 → 3 → 2 → 5`.

**Window at the head**, `1 → 2 → 3 → 4 → 5`, `left = 1`, `right = 4`:

- The walk takes zero steps, so `pointerToStart = null` and `start = 1`.
- Reversing 4 nodes leaves `previous = 4` and `current = 5`.
- `pointerToStart` is `null`, so `head = previous = 4`.
- `start.next = current` → `1.next = 5`.

Result: `4 → 3 → 2 → 1 → 5`.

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

### One-Pass Pointer Approach
```java
public static ListNode reverseBetween(ListNode head, int left, int right) {
    if (head == null || head.next == null || left == right) {
        return head;
    }

    ListNode current = head;
    ListNode previous = null;

    // Walk to the first node of the window (position left).
    for (int i = 1; i < left && current != null; i++) {
        previous = current;
        current = current.next;
    }

    ListNode pointerToStart = previous; // node before the window (or null)
    ListNode start = current;           // first node of the window
    previous = null;

    // Reverse exactly (right - left + 1) nodes.
    for (int i = 0; i < right - left + 1 && current != null; i++) {
        ListNode next = current.next;
        current.next = previous;
        previous = current;
        current = next;
    }

    // Reconnect the reversed section.
    if (pointerToStart != null) {
        pointerToStart.next = previous;
    } else {
        head = previous;
    }
    start.next = current;

    return head;
}
```

Run:
```bash
javac ReverseLinkedListII.java
java ReverseLinkedListII
```
Expected output:
```
1 4 3 2 5
5
4 3 2 1 5
5 4 3 2 1
5 3
1 2 5 4 3
```

---

## Complexity
Let `n` = number of nodes.

| | One-Pass Pointer Approach |
|---|---|
| Time | **O(n)** — at most `right` nodes are visited, in a single left-to-right traversal |
| Space | **O(1)** — only a handful of pointers |

---

## Tips & Tricks
- Save `pointerToStart` and `start` **before** reversing. After reversal they are the only way to reconnect the pieces.
- `start` is the node that ends up as the **tail** of the reversed section, which is why it must point to `current` afterwards.
- Reset `previous = null` before reversing so the reversed section is built as its own list.
- Do not forget the `left == 1` case: no node precedes the window, so the new head changes.
- The reversal loop is the same technique as in Reverse Linked List (LeetCode 206), only bounded by a counter.

---

## Practice Problems
- LeetCode 206 – Reverse Linked List
- LeetCode 25 – Reverse Nodes in k-Group
- LeetCode 24 – Swap Nodes in Pairs
- LeetCode 61 – Rotate List

---

## Common Mistakes to Avoid
- Forgetting to reconnect `start.next` to the node after the window, which cuts off the rest of the list.
- Not handling `left == 1`, leaving the head pointing at the wrong node.
- Using 0-based positions: LeetCode's `left` and `right` are 1-based.
- Reversing too many or too few nodes: the window has exactly `right - left + 1` nodes.
- Not resetting `previous` to `null` before reversing, so the reversed section keeps a link back into the earlier part of the list.

---

## Summary
- Reverse Linked List II reverses only the sublist between positions `left` and `right` (1-indexed).
- Walk to the window, save the node before it (`pointerToStart`) and its first node (`start`), reverse `right - left + 1` nodes, then reconnect both ends.
- If the window starts at the head, the reversed section's front becomes the new head.
- Time: **O(n)**, Space: **O(1)**.

