# LeetCode 977: Squares of a Sorted Array — Complete Guide

**Video Title:** LeetCode Problem 977: Squares of a Sorted Array | How to Find the Squares of a Sorted Array in O(n) Time
**Video Link:** https://www.youtube.com/watch?v=NHaewIL6QaA

## Files in this module

| File | Description | Run it |
|---|---|---|
| `SquaresOfSortedArray.java` | Combined demo — both approaches in one `main` | `javac SquaresOfSortedArray.java && java SquaresOfSortedArray` |
| `BruteForceSortedSquares.java` | Square-then-sort approach, standalone | `javac BruteForceSortedSquares.java && java BruteForceSortedSquares` |
| `TwoPointerSortedSquares.java` | Two-pointer O(n) approach, standalone | `javac TwoPointerSortedSquares.java && java TwoPointerSortedSquares` |

Each file is self-contained — compile and run it on its own to see just that approach in action.

---

## Table of Contents

1. [Problem Statement](#problem-statement)
2. [Approach 1: Square Then Sort](#approach-1-square-then-sort)
3. [Approach 2: Two Pointers From Both Ends](#approach-2-two-pointers-from-both-ends)
4. [Worked Example](#worked-example)
5. [Java Implementation](#java-implementation)
6. [Complexity Analysis](#complexity-analysis)
7. [Tips for Interviews](#tips-for-interviews)
8. [Common Mistakes](#common-mistakes)
9. [Practice Problems](#practice-problems)
10. [Summary](#summary)

---

## Problem Statement

Given an integer array `nums` sorted in **non-decreasing order**, return an array of **the squares of each number**, also sorted in non-decreasing order.

`nums` may contain negative numbers, so squaring can change the relative order of elements.

**Example 1**
```
Input:  nums = [-4,-1,0,3,10]
Output: [0,1,9,16,100]
```

**Example 2**
```
Input:  nums = [-7,-3,2,3,11]
Output: [4,9,9,49,121]
```

---

## Approach 1: Square Then Sort

The simplest idea: square every element, then sort the squared array.

```mermaid
flowchart TD
    A[Start] --> B[Create result array of same length]
    B --> C[For each index i: result_i = nums_i * nums_i]
    C --> D[Sort result array]
    D --> E[Return result]
```

This is correct because the final array just needs to be sorted — it doesn't matter how we got there. But it ignores a useful fact: **the input is already sorted**, which the next approach exploits.

- **Time:** O(n log n) — dominated by the sort
- **Space:** O(n) for the result array

---

## Approach 2: Two Pointers From Both Ends

### Key Insight

Since `nums` is sorted in non-decreasing order, negative numbers (if any) appear first, then zero/positives. When squared:
- The **largest magnitude values** are always at the two extremes of the array (the most negative number or the most positive number).
- Magnitudes shrink as you move from either end toward the middle.

So instead of sorting, we can **compare the absolute values at both ends**, pick the larger one, and place its square at the **back** of the result array — because it's guaranteed to be the largest square remaining. Then move that pointer inward and repeat, filling the result array from back to front.

```mermaid
flowchart TD
    A[left = 0, right = n-1, k = n-1] --> B{left <= right?}
    B -- No --> F[Return result]
    B -- Yes --> C{"abs(nums[left]) > abs(nums[right])?"}
    C -- Yes --> D["result[k] = nums[left]^2; left++"]
    C -- No --> E["result[k] = nums[right]^2; right--"]
    D --> G[k--]
    E --> G
    G --> B
```

- **Time:** O(n) — each element visited once
- **Space:** O(n) for the result array (required since output must be a new array); no extra sorting space needed

---

## Worked Example

`nums = [-4,-1,0,3,10]`, result array of length 5, `left=0`, `right=4`, fill from `k=4` down to `k=0`.

```mermaid
graph TD
    S["left=0 (-4), right=4 (10) -> |10|>|-4| -> result[4]=100, right=3"]
    S --> A["left=0 (-4), right=3 (3) -> |-4|>|3| -> result[3]=16, left=1"]
    A --> B["left=1 (-1), right=3 (3) -> |3|>|-1| -> result[2]=9, right=2"]
    B --> C["left=1 (-1), right=2 (0) -> |-1|>|0| -> result[1]=1, left=2"]
    C --> D["left=2 (0), right=2 (0) -> equal -> result[0]=0, right=1"]
    D --> E["left>right: stop"]
    E --> R["result = [0, 1, 9, 16, 100]"]
```

---

## Java Implementation

```java
private static int[] sortedSquaresTwoPointer(int[] nums) {
    int n = nums.length;
    int[] result = new int[n];
    int left = 0;
    int right = n - 1;

    for (int k = n - 1; k >= 0; k--) {
        if (Math.abs(nums[left]) > Math.abs(nums[right])) {
            result[k] = nums[left] * nums[left];
            left++;
        } else {
            result[k] = nums[right] * nums[right];
            right--;
        }
    }
    return result;
}
```

**Expected output (from `SquaresOfSortedArray.java`):**
```
sortedSquaresBruteForce(nums1) = [0, 1, 9, 16, 100]
sortedSquaresTwoPointer(nums1) = [0, 1, 9, 16, 100]
sortedSquaresBruteForce(nums2) = [4, 9, 9, 49, 121]
sortedSquaresTwoPointer(nums2) = [4, 9, 9, 49, 121]
```

---

## Complexity Analysis

| Approach | Time | Space | Notes |
|---|---|---|---|
| Square then sort | O(n log n) | O(n) | Simple, ignores that input is sorted |
| Two pointers | O(n) | O(n) | Optimal; exploits sorted input, no comparison-sort needed |

---

## Tips for Interviews

- Always point out that squaring a sorted array **can break the sort order** when negatives are present — that's the crux of the problem.
- Mention the brute force first (shows you understand the problem), then pivot to the O(n) two-pointer trick to show optimization skill.
- Emphasize *why* two pointers work here: the sorted order guarantees the largest absolute values are always at the current extremes of the unprocessed range.
- Filling the result array **back-to-front** (from the largest square down to smallest) is the trick that makes this O(n) instead of needing a sort.

## Common Mistakes

- Trying to use a single pointer moving left-to-right — this doesn't work because you don't know in advance where the "split" between negative and positive values is.
- Forgetting that `Math.abs` is needed; comparing raw values instead of absolute values gives wrong results.
- Writing into `result[left]`/`result[right]` directly instead of a separate `k` index moving from the back — this corrupts the array since both pointers write into overlapping positions.
- Off-by-one in the loop bounds (`left <= right` boundary, or starting `k` at `n` instead of `n - 1`).

## Practice Problems

1. **LeetCode 977** — Squares of a Sorted Array (this problem).
2. **LeetCode 167** — Two Sum II (two-pointer technique on sorted arrays — see Module 11).
3. **LeetCode 283** — Move Zeroes (two-pointer array rearrangement).
4. **LeetCode 88** — Merge Sorted Array (back-to-front fill technique, same core idea as this problem).

## Summary

- Brute force squares every element then sorts: O(n log n) time.
- The sorted input hides a shortcut: largest absolute values always sit at the two ends.
- Two pointers moving inward, filling the result array from the back, solves it in O(n) time without any sorting.
- This "fill from the back" pattern reappears in several array merge/rearrangement problems — worth memorizing.
