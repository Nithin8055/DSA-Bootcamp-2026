# LeetCode 2260: Minimum Consecutive Cards to Pick Up — Complete Guide

**Video Link:** https://www.youtube.com/watch?v=7Tj_efuDAvU
**Video Title:** LeetCode 2260 Solution in Hindi (Minimum Consecutive Cards to Pick Up Solution in Hindi)

---

## Table of Contents
1. [Problem Statement](#problem-statement)
2. [Core Concept: Last-Seen-Index Map](#core-concept-last-seen-index-map)
3. [Algorithm Walkthrough](#algorithm-walkthrough)
4. [Worked Example](#worked-example)
5. [Complexity Analysis](#complexity-analysis)
6. [Edge Cases](#edge-cases)
7. [Code](#code)
8. [Tips & Tricks](#tips--tricks)
9. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
10. [Practice Problems](#practice-problems)
11. [Summary](#summary)

---

## Problem Statement

You are given an integer array `cards`, where `cards[i]` represents the value of the `i`-th card. A pair of cards is **matching** if the cards have the **same value**. Return the **minimum number of consecutive cards** you have to pick up to have a matching pair among the picked cards. If it is impossible to ever have a matching pair, return `-1`.

```
Example 1:
Input:  cards = [3,4,2,3,4,7]
Output: 4
Explanation: Picking up cards[0..3] = [3,4,2,3] gives a matching pair of 3s.
This is the shortest consecutive run that contains any matching pair.

Example 2:
Input:  cards = [1,0,5,3]
Output: -1
Explanation: There is no way to pick up a consecutive group of cards
that contains two cards with the same value - every value is unique.
```

In plain words: find the **shortest window of consecutive array positions** such that the value at its first position **equals** the value at its last position (and no shorter such window exists anywhere in the array).

---

## Core Concept: Last-Seen-Index Map

This problem combines two ideas already seen earlier in this series: the **"have I seen this before?"** hash-lookup technique (from *First Letter to Appear Twice*) and **tracking positions**, not just presence.

Here, a plain `Set` isn't quite enough — knowing *that* a value repeated isn't sufficient; the **distance** between the two occurrences is exactly what's being minimized. So instead of a `Set<Integer>`, use a `Map<Integer, Integer>` that remembers, for every value seen so far, the **index of its most recent occurrence**.

```mermaid
flowchart TD
    A["Scan cards left to right, index i"] --> B{"Has cards[i] been seen before?"}
    B -->|no| C["lastSeen.put(cards[i], i) - remember this position"]
    B -->|yes, at index j| D["Candidate answer: i - j + 1"]
    D --> E["Update lastSeen.put(cards[i], i) - refresh to the NEWEST index"]
    C --> F["Move to next index"]
    E --> F
```

The critical detail: **every time a value is seen, its map entry is refreshed to the current index** — not just the first time. This guarantees that whenever a future match is found for that value, it's compared against the **closest previous occurrence**, which is always the one that produces the **shortest** possible consecutive run for that pair.

---

## Algorithm Walkthrough

1. **Initialize** an empty `Map<Integer, Integer> lastSeen` and `minLen = Integer.MAX_VALUE` (a sentinel representing "no match found yet").
2. **Loop** `i` from `0` to `cards.length - 1`, reading `value = cards[i]`:
   - **Check:** if `lastSeen.containsKey(value)` is `true`, retrieve `j = lastSeen.get(value)` — the most recent earlier index where `value` appeared. Compute the candidate length `i - j + 1` and update `minLen = Math.min(minLen, i - j + 1)`.
   - **Always refresh:** regardless of whether a match was found, set `lastSeen.put(value, i)` — the map must always hold the *latest* index for every value.
3. **Return:** if `minLen` is still `Integer.MAX_VALUE` after the loop, no matching pair was ever found — return `-1`. Otherwise, return `minLen`.

```mermaid
flowchart TD
    S["lastSeen = new HashMap<>(); minLen = MAX_VALUE"] --> C{"i < cards.length ?"}
    C -->|no| CHK{"minLen == MAX_VALUE ?"}
    CHK -->|yes| Z["return -1"]
    CHK -->|no| RET["return minLen"]
    C -->|yes| V["value = cards[i]"]
    V --> H{"lastSeen.containsKey(value) ?"}
    H -->|yes| U["j = lastSeen.get(value); minLen = min(minLen, i-j+1)"]
    H -->|no| P["lastSeen.put(value, i)"]
    U --> P2["lastSeen.put(value, i)"]
    P --> INC["i++"]
    P2 --> INC
    INC --> C
```

Notice that `lastSeen.put(value, i)` runs **unconditionally** at the end of every iteration — whether the `if` branch ran or not, the map always ends up holding the current index for `value`.

---

## Worked Example

`cards = [3, 4, 2, 3, 4, 7]`

```
idx:    0  1  2  3  4  5
value:  3  4  2  3  4  7
```

Initialize `lastSeen = {}`, `minLen = MAX_VALUE`.

| i | value | in lastSeen? | candidate length | minLen after | lastSeen after |
|---|---|---|---|---|---|
| 0 | 3 | no | — | MAX | `{3:0}` |
| 1 | 4 | no | — | MAX | `{3:0, 4:1}` |
| 2 | 2 | no | — | MAX | `{3:0, 4:1, 2:2}` |
| 3 | 3 | yes, `j=0` | `3-0+1=4` | **4** | `{3:3, 4:1, 2:2}` |
| 4 | 4 | yes, `j=1` | `4-1+1=4` | 4 (no improvement) | `{3:3, 4:4, 2:2}` |
| 5 | 7 | no | — | 4 | `{3:3, 4:4, 2:2, 7:5}` |

Loop ends. `minLen = 4` (not the sentinel) → **return `4`**, matching the subarray `[3,4,2,3]`.

```mermaid
graph LR
    A["3 -> new, remember idx 0"] --> B["4 -> new, remember idx 1"]
    B --> C["2 -> new, remember idx 2"]
    C --> D["3 -> match at idx 0! len=4 (best so far), refresh idx to 3"]
    D --> E["4 -> match at idx 1! len=4 (tied), refresh idx to 4"]
    E --> F["7 -> new, remember idx 5"]
    F --> G["Final answer: 4"]
```

---

## Complexity Analysis

| Aspect | Complexity | Explanation |
|---|---|---|
| Time | **O(n)** | `n = cards.length`. Every index is visited exactly once, and both `containsKey`/`get` and `put` run in O(1) average time on a `HashMap`. |
| Space | **O(min(n, V))** | where `V` is the number of distinct values that could appear in `cards`. The map holds at most one entry per distinct value seen so far — in the worst case (all values distinct), this grows up to `O(n)`; but it can never exceed the number of distinct possible values either. |

---

## Edge Cases

- **No duplicates anywhere** (e.g. `[1,0,5,3]`): `lastSeen.containsKey(value)` is always `false`, so `minLen` is never updated and stays at its sentinel `Integer.MAX_VALUE` — correctly returns `-1`.
- **Adjacent duplicate values** (e.g. `[5,5,...]`): the match is found immediately with `j = i - 1`, giving the smallest possible length of `2` — the algorithm doesn't need any special-casing for adjacency, since `i - j + 1` naturally evaluates to `2` here.
- **A value repeats more than twice** (e.g. `[3,4,2,3,4,7]` where both `3` and `4` repeat): because `lastSeen` is refreshed on **every** occurrence (not just the first), later repeats are always compared against the **nearest** prior occurrence — guaranteeing the shortest possible window is found for that value, not an artificially longer one from an outdated index.
- **Array of length `0` or `1`**: no pair can ever exist, so the loop either doesn't run or runs once without ever finding a match — correctly returns `-1`.

---

## Code

See `MinimumConsecutiveCardsToPickUp.java` in this module for the full, runnable solution (method `minimumCardPickup`), including both worked examples above printed from `main`.

```
javac MinimumConsecutiveCardsToPickUp.java
java MinimumConsecutiveCardsToPickUp
```

---

## Tips & Tricks

- Whenever a problem asks for the **shortest distance between two equal/matching elements**, reach for a `Map<value, mostRecentIndex>` instead of a plain `Set` — a `Set` only answers "has this appeared?", while a `Map` can also answer "where did it most recently appear?", which is exactly what's needed to compute a distance.
- **Always refresh the map entry to the current index**, even when a match is found — this is what guarantees every future comparison uses the *nearest* prior occurrence, producing the true minimum distance rather than an artificially larger one from a stale, older index.
- Seed the running minimum with `Integer.MAX_VALUE` (not `0` or a negative number) so that a single `Math.min(...)` expression works correctly throughout, and so "no match found" is cleanly distinguishable from any real answer at the end.
- This "map from value to most recent index" pattern generalizes directly to any "nearest matching element" problem — e.g. nearest repeated element to the left, or minimum distance between two specific target values in an array.

---

## Common Mistakes to Avoid

❌ Only storing a value's index the **first** time it's seen (e.g. using `putIfAbsent` instead of `put`) — this would compare every later repeat against the very first occurrence instead of the nearest one, producing a length that's too large (or missing a shorter valid window entirely).
❌ Seeding the running minimum with `0` — since `0` would incorrectly look like "the best length found so far" from the very first comparison, when it actually means "nothing found yet."
❌ Forgetting to refresh the map entry when `containsKey` is `false` — every value, matched or not, must have its current index recorded so that a *future* repeat (if any) can find it.
❌ Confusing this with a **subarray sum/count** problem and reaching for a sliding window — this problem isn't about growing/shrinking a window based on an accumulating total; it's purely about tracking the most recent position of each value.

---

## Practice Problems

1. **LeetCode 2351 — First Letter to Appear Twice**: a simpler cousin using a `Set` instead of a `Map`, since only "has this been seen?" matters there, not "how far back?"
2. **LeetCode 1 — Two Sum**: uses the same "map from value to index" technique, but looks up the *complement* of the current value instead of the value itself.
3. **LeetCode 219 — Contains Duplicate II**: asks whether there exist two equal elements within a given maximum distance `k` — directly reuses this module's "map of most recent index per value" pattern, adding a distance-bound check.

---

## Summary

- A `Map<Integer, Integer>` tracks the **most recent index** at which each card value was seen while scanning left to right.
- Whenever a value repeats, the candidate answer is `currentIndex - previousIndex + 1`; tracking the minimum across all such candidates gives the shortest consecutive run containing a matching pair.
- The map entry for every value must be **refreshed on every occurrence** (not just the first) so that future matches are always compared against the nearest prior occurrence.
- Seeding the running minimum with `Integer.MAX_VALUE` lets a single `Math.min` work throughout, and cleanly signals "no match found" (`-1`) if it's still the sentinel at the end.
- Runs in **O(n) time** and **O(min(n, V)) space** (where `V` is the number of distinct possible values).
- Both worked examples (`[3,4,2,3,4,7]` and `[1,0,5,3]`) confirm the implementation's output matches the expected answers (`4` and `-1`).

