# LeetCode 169 – Majority Element (Boyer-Moore Majority Voting Algorithm)

**Video Link:** https://www.youtube.com/watch?v=l65QqDWD6xk
**Video Title:** LeetCode 169: Majority Element | Boyer-Moore Majority Voting Algorithm

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: HashMap Count](#approach-1-hashmap-count)
5. [Approach 2: Sorting](#approach-2-sorting)
6. [Approach 3: Boyer-Moore Voting](#approach-3-boyer-moore-voting)
7. [Worked Examples](#worked-examples)
8. [Code](#code)
9. [Complexity](#complexity)
10. [Tips & Tricks](#tips--tricks)
11. [Practice Problems](#practice-problems)
12. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
13. [Summary](#summary)

**Files in this module**
- `Majority_Element_Complete_Guide.md` – this guide
- `MajorityElement.java` – combined demo running all three approaches
- `HashMapCount.java` – standalone HashMap solution
- `SortingMiddle.java` – standalone sorting solution
- `BoyerMooreVoting.java` – standalone voting solution

```powershell
javac BoyerMooreVoting.java
java BoyerMooreVoting
```

---

## Introduction

The majority element is the value that appears **more than `n / 2` times**. A HashMap and sorting both work, but the follow-up asks for **linear time and constant space**, which is exactly what the **Boyer-Moore Majority Voting Algorithm** delivers.

---

## Problem Statement

Given an array `nums` of size `n`, return the majority element — the element that appears more than `⌊n / 2⌋` times. The majority element is guaranteed to exist.

| `nums` | `n` | `⌊n / 2⌋` | Answer |
|---|---|---|---|
| `[3, 2, 3]` | 3 | 1 | `3` (appears 2 times) |
| `[2, 2, 1, 1, 1, 2, 2]` | 7 | 3 | `2` (appears 4 times, `1` only 3) |

```mermaid
graph LR
    subgraph "n = 7, floor(n/2) = 3"
    A["2: 4 times (> 3)"]
    B["1: 3 times (not > 3)"]
    end
```

---

## Core Concepts

### Concept 1: "More than half" is a strong guarantee
The majority element appears more often than **all other elements combined**. This single fact powers both the sorting and voting solutions.

### Concept 2: Sorted position
After sorting, the majority element occupies more than half of the positions, so it must cover index `n / 2`.

```mermaid
graph LR
    subgraph "Sorted: 1 1 1 2 2 2 2"
    I0["idx 0: 1"] --- I1["idx 1: 1"] --- I2["idx 2: 1"] --- I3["idx 3: 2 (n/2)"] --- I4["idx 4: 2"] --- I5["idx 5: 2"] --- I6["idx 6: 2"]
    end
```

### Concept 3: Votes cancel in pairs
Imagine each element voting for itself. Whenever two **different** values meet, they cancel each other out. Since the majority element outnumbers everything else combined, it still has votes left after all cancellations.

---

## Approach 1: HashMap Count

1. Walk through the array, counting each value in a map.
2. As soon as a value's count exceeds `n / 2`, return it.

Simple and linear in time, but the map needs `O(n)` space.

---

## Approach 2: Sorting

1. Sort the array.
2. Return `nums[n / 2]`.

No extra structure is needed, but sorting costs `O(n log n)` time, worse than the HashMap.

---

## Approach 3: Boyer-Moore Voting

Keep a **candidate** and a **count** of its votes.

1. `candidate = nums[0]`, `count = 0`.
2. For each `value`:
   - If `count == 0` → the old candidate was fully cancelled; set `candidate = value`.
   - If `value == candidate` → `count++` (a vote for the candidate).
   - Else → `count--` (a vote against).
3. Return `candidate`.

```mermaid
flowchart TD
    A["Next value x"] --> B{"count == 0?"}
    B -- Yes --> C["candidate = x"]
    B -- No --> D{"x == candidate?"}
    C --> D
    D -- Yes --> E["count++"]
    D -- No --> F["count--"]
    E --> G["Next value"]
    F --> G
```

### Why it works
- The candidate only changes when `count` reaches `0`, meaning every vote it had was cancelled by a different element.
- The majority element has more occurrences than **all others combined**, so it can never be fully cancelled. Other elements may become the candidate temporarily, but the majority element always takes over again and ends with a positive count.
- At the end, the candidate holds the majority element. This relies on the guarantee that a majority element exists; if it were not guaranteed, a second pass to verify the count would be needed.

Understanding this thought process removes the need to memorise the algorithm.

---

## Worked Examples

### Example 1: `[2, 2, 1, 1, 1, 2, 2]`

| Index | value | count before | candidate after step | count after |
|---|---|---|---|---|
| 0 | 2 | 0 → new candidate | 2 | 1 |
| 1 | 2 | 1 | 2 | 2 |
| 2 | 1 | 2 | 2 | 1 |
| 3 | 1 | 1 | 2 | 0 |
| 4 | 1 | 0 → new candidate | 1 | 1 |
| 5 | 2 | 1 | 1 | 0 |
| 6 | 2 | 0 → new candidate | 2 | 1 |

Candidate at the end: `2` ✅

```mermaid
sequenceDiagram
    participant Array
    participant Voter as "candidate / count"
    Array->>Voter: 2 → candidate 2, count 1
    Array->>Voter: 2 → count 2
    Array->>Voter: 1 → count 1
    Array->>Voter: 1 → count 0
    Array->>Voter: 1 → candidate 1, count 1
    Array->>Voter: 2 → count 0
    Array->>Voter: 2 → candidate 2, count 1
```

The temporary switch to `1` is harmless: `2` appears four times against three `1`s, so it returns at the end.

### Example 2: `[3, 2, 3]`

| value | candidate | count |
|---|---|---|
| 3 | 3 | 1 |
| 2 | 3 | 0 |
| 3 | 3 (new) | 1 |

Result: `3` ✅

### Example 3: `[1, 2, 3, 3, 3]`

`1` → cand 1, count 1; `2` → count 0; `3` → cand 3, count 1; `3` → 2; `3` → 3. Result: `3` ✅

---

## Code

### Approach 1 – HashMap

```java
public static int majorityElement(int[] nums) {
    Map<Integer, Integer> counts = new HashMap<>();
    int half = nums.length / 2;

    for (int value : nums) {
        int updated = counts.getOrDefault(value, 0) + 1;
        if (updated > half) {
            return value;
        }
        counts.put(value, updated);
    }
    return -1; // unreachable: a majority element always exists
}
```

### Approach 2 – Sorting

```java
public static int majorityElement(int[] nums) {
    int[] sorted = nums.clone();
    Arrays.sort(sorted);
    return sorted[sorted.length / 2];
}
```

### Approach 3 – Boyer-Moore Voting

```java
public static int majorityElement(int[] nums) {
    int candidate = nums[0];
    int count = 0;

    for (int value : nums) {
        if (count == 0) {
            candidate = value;
        }
        if (value == candidate) {
            count++;
        } else {
            count--;
        }
    }
    return candidate;
}
```

### Output of the demo

Test arrays in order: `[3,2,3]`, `[2,2,1,1,1,2,2]`, `[1]`, `[6,5,5]`, `[10,9,9,9,10]`, `[1,2,3,3,3]`.

```text
3
2
1
5
9
3
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| HashMap | `O(n)` | `O(n)` |
| Sorting | `O(n log n)` | `O(1)` (in place) |
| Boyer-Moore voting | `O(n)` | `O(1)` |

---

## Tips & Tricks

- Remember the intuition ("different values cancel in pairs") instead of the code; the code then follows naturally.
- The candidate may change several times — only the **final** candidate matters.
- Boyer-Moore is only correct when a majority element is guaranteed. Otherwise, add a second pass counting the candidate.
- Sorting mutates the input; copy first if the caller's array must stay unchanged.
- Related generalisation: elements appearing more than `n / 3` times need two candidates.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 229 – Majority Element II | Boyer-Moore with two candidates |
| LeetCode 1150 – Check If a Number Is Majority Element in a Sorted Array | binary search |
| LeetCode 2404 – Most Frequent Even Element | frequency counting |
| LeetCode 217 – Contains Duplicate | HashSet counting |
| LeetCode 136 – Single Number | constant-space tricks |

---

## Common Mistakes to Avoid

- **Using `n / 2` as the threshold with `>=`** – the element must appear **more than** half the time.
- **Forgetting that the candidate can change mid-way** and trusting an early candidate.
- **Not resetting the candidate when `count == 0`** – votes then become negative and the logic breaks.
- **Applying Boyer-Moore when no majority is guaranteed** without a verification pass.
- **Sorting the original array** when the input must remain unchanged.

---

## Summary

- The majority element appears more than `⌊n / 2⌋` times and always exists.
- HashMap: `O(n)` time, `O(n)` space. Sorting: `O(n log n)` time, middle element is the answer.
- Boyer-Moore voting: one candidate and one count; different values cancel each other.
- Boyer-Moore achieves `O(n)` time and `O(1)` space.

