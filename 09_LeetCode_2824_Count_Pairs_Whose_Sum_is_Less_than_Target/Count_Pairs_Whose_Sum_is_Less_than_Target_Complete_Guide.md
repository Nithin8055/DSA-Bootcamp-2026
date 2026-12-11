# LeetCode 2824: Count Pairs Whose Sum is Less than Target - Complete Guide (Java)

**Video Link:** https://www.youtube.com/watch?v=JFv928_0_L4
**Video Title:** LeetCode 2824: Count Pairs Whose Sum is Less than Target

**Files in this module:**
- `CountPairsLessThanTarget.java` — both approaches together in one `main`
- `BruteForceCountPairs.java` — run the brute-force approach on its own
- `TwoPointerCountPairs.java` — run the sort + two-pointer approach on its own

Each standalone file can be compiled and run independently, for example:
```powershell
javac TwoPointerCountPairs.java
java TwoPointerCountPairs
```

---

## Table of Contents

1. [Problem Statement](#1-problem-statement)
2. [Brute-Force Approach](#2-brute-force-approach)
3. [Why Sorting Helps](#3-why-sorting-helps)
4. [Sort + Two-Pointer Approach](#4-sort--two-pointer-approach)
5. [Walking Through an Example](#5-walking-through-an-example)
6. [Java Implementation](#6-java-implementation)
7. [Complexity Analysis](#7-complexity-analysis)
8. [Tips for Interviews](#8-tips-for-interviews)
9. [Common Mistakes](#9-common-mistakes)
10. [Practice Problems](#10-practice-problems)
11. [Summary](#11-summary)

---

## 1. Problem Statement

Given a 0-indexed list of integers `nums` and an integer `target`, count the
number of pairs `(i, j)` where `i < j` and `nums.get(i) + nums.get(j) < target`.

**Example 1:** `nums = [-1, 1, 2, 3, 1], target = 2` → `3`
(pairs `(0,1)`, `(0,2)`, `(0,4)`: `-1+1=0`, `-1+2=1`, `-1+1=0`, all `< 2`)

**Example 2:** `nums = [-6, 2, 5, -2, -7, -1, 3], target = -2` → `10`

The LeetCode signature takes `nums` as a `List<Integer>`, not an array, which
matters for which sort method is available (`List.sort` instead of
`Arrays.sort`).

---

## 2. Brute-Force Approach

Check every pair `(i, j)` with `i < j` directly:

```java
int result = 0;
for (int i = 0; i < nums.size(); i++) {
    for (int j = i + 1; j < nums.size(); j++) {
        if (nums.get(i) + nums.get(j) < target) {
            result++;
        }
    }
}
return result;
```

```mermaid
flowchart TD
    A["i = 0"] --> B{"i < size?"}
    B -- No --> C["return result"]
    B -- Yes --> D["j = i + 1"]
    D --> E{"j < size?"}
    E -- Yes --> F{"nums[i] + nums[j] < target?"}
    F -- Yes --> G["result++"]
    F -- No --> H["j++"]
    G --> H
    H --> E
    E -- No --> I["i++"]
    I --> B
```

This checks `n * (n - 1) / 2` pairs no matter what, giving O(n²) time. Since
the array is not sorted, there is no way to skip ahead or break early.

---

## 3. Why Sorting Helps

Once `nums` is sorted in ascending order, a useful property appears: if the
two smallest-remaining and largest-remaining elements (`left` and `right`)
already sum to less than `target`, then `left` paired with **any** element
between `left` and `right` also sums to less than `target` — because every
element in between is smaller than `nums[right]`.

```mermaid
flowchart LR
    A["sorted ascending"] --> B["left + right < target?"]
    B -- Yes --> C["left pairs with every index up to right"]
    B -- No --> D["right is too big, move right inward"]
```

This means whole ranges of valid pairs can be counted at once instead of
checking them one by one.

---

## 4. Sort + Two-Pointer Approach

1. Sort `nums` ascending.
2. Place `left = 0` and `right = size - 1`.
3. While `left < right`:
   - If `nums[left] + nums[right] < target`: every index between `left` and
     `right` also forms a valid pair with `left`, so add `(right - left)` to
     the count, then move `left` forward.
   - Otherwise, `nums[right]` is too large for any pairing right now, so move
     `right` backward.

```mermaid
flowchart TD
    A["sort nums ascending"] --> B["left = 0, right = size - 1"]
    B --> C{"left < right?"}
    C -- No --> D["return count"]
    C -- Yes --> E{"nums[left] + nums[right] < target?"}
    E -- Yes --> F["count += right - left"]
    F --> G["left++"]
    E -- No --> H["right--"]
    G --> C
    H --> C
```

---

## 5. Walking Through an Example

`nums = [-6, 2, 5, -2, -7, -1, 3]`, `target = -2`

Sorted: `[-7, -6, -2, -1, 2, 3, 5]`

```mermaid
graph LR
    A["left=0 (-7), right=6 (5): -7+5=-2, not < -2 → right--"]
    A --> B["left=0 (-7), right=5 (3): -7+3=-4 < -2 → count += 5-0=5, left++"]
    B --> C["left=1 (-6), right=5 (3): -6+3=-3 < -2 → count += 5-1=4, left++"]
    C --> D["left=2 (-2), right=5 (3): -2+3=1, not < -2 → right--"]
    D --> E["left=2 (-2), right=4 (2): -2+2=0, not < -2 → right--"]
    E --> F["left=2 (-2), right=3 (-1): -2+-1=-3 < -2 → count += 3-2=1, left++"]
    F --> G["left=3, right=3: loop ends"]
    G --> H["total count = 5 + 4 + 1 = 10"]
```

This matches the expected output `10`.

---

## 6. Java Implementation

The full program is in [`CountPairsLessThanTarget.java`](CountPairsLessThanTarget.java):

```java
private static int countPairsBruteForce(List<Integer> nums, int target) {
    int result = 0;
    for (int i = 0; i < nums.size(); i++) {
        for (int j = i + 1; j < nums.size(); j++) {
            if (nums.get(i) + nums.get(j) < target) {
                result++;
            }
        }
    }
    return result;
}

private static int countPairsTwoPointer(List<Integer> nums, int target) {
    List<Integer> sorted = new ArrayList<>(nums);
    sorted.sort((a, b) -> a - b);

    int l = 0;
    int r = sorted.size() - 1;
    int count = 0;
    while (l < r) {
        if (sorted.get(l) + sorted.get(r) < target) {
            count += r - l;
            l++;
        } else {
            r--;
        }
    }
    return count;
}
```

Compile and run it from this folder:

```powershell
javac CountPairsLessThanTarget.java
java CountPairsLessThanTarget
```

**Expected output:**

```
countPairsBruteForce(nums1, 2) = 3
countPairsTwoPointer(nums1, 2) = 3
countPairsBruteForce(nums2, -2) = 10
countPairsTwoPointer(nums2, -2) = 10
```

---

## 7. Complexity Analysis

| Approach | Time | Space |
|----------|------|-------|
| Brute force | O(n²) | O(1) |
| Sort + two pointers | O(n log n) | O(1) extra (sort may use internal space) |

The brute force checks every pair explicitly. The two-pointer approach pays
`O(n log n)` to sort once, then scans the sorted list with two pointers in a
single `O(n)` pass, counting whole ranges of pairs at a time instead of one
pair at a time.

---

## 8. Tips for Interviews

- **Sorting unlocks two pointers:** whenever a problem involves pair sums and
  a threshold, sorting first often turns an O(n²) brute force into an
  O(n log n) two-pointer scan.
- **Count ranges, not single pairs:** the key trick is recognizing that once
  `left + right < target` holds, it holds for every index between them too —
  so add `(right - left)` instead of incrementing one at a time.
- **Move the pointer that caused the problem:** if the sum is too large, the
  larger value (`right`) is the one to blame, so move `right` inward. If the
  sum is small enough, `left` has done its job for this `right`-adjusted
  range, so move `left` forward.
- **Know your collection type:** `List<Integer>` sorts via
  `list.sort(Comparator)`, while an array sorts via `Arrays.sort(array)`.

---

## 9. Common Mistakes

1. **Forgetting to copy the list before sorting:** sorting the input `nums`
   directly mutates the caller's list. Copy into a new `ArrayList` first if
   the original order must be preserved.
2. **Off-by-one when counting the range:** the number of valid pairs for the
   current `left` is `right - left`, not `right - left + 1`, since `left`
   itself is not paired with itself.
3. **Moving both pointers in the same branch:** only one pointer moves per
   iteration of the loop — advancing both at once skips potential pairs.
4. **Using `<=` instead of `<` for the loop condition:** the loop must stop
   when `left == right` since a pair needs two distinct indices.

---

## 10. Practice Problems

1. **Count pairs with sum equal to target:** adapt the two-pointer idea to
   count pairs where `nums[left] + nums[right] == target` exactly.
2. **Count pairs with sum greater than target:** mirror this problem by
   counting ranges where the sum exceeds target instead of falling short.
3. **Three-sum variant:** fix one index and run the two-pointer technique on
   the remaining list to count or find triplets with a given sum.
4. **Closest pair to target:** find the pair whose sum is closest to
   `target` (not necessarily less than it).
5. **Generalize to arrays:** rewrite both solutions assuming `nums` is an
   `int[]` instead of a `List<Integer>`, adjusting the sort call accordingly.

---

## 11. Summary

- The brute-force approach checks every pair directly in O(n²) time.
- Sorting the list first enables a two-pointer scan: if the smallest and
  largest remaining elements already sum below `target`, everything between
  them does too.
- Each two-pointer step either counts a whole range of pairs at once (moving
  `left` forward) or discards one invalid upper bound (moving `right`
  backward), giving an overall O(n log n) solution dominated by the sort.
- Recognizing "sorted array + threshold on a pair sum" as a two-pointer
  signal is a broadly reusable interview pattern.
