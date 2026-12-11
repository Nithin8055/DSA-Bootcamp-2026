# LeetCode 2894: Divisible and Non-divisible Sums Difference - Complete Guide (Java)

**Video Link:** https://www.youtube.com/watch?v=12oazAhw-bc
**Video Title:** LeetCode 2894: Divisible and Non-divisible Sums Difference

**Files in this module:**
- `DivisibleAndNonDivisibleSumsDifference.java` — the full solution in one `main`
- `SumOfRange.java` — run the arithmetic series sum formula on its own
- `SumOfMultiples.java` — run the sum-of-multiples formula on its own
- `DifferenceOfSums.java` — run the final combined solution on its own

Each standalone file can be compiled and run independently, for example:
```powershell
javac SumOfMultiples.java
java SumOfMultiples
```

---

## Table of Contents

1. [Problem Statement](#1-problem-statement)
2. [Brute-Force Approach](#2-brute-force-approach)
3. [Key Insight: Arithmetic Series Formula](#3-key-insight-arithmetic-series-formula)
4. [Deriving the Sum of Multiples](#4-deriving-the-sum-of-multiples)
5. [Putting It Together](#5-putting-it-together)
6. [Java Implementation](#6-java-implementation)
7. [Complexity Analysis](#7-complexity-analysis)
8. [Tips for Interviews](#8-tips-for-interviews)
9. [Common Mistakes](#9-common-mistakes)
10. [Practice Problems](#10-practice-problems)
11. [Summary](#11-summary)

---

## 1. Problem Statement

You are given two positive integers `n` and `m`. Define:

- `num1` = the sum of all integers in the range `[1, n]` that are **not divisible** by `m`.
- `num2` = the sum of all integers in the range `[1, n]` that **are divisible** by `m`.

Return `num1 - num2`.

**Example 1:** `n = 10, m = 3` → `19`
**Example 2:** `n = 5, m = 6` → `15`

---

## 2. Brute-Force Approach

The direct way is to loop from `1` to `n`, check `i % m == 0`, and add `i` to `num2` if divisible or to `num1` otherwise:

```java
int num1 = 0, num2 = 0;
for (int i = 1; i <= n; i++) {
    if (i % m == 0) {
        num2 += i;
    } else {
        num1 += i;
    }
}
return num1 - num2;
```

```mermaid
flowchart TD
    A["i = 1"] --> B{"i <= n?"}
    B -- No --> C["return num1 - num2"]
    B -- Yes --> D{"i % m == 0?"}
    D -- Yes --> E["num2 += i"]
    D -- No --> F["num1 += i"]
    E --> G["i++"]
    F --> G
    G --> B
```

This works but costs O(n) time. Since `n` can be large, the loop can be replaced
with a constant-time formula using basic math.

---

## 3. Key Insight: Arithmetic Series Formula

The sum of all integers from `1` to `n` has a closed-form formula:

```
sum(1..n) = 1 + 2 + 3 + ... + n = n * (n + 1) / 2
```

```mermaid
flowchart LR
    A["1 + 2 + ... + n"] --> B["n * (n + 1) / 2"]
```

If every number from `1` to `n` were **not** divisible by `m`, `num1` would just
be `sum(1..n)`. The actual `num1` is this total minus whatever is divisible by
`m` (that part belongs to `num2` instead), so the next step is to find a
formula for the sum of multiples of `m`.

---

## 4. Deriving the Sum of Multiples

The multiples of `m` in the range `[1, n]` are:

```
m, 2m, 3m, ..., x*m        where x = n / m (integer division)
```

**Example:** `n = 10, m = 3` → multiples are `3, 6, 9`, so `x = 10 / 3 = 3`.

```mermaid
flowchart TD
    A["multiples of m up to n"] --> B["m, 2m, 3m, ..., x*m"]
    B --> C["x = n / m"]
```

Factor `m` out of every term:

```
m + 2m + 3m + ... + x*m = m * (1 + 2 + 3 + ... + x) = m * x * (x + 1) / 2
```

```mermaid
flowchart LR
    A["m*1 + m*2 + ... + m*x"] --> B["m * (1 + 2 + ... + x)"]
    B --> C["m * x * (x + 1) / 2"]
```

So:

```
num2 = m * x * (x + 1) / 2,   where x = n / m
```

**Worked example:** `n = 10, m = 3` → `x = 3` → `num2 = 3 * 3 * 4 / 2 = 18` (which is `3 + 6 + 9`).

---

## 5. Putting It Together

```
sumAll = n * (n + 1) / 2
num2   = m * x * (x + 1) / 2,  where x = n / m
num1   = sumAll - num2
answer = num1 - num2 = sumAll - 2 * num2
```

```mermaid
flowchart TD
    A["sumAll = n * (n + 1) / 2"] --> D["num1 = sumAll - num2"]
    B["x = n / m"] --> C["num2 = m * x * (x + 1) / 2"]
    C --> D
    D --> E["answer = num1 - num2"]
    C --> E
```

**Worked example:** `n = 10, m = 3`

```
sumAll = 10 * 11 / 2 = 55
num2   = 18   (3 + 6 + 9)
num1   = 55 - 18 = 37
answer = 37 - 18 = 19
```

This matches the expected output `19`.

---

## 6. Java Implementation

The full program is in [`DivisibleAndNonDivisibleSumsDifference.java`](DivisibleAndNonDivisibleSumsDifference.java):

```java
private static int sumOfRange(int n) {
    return n * (n + 1) / 2;
}

private static int sumOfMultiples(int n, int m) {
    int x = n / m;
    return m * (x * (x + 1) / 2);
}

private static int differenceOfSums(int n, int m) {
    int sumAll = sumOfRange(n);
    int num2 = sumOfMultiples(n, m);
    int num1 = sumAll - num2;
    return num1 - num2;
}
```

Compile and run it from this folder:

```powershell
javac DivisibleAndNonDivisibleSumsDifference.java
java DivisibleAndNonDivisibleSumsDifference
```

**Expected output:**

```
differenceOfSums(10, 3) = 19
differenceOfSums(5, 6)  = 15
```

---

## 7. Complexity Analysis

| Approach | Time | Space |
|----------|------|-------|
| Brute-force loop | O(n) | O(1) |
| Arithmetic series formula | O(1) | O(1) |

Both `sumOfRange` and `sumOfMultiples` are single-expression computations, so
the whole solution runs in constant time and constant space regardless of how
large `n` is.

---

## 8. Tips for Interviews

- **Recognize the pattern:** any time a problem asks for a running sum over a
  contiguous range of integers, check whether `n * (n + 1) / 2` applies before
  reaching for a loop.
- **Factor out the common multiplier:** summing `m, 2m, 3m, ..., x*m` is the
  same as `m` times the sum of `1..x`. This factoring trick generalizes to
  many "sum of multiples" problems.
- **Reuse building blocks:** `sumOfMultiples(n, m)` depends only on
  `sumOfRange`, so write it once and reuse it instead of duplicating the
  formula.
- **Watch integer division:** `x = n / m` is intentionally an integer division
  (floor), since it represents a count of whole multiples.

---

## 9. Common Mistakes

1. **Looping when a formula exists:** an O(n) loop still passes for small
   inputs but is unnecessary extra work once the formula is known.
2. **Computing `num1` directly with another loop/formula instead of
   subtracting:** it's simpler and less error-prone to derive
   `num1 = sumAll - num2` than to build a separate formula for "not divisible"
   sums.
3. **Forgetting the final subtraction order:** the answer is `num1 - num2`,
   not `num2 - num1`. Mixing this up gives the negated answer.
4. **Off-by-one in the multiples count:** `x = n / m` already accounts for
   this correctly as long as integer division is used; using floating-point
   division before truncating differently can introduce rounding errors.

---

## 10. Practice Problems

1. **Sum of a range `[a, b]`:** generalize `sumOfRange` to compute the sum of
   integers from `a` to `b` using `sumOfRange(b) - sumOfRange(a - 1)`.
2. **Count of multiples in `[a, b]`:** find how many multiples of `m` lie in
   an arbitrary range `[a, b]`.
3. **Sum of non-multiples only:** write a function that returns `num1`
   directly (no `num2` needed) and confirm it matches
   `sumOfRange(n) - sumOfMultiples(n, m)`.
4. **Two divisors:** compute the sum of integers in `[1, n]` divisible by
   either `m` or `k` (careful with double-counting multiples of both).
5. **Generalize to `long`:** rewrite the solution using `long` arithmetic so
   it does not overflow for very large `n`.

---

## 11. Summary

- The brute-force approach loops through every number once, giving O(n) time.
- The sum of `1..n` has a closed-form formula: `n * (n + 1) / 2`.
- The sum of multiples of `m` up to `n` factors into
  `m * x * (x + 1) / 2`, where `x = n / m`.
- `num1 = sumOfRange(n) - num2`, so the final answer is
  `sumOfRange(n) - 2 * sumOfMultiples(n, m)`.
- This formula-based approach runs in O(1) time and O(1) space, independent of
  how large `n` is.
