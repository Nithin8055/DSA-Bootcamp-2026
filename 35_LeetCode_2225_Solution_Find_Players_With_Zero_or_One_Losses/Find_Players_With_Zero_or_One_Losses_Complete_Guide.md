# LeetCode 2225 – Find Players With Zero or One Losses

**Video Link:** https://www.youtube.com/watch?v=2aDDqu1CI4U
**Video Title:** LeetCode 2225 Solution in Hindi | Find Players With Zero or One Losses Solution in Hindi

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
- `Find_Players_With_Zero_or_One_Losses_Complete_Guide.md` – this guide
- `PlayersWithZeroOrOneLosses.java` – runnable solution with `main`

---

## Introduction
A straightforward frequency-map problem: count how many matches each player has lost, then bucket players by loss count. Nothing more than a loop, a `HashMap` and sorting.

---

## Problem Statement
`matches[i] = [winner, loser]` describes one match (no draws). Return a list `answer` of two lists:
1. `answer[0]` – all players that have **never lost** a match.
2. `answer[1]` – all players that have lost **exactly one** match.

Both lists must be in **increasing order**. Only players who played at least one match are considered.

Example: `matches = [[1,3],[2,3],[3,6],[5,6],[5,7],[4,5],[4,8],[4,9],[10,4],[10,9]]`
→ `[[1,2,10],[4,5,7,8]]`

---

## Core Concept
Use a map `player → number of losses`.

For each match:
- **Winner**: make sure the player exists in the map (put `0` if absent, keep the old value otherwise).
- **Loser**: increase their count by 1.

Registering winners with 0 is what makes players who never lose appear in the map at all.

```mermaid
flowchart LR
    M["match [w, l]"] --> W["losses[w] = old value or 0"]
    M --> L["losses[l] = old value + 1"]
```

---

## Algorithm

```mermaid
flowchart TD
    A["Build map: player to losses"] --> B["For each player in map"]
    B --> C{"losses == 0?"}
    C -- Yes --> D["add to zeroLoss"]
    C -- No --> E{"losses == 1?"}
    E -- Yes --> F["add to oneLoss"]
    E -- No --> G["ignore"]
    D --> H["Sort both lists"]
    F --> H
    G --> H
    H --> I["return [zeroLoss, oneLoss]"]
```

The sort is needed because `HashMap` key order isn't guaranteed.

---

## Worked Example
`matches = [[2,3],[1,3],[5,4],[6,4]]`

| Match | Map after |
|---|---|
| [2,3] | {2:0, 3:1} |
| [1,3] | {1:0, 2:0, 3:2} |
| [5,4] | {1:0, 2:0, 3:2, 5:0, 4:1} |
| [6,4] | {1:0, 2:0, 3:2, 5:0, 4:2, 6:0} |

- Zero losses: 1, 2, 5, 6
- Exactly one loss: none

Answer: `[[1,2,5,6],[]]`

---

## Code

```java
public static List<List<Integer>> findWinners(int[][] matches) {
    Map<Integer, Integer> losses = new HashMap<>();
    for (int[] match : matches) {
        int winner = match[0], loser = match[1];
        losses.put(winner, losses.getOrDefault(winner, 0));
        losses.put(loser, losses.getOrDefault(loser, 0) + 1);
    }
    List<Integer> zeroLoss = new ArrayList<>();
    List<Integer> oneLoss = new ArrayList<>();
    for (int player : losses.keySet()) {
        int count = losses.get(player);
        if (count == 0) zeroLoss.add(player);
        else if (count == 1) oneLoss.add(player);
    }
    Collections.sort(zeroLoss);
    Collections.sort(oneLoss);
    List<List<Integer>> answer = new ArrayList<>();
    answer.add(zeroLoss);
    answer.add(oneLoss);
    return answer;
}
```

Run:
```bash
javac PlayersWithZeroOrOneLosses.java
java PlayersWithZeroOrOneLosses
```
Expected output:
```
[[1, 2, 10], [4, 5, 7, 8]]
[[1, 2, 5, 6], []]
```

---

## Complexity
| | Complexity |
|---|---|
| Time | **O(n log n)** – O(n) map building and scan, O(n log n) sorting (n = unique players) |
| Space | **O(n)** – the map (the output lists are part of the answer) |

---

## Tips & Tricks
- Use a `TreeMap` to get sorted keys directly and skip the explicit sorts.
- Alternative: use an `int[]` of size `100001` (player ids are bounded) initialised to `-1` for "not played"; scanning it in index order yields sorted output in O(max id).
- `getOrDefault` keeps the "add if absent" logic compact.

---

## Practice Problems
- LeetCode 997 – Find the Town Judge
- LeetCode 1512 – Number of Good Pairs
- LeetCode 1207 – Unique Number of Occurrences
- LeetCode 2215 – Find the Difference of Two Arrays

---

## Common Mistakes to Avoid
- Only recording losers – players with zero losses would be missing.
- Overwriting the winner's count with `0` instead of keeping the old value (a player can win after losing).
- Forgetting to sort the result lists.
- Counting wins instead of losses.

---

## Summary
- Map each player to their loss count; winners are registered with 0.
- Bucket into "0 losses" and "1 loss", then sort both.
- Time O(n log n), space O(n).

