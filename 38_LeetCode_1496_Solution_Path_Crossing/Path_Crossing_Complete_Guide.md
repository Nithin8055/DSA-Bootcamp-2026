# LeetCode 1496 – Path Crossing

**Video Link:** https://www.youtube.com/watch?v=JBVoo3sI-a0
**Video Title:** LeetCode 1496 Solution in Hindi | Path Crossing | Leetcode Bootcamp

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept](#core-concept)
4. [Algorithm](#algorithm)
5. [Worked Example](#worked-example)
6. [Code](#code)
7. [Complexity](#complexity)
8. [Tips & Tricks](#tips--tricks)
9. [Practice Problems](#practice-problems)
10. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
11. [Summary](#summary)

**Files in this module**
- `Path_Crossing_Complete_Guide.md` – this guide
- `PathCrossing.java` – runnable solution with `main`

---

## Introduction
Walk along a path described by direction letters and report whether you ever return to a point you've already visited. Store visited coordinates in a `HashSet`.

---

## Problem Statement
`path` is a string of `'N'`, `'S'`, `'E'`, `'W'`. Starting at `(0, 0)`, each character moves one unit north, south, east or west. Return `true` if the path crosses itself at any point (visits the same coordinate twice), otherwise `false`.

| Input | Output | Why |
|---|---|---|
| `"NES"` | false | (0,0) → (0,1) → (1,1) → (1,0): all distinct |
| `"NESWW"` | true | revisits (0,0) after `NESW` |
| `"NS"` | true | goes up, then back to (0,0) |

---

## Core Concept
A crossing means the **same coordinate appears twice**. So:

1. Track the current position `(x, y)`.
2. After every move, form a key such as `"x,y"`.
3. If the key is already in the set → crossing found. Otherwise add it.

Direction mapping:

| Char | Effect |
|---|---|
| `N` | `y++` |
| `S` | `y--` |
| `E` | `x++` |
| `W` | `x--` |

```mermaid
graph TD
    O["(0,0)"] -- N --> A["(0,1)"]
    A -- E --> B["(1,1)"]
    B -- S --> C["(1,0)"]
    C -- W --> O2["(0,0) again: crossing"]
```

Two integers can't be put directly in a `HashSet<Integer>`, so encode them as one string `x + "," + y`.

---

## Algorithm

```mermaid
flowchart TD
    S["x = 0, y = 0; visited = {'0,0'}"] --> L{"More characters?"}
    L -- No --> F["return false"]
    L -- Yes --> M["Update x or y by direction"]
    M --> K["key = x + ',' + y"]
    K --> Q{"key in visited?"}
    Q -- Yes --> T["return true"]
    Q -- No --> A["visited.add(key)"]
    A --> L
```

---

## Worked Example
`path = "NESWW"`

| Step | Move | (x, y) | Already visited? | visited after |
|---|---|---|---|---|
| start | – | (0,0) | – | {0,0} |
| 1 | N | (0,1) | no | {0,0; 0,1} |
| 2 | E | (1,1) | no | {0,0; 0,1; 1,1} |
| 3 | S | (1,0) | no | {…; 1,0} |
| 4 | W | (0,0) | **yes → return true** | – |

---

## Code

```java
public static boolean isPathCrossing(String path) {
    Set<String> visited = new HashSet<>();
    int x = 0, y = 0;
    visited.add(x + "," + y);
    for (char c : path.toCharArray()) {
        if (c == 'N') y++;
        else if (c == 'S') y--;
        else if (c == 'E') x++;
        else x--;
        String coordinate = x + "," + y;
        if (visited.contains(coordinate)) return true;
        visited.add(coordinate);
    }
    return false;
}
```

Run:
```bash
javac PathCrossing.java
java PathCrossing
```
Expected output:
```
false
true
true
true
false
```

---

## Complexity
| | Complexity |
|---|---|
| Time | **O(n)** – one pass; set operations are O(1) on average |
| Space | **O(n)** – up to n + 1 distinct coordinates stored |

---

## Tips & Tricks
- Seed the set with the starting point `(0,0)`; without it, `"NS"` returns the wrong answer.
- Encode a pair as one key: a string `"x,y"`, or a `long` such as `x * 100003L + y`.
- `add` returns `false` if the element already existed, so `if (!visited.add(key)) return true;` combines check and insert.

---

## Practice Problems
- LeetCode 657 – Robot Return to Origin
- LeetCode 874 – Walking Robot Simulation
- LeetCode 1041 – Robot Bounded In Circle
- LeetCode 202 – Happy Number (cycle detection with a set)

---

## Common Mistakes to Avoid
- Forgetting to add `(0,0)` before the loop (the video's first submission failed for this reason).
- Adding the position to the set **before** checking it, which always reports a crossing.
- Building keys without a separator (`1` + `11` and `11` + `1` both give `"111"`).
- Mixing up directions (`N`/`S` change `y`, `E`/`W` change `x`).

---

## Summary
- Simulate the walk and record each coordinate in a `HashSet`.
- A repeated coordinate means the path crosses itself.
- Include the start `(0,0)` in the set from the beginning.
- Time O(n), space O(n).

