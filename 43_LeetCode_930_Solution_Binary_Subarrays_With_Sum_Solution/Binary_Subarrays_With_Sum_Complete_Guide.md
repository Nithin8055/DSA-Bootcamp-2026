# LeetCode 930 – Binary Subarrays With Sum

**Video Link:** https://www.youtube.com/watch?v=h22FJe_iHsk
**Video Title:** LeetCode 930 Solution in Hindi | Binary Subarrays With Sum

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept](#core-concept)
4. [Approach 1: Prefix Sum + HashMap](#approach-1-prefix-sum--hashmap)
5. [Approach 2: Sliding Window (atMost Trick)](#approach-2-sliding-window-atmost-trick)
6. [Worked Example](#worked-example)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Binary_Subarrays_With_Sum_Complete_Guide.md` – this guide
- `BinarySubarraysWithSum.java` – runnable solution with `main` (both approaches)
- `BinarySubarraysWithSumPrefixSum.java` – standalone prefix-sum + HashMap approach
- `BinarySubarraysWithSumSlidingWindow.java` – standalone sliding-window (atMost) approach

---

## Introduction
Given a binary array (only `0`s and `1`s) and a target `goal`, count how many contiguous subarrays sum exactly to `goal`. Since the required sum must match **exactly** (a strict, exact-match condition rather than a loose "at least/at most" condition), the same **prefix sum + HashMap** technique used for LeetCode 560 (Subarray Sum Equals K) applies directly here.

---

## Problem Statement
Given a binary array `nums` and an integer `goal`, return the number of **non-empty subarrays** with a sum equal to `goal`.

| Input | Output | Why |
|---|---|---|
| `nums = [1,0,1,0,1], goal = 2` | `4` | subarrays `[1,0,1]`, `[0,1,0,1]`, `[1,0,1,0]`, `[1,0,1]` (various) each sum to 2 |
| `nums = [0,0,0,0,0], goal = 0` | `15` | every one of the `C(5+1, 2) = 15` possible contiguous subarrays sums to 0 |

---

## Core Concept
This problem is **structurally identical** to LeetCode 560 (Subarray Sum Equals K) — the binary array is just a special case where every element is `0` or `1`. The key idea is:

1. Compute the **prefix sum** at each index — the running total from the start up to that index.
2. A subarray `(i, j]` sums to `goal` exactly when `prefixSum[j] - prefixSum[i] == goal`, i.e. `prefixSum[i] == prefixSum[j] - goal`.
3. While scanning left to right, keep a running count of how many times each prefix sum value has occurred so far, in a `HashMap<Integer, Integer>`.
4. At each index, look up how many earlier prefix sums equal `currentPrefixSum - goal` — that count is exactly the number of new good subarrays ending at the current index.

```mermaid
graph LR
    A["nums = [1,0,1,0,1], goal = 2"] --> P["prefix sums: 0,1,1,2,2,3"]
    P --> Q["at each new prefix sum s, look up count of (s - goal) seen so far"]
    Q --> R["sum all matches = 4"]
```

Because the exact-sum condition is **strict** (not "at most" or "at least"), a sliding window cannot be applied as directly as it could for looser conditions — which is why the HashMap-based prefix-sum technique is the natural fit here, exactly as with LeetCode 560.

---

## Approach 1: Prefix Sum + HashMap
1. Create `Map<Integer, Integer> map` and seed it with `map.put(0, 1)` — this accounts for subarrays that start right from index `0`.
2. Keep a running `int prefixSum = 0` and `int res = 0`.
3. For each number in `nums`:
   - Add it to `prefixSum`.
   - Add `map.getOrDefault(prefixSum - goal, 0)` to `res` — this is how many earlier prefix sums would make a subarray ending here sum to `goal`.
   - Update the map: `map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1)`.
4. Return `res`.

```mermaid
flowchart TD
    S["map = {0: 1}; prefixSum = 0; res = 0"] --> L{"more elements in nums?"}
    L -- Yes --> U["prefixSum += nums[i]"]
    U --> G["res += map.getOrDefault(prefixSum - goal, 0)"]
    G --> M["map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1)"]
    M --> L
    L -- No --> E["return res"]
```

---

## Approach 2: Sliding Window (atMost Trick)
Because `nums` contains only non-negative values (`0` and `1`), prefix sums are **monotonically non-decreasing**. This special property allows a classic two-pointer sliding window trick, even though the target condition is an exact match:

> **Count(sum == goal) = Count(sum <= goal) − Count(sum <= goal − 1)**

Define a helper `atMost(nums, k)` that counts subarrays with sum **at most** `k`, using a standard shrinking window:

```mermaid
flowchart TD
    S["left = 0; sum = 0; res = 0"] --> L{"for right in 0..n-1"}
    L --> A["sum += nums[right]"]
    A --> W{"sum > k?"}
    W -- Yes --> Sh["sum -= nums[left]; left++"]
    Sh --> W
    W -- No --> C["res += right - left + 1"]
    C --> L
    L -- done --> R["return res"]
```

Then: `answer = atMost(goal) - atMost(goal - 1)`. The subtraction removes exactly the subarrays whose sum is strictly less than `goal`, leaving only those whose sum equals `goal` exactly.

This works **only because the array is binary / non-negative** — it would not directly apply to an array containing negative numbers.

---

## Worked Example
`nums = [1, 0, 1, 0, 1]`, `goal = 2` — tracing **Approach 1**:

| i | nums[i] | prefixSum | prefixSum - goal | map lookup (before update) | res += | map after |
|---|---|---|---|---|---|---|
| – | – | 0 | – | – | – | `{0:1}` |
| 0 | 1 | 1 | -1 | 0 (absent) | +0 → 0 | `{0:1, 1:1}` |
| 1 | 0 | 1 | -1 | 0 (absent) | +0 → 0 | `{0:1, 1:2}` |
| 2 | 1 | 2 | 0 | 1 (`map[0]`) | +1 → 1 | `{0:1, 1:2, 2:1}` |
| 3 | 0 | 2 | 0 | 1 | +1 → 2 | `{0:1, 1:2, 2:2}` |
| 4 | 1 | 3 | 1 | 2 (`map[1]`) | +2 → 4 | `{0:1, 1:2, 2:2, 3:1}` |

Final `res = 4` — matches the expected output.

---

## Code

### Approach 1 – prefix sum + HashMap
```java
public static int numSubarraysWithSumPrefix(int[] nums, int goal) {
    Map<Integer, Integer> map = new HashMap<>();
    map.put(0, 1);
    int prefixSum = 0;
    int res = 0;
    for (int num : nums) {
        prefixSum += num;
        res += map.getOrDefault(prefixSum - goal, 0);
        map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
    }
    return res;
}
```

### Approach 2 – sliding window (atMost trick)
```java
public static int numSubarraysWithSumSlidingWindow(int[] nums, int goal) {
    return atMost(nums, goal) - atMost(nums, goal - 1);
}

private static int atMost(int[] nums, int k) {
    if (k < 0) return 0;
    int left = 0, sum = 0, res = 0;
    for (int right = 0; right < nums.length; right++) {
        sum += nums[right];
        while (sum > k) {
            sum -= nums[left];
            left++;
        }
        res += right - left + 1;
    }
    return res;
}
```

Run:
```bash
javac BinarySubarraysWithSum.java
java BinarySubarraysWithSum
```
Expected output:
```
4
15
```

---

## Complexity
| | Approach 1 (Prefix Sum + HashMap) | Approach 2 (Sliding Window) |
|---|---|---|
| Time | **O(n)** | **O(n)** (each pointer moves forward at most n times, across two `atMost` calls) |
| Space | **O(n)** for the map | **O(1)** extra space |

Approach 2 trades a small amount of conceptual complexity (the `atMost` subtraction trick) for better space efficiency, taking advantage of the array being binary / non-negative.

---

## Tips & Tricks
- Whenever a subarray-sum problem asks for an **exact** target sum, think prefix sum + HashMap — this is the same pattern as LeetCode 560 (Subarray Sum Equals K).
- Always seed the map with `map.put(0, 1)` to correctly count subarrays that start at index `0`.
- When all array values are **non-negative** (like a binary array), the "exact sum" count can also be computed as `atMost(goal) - atMost(goal - 1)` using a sliding window — this only works because prefix sums are monotonic in that case.
- Guard the `atMost` helper against `k < 0` (return `0` immediately), since `goal - 1` can become `-1` when `goal == 0`.

---

## Practice Problems
- LeetCode 560 – Subarray Sum Equals K
- LeetCode 1248 – Count Number of Nice Subarrays
- LeetCode 974 – Subarray Sums Divisible by K
- LeetCode 992 – Subarrays with K Different Integers (same atMost trick)

---

## Common Mistakes to Avoid
- Forgetting to seed the HashMap with `{0: 1}`, which undercounts subarrays starting from index `0`.
- Using the sliding-window `atMost` trick on an array containing **negative** numbers — it only works when prefix sums are monotonically non-decreasing (i.e., all values are non-negative).
- Not guarding `atMost(nums, goal - 1)` against a negative `k`, which would otherwise require special handling inside the window loop.
- Updating the map **before** querying it, which would incorrectly count the current prefix sum as matching itself.

---

## Summary
- Binary Subarrays With Sum is the same exact-match subarray-sum pattern as LeetCode 560, applied to a binary array.
- The prefix-sum + HashMap approach counts, at each index, how many earlier prefix sums satisfy `prefixSum - goal`, giving an O(n) time, O(n) space solution.
- Because the array is binary (non-negative), an alternative O(n) time, O(1) space sliding-window solution exists via `atMost(goal) - atMost(goal - 1)`.

