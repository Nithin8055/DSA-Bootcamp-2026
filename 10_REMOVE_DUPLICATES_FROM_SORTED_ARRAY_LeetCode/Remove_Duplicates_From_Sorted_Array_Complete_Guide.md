# LeetCode 26: Remove Duplicates from Sorted Array - Complete Guide (Java)

**Video Link:** https://www.youtube.com/watch?v=M-l83-NTgLA
**Video Title:** REMOVE DUPLICATES FROM SORTED ARRAY (LeetCode)

**Files in this module:**
- `RemoveDuplicatesFromSortedArray.java` — the full two-pointer solution with runnable examples

Compile and run it independently:
```powershell
javac RemoveDuplicatesFromSortedArray.java
java RemoveDuplicatesFromSortedArray
```

---

## Table of Contents

1. [Problem Statement](#1-problem-statement)
2. [Why This Needs Two Pointers](#2-why-this-needs-two-pointers)
3. [The Two-Pointer Algorithm](#3-the-two-pointer-algorithm)
4. [Walking Through an Example](#4-walking-through-an-example)
5. [Java Implementation](#5-java-implementation)
6. [Complexity Analysis](#6-complexity-analysis)
7. [Tips for Interviews](#7-tips-for-interviews)
8. [Common Mistakes](#8-common-mistakes)
9. [Practice Problems](#9-practice-problems)
10. [Summary](#10-summary)

---

## 1. Problem Statement

Given an integer array `nums` sorted in non-decreasing order, remove the
duplicates **in place** so that each unique element appears only once. The
relative order of the elements must be kept the same. Return `k`, the number
of unique elements; the first `k` elements of `nums` should hold the unique
values in order (what comes after index `k - 1` does not matter).

- No extra array is allowed — the array must be modified **in place**.
- Required complexity: **O(n) time, O(1) extra space**.

**Example 1:** `nums = [1, 1, 2]` → `k = 2`, `nums` becomes `[1, 2, _]`
**Example 2:** `nums = [0,0,1,1,1,2,2,3,3,4]` → `k = 5`, `nums` becomes `[0,1,2,3,4, ...]`

---

## 2. Why This Needs Two Pointers

Because the array is already sorted, every duplicate of a value sits right
next to it. This means a single forward scan is enough to find all
duplicates — no sorting or extra data structure is required.

Two pointers divide the work:
- **Read pointer (`i`):** walks through the entire array once, looking at
  every element.
- **Write pointer (`j`):** marks where the next unique element should be
  written. It only moves forward when a *new* unique value is found.

```mermaid
flowchart LR
    A["i: scans every element"] --> C["is nums[i] a new value?"]
    B["j: marks the last unique slot"] --> C
    C -- Yes --> D["j++, then nums[j] = nums[i]"]
    C -- No --> E["leave j where it is, just advance i"]
```

---

## 3. The Two-Pointer Algorithm

1. If the array is empty, return `0`.
2. Start `j = 0` (the first element is trivially unique).
3. For `i` from `1` to `nums.length - 1`:
   - If `nums[i] != nums[j]`, a new unique value has been found: increment
     `j`, then set `nums[j] = nums[i]`.
   - If `nums[i] == nums[j]`, it's a duplicate: do nothing and let `i` move
     on.
4. Return `j + 1` (the count of unique elements).

```mermaid
flowchart TD
    A["j = 0, i = 1"] --> B{"i < nums.length?"}
    B -- No --> C["return j + 1"]
    B -- Yes --> D{"nums[i] != nums[j]?"}
    D -- Yes --> E["j++; nums[j] = nums[i]"]
    D -- No --> F["do nothing"]
    E --> G["i++"]
    F --> G
    G --> B
```

---

## 4. Walking Through an Example

`nums = [0, 0, 1, 1, 1, 2, 2, 3, 3, 4]`

```mermaid
graph LR
    A["j=0,i=1: nums[1]=0 == nums[0]=0 → skip"]
    A --> B["j=0,i=2: nums[2]=1 != nums[0]=0 → j=1, nums[1]=1"]
    B --> C["j=1,i=3: nums[3]=1 == nums[1]=1 → skip"]
    C --> D["j=1,i=4: nums[4]=1 == nums[1]=1 → skip"]
    D --> E["j=1,i=5: nums[5]=2 != nums[1]=1 → j=2, nums[2]=2"]
    E --> F["j=2,i=6: nums[6]=2 == nums[2]=2 → skip"]
    F --> G["j=2,i=7: nums[7]=3 != nums[2]=2 → j=3, nums[3]=3"]
    G --> H["j=3,i=8: nums[8]=3 == nums[3]=3 → skip"]
    H --> I["j=3,i=9: nums[9]=4 != nums[3]=3 → j=4, nums[4]=4"]
    I --> J["loop ends, return j + 1 = 5"]
```

The array's first 5 positions now hold `[0, 1, 2, 3, 4]`, matching the
expected output.

---

## 5. Java Implementation

The full program is in [`RemoveDuplicatesFromSortedArray.java`](RemoveDuplicatesFromSortedArray.java):

```java
public static int removeDuplicates(int[] nums) {
    if (nums.length == 0) {
        return 0;
    }

    int j = 0; // index of the last unique element placed
    for (int i = 1; i < nums.length; i++) {
        if (nums[i] != nums[j]) {
            j++;
            nums[j] = nums[i];
        }
    }
    return j + 1; // number of unique elements
}
```

Compile and run it from this folder:

```powershell
javac RemoveDuplicatesFromSortedArray.java
java RemoveDuplicatesFromSortedArray
```

**Expected output:**

```
k = 2, nums = [1, 2]
k = 5, nums = [0, 1, 2, 3, 4]
```

---

## 6. Complexity Analysis

| Operation | Time | Space |
|-----------|------|-------|
| Two-pointer deduplication | O(n) | O(1) |

The array is scanned exactly once with `i`, and `j` only ever moves forward,
so the total work is linear in the size of the array. No extra array or data
structure is allocated — the array is modified in place.

---

## 7. Tips for Interviews

- **Sorted input is the trigger for two pointers:** whenever duplicates must
  be removed from a sorted structure in place, think "read pointer + write
  pointer" before reaching for a `Set` or extra array.
- **The write pointer only moves on success:** `j` advances exactly once per
  unique element found — it never moves backward and never skips ahead.
- **Return an index, not a new array:** many in-place LeetCode problems ask
  for a count/boundary (`k`) rather than a resized array, since Java arrays
  have a fixed size.
- **Edge case first:** always handle the empty array (`nums.length == 0`)
  before starting the loop.

---

## 8. Common Mistakes

1. **Starting `i` at `0` instead of `1`:** comparing `nums[0]` to itself
   wastes an iteration and can miscount uniques if not handled carefully.
   Starting at `1` and comparing to `nums[j]` (not `nums[i-1]`) is simplest.
2. **Allocating a new array:** the problem requires in-place modification
   with O(1) extra space; creating a new array or using a `Set` defeats the
   space requirement even if it produces the correct count.
3. **Returning `j` instead of `j + 1`:** `j` is a zero-based index of the
   last unique element, so the count of unique elements is `j + 1`.
4. **Comparing `nums[i]` to `nums[i - 1]` instead of `nums[j]`:** after `j`
   has been bumped forward, the last *written* unique value lives at
   `nums[j]`, not necessarily at `nums[i - 1]`.

---

## 9. Practice Problems

1. **Remove Duplicates from Sorted Array II (LeetCode 80):** allow each
   element to appear at most twice instead of once.
2. **Remove Element (LeetCode 27):** remove all occurrences of a given value
   in place using the same two-pointer idea.
3. **Move Zeroes:** move all zeroes in an array to the end while keeping the
   relative order of non-zero elements, in place.
4. **Deduplicate an unsorted array:** discuss why this problem's O(n)/O(1)
   two-pointer trick requires the input to already be sorted.
5. **Count unique elements without modifying the array:** return just the
   count `k` without writing into `nums`, and compare the space trade-offs.

---

## 10. Summary

- Because the input is sorted, duplicates are always adjacent, so a single
  forward pass can detect and skip them.
- Two pointers split the work: `i` reads every element once, `j` marks where
  the next unique element should be written.
- `j` only advances when a genuinely new value is found, and the final
  answer is `j + 1`.
- The result is an O(n) time, O(1) space in-place algorithm — no extra
  array, set, or sort required.
