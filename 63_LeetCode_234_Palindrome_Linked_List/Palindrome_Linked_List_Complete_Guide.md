# LeetCode 234 - Palindrome Linked List

**Video Link:** https://www.youtube.com/watch?v=IZ6e4QrYVyk
**Video Title:** LeetCode 234: Palindrome Linked List

---

## Table of Contents
1. [Introduction](#introduction)
2. [Files in this Module](#files-in-this-module)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Reverse the Second Half (Optimal)](#approach-1-reverse-the-second-half-optimal)
5. [Approach 2: Recursion](#approach-2-recursion)
6. [Examples](#examples)
7. [Complexity Analysis](#complexity-analysis)
8. [Tips & Tricks](#tips--tricks)
9. [Practice Problems](#practice-problems)
10. [Summary](#summary)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)

---

## Introduction

Given the head of a singly linked list, return `true` if it reads the same forwards and backwards.

- `1 -> 2 -> 2 -> 1` is a palindrome.
- `1 -> 2` is not.

---

## Files in this Module

| File | Purpose |
|------|---------|
| `PalindromeLinkedList.java` | Combined demo running both approaches |
| `PalindromeReverseHalf.java` | Standalone: middle + reverse, O(1) space |
| `PalindromeRecursive.java` | Standalone: recursion, O(n) space |

```powershell
javac PalindromeReverseHalf.java
java PalindromeReverseHalf
```

---

## Core Concepts

### Two-pointer idea from arrays

For arrays and strings, use a left pointer moving forward and a right pointer moving backward, comparing as they meet.

```mermaid
graph LR
    L["left"] --> A["1"] --- B["2"] --- C["2"] --- D["1"]
    R["right"] --> D
```

### The linked-list problem

A singly linked list only moves forward and we only hold `head`, so there is no backward pointer (no tail reference). We must create a "tail-side" view of the list.

---

## Approach 1: Reverse the Second Half (Optimal)

```mermaid
flowchart TD
    A["Find middle with slow and fast"] --> B["Reverse list after middle"]
    B --> C["Compare head and reversed head node by node"]
    C --> D{"Any mismatch?"}
    D -->|yes| E["return false"]
    D -->|no| F["return true"]
```

### Step 1: Find the middle

Use a dummy node pointing to head. `slow` starts at the dummy, `fast` at head. Move `slow` by 1 and `fast` by 2. The `fast != null && fast.next != null` check prevents a null pointer exception.

```mermaid
graph LR
    D["dummy (slow)"] --> N1["1 (fast)"] --> N2["2"] --> N3["2"] --> N4["1"]
```

For `1 -> 2 -> 2 -> 1`, `slow` ends on the first `2`.

### Step 2: Reverse after the middle

Start `current = slow.next`, `prev = null`. For each node: save `next`, point `current.next` to `prev`, then move `prev` and `current` forward.

```mermaid
graph LR
    A["1"] --> B["2 (slow)"] --> C["2"]
    D["1 (prev, new tail view)"] --> C
    C --> NULL["null"]
```

After reversing, the second half is `1 -> 2 -> null`, and `prev` is its head - this works as the tail pointer.

### Step 3: Compare

```java
while (prev != null) {
    if (head.val != prev.val) return false;
    prev = prev.next;
    head = head.next;
}
return true;
```

Only the reversed half's length is checked, so the middle needs no special handling for odd-length lists.

### Full code

```java
public static boolean isPalindrome(ListNode head) {
    ListNode dummy = new ListNode(0);
    dummy.next = head;
    ListNode slow = dummy;
    ListNode fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }

    ListNode prev = null;
    ListNode current = slow.next;
    while (current != null) {
        ListNode next = current.next;
        current.next = prev;
        prev = current;
        current = next;
    }

    while (prev != null) {
        if (head.val != prev.val) return false;
        prev = prev.next;
        head = head.next;
    }
    return true;
}
```

---

## Approach 2: Recursion

Recursion lets us visit nodes in reverse order (as the call stack unwinds). Keep a field `left` starting at `head`. Each returning node acts as the tail pointer and is compared with `left`; then `left` moves forward.

```mermaid
sequenceDiagram
    participant H as helper(1)
    participant H2 as helper(2)
    participant H3 as helper(2')
    participant H4 as helper(1')
    participant N as helper(null)
    H->>H2: call
    H2->>H3: call
    H3->>H4: call
    H4->>N: call
    N-->>H4: true
    H4-->>H3: left 1 == 1' then left moves
    H3-->>H2: left 2 == 2' then left moves
    H2-->>H: left 2' vs 2, then left moves
    H-->>H: left 1' vs 1, result true
```

```java
private static ListNode left;

public static boolean isPalindrome(ListNode head) {
    left = head;
    return helper(head);
}

private static boolean helper(ListNode node) {
    if (node == null) return true;
    boolean smallAnswer = helper(node.next);
    if (!smallAnswer) return false;
    if (left.val != node.val) return false;
    left = left.next;
    return true;
}
```

`left` is a class field so both methods can share it. This does unnecessary comparisons past the middle (it checks the whole list), but it is still correct.

---

## Examples

### Dry run: `1 -> 2 -> 2 -> 1` (reverse approach)

| Phase | State |
|-------|-------|
| After middle search | `slow` = first `2` |
| After reversal | first half `1 -> 2`, reversed half `1 -> 2` |
| Compare 1 vs 1 | equal |
| Compare 2 vs 2 | equal, `prev` becomes null |
| Result | `true` |

### Expected output

```text
[1, 2, 2, 1] -> reverse: true, recursive: true
[1, 2] -> reverse: false, recursive: false
[1, 2, 3, 2, 1] -> reverse: true, recursive: true
[1, 2, 3, 4] -> reverse: false, recursive: false
[1] -> reverse: true, recursive: true
```

---

## Complexity Analysis

| Approach | Time | Space |
|----------|------|-------|
| Reverse second half | O(n) | O(1) |
| Recursion | O(n) | O(n) - call stack |

The reverse approach is the best answer; recursion is a follow-up if the interviewer asks.

---

## Tips & Tricks

- This combines two earlier problems: finding the middle (LeetCode 876) and reversing a list (LeetCode 206).
- If the interviewer disallows modifying the list, reverse the half again after comparing to restore it.
- Return early on the first mismatch.

---

## Practice Problems

1. Restore the original list after the palindrome check.
2. LeetCode 876: Middle of the Linked List.
3. LeetCode 206: Reverse Linked List.
4. LeetCode 125: Valid Palindrome (string version).

---

## Summary

- A singly linked list has no backward movement, so make a tail-side view.
- Find the middle, reverse the second half, then compare from both ends.
- Time O(n), space O(1); recursion works but uses O(n) stack.

---

## Common Mistakes to Avoid

- Forgetting `fast.next != null` in the loop (null pointer exception).
- Overwriting `current.next` before saving the next node while reversing.
- Forgetting `new` when creating the dummy node.
- Making `left` a local variable in recursion so it cannot be shared.
- Comparing the whole list after reversing instead of stopping when the reversed half ends.

