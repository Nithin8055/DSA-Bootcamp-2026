# LeetCode 167: Two Sum II - Input Array Is Sorted - Complete Guide (Java)

**Video Link:** https://www.youtube.com/watch?v=AZH2iev6POI
**Video Title:** Efficiently Solving Leetcode Problem 167 Two Sum II (Input array is sorted)

**Files in this module:**
- `TwoSumII.java` — the full two-pointer solution with runnable examples

Compile and run it independently:
```powershell
javac TwoSumII.java
java TwoSumII
```

---

## Table of Contents

1. [Problem Statement](#1-problem-statement)
2. [Similarity to Two Sum (LeetCode 1)](#2-similarity-to-two-sum-leetcode-1)
3. [Why Two Pointers Work Here](#3-why-two-pointers-work-here)
4. [The Two-Pointer Algorithm](#4-the-two-pointer-algorithm)
5. [Walking Through an Example](#5-walking-through-an-example)
6. [Java Implementation](#6-java-implementation)
7. [Complexity Analysis](#7-complexity-analysis)
8. [Tips for Interviews](#8-tips-for-interviews)
9. [Common Mistakes](#9-common-mistakes)
10. [Practice Problems](#10-practice-problems)
11. [Summary](#11-summary)

---

## 1. Problem Statement

Given a **1-indexed** array of integers `numbers` that is already sorted in
non-decreasing order, find two numbers that add up to a specific `target`.
Return their indices (1-indexed) as an array of size two. Exactly **one**
solution always exists, and the same element cannot be used twice.

**Example 1:** `numbers = [2, 7, 11, 15], target = 9` → `[1, 2]` (`2 + 7 = 9`)
**Example 2:** `numbers = [2, 3, 4], target = 6` → `[1, 3]` (`2 + 4 = 6`)
**Example 3:** `numbers = [-1, 0], target = -1` → `[1, 2]` (`-1 + 0 = -1`)

Constraints require **O(1) extra space**, which rules out the hash-map
approach normally used for the unsorted version of this problem.

---

## 2. Similarity to Two Sum (LeetCode 1)

The original "Two Sum" problem (LeetCode 1) has an **unsorted** array, so the
standard solution uses a hash map: scan once, and for each element check
whether `target - element` has already been seen.

```mermaid
flowchart TD
    A["for each num in array"] --> B{"target - num in map?"}
    B -- Yes --> C["return the two indices"]
    B -- No --> D["add num to map"]
    D --> A
```

This costs O(n) time but also O(n) **extra space** for the hash map. LeetCode
167 changes one fact — the array is already **sorted** — and that single
fact removes the need for any extra space at all.

---

## 3. Why Two Pointers Work Here

Because the array is sorted, the sum of two elements changes predictably as
the pointers move:

- Moving the **left** pointer forward only **increases** the pair sum (or
  keeps it the same).
- Moving the **right** pointer backward only **decreases** the pair sum (or
  keeps it the same).

```mermaid
flowchart LR
    A["sum < target"] --> B["left needs a bigger value → left++"]
    C["sum > target"] --> D["right needs a smaller value → right--"]
    E["sum == target"] --> F["found the answer"]
```

This means the search space can be narrowed from both ends simultaneously,
without ever needing to remember previously seen values.

---

## 4. The Two-Pointer Algorithm

1. Set `left = 0` and `right = numbers.length - 1`.
2. While `left < right`:
   - Compute `sum = numbers[left] + numbers[right]`.
   - If `sum == target`, return `[left + 1, right + 1]` (1-indexed).
   - If `sum < target`, increment `left` (the pair needs a larger sum).
   - If `sum > target`, decrement `right` (the pair needs a smaller sum).

```mermaid
flowchart TD
    A["left = 0, right = length - 1"] --> B{"left < right?"}
    B -- No --> C["unreachable per problem guarantee"]
    B -- Yes --> D["sum = numbers[left] + numbers[right]"]
    D --> E{"sum == target?"}
    E -- Yes --> F["return [left+1, right+1]"]
    E -- No --> G{"sum < target?"}
    G -- Yes --> H["left++"]
    G -- No --> I["right--"]
    H --> B
    I --> B
```

---

## 5. Walking Through an Example

`numbers = [2, 3, 7, 11]`, `target = 10`

```mermaid
graph LR
    A["left=0 (2), right=3 (11): 2+11=13 > 10 → right--"]
    A --> B["left=0 (2), right=2 (7): 2+7=9 < 10 → left++"]
    B --> C["left=1 (3), right=2 (7): 3+7=10 == 10 → found!"]
    C --> D["return [2, 3] (1-indexed)"]
```

Each step eliminates one end of the range entirely, so the two pointers meet
after at most `n` total moves.

---

## 6. Java Implementation

The full program is in [`TwoSumII.java`](TwoSumII.java):

```java
public static int[] twoSum(int[] numbers, int target) {
    int left = 0;
    int right = numbers.length - 1;

    while (left < right) {
        int sum = numbers[left] + numbers[right];
        if (sum == target) {
            return new int[] { left + 1, right + 1 }; // 1-indexed
        } else if (sum < target) {
            left++;
        } else {
            right--;
        }
    }

    return new int[] { -1, -1 }; // unreachable per problem guarantee
}
```

Compile and run it from this folder:

```powershell
javac TwoSumII.java
java TwoSumII
```

**Expected output:**

```
[1, 2]
[1, 3]
[1, 2]
```

---

## 7. Complexity Analysis

| Approach | Time | Space |
|----------|------|-------|
| Hash map (unsorted input) | O(n) | O(n) |
| Two pointers (sorted input) | O(n) | O(1) |

Each iteration of the two-pointer loop moves `left` forward or `right`
backward by one, and the pointers can move at most `n` times combined before
meeting, giving O(n) time overall with no extra space.

---

## 8. Tips for Interviews

- **Sorted input is a strong signal for two pointers:** if a problem tells
  you the array is sorted and limits extra space, two pointers is usually
  the intended solution, not a hash map.
- **Reason about monotonicity:** convince yourself (as above) that moving
  `left` only increases the sum and moving `right` only decreases it — this
  justifies why the search never needs to backtrack.
- **Watch the indexing convention:** this problem is explicitly 1-indexed,
  so remember to add 1 to each 0-based array index before returning.
- **A guaranteed-exists return value still needs a fallback:** Java requires
  every code path to return something, even when the problem guarantees a
  solution always exists within the loop.

---

## 9. Common Mistakes

1. **Reaching for a hash map out of habit:** this satisfies correctness but
   violates the O(1) space requirement explicitly expected for this sorted
   variant.
2. **Returning 0-indexed positions:** the problem asks for 1-indexed indices;
   forgetting `+ 1` gives answers that are off by one.
3. **Moving the wrong pointer:** if the sum is too large, the **right**
   (larger) value is the one to shrink, not the left — moving the wrong
   pointer can skip over the correct answer or loop without progress.
4. **Using `<=` instead of `<` in the loop condition:** the two pointers must
   refer to two distinct elements, so the loop must stop once `left == right`.

---

## 10. Practice Problems

1. **3Sum:** fix one index and run two pointers on the rest of the sorted
   array to find triplets summing to zero.
2. **4Sum:** extend further with two fixed indices and a two-pointer inner
   search.
3. **Two Sum - Less Than K:** find the pair with the maximum sum that is
   still less than `k`.
4. **Container With Most Water:** apply the same left/right pointer
   narrowing idea to a different "which side moves" decision.
5. **Two Sum (unsorted, LeetCode 1):** implement the hash-map version and
   compare its time/space trade-offs against this sorted two-pointer
   solution.

---

## 11. Summary

- The array being sorted is the key difference from the classic "Two Sum"
  problem, and it enables an O(1)-space two-pointer solution instead of an
  O(n)-space hash map.
- `left` starts at the beginning and only moves forward when the current sum
  is too small; `right` starts at the end and only moves backward when the
  sum is too large.
- The loop stops the moment `numbers[left] + numbers[right] == target`,
  returning the 1-indexed positions.
- This pattern — sorted array, pointers from both ends, narrow based on
  comparison to a target — generalizes to many other two-pointer problems.
