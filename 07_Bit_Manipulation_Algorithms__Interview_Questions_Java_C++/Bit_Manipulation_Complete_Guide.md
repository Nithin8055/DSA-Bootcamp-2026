# Bit Manipulation Algorithms - Complete Guide (Java)

**Video Link:** https://www.youtube.com/watch?v=36PXhnrK9aU
**Video Title:** Bit Manipulation Algorithms | Interview Questions Java C++

**Files in this module:**
- `BitManipulation.java` — all examples together in one `main` (package `bitm`)
- `DecimalToBinary.java` — run decimal-to-binary conversion on its own
- `BinaryToDecimal.java` — run binary-to-decimal conversion on its own
- `BitwiseOperators.java` — run AND / OR / XOR / NOT on their own
- `BitShiftOperators.java` — run left shift / right shift on their own
- `OddEvenCheck.java` — run the odd-or-even check on its own
- `KthBitCheck.java` — run the k-th bit check on its own
- `PowerOfTwoCheck.java` — run the power-of-two check on its own

Each standalone file can be compiled and run independently, for example:
```powershell
javac OddEvenCheck.java
java OddEvenCheck
```

## Table of Contents

1. [Binary Number Basics](#1-binary-number-basics)
2. [Decimal to Binary Conversion](#2-decimal-to-binary-conversion)
3. [Binary to Decimal Conversion](#3-binary-to-decimal-conversion)
4. [Bitwise Operators](#4-bitwise-operators)
5. [Bit Shift Operators](#5-bit-shift-operators)
6. [Odd or Even Check](#6-odd-or-even-check)
7. [Checking the K-th Bit](#7-checking-the-k-th-bit)
8. [Power of Two Check](#8-power-of-two-check)
9. [Java Implementation](#9-java-implementation)
10. [Complexity Summary](#10-complexity-summary)
11. [Tips for Interviews](#11-tips-for-interviews)
12. [Common Mistakes](#12-common-mistakes)
13. [Practice Problems](#13-practice-problems)
14. [Summary](#14-summary)

---

## 1. Binary Number Basics

A binary number uses only the digits `0` and `1`. Each position (bit) has a weight that doubles as you move left:

```
Position:   4    3    2    1    0      (counted from the right, starting at 0)
Weight:    16    8    4    2    1      (2^position)
```

The rightmost bit is the **LSB** (Least Significant Bit). The leftmost bit is the **MSB** (Most Significant Bit).

For example, `10101` is:

```
1*16 + 0*8 + 1*4 + 0*2 + 1*1 = 21
```

```mermaid
graph LR
    P4["2^4 = 16"] --> P3["2^3 = 8"] --> P2["2^2 = 4"] --> P1["2^1 = 2"] --> P0["2^0 = 1"]
```

```mermaid
graph LR
    A["1 (pos 4, ×16)"] --- B["0 (pos 3, ×8)"] --- C["1 (pos 2, ×4)"] --- D["0 (pos 1, ×2)"] --- E["1 (pos 0, ×1)"]
    F["Sum = 16 + 0 + 4 + 0 + 1 = 21"]
```

---

## 2. Decimal to Binary Conversion

Divide the number by 2 repeatedly and collect the remainders. The remainders, read from last to first, form the binary representation.

**Example:** 17

```
17 / 2 = 8  remainder 1
 8 / 2 = 4  remainder 0
 4 / 2 = 2  remainder 0
 2 / 2 = 1  remainder 0
 1 / 2 = 0  remainder 1

Read bottom to top: 10001
```

```mermaid
flowchart TD
    A["n = 17"] --> B["17 / 2 = 8 remainder 1"]
    B --> C["8 / 2 = 4 remainder 0"]
    C --> D["4 / 2 = 2 remainder 0"]
    D --> E["2 / 2 = 1 remainder 0"]
    E --> F["1 / 2 = 0 remainder 1"]
    F --> G["Read remainders bottom-up: 10001"]
```

```mermaid
flowchart TD
    A["decimalToBinary(n)"] --> B{"n == 0?"}
    B -- Yes --> C["return \"0\""]
    B -- No --> D["append n % 2"]
    D --> E["n = n / 2"]
    E --> F{"n > 0?"}
    F -- Yes --> D
    F -- No --> G["reverse digits and return"]
```

```java
private static String decimalToBinary(int n) {
    if (n == 0) {
        return "0";
    }
    StringBuilder res = new StringBuilder();
    while (n > 0) {
        res.append(n % 2);   // last bit first
        n = n / 2;
    }
    return res.reverse().toString();
}
```

The `0` case is handled separately because the loop would otherwise produce an empty string.

---

## 3. Binary to Decimal Conversion

Start from the least significant bit and add `bit * 2^position`.

**Example:** `101`

```
1*4 + 0*2 + 1*1 = 5
```

```mermaid
flowchart TD
    A["binaryToDecimal(bin)"] --> B["res = 0, m = 1"]
    B --> C["i = length - 1"]
    C --> D{"i >= 0?"}
    D -- Yes --> E["res += m * bit(i); m *= 2; i--"]
    E --> D
    D -- No --> F["return res"]
```

```java
private static int binaryToDecimal(String bin) {
    int res = 0;
    int m = 1;
    for (int i = bin.length() - 1; i >= 0; i--) {
        int lastBit = bin.charAt(i) - '0';
        res += m * lastBit;
        m *= 2;
    }
    return res;
}
```

---

## 4. Bitwise Operators

Bitwise operators work on each bit of the operands independently.

| Operator | Name | Meaning |
|----------|------|---------|
| `&` | AND | 1 only if both bits are 1 |
| `\|` | OR | 1 if at least one bit is 1 |
| `^` | XOR | 1 only if the bits are different |
| `~` | NOT | Flips every bit |

```mermaid
flowchart LR
    AND["& AND"] --> ANDd["1 only if both bits are 1"]
    OR["\| OR"] --> ORd["1 if at least one bit is 1"]
    XOR["^ XOR"] --> XORd["1 only if the bits are different"]
    NOT["~ NOT"] --> NOTd["flips every bit"]
```

**Truth table for two bits `a` and `b`:**

| a | b | a & b | a \| b | a ^ b |
|---|---|-------|--------|-------|
| 0 | 0 | 0 | 0 | 0 |
| 0 | 1 | 0 | 1 | 1 |
| 1 | 0 | 0 | 1 | 1 |
| 1 | 1 | 1 | 1 | 0 |

**Worked example:** `5 = 101` and `6 = 110`

```
  101   (5)
& 110   (6)
-----
  100   = 4

  101   (5)
| 110   (6)
-----
  111   = 7

  101   (5)
^ 110   (6)
-----
  011   = 3
```

```mermaid
graph TD
    A["5 = 101"]
    B["6 = 110"]
    A --> C["AND: 100 = 4"]
    B --> C
    A --> D["OR:  111 = 7"]
    B --> D
    A --> E["XOR: 011 = 3"]
    B --> E
```

**NOT (`~`)** in Java uses two's complement, so `~n == -(n + 1)`. For example, `~5 == -6`.

```mermaid
flowchart TD
    A["n"] --> B["& operand"]
    A --> C["\| operand"]
    A --> D["^ operand"]
    A --> E["~ (unary, two's complement)"]
    E --> F["~n == -(n + 1)"]
```

---

## 5. Bit Shift Operators

| Operator | Name | Effect on a non-negative number |
|----------|------|---------------------------------|
| `<<` | Left shift | Moves every bit left and fills with 0. Equivalent to `* 2` |
| `>>` | Right shift | Moves every bit right and drops the LSB. Equivalent to `/ 2` (floor) |

Examples:

```
101  << 1 = 1010   (5 -> 10)
101  >> 1 = 10     (5 -> 2)
```

```mermaid
graph LR
    A["101 (5)"] -->|"<< 1"| B["1010 (10)"]
    A -->|">> 1"| C["10 (2)"]
```

```mermaid
graph LR
    subgraph "Left shift: bits move left, 0 fills on the right"
    L3["b3"] --> L2["b2"] --> L1["b1"] --> L0["b0"] --> LZ["0 (new LSB)"]
    end
```

```mermaid
flowchart LR
    S1["n << 1"] --> S2["multiply by 2"]
    S3["n >> 1"] --> S4["divide by 2 (floor)"]
```

---

## 6. Odd or Even Check

The LSB decides parity. Only the last bit is kept by `n & 1`:

- If the last bit is `1`, the number is odd.
- If the last bit is `0`, the number is even.

```java
private static boolean isOdd(int n) {
    return (n & 1) == 1;
}
```

Checking `34567866` (ends in `0`) gives `false`. Checking `34567869` (ends in `1`) gives `true`.

```mermaid
flowchart TD
    A["isOdd(n)"] --> B["n & 1"]
    B --> C{"result == 1?"}
    C -- Yes --> D["odd"]
    C -- No --> E["even"]
```

```mermaid
graph LR
    A["34567866 & 1 = 0 → even"]
    B["34567869 & 1 = 1 → odd"]
```

---

## 7. Checking the K-th Bit

Positions are counted from the right, starting at 1 for the LSB. To read the k-th bit:

1. Shift right by `k - 1` so the target bit moves to position 0.
2. Mask with `& 1` to keep only that bit.

```java
private static boolean isKthBitSet(int n, int k) {
    return ((n >> (k - 1)) & 1) == 1;
}
```

**Example:** `10 = 1010`

- 2nd bit: `(10 >> 1) & 1 = 5 & 1 = 1`, so it is set.
- 3rd bit: `(10 >> 2) & 1 = 2 & 1 = 0`, so it is not set.

```mermaid
flowchart TD
    A["isKthBitSet(n, k)"] --> B["shift = n >> (k - 1)"]
    B --> C["bit = shift & 1"]
    C --> D{"bit == 1?"}
    D -- Yes --> E["k-th bit is set"]
    D -- No --> F["k-th bit is not set"]
```

---

## 8. Power of Two Check

A power of two has exactly one bit set:

```
1  = 0001
2  = 0010
4  = 0100
8  = 1000
16 = 10000
```

Subtracting 1 flips the lowest set bit and every bit below it. ANDing with the original leaves 0 only when there is a single set bit:

```
n      = 1000  (8)
n - 1  = 0111  (7)
n & (n-1) = 0000  -> power of two
```

```java
private static boolean isPowerOfTwo(int n) {
    return n > 0 && (n & (n - 1)) == 0;
}
```

The `n > 0` check matters. `0` has no set bits, and `0 & (0 - 1)` is also `0`, so without the check `0` would wrongly pass.

```mermaid
flowchart TD
    A["isPowerOfTwo(n)"] --> B{"n > 0?"}
    B -- No --> C["false"]
    B -- Yes --> D["n & (n - 1)"]
    D --> E{"result == 0?"}
    E -- Yes --> F["true (power of two)"]
    E -- No --> G["false"]
```

---

## 9. Java Implementation

The full program is in [`BitManipulation.java`](BitManipulation.java). It includes:

- Decimal to binary and binary to decimal conversion
- All bitwise operators and shifts
- Odd or even check
- K-th bit check
- Power of two check

Compile and run it from this folder:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out BitManipulation.java
java -cp out bitm.BitManipulation
```

**Expected output:**

```
Binary of 17 is 10001
Binary 101 is 5 in decimal
5 & 6 = 4
5 | 6 = 7
5 ^ 6 = 3
~5 = -6
5 << 1 = 10
5 >> 1 = 2
34567866 is odd? false
34567869 is odd? true
3rd bit of 10 (1010) is set? false
2nd bit of 10 (1010) is set? true
Is 16 a power of 2? true
Is 18 a power of 2? false
Is 0 a power of 2? false
```

---

## 10. Complexity Summary

| Operation | Time | Space |
|-----------|------|-------|
| Decimal to binary | O(log n) | O(log n) |
| Binary to decimal | O(length) | O(1) |
| Odd or even | O(1) | O(1) |
| K-th bit check | O(1) | O(1) |
| Power of two check | O(1) | O(1) |

Each bitwise operation is O(1) for fixed-width integers (32 or 64 bits), so the bit tricks are faster than arithmetic loops where they apply.

---

## 11. Tips for Interviews

- **Memorize the core tricks:** `n & 1` (odd/even), `n & (n - 1)` (clear lowest set bit, power of two), `n >> k & 1` (k-th bit).
- **Shifts as multiply and divide:** `n << 1` is `n * 2`, and `n >> 1` is `n / 2` for non-negative numbers.
- **Use XOR for pairs:** `a ^ a == 0` and `a ^ 0 == a`. This is the basis of the "single number" problem.
- **Know operator precedence in Java:** `==` binds tighter than `&`, so write `(n & 1) == 1` with explicit parentheses.
- **Be ready to explain the two's complement behavior of `~`.**

---

## 12. Common Mistakes

1. **Forgetting parentheses:** `n & 1 == 1` is parsed as `n & (1 == 1)`, which does not compile for an `int`. Write `(n & 1) == 1`.
2. **Mixing up 0-indexed and 1-indexed bit positions:** The lecture counts the k-th bit from the right starting at 1. Shifting by `k` instead of `k - 1` gives the wrong bit.
3. **Accepting `0` as a power of two:** Always check `n > 0` before using `n & (n - 1)`.
4. **Using `>>` on negative numbers without thinking:** `>>` is an arithmetic shift in Java and keeps the sign. Use `>>>` for a logical shift.
5. **Building binary strings without reversing:** `n % 2` produces the bits from the least significant side first.

---

## 13. Practice Problems

1. **Count set bits:** Count how many 1s are in the binary form of `n`. Hint: repeat `n = n & (n - 1)` and count the iterations.
2. **Single number:** Given an array where every element appears twice except one, find the one. Hint: XOR all elements.
3. **Set the k-th bit:** Return `n | (1 << (k - 1))`.
4. **Clear the k-th bit:** Return `n & ~(1 << (k - 1))`.
5. **Toggle the k-th bit:** Return `n ^ (1 << (k - 1))`.
6. **Check if two numbers differ in exactly one bit:** Hint: `(a ^ b)` must be a power of two.
7. **Reverse bits of a 32-bit integer.**
8. **Count the number of bits that differ between two integers** (Hamming distance). Hint: count set bits of `a ^ b`.

---

## 14. Summary

- Binary numbers are base-2 positional numbers. Converting between decimal and binary is repeated division or multiplication by powers of two.
- Bitwise operators `&`, `|`, `^`, `~` work on each bit independently.
- Shifts `<<` and `>>` multiply and divide by 2.
- A few one-line tricks solve common interview questions: odd or even (`n & 1`), k-th bit (`(n >> (k-1)) & 1`), and power of two (`n > 0 && (n & (n-1)) == 0`).
- Bit manipulation runs in constant time for fixed-width integers and is a frequent interview topic.
