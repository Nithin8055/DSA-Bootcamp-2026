# LeetCode 219 – Contains Duplicate II

**Video Link:** https://www.youtube.com/watch?v=RBxjA_cGr7g
**Video Title:** LeetCode 219 | Contains Duplicate II

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Approach 1: HashMap (Value → Latest Index)](#approach-1-hashmap-value--latest-index)
4. [Approach 2: Sliding Window HashSet (Optimized Space)](#approach-2-sliding-window-hashset-optimized-space)
5. [Why the Sliding Window Keeps Only the Latest Index](#why-the-sliding-window-keeps-only-the-latest-index)
6. [Worked Example](#worked-example)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Contains_Duplicate_II_Complete_Guide.md` – this guide
- `ContainsDuplicateII.java` – runnable solution with `main` (both approaches)
- `ContainsDuplicateIIHashMap.java` – standalone HashMap approach
- `ContainsDuplicateIISlidingWindow.java` – standalone sliding-window HashSet approach

---

## Introduction
**Contains Duplicate II** adds a twist to the classic "find a duplicate" problem: a duplicate only counts if its **two occurrences are close enough together** — within a distance of `k` indices. This small change opens the door to two elegant solutions: a straightforward **HashMap** tracking the latest index of each value, and a smarter **sliding window of fixed size `k`** that uses only a `HashSet`.

---

## Problem Statement
Given an integer array `nums` and an integer `k`, return `true` if there are two **distinct indices** `i` and `j` in the array such that `nums[i] == nums[j]` and `|i - j| <= k`.

| nums | k | Output | Why |
|---|---|---|---|
| `[1, 2, 3, 1]` | 3 | true | `nums[0] = nums[3] = 1`, and `|0 - 3| = 3 <= 3` |
| `[1, 0, 1, 1]` | 1 | true | `nums[2] = nums[3] = 1`, and `|2 - 3| = 1 <= 1` |
| `[1, 2, 3, 1, 2, 3]` | 2 | false | the two `1`'s are `3` apart, the two `2`'s are `3` apart, the two `3`'s are `3` apart — all exceed `k = 2` |

---

## Approach 1: HashMap (Value → Latest Index)
The most direct idea: remember the **most recent index** at which each value was last seen.

1. Create `Map<Integer, Integer> map` (value → last seen index).
2. Loop `i` from `0` to `n - 1`:
   - If `map` already contains `nums[i]`, compute the gap `i - map.get(nums[i])`. If this gap is `<= k`, we've found a valid pair → return `true`.
   - Otherwise (or after the check), update `map.put(nums[i], i)` — always store the **latest** index for this value.
3. If the loop completes without returning `true`, return `false`.

```mermaid
flowchart TD
    S["for i = 0 to n-1"] --> Q{"map contains nums[i]?"}
    Q -- Yes --> D{"i - map.get(nums[i]) <= k?"}
    D -- Yes --> T["return true"]
    D -- No --> U["map.put(nums[i], i)"]
    Q -- No --> U
    U --> N["next i"]
    N --> S
    N -- loop done --> F["return false"]
```

Always overwriting with the **latest** index matters: if an older index were kept, the gap to a future occurrence could appear larger than `k` even though a nearer, more recent occurrence would have satisfied the condition.

---

## Approach 2: Sliding Window HashSet (Optimized Space)
Instead of storing indices at all, maintain a **HashSet representing a window of the last `k` elements**. The *position within the window* automatically encodes "distance `<= k`" — we never need to compute or store an index difference explicitly.

1. Create `Set<Integer> set` (empty).
2. Loop `i` from `0` to `n - 1`:
   - If `set` already contains `nums[i]`, it means this value appeared somewhere in the **current window** (the last `k` elements) → return `true`.
   - Otherwise, add `nums[i]` to the set.
   - If `set.size() > k`, the window has grown too large — remove the element that is now **more than `k` positions behind**, i.e. `nums[i - k]`, to slide the window forward.
3. If the loop completes without returning `true`, return `false`.

```mermaid
flowchart TD
    S["for i = 0 to n-1"] --> Q{"set contains nums[i]?"}
    Q -- Yes --> T["return true"]
    Q -- No --> A["set.add(nums[i])"]
    A --> W{"set.size() > k?"}
    W -- Yes --> R["set.remove(nums[i - k])"]
    R --> N["next i"]
    W -- No --> N
    N --> S
    N -- loop done --> F["return false"]
```

---

## Why the Sliding Window Keeps Only the Latest Index
In the HashMap approach, the transcript highlights a subtle but important detail: when a value repeats **without** satisfying the `k` condition, you must still **update** its stored index to the newer occurrence — never leave the stale, older index behind.

**Example:** `nums` contains value `1` at index `0`, and `k = 4`. Suppose `1` reappears at index `5` (gap `5 - 0 = 5 > 4`, condition fails). If we now keep the **old** index `0` in the map and `1` appears again at index `8`, we'd compute `8 - 0 = 8`, still `> 4` — **missing** a potentially valid pair. But the *real* relevant comparison should be against the index-`5` occurrence: `8 - 5 = 3 <= 4` → should be `true`. Always overwriting with the latest index avoids this bug entirely.

The **sliding window** approach sidesteps this issue completely: it never stores an old index at all — once an element falls outside the last `k` positions, it's physically removed from the set, so stale information can never cause an incorrect comparison.

---

## Worked Example
`nums = [1, 2, 3, 1]`, `k = 3` — tracing the **HashMap approach**:

| i | nums[i] | map before | Check | Action |
|---|---|---|---|---|
| 0 | 1 | `{}` | not present | `map.put(1, 0)` |
| 1 | 2 | `{1:0}` | not present | `map.put(2, 1)` |
| 2 | 3 | `{1:0, 2:1}` | not present | `map.put(3, 2)` |
| 3 | 1 | `{1:0, 2:1, 3:2}` | present, gap = `3 - 0 = 3 <= 3` | **return true** |

`nums = [1, 2, 3, 1, 2, 3]`, `k = 2` — tracing the **sliding window approach** (window size capped at `k = 2`):

| i | nums[i] | set before | Action | set after |
|---|---|---|---|---|
| 0 | 1 | `{}` | add | `{1}` |
| 1 | 2 | `{1}` | add | `{1, 2}` |
| 2 | 3 | `{1, 2}` | add, size 3 > k=2 → remove `nums[0]=1` | `{2, 3}` |
| 3 | 1 | `{2, 3}` | not present → add, size 3 > 2 → remove `nums[1]=2` | `{3, 1}` |
| 4 | 2 | `{3, 1}` | not present → add, size 3 > 2 → remove `nums[2]=3` | `{1, 2}` |
| 5 | 3 | `{1, 2}` | not present → add, size 3 > 2 → remove `nums[3]=1` | `{2, 3}` |

Loop completes without a match → **return false**.

---

## Code

### Approach 1 – HashMap
```java
public static boolean containsNearbyDuplicateHashMap(int[] nums, int k) {
    Map<Integer, Integer> map = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
        if (map.containsKey(nums[i]) && i - map.get(nums[i]) <= k) {
            return true;
        }
        map.put(nums[i], i);
    }
    return false;
}
```

### Approach 2 – Sliding Window HashSet
```java
public static boolean containsNearbyDuplicateSlidingWindow(int[] nums, int k) {
    Set<Integer> set = new HashSet<>();
    for (int i = 0; i < nums.length; i++) {
        if (set.contains(nums[i])) {
            return true;
        }
        set.add(nums[i]);
        if (set.size() > k) {
            set.remove(nums[i - k]);
        }
    }
    return false;
}
```

Run:
```bash
javac ContainsDuplicateII.java
java ContainsDuplicateII
```
Expected output:
```
true
true
false
```

---

## Complexity
Let `n` = length of `nums`.

| | Approach 1 (HashMap) | Approach 2 (Sliding Window HashSet) |
|---|---|---|
| Time | **O(n)** — each element processed once | **O(n)** — each element added/removed at most once |
| Space | **O(n)** — worst case all elements are unique, map grows to size `n` | **O(min(n, k))** — the set never holds more than `k` elements (or `n`, if the array is shorter) |

The sliding window approach is the space-optimized version — when `k` is much smaller than `n`, it uses significantly less memory.

---

## Tips & Tricks
- In the HashMap approach, always **overwrite** the stored index with the latest occurrence — never skip the update just because the current gap check failed.
- In the sliding window approach, `set.size() > k` (not `>= k`) is the correct trigger for removal — the window should hold **exactly** up to `k` elements before the oldest one needs to leave.
- `nums[i - k]` is safe to access only **after** `set.size() > k` is confirmed, which only happens once `i >= k` — so the index is never negative in practice.
- Both approaches are O(n) in time — choose the sliding window version when memory is a concern and `k` is small relative to `n`.

---

## Practice Problems
- LeetCode 217 – Contains Duplicate
- LeetCode 220 – Contains Duplicate III
- LeetCode 3 – Longest Substring Without Repeating Characters
- LeetCode 1695 – Maximum Erasure Value

---

## Common Mistakes to Avoid
- Forgetting to update the map with the newer index after a failed gap check — leads to false negatives on later valid pairs.
- Using `set.size() >= k` instead of `> k` for the removal trigger, which shrinks the window one element too early.
- Computing `|i - j|` manually with potential sign issues — since `j` (the stored index) is always `<= i` in a left-to-right scan, a simple `i - map.get(nums[i])` is already non-negative.
- Assuming a `HashSet`'s iteration order reflects insertion order — it doesn't; that's exactly why the sliding window approach removes by **recomputing** `nums[i - k]` rather than relying on any ordering guarantee from the set itself.

---

## Summary
- Contains Duplicate II asks for two equal elements whose index gap is at most `k`.
- **HashMap approach:** track each value's **latest** index; on a repeat, check if the gap is `<= k`.
- **Sliding window approach:** maintain a `HashSet` representing exactly the last `k` elements; a repeat found in the set is automatically guaranteed to be within distance `k`.
- Time: **O(n)** for both; Space: **O(n)** for the map vs. **O(min(n, k))** for the sliding window — the latter is the more memory-efficient choice.

