# LeetCode 1436 – Destination City

**Video Link:** https://www.youtube.com/watch?v=sGpHKfZ0r94
**Video Title:** LeetCode 1436 Solution in Hindi | Destination City Solution | Leetcode Bootcamp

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
- `Destination_City_Complete_Guide.md` – this guide
- `DestinationCity.java` – runnable solution with `main`

---

## Introduction
A simple `HashSet` problem. Paths form a straight line of cities; the destination is the one city with **no outgoing path**.

---

## Problem Statement
`paths[i] = [cityA, cityB]` means there is a direct path from `cityA` to `cityB`. The paths form a line graph (no loops). Return the **destination city**: the city with no outgoing path to any other city.

| Input | Output |
|---|---|
| `[["London","New York"],["New York","Lima"],["Lima","Sao Paulo"]]` | `"Sao Paulo"` |
| `[["B","C"],["D","B"],["C","A"]]` | `"A"` |
| `[["A","Z"]]` | `"Z"` |

---

## Core Concept
A city with an outgoing path appears at **index 0** (the "from" position) of some pair. The destination never does.

So:
1. Collect every **starting city** (`path[0]`) into a set.
2. Find the **ending city** (`path[1]`) that is **not** in that set.

```mermaid
graph LR
    B --> C
    D --> B
    C --> A
    A -. "no outgoing path" .-> X["destination"]
```

In the second example, the starting cities are `{B, D, C}`. Among endings `C, B, A`, only `A` is missing from that set, so `A` is the answer.

---

## Algorithm

```mermaid
flowchart TD
    A["Create empty set: starts"] --> B["For each path: starts.add(path[0])"]
    B --> C["For each path"]
    C --> D{"starts contains path[1]?"}
    D -- No --> E["return path[1]"]
    D -- Yes --> C
```

---

## Worked Example
`paths = [["B","C"],["D","B"],["C","A"]]`

Pass 1 – build the set of starting cities:

| Path | starts after |
|---|---|
| B → C | {B} |
| D → B | {B, D} |
| C → A | {B, D, C} |

Pass 2 – check each ending city:

| Path | Ending | In starts? |
|---|---|---|
| B → C | C | yes |
| D → B | B | yes |
| C → A | A | **no → return "A"** |

---

## Code

```java
public static String destCity(List<List<String>> paths) {
    Set<String> starts = new HashSet<>();
    for (List<String> path : paths) {
        starts.add(path.get(0));
    }
    for (List<String> path : paths) {
        if (!starts.contains(path.get(1))) {
            return path.get(1);
        }
    }
    return "";
}
```

Run:
```bash
javac DestinationCity.java
java DestinationCity
```
Expected output:
```
Sao Paulo
A
Z
```

---

## Complexity
| | Complexity |
|---|---|
| Time | **O(n)** – two passes over the paths; `contains` is O(1) on average |
| Space | **O(n)** – the set holds up to n starting cities |

---

## Tips & Tricks
- "Node with no outgoing edge" → set of sources, then look for a node outside it.
- The mirror problem ("source city with no incoming path") uses a set of endings.
- Alternative: a single set of all endings, then remove every starting city; the single remaining city is the answer.

---

## Practice Problems
- LeetCode 997 – Find the Town Judge
- LeetCode 2225 – Find Players With Zero or One Losses
- LeetCode 1584 – Min Cost to Connect All Points (graph warm-up)
- LeetCode 2092 – Find All People With Secret (graph follow-up)

---

## Common Mistakes to Avoid
- Adding the **ending** cities to the set instead of the starting ones.
- Returning a starting city rather than an ending city.
- Forgetting a `return` after the loop (the compiler requires one even though valid input always returns inside the loop).
- Comparing strings with `==` instead of using `equals` or a `HashSet`.

---

## Summary
- Destination city = never appears as a starting city.
- Put all starting cities in a `HashSet`, then return the ending city not in it.
- Time O(n), space O(n).

