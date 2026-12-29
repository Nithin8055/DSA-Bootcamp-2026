# LeetCode 496 – Next Greater Element I

**Video Link:** https://www.youtube.com/watch?v=3yI79Pujcf4
**Video Title:** LeetCode 496: Next Greater Element I

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Brute Force](#approach-1-brute-force)
5. [Approach 2: Index Map + Scan](#approach-2-index-map--scan)
6. [Approach 3: Monotonic Stack + Map](#approach-3-monotonic-stack--map)
7. [Worked Examples](#worked-examples)
8. [Code](#code)
9. [Complexity](#complexity)
10. [Tips & Tricks](#tips--tricks)
11. [Practice Problems](#practice-problems)
12. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
13. [Summary](#summary)

**Files in this module**
- `Next_Greater_Element_I_Complete_Guide.md` – this guide
- `NextGreaterElementI.java` – combined demo running all three approaches
- `BruteForceSearch.java` – standalone brute force solution
- `IndexMapSearch.java` – standalone index map + scan solution
- `MonotonicStackMap.java` – standalone `O(n + m)` monotonic stack solution

```powershell
javac MonotonicStackMap.java
java MonotonicStackMap
```

---

## Introduction

For each value of a small array `nums1`, find its **next greater element** inside a bigger array `nums2`: the first larger value to its right. The brute force approach works, but the same job is done in one pass with a **monotonic decreasing stack** — the same idea used in the Daily Temperatures problem.

---

## Problem Statement

The next greater element of `x` in an array is the first element **to the right of `x`** that is greater than `x`. You get two arrays with **distinct** values, where `nums1` is a **subset** of `nums2`. For every `nums1[i]`, find its position in `nums2` and return its next greater element there, or `-1` if there is none.

| `nums1` | `nums2` | Result |
|---|---|---|
| `[4, 1, 2]` | `[1, 3, 4, 2]` | `[-1, 3, -1]` |
| `[2, 4]` | `[1, 2, 3, 4]` | `[3, -1]` |
| `[3, 4, 5]` | `[3, 1, 4, 2, 5, 7]` | `[4, 5, 7]` |

```mermaid
flowchart LR
    A["4 in nums2: nothing on the right"] --> A1["-1"]
    B["1 in nums2: right side is 3, 4, 2"] --> B1["3"]
    C["2 in nums2: nothing on the right"] --> C1["-1"]
```

---

## Core Concepts

### Concept 1: Only elements to the right of the match count
A larger value that sits **before** the element in `nums2` is ignored. First locate the element in `nums2`, then look only at what follows it.

### Concept 2: No next greater element → `-1`
If nothing to the right is bigger (or nothing is to the right at all), the answer is `-1`. Filling the result array with `-1` up front handles this automatically, because an unset slot would otherwise stay `0`.

### Concept 3: It is the "next greater element" pattern
Finding the next greater element for **every** element of an array is exactly the monotonic stack pattern. Here it is applied to all of `nums2`, and `nums1` only does lookups.

### Concept 4: Monotonic decreasing stack
Keep a stack whose values decrease from bottom to top. When a new value is **bigger** than the top, it is the top's next greater element, so the top is popped and its answer is recorded.

```mermaid
flowchart TD
    S["for each value in nums2"] --> P{"stack not empty and top < value?"}
    P -- Yes --> R["pop top, map[top] = value"]
    R --> P
    P -- No --> U["push value"]
    U --> N["next value"]
```

### Concept 5: Leftovers have no answer
After the loop, the values still on the stack never met a bigger value to their right. They map to `-1`, which `getOrDefault(x, -1)` gives for free.

---

## Approach 1: Brute Force

1. Create `result` of length `nums1.length`, filled with `-1`.
2. For each `nums1[i]`, scan `nums2`:
   - When `nums2[j] == nums1[i]`, set `found = true`.
   - If `found` and `nums2[j] > nums1[i]`, store `nums2[j]` in `result[i]` and `break`.
3. Reset `found` for each new `nums1[i]` (declare it inside the outer loop).

```mermaid
flowchart TD
    A["take nums1[i]"] --> B["scan nums2 from the left"]
    B --> C{"nums2[j] == nums1[i]?"}
    C -- Yes --> D["found = true"]
    C -- No --> E{"found and nums2[j] > nums1[i]?"}
    D --> E
    E -- Yes --> F["result[i] = nums2[j], break"]
    E -- No --> G["j++"]
    G --> C
```

Time `O(n * m)`, space `O(1)` extra.

---

## Approach 2: Index Map + Scan

Searching for `nums1[i]` in `nums2` is wasted effort. Store `value -> index` of `nums2` in a `HashMap` once, then start scanning right at `index + 1`, with no `found` flag.

It is slightly better, but the scan to the right can still be long, so the worst case remains `O(n * m)`, and the map adds `O(m)` space.

---

## Approach 3: Monotonic Stack + Map

1. Create an empty `Map<Integer, Integer> nextGreater` and an empty stack.
2. For each `value` in `nums2`:
   - While the stack is not empty and `stack.peek() < value`, pop it and store `nextGreater[popped] = value`.
   - Push `value`.
3. For each `nums1[i]`, `result[i] = nextGreater.getOrDefault(nums1[i], -1)`.

Because all values are distinct, a value is a safe map key.

```mermaid
sequenceDiagram
    participant Loop as nums2 values
    participant Stack
    participant Map
    Loop->>Stack: 3 arrives, stack empty, push 3
    Loop->>Stack: 1 arrives, 3 > 1, push 1
    Loop->>Stack: 4 arrives, pop 1
    Stack->>Map: 1 -> 4
    Loop->>Stack: pop 3
    Stack->>Map: 3 -> 4
    Loop->>Stack: push 4
```

---

## Worked Examples

### Example 1: `nums1 = [4, 1, 2]`, `nums2 = [1, 3, 4, 2]`

| `nums2` value | Popped (→ answer) | Stack after (bottom → top) |
|---|---|---|
| 1 | – | `1` |
| 3 | `1` → 3 | `3` |
| 4 | `3` → 4 | `4` |
| 2 | – | `4, 2` |

Map: `{1: 3, 3: 4}`. Leftovers `4` and `2` have no entry.

Lookups: `4 → -1`, `1 → 3`, `2 → -1` → **`[-1, 3, -1]`** ✅

### Example 2: `nums1 = [3, 4, 5]`, `nums2 = [3, 1, 4, 2, 5, 7]`

| `nums2` value | Popped (→ answer) | Stack after (bottom → top) |
|---|---|---|
| 3 | – | `3` |
| 1 | – | `3, 1` |
| 4 | `1` → 4, `3` → 4 | `4` |
| 2 | – | `4, 2` |
| 5 | `2` → 5, `4` → 5 | `5` |
| 7 | `5` → 7 | `7` |

Lookups: `3 → 4`, `4 → 5`, `5 → 7` → **`[4, 5, 7]`** ✅

### Example 3: `nums1 = [2, 4]`, `nums2 = [1, 2, 3, 4]`

Each value pops the one before it (`1→2`, `2→3`, `3→4`); `4` stays on the stack.
Lookups: `2 → 3`, `4 → -1` → **`[3, -1]`** ✅

---

## Code

### Approach 1 – Brute Force

```java
public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
    int[] result = new int[nums1.length];
    Arrays.fill(result, -1);

    for (int i = 0; i < nums1.length; i++) {
        boolean found = false;
        for (int j = 0; j < nums2.length; j++) {
            if (nums1[i] == nums2[j]) {
                found = true;
            }
            if (found && nums2[j] > nums1[i]) {
                result[i] = nums2[j];
                break;
            }
        }
    }
    return result;
}
```

### Approach 2 – Index Map + Scan

```java
public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
    Map<Integer, Integer> indexOf = new HashMap<>();
    for (int i = 0; i < nums2.length; i++) {
        indexOf.put(nums2[i], i);
    }

    int[] result = new int[nums1.length];
    Arrays.fill(result, -1);

    for (int i = 0; i < nums1.length; i++) {
        for (int j = indexOf.get(nums1[i]) + 1; j < nums2.length; j++) {
            if (nums2[j] > nums1[i]) {
                result[i] = nums2[j];
                break;
            }
        }
    }
    return result;
}
```

### Approach 3 – Monotonic Stack + Map

```java
public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
    Map<Integer, Integer> nextGreater = new HashMap<>();
    Deque<Integer> stack = new ArrayDeque<>();

    for (int value : nums2) {
        while (!stack.isEmpty() && stack.peek() < value) {
            nextGreater.put(stack.pop(), value);
        }
        stack.push(value);
    }

    int[] result = new int[nums1.length];
    for (int i = 0; i < nums1.length; i++) {
        result[i] = nextGreater.getOrDefault(nums1[i], -1);
    }
    return result;
}
```

### Output of the demo

```text
[4, 1, 2] in [1, 3, 4, 2] -> [-1, 3, -1] (all approaches agree: true)
[2, 4] in [1, 2, 3, 4] -> [3, -1] (all approaches agree: true)
[3, 4, 5] in [3, 1, 4, 2, 5, 7] -> [4, 5, 7] (all approaches agree: true)
[1, 3, 5, 2, 4] in [6, 5, 4, 3, 2, 1, 7] -> [7, 7, 7, 7, 7] (all approaches agree: true)
```

---

## Complexity

With `n = nums1.length` and `m = nums2.length`:

| Approach | Time | Space |
|---|---|---|
| Brute force | `O(n * m)` | `O(1)` extra |
| Index map + scan | `O(n * m)` | `O(m)` |
| Monotonic stack + map | `O(n + m)` | `O(m)` |

In the stack solution every value of `nums2` is pushed once and popped at most once, so the loop is `O(m)`; the final lookups are `O(n)`. The result array is not counted as extra space. Since `n <= m`, the time can also be written as `O(m)`.

---

## Tips & Tricks

- "Next greater element" → **monotonic decreasing stack**.
- Process the **bigger array** (`nums2`) with the stack; use `nums1` only for lookups.
- Record the answer **at pop time**: the value that causes the pop is the answer.
- Use `getOrDefault(x, -1)` so values left on the stack need no extra cleanup loop.
- Distinct values make a `HashMap` keyed by value safe.
- Introduce a map to avoid repeated searching — useful, but it does not by itself improve the worst-case time.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 739 – Daily Temperatures | monotonic stack, distance to next greater |
| LeetCode 503 – Next Greater Element II | circular array, iterate twice |
| LeetCode 556 – Next Greater Element III | next permutation of digits |
| LeetCode 901 – Online Stock Span | monotonic stack, previous greater |
| LeetCode 84 – Largest Rectangle in Histogram | monotonic stack on bar heights |

---

## Common Mistakes to Avoid

- **Forgetting to fill the result with `-1`** – unset entries stay `0`.
- **Not resetting `found`** for each `nums1[i]` in the brute force version.
- **Using a larger value that appears before the element** – only the right side counts.
- **Keeping an increasing stack** – it must be decreasing, so pop while `top < value`.
- **Pushing before popping** – first pop all smaller values, then push the current one.
- **Calling `indexOf.get(...)` on a missing key** – safe here only because `nums1` is a subset of `nums2`.

---

## Summary

- Each `nums1` value needs the first larger value to its right in `nums2`.
- Brute force and index-map approaches are `O(n * m)`.
- A monotonic decreasing stack over `nums2` finds every next greater element in one pass, storing results in a map.
- Answer `nums1` by lookup, defaulting to `-1`. Time `O(n + m)`, space `O(m)`.

