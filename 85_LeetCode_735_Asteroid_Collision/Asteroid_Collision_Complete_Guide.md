# LeetCode 735 – Asteroid Collision

**Video Link:** https://www.youtube.com/watch?v=tPffjUY7-og
**Video Title:** LeetCode 735: Asteroid Collision

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Stack with a `shouldPush` Flag](#approach-1-stack-with-a-shouldpush-flag)
5. [Approach 2: Array and Pointer (Bonus)](#approach-2-array-and-pointer-bonus)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Asteroid_Collision_Complete_Guide.md` – this guide
- `AsteroidCollision.java` – combined demo running both approaches
- `StackWithFlag.java` – standalone stack solution with the `shouldPush` flag
- `ArrayStackSurvivors.java` – standalone array and pointer solution

```powershell
javac StackWithFlag.java
java StackWithFlag
```

---

## Introduction

Asteroids fly along a line, some to the right and some to the left, all at the same speed. When two meet, the smaller one explodes. The survivors are kept in a **stack**: each new asteroid is compared with the top of the stack, which is the closest asteroid on its left.

---

## Problem Statement

You are given an integer array `asteroids`.

- The **absolute value** is the asteroid's size.
- The **sign** is its direction: positive means right, negative means left.
- All asteroids move at the same speed.

When two asteroids meet, the smaller one explodes; if they have the same size, both explode. Asteroids moving in the same direction never meet. Return the state of the asteroids after all collisions.

| `asteroids` | Result | Why |
|---|---|---|
| `[5,10,-5]` | `[5,10]` | `10` and `-5` meet, `-5` explodes |
| `[8,-8]` | `[]` | same size, both explode |
| `[10,2,-5]` | `[10]` | `-5` destroys `2`, then `10` destroys `-5` |

---

## Core Concepts

### Concept 1: Who can collide?
Two asteroids meet only if the left one moves **right** and the right one moves **left**.

| Left (stack top) | Right (current) | Collision? |
|---|---|---|
| positive | positive | no, same direction |
| negative | negative | no, same direction |
| negative | positive | no, they move apart |
| positive | negative | **yes** |

```mermaid
flowchart TD
    A["top, current"] --> B{"top > 0 and current < 0?"}
    B -- Yes --> C["they collide"]
    B -- No --> D["no collision: push current"]
```

### Concept 2: Outcome of a collision
Compare sizes with absolute values.

```mermaid
flowchart TD
    A["top > 0, current < 0"] --> B{"compare |top| and |current|"}
    B -- "|top| < |current|" --> C["top explodes: pop, current continues"]
    B -- "|top| == |current|" --> D["both explode: pop, do not push"]
    B -- "|top| > |current|" --> E["current explodes: do not push"]
```

### Concept 3: The stack holds the survivors
After each asteroid is processed, the stack contains the current survivors in order. The newest asteroid can only hit the top, and if it destroys the top, it may then hit the one below. This is why a **stack** and a **loop** are needed, not a single comparison.

### Concept 4: A destroyed current asteroid is never pushed
A `shouldPush` flag (or `alive`) records whether the current asteroid survived. When it explodes, the loop must stop and the asteroid must not be pushed.

### Concept 5: The stack is already in the right order
Read the stack from bottom to top to get the answer. Do not pop it into the result, because popping would reverse the order.

---

## Approach 1: Stack with a `shouldPush` Flag

For every asteroid `a`:

1. Set `shouldPush = true`.
2. While the stack is not empty, `shouldPush` is true, the top is positive and `a` is negative:
   - If `|top| < |a|`: pop the top (it exploded) and keep looping.
   - Else if `|top| == |a|`: pop the top and set `shouldPush = false` (both exploded).
   - Else: set `shouldPush = false` (`a` exploded).
3. If `shouldPush` is still true, push `a`.

Finally, copy the stack, bottom to top, into an `int[]`.

The video first wrote each case separately, including "same direction" and "top is larger and positive" branches that do nothing. Those branches turn out to be unnecessary: the condition `top > 0 && a < 0` already covers every pair that can collide.

---

## Approach 2: Array and Pointer (Bonus)

The same logic with an `int[]` as the stack and an index `top`:

- push: `stack[++top] = a`
- pop: `top--`
- survivors: `Arrays.copyOf(stack, top + 1)`

This removes boxing and the conversion loop.

---

## Worked Examples

### Example 1: `[5, 10, -5]`

| Asteroid | Stack before | Action | Stack after |
|---|---|---|---|
| `5` | empty | push | `[5]` |
| `10` | `[5]` | top is positive but `10` is not negative, push | `[5, 10]` |
| `-5` | `[5, 10]` | `10 > 5`, `-5` explodes | `[5, 10]` |

Result: `[5, 10]` ✅

### Example 2: `[8, -8]`
- Push `8`.
- `-8` meets `8`: same size, both explode → `[]` ✅

### Example 3: `[10, 2, -5]`

| Asteroid | Stack before | Action | Stack after |
|---|---|---|---|
| `10` | empty | push | `[10]` |
| `2` | `[10]` | push | `[10, 2]` |
| `-5` | `[10, 2]` | `2 < 5`: pop `2`; then `10 > 5`: `-5` explodes | `[10]` |

Result: `[10]` ✅

```mermaid
sequenceDiagram
    participant A as current
    participant S as stack
    A->>S: 10 pushed
    A->>S: 2 pushed
    A->>S: -5 arrives
    S-->>S: 2 explodes, popped
    S-->>A: 10 is larger, -5 explodes
    Note over S: 10
```

### Example 4: `[-2, -1, 1, 2]`
- `-2`, `-1`: pushed (stack empty, then top is negative).
- `1`, `2`: positive, nothing to collide with, pushed.

Result: `[-2, -1, 1, 2]` ✅. Negative asteroids on the left and positive ones on the right move apart and never meet.

### Example 5: a chain of collisions, `[1, 1, -1, -2]`

| Asteroid | Stack before | Action | Stack after |
|---|---|---|---|
| `1` | empty | push | `[1]` |
| `1` | `[1]` | push | `[1, 1]` |
| `-1` | `[1, 1]` | equal size: both explode | `[1]` |
| `-2` | `[1]` | `1 < 2`: pop; stack empty, so push `-2` | `[-2]` |

Result: `[-2]` ✅

### Example 6: `[-2, -2, 1, -2]`
- `-2`, `-2`, `1` are pushed (a positive after negatives never collides with them).
- `-2` meets `1`: `1` explodes. The top is now `-2`, negative, so nothing more happens and `-2` is pushed.

Result: `[-2, -2, -2]` ✅

---

## Code

### Approach 1 – Stack with a flag

```java
public static int[] asteroidCollision(int[] asteroids) {
    Stack<Integer> stack = new Stack<>();
    for (int a : asteroids) {
        boolean shouldPush = true;
        while (!stack.isEmpty() && shouldPush && stack.peek() > 0 && a < 0) {
            int top = stack.peek();
            if (Math.abs(top) < Math.abs(a)) {
                stack.pop();              // top explodes, keep checking
            } else if (Math.abs(top) == Math.abs(a)) {
                stack.pop();              // both explode
                shouldPush = false;
            } else {
                shouldPush = false;       // current explodes
            }
        }
        if (shouldPush) {
            stack.push(a);
        }
    }
    int[] result = new int[stack.size()];
    for (int i = 0; i < result.length; i++) {
        result[i] = stack.get(i);         // bottom to top keeps the original order
    }
    return result;
}
```

### Approach 2 – Array and pointer

```java
public static int[] asteroidCollision(int[] asteroids) {
    int[] stack = new int[asteroids.length];
    int top = -1;
    for (int a : asteroids) {
        boolean alive = true;
        while (alive && a < 0 && top >= 0 && stack[top] > 0) {
            if (stack[top] < -a) {
                top--;                    // top explodes, current continues
            } else {
                if (stack[top] == -a) {
                    top--;                // both explode
                }
                alive = false;            // current explodes
            }
        }
        if (alive) {
            stack[++top] = a;
        }
    }
    return Arrays.copyOf(stack, top + 1);
}
```

### Output of the demo

```text
[5, 10, -5] -> [5, 10] (approaches agree: true)
[8, -8] -> [] (approaches agree: true)
[10, 2, -5] -> [10] (approaches agree: true)
[-2, -1, 1, 2] -> [-2, -1, 1, 2] (approaches agree: true)
[-2, -2, 1, -2] -> [-2, -2, -2] (approaches agree: true)
[1, 1, -1, -2] -> [-2] (approaches agree: true)
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| Stack with flag | `O(n)` | `O(n)` |
| Array and pointer | `O(n)` | `O(n)` |

- Each asteroid is pushed at most once and popped at most once, so the nested loops do `O(n)` work in total.
- The stack, which holds the survivors, takes `O(n)` space. The result array is the output and is not counted as extra space.

---

## Tips & Tricks

- First write every case that comes to mind, make it pass, then simplify. The merged condition `top > 0 && a < 0` replaces several separate branches.
- Only "positive on the left, negative on the right" can collide.
- Use `Math.abs` for sizes, or compare `top` with `-a` since `a` is negative.
- A `while` loop is needed because one big asteroid can destroy many.
- Read the stack from bottom to top to keep the order; popping would reverse it.
- Try the exercise of merging the three outcomes (`<`, `==`, `>`) into fewer branches, as the second approach does.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 1047 – Remove All Adjacent Duplicates In String | stack of survivors |
| LeetCode 2390 – Removing Stars From a String | stack simulation |
| LeetCode 946 – Validate Stack Sequences | stack simulation |
| LeetCode 739 – Daily Temperatures | monotonic stack |
| LeetCode 496 – Next Greater Element I | monotonic stack |
| LeetCode 456 – 132 Pattern | stack with a running value |

---

## Common Mistakes to Avoid

- **Using `if` instead of `while`** – a large asteroid may destroy several in a row.
- **Pushing the current asteroid after it exploded** – after an equal-size collision or a loss to the top, the current asteroid is gone. This is why a flag is needed.
- **Colliding a negative top with a positive current** – they move apart and never meet.
- **Forgetting the equal-size case** – both must be removed.
- **Popping the stack into the result array** – this reverses the order.
- **Allocating the result array before the loop** – the number of survivors is unknown until the end.

---

## Summary

- Keep survivors in a stack; compare each new asteroid with the top.
- Collision only when the top is positive and the current is negative.
- Smaller explodes, equal both explode; a bigger current keeps going and compares with the next top.
- Push the current asteroid only if it survives.
- Time `O(n)`, space `O(n)`.


