# LeetCode 209: Minimum Size Subarray Sum — Complete Guide

**Video Link:** https://www.youtube.com/watch?v=xBZfV0OBmLY
**Video Title:** LeetCode 209: Minimum Size Subarray Sum

---

## Table of Contents
1. [Problem Statement](#problem-statement)
2. [Core Concept: Variable-Size Sliding Window](#core-concept-variable-size-sliding-window)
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

Given an array of **positive integers** `nums` and a positive integer `target`, return the **minimal length** of a contiguous subarray whose sum is **greater than or equal to** `target`. If there is no such subarray, return `0` instead.

```
Example 1:
Input:  target = 7, nums = [2,3,1,2,4,3]
Output: 2
Explanation: The subarray [4,3] has sum 7 >= target, and length 2 is the smallest possible.

Example 2:
Input:  target = 4, nums = [1,4,4]
Output: 1
Explanation: The subarray [4] already has sum >= 4.

Example 3:
Input:  target = 11, nums = [1,1,1,1,1,1,1,1]
Output: 0
Explanation: The sum of all 8 elements is only 8, which never reaches 11.

Example 4:
Input:  target = 11, nums = [1,2,3,4,5]
Output: 3
Explanation: The subarray [3,4,5] has sum 12 >= 11, and length 3 is the smallest possible.
```

In plain words: find the **shortest** window of consecutive elements whose total is at least `target`. If `target` is so large that even the sum of the entire array falls short, the answer is `0` — there's simply no subarray that qualifies.

---

## Core Concept: Variable-Size Sliding Window

This problem introduces the **grow-then-shrink** flavor of sliding window — the window's length is **not fixed** (unlike a fixed-`k` window); it expands and contracts based on a condition.

The core idea: keep adding elements from the right to grow the window's running sum (`window`). The moment `window` becomes "good enough" (`>= target`), that window is a *candidate* answer — but it might not be the *shortest* one, so greedily shrink it from the left (removing elements one at a time) for as long as it **stays** good enough, recording the length at every single step along the way. Once shrinking would make the sum fall below `target`, stop shrinking and go back to growing from the right.

```mermaid
flowchart TD
    A["window = 0; result = n + 1 (sentinel); left = 0"] --> B{"More elements? (right < n)"}
    B -->|no| F["Return 0 if result still == n+1, else result"]
    B -->|yes| C["window += nums[right] (grow)"]
    C --> D{"window >= target ?"}
    D -->|no| B
    D -->|yes| E["result = min(result, right - left + 1)"]
    E --> G["window -= nums[left]; left++ (shrink)"]
    G --> D
```

Because `nums` contains only **positive integers**, shrinking the window (removing an element) can only ever *decrease* the sum, never increase it — this monotonic relationship is exactly what makes the "grow, then shrink while still good" strategy correct and efficient (this would **not** work directly if negative numbers were allowed).

---

## Algorithm Walkthrough

1. **Initialize:** `window = 0` (running sum of the current subarray), `left = 0` (left edge of the window), and `result = n + 1` where `n = nums.length` — a sentinel value **larger than any valid subarray length** could ever be.
2. **Grow:** loop `right` from `0` to `n - 1`, adding `nums[right]` to `window` on each iteration.
3. **Shrink while good:** after every addition, **while** `window >= target`:
   - Update `result = Math.min(result, right - left + 1)` — `right - left + 1` is the current window's length.
   - Remove `nums[left]` from `window` and advance `left++` — try an even shorter window.
4. **Return:** once the outer loop finishes, check whether `result` is still the sentinel `n + 1`. If so, the window was **never** good enough even once, so return `0`. Otherwise return `result`, the minimum length found.

```mermaid
flowchart TD
    S["n = nums.length; window=0; result=n+1; left=0"] --> C{"right < n ?"}
    C -->|no| CHK{"result == n+1 ?"}
    CHK -->|yes| Z["return 0"]
    CHK -->|no| RET["return result"]
    C -->|yes| ADD["window += nums[right]"]
    ADD --> W{"window >= target ?"}
    W -->|no| INC["right++"]
    INC --> C
    W -->|yes| UPD["result = min(result, right-left+1)"]
    UPD --> SUB["window -= nums[left]; left++"]
    SUB --> W
```

Note the `while` loop (not `if`) at the shrink step — the window may stay "good enough" through **several** consecutive shrinks in a row, and each one is a chance at an even shorter answer.

---

## Worked Example

`target = 7`, `nums = [2, 3, 1, 2, 4, 3]` (`n = 6`)

```
idx:   0  1  2  3  4  5
val:   2  3  1  2  4  3
```

Initialize `window = 0`, `result = 7` (sentinel `n + 1 = 7`), `left = 0`.

| right | add nums[right] | window | window >= 7 ? | action |
|---|---|---|---|---|
| 0 | +2 | 2 | no | grow |
| 1 | +3 | 5 | no | grow |
| 2 | +1 | 6 | no | grow |
| 3 | +2 | 8 | **yes** | `result = min(7, 3-0+1)=4`; shrink: `window -= nums[0]=2 -> 6`, `left=1` |
| 3 | (shrink check) | 6 | no | stop shrinking, continue growing |
| 4 | +4 | 10 | **yes** | `result = min(4, 4-1+1)=4`; shrink: `window -= nums[1]=3 -> 7`, `left=2` |
| 4 | (shrink check) | 7 | **yes** | `result = min(4, 4-2+1)=3`; shrink: `window -= nums[2]=1 -> 6`, `left=3` |
| 4 | (shrink check) | 6 | no | stop shrinking |
| 5 | +3 | 9 | **yes** | `result = min(3, 5-3+1)=3`; shrink: `window -= nums[3]=2 -> 7`, `left=4` |
| 5 | (shrink check) | 7 | **yes** | `result = min(3, 5-4+1)=2`; shrink: `window -= nums[4]=4 -> 3`, `left=5` |
| 5 | (shrink check) | 3 | no | stop shrinking |

Loop ends (`right` reaches `n`). `result = 2` (not the sentinel) → **return `2`**, matching the subarray `[4, 3]`.

```mermaid
graph LR
    A["window grows: 2 -> 5 -> 6 -> 8 (len 4, first candidate)"] --> B["shrink to 6 (not enough)"]
    B --> C["grow to 10 (len 4) -> shrink to 7 (len 3) -> shrink to 6"]
    C --> D["grow to 9 (len 3) -> shrink to 7 (len 2, best!) -> shrink to 3"]
    D --> E["Final answer: 2"]
```

---

## Complexity Analysis

| Aspect | Complexity | Explanation |
|---|---|---|
| Time | **O(n)** | Although the shrink step uses a `while` loop nested inside the `for` loop, `left` only ever moves **forward** and never resets — across the entire run, `left` advances at most `n` times in total (same for `right`). This is the classic **amortized O(n)** sliding-window analysis: the total number of pointer moves is bounded by `2n`, not `n²`. |
| Space | **O(1)** | Only a handful of `int` variables (`window`, `result`, `left`, `right`, `n`) are used — no extra arrays or data structures are allocated. |

---

## Edge Cases

- **No subarray reaches `target`** (e.g. `target = 11` on `[1,1,1,1,1,1,1,1]`, whose total sum is only `8`): the `while (window >= target)` condition never triggers, so `result` stays at its sentinel `n + 1` the whole time — correctly returns `0` at the end.
- **A single element already meets `target`** (e.g. `target = 4` on `[1,4,4]`): the shrink loop can bring the window down to length `1` immediately once it reaches an element on its own `>= target` — answer is `1`.
- **The entire array is needed** (e.g. `target` equal to the full array's sum): the window only becomes "good enough" once `right` reaches the very last index, and shrinking from the left immediately drops below `target` — answer equals `n`.
- **Why `n + 1` and not `0` as the sentinel:** seeding `result = 0` would be wrong, because `0` would then incorrectly look like "the best length found so far" throughout every `Math.min` comparison, when it actually represents "nothing found yet." Using `n + 1` (a value one larger than any real subarray's length can ever be) keeps every `Math.min` comparison honest, and is distinguishable from any real answer at the end.

---

## Code

See `MinimumSizeSubarraySum.java` in this module for the full, runnable solution (method `minSubArrayLen`), including all four worked examples above printed from `main`.

```
javac MinimumSizeSubarraySum.java
java MinimumSizeSubarraySum
```

---

## Tips & Tricks

- Whenever a problem asks for the **shortest/longest subarray satisfying some sum/count condition**, think "variable-size sliding window": grow from the right to make the condition true, then greedily shrink from the left for as long as the condition *stays* true, recording the best length at every valid step.
- This "grow, then shrink-while-still-good" pattern **only works safely when all values are positive** — positivity guarantees that removing an element from the window can only shrink the sum, never grow it, which is what makes the greedy shrink correct.
- Seed the result with a **sentinel value just outside the range of valid answers** (here, `n + 1`) rather than `0` — this lets a single `Math.min(...)` expression handle every update correctly, and a simple equality check at the end distinguishes "found nothing" from "found a real answer."
- Use a `while` loop (not `if`) for the shrink step — the window can remain valid through multiple consecutive shrinks, and each one is a chance at a shorter subarray.

---

## Common Mistakes to Avoid

❌ Seeding `result = 0` (or leaving it uninitialized at `0`) and never special-casing "not found" — since every valid subarray length is `>= 1`, a leftover `0` would be silently (and incorrectly) treated as the best length right from the start.
❌ Using `if (window >= target)` instead of `while (window >= target)` for the shrink step — this would miss shorter windows that are still reachable by multiple consecutive shrinks after a single growth step.
❌ Forgetting to subtract `nums[left]` from `window` when shrinking — this leaves `window` permanently too large, so the "is it still good?" check becomes meaningless.
❌ Applying this exact approach to arrays containing **negative numbers** — the greedy shrink is unsound there, since removing a negative element could make the sum *larger*, breaking the monotonic assumption this technique depends on.

---

## Practice Problems

1. **LeetCode 3 — Longest Substring Without Repeating Characters**: the same "grow, then shrink while invalid" skeleton, but shrinking while a character count condition is *violated* instead of *satisfied*.
2. **LeetCode 76 — Minimum Window Substring**: a more involved variable-size window that must contain every character of a target string, tracking character frequency counts instead of a running sum.
3. **LeetCode 1004 — Max Consecutive Ones III**: a variable-size window bounded by "at most `k` flips," shrinking only when the flip budget is exceeded.

---

## Summary

- A **variable-size sliding window** grows from the right (adding to a running sum) and greedily shrinks from the left whenever the sum is "good enough" (`>= target`), recording the shortest length seen at every valid shrink step.
- This greedy shrink is only correct because all array values are **positive** — removing elements can only shrink the sum, never grow it.
- Seed the result with `n + 1` (a sentinel just outside any valid length) instead of `0`, so a single `Math.min` works throughout and "not found" is distinguishable at the end.
- Runs in **O(n) amortized time** (both pointers move forward a total of at most `2n` steps) and **O(1) space**.
- All four worked examples (`target=7` on `[2,3,1,2,4,3]`, `target=4` on `[1,4,4]`, `target=11` on eight `1`s, `target=11` on `[1,2,3,4,5]`) confirm the implementation's output matches the expected answers (`2`, `1`, `0`, `3`).

