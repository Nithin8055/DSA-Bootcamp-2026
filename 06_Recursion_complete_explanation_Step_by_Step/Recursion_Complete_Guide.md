# Recursion: Complete Explanation (Step by Step)

**Video Link:** https://www.youtube.com/watch?v=0QSKP8dQ9JM
**Video Title:** Recursion complete explanation (Step by Step)

**Files in this module:**
- `Recursion.java` — all examples together in one `main`
- `FactorialNonTail.java` — run factorial (non-tail) on its own
- `FactorialTail.java` — run factorial (tail, with accumulator) on its own
- `PrintOneToN.java` — run printing 1 to N on its own
- `PrintNtoOne.java` — run printing N to 1 on its own

Each standalone file can be compiled and run independently, for example:
```powershell
javac FactorialNonTail.java
java FactorialNonTail
```

---

## Table of Contents

1. [What is Recursion?](#1-what-is-recursion)
2. [Factorial Using Recursion](#2-factorial-using-recursion)
3. [Understanding the Call Stack](#3-understanding-the-call-stack)
4. [Printing 1 to N and N to 1](#4-printing-1-to-n-and-n-to-1)
5. [Non-Tail vs Tail Recursion](#5-non-tail-vs-tail-recursion)
6. [Converting to Tail Recursion with an Accumulator](#6-converting-to-tail-recursion-with-an-accumulator)
7. [Complexity Analysis](#7-complexity-analysis)
8. [Tips](#8-tips)
9. [Common Mistakes](#9-common-mistakes)
10. [Practice Problems](#10-practice-problems)
11. [Summary](#11-summary)

---

## 1. What is Recursion?

Recursion is a technique where a function calls itself to solve a problem. The problem is solved by reducing it to a smaller instance of the same problem.

Every recursive solution needs two parts:

1. **Base case:** the condition where the function stops calling itself and returns a value directly.
2. **Recursive case:** the function calls itself with a smaller or simpler input that moves toward the base case.

Without a base case, the calls never end and the program fails with a `StackOverflowError` in Java.

---

## 2. Factorial Using Recursion

The factorial of `n` (written `n!`) is `n * (n-1) * ... * 1`. It can be defined recursively:

```
factorial(n) = n * factorial(n - 1)
factorial(1) = 1          // base case
```

```java
public static int factorial(int n) {
    // Base case: stop the recursion
    if (n == 1) {
        return 1;
    }
    // Recursive case: n multiplied by the factorial of a smaller number
    return n * factorial(n - 1);
}
```

```mermaid
flowchart TD
    A["factorial(n)"] --> B{"n == 1?"}
    B -- Yes --> C["return 1"]
    B -- No --> D["return n * factorial(n - 1)"]
```

Calling `factorial(5)` gives `120`.

### How the Values Come Back

The calls first go down until the base case is reached, then the returned values are multiplied on the way back up:

```
factorial(5) = 5 * factorial(4)
             = 5 * 4 * factorial(3)
             = 5 * 4 * 3 * factorial(2)
             = 5 * 4 * 3 * 2 * factorial(1)
             = 5 * 4 * 3 * 2 * 1
             = 120
```

```mermaid
graph TD
    F5["factorial(5)"] --> F4["factorial(4)"]
    F4 --> F3["factorial(3)"]
    F3 --> F2["factorial(2)"]
    F2 --> F1["factorial(1) = 1"]
```

*Calls going down until the base case is reached.*

```mermaid
graph BT
    R1["factorial(1) returns 1"] --> R2["factorial(2) returns 2*1 = 2"]
    R2 --> R3["factorial(3) returns 3*2 = 6"]
    R3 --> R4["factorial(4) returns 4*6 = 24"]
    R4 --> R5["factorial(5) returns 5*24 = 120"]
```

*Return values multiplying together on the way back up.*

---

## 3. Understanding the Call Stack

Each function call creates a **stack frame** holding its parameters and local variables. Frames are pushed when a call starts and popped when it returns.

- **Going down:** code written before the recursive call runs once per call.
- **Coming up:** code written after the recursive call runs once the deeper call returns.

```mermaid
sequenceDiagram
    participant Caller
    participant f5 as factorial(5)
    participant f4 as factorial(4)
    participant f3 as factorial(3)
    participant f2 as factorial(2)
    participant f1 as factorial(1)
    Caller->>f5: call
    f5->>f4: call
    f4->>f3: call
    f3->>f2: call
    f2->>f1: call
    f1-->>f2: return 1
    f2-->>f3: return 2
    f3-->>f4: return 6
    f4-->>f5: return 24
    f5-->>Caller: return 120
```

---

## 4. Printing 1 to N and N to 1

### Printing 1 to N

Print first, then recurse. The number is printed on the way down.

```java
public static void printOneToN(int n, int i) {
    if (i > n) {
        return;
    }
    System.out.print(i);
    printOneToN(n, i + 1);
}
```

For `n = 4` the output is `1234`.

```mermaid
sequenceDiagram
    participant Caller
    participant i1 as printOneToN(4,1)
    participant i2 as printOneToN(4,2)
    participant i3 as printOneToN(4,3)
    participant i4 as printOneToN(4,4)
    participant i5 as printOneToN(4,5)
    Caller->>i1: call
    Note right of i1: print 1
    i1->>i2: call
    Note right of i2: print 2
    i2->>i3: call
    Note right of i3: print 3
    i3->>i4: call
    Note right of i4: print 4
    i4->>i5: call
    Note right of i5: i > n, return
    i5-->>i4: return
    i4-->>i3: return
    i3-->>i2: return
    i2-->>i1: return
    i1-->>Caller: return
```

### Printing N to 1

Print first, then recurse. Because `n` decreases on each call, the output runs from `n` down to 1.

```java
public static void printNtoOne(int n) {
    if (n == 0) {
        return;
    }
    System.out.print(n);
    printNtoOne(n - 1);
}
```

For `n = 4` the output is `4321`.

```mermaid
flowchart TD
    A["printNtoOne(n)"] --> B{"n == 0?"}
    B -- Yes --> C["return"]
    B -- No --> D["print(n)"]
    D --> E["printNtoOne(n - 1)"]
```

> **Note:** The lecture also shows a version written with `goto start;` in C-style code to make the jump back explicit. Java has no `goto`, so the recursive version above is the equivalent.

```mermaid
flowchart TD
    Start(["start:"]) --> Check{"n == 0?"}
    Check -- Yes --> Done["return"]
    Check -- No --> Print["print(n); n = n - 1"]
    Print --> Start
```

---

## 5. Non-Tail vs Tail Recursion

- **Non-tail recursion:** after the recursive call returns, more work is still needed (for example `n * factorial(n - 1)`).
- **Tail recursion:** the recursive call is the very last action. Nothing is left to do after it returns.

```java
// Non-tail: multiplication happens after the call returns
public static int factorialNonTail(int n) {
    if (n == 1) return 1;
    return n * factorialNonTail(n - 1);
}
```

Java does not guarantee tail call optimization, so a tail-recursive method still uses one stack frame per call in Java.

---

## 6. Converting to Tail Recursion with an Accumulator

To make factorial tail-recursive, pass the partial result down as an extra parameter called an **accumulator**.

```java
// Tail-recursive factorial using a helper with an accumulator
public static int factorialTail(int n) {
    return helper(n, 1);
}

private static int helper(int n, int answer) {
    if (n == 1) {
        return answer;
    }
    return helper(n - 1, answer * n);
}
```

Calling `factorialTail(5)` returns `120`, the same as the non-tail version. The multiplication now happens before the call, so nothing remains after it returns.

```mermaid
flowchart TD
    A["factorialTail(n)"] --> B["helper(n, 1)"]
    B --> C{"n == 1?"}
    C -- Yes --> D["return answer"]
    C -- No --> E["helper(n - 1, answer * n)"]
    E --> C
```

A tail-recursive function can usually be rewritten as a loop, which avoids the extra stack frames:

```java
public static int factorialLoop(int n) {
    int answer = 1;
    for (int i = 2; i <= n; i++) {
        answer *= i;
    }
    return answer;
}
```

---

## 7. Complexity Analysis

| Function | Time | Space (call stack) |
|----------|------|--------------------|
| `factorial(n)` | O(n) | O(n) |
| `printOneToN(n)` | O(n) | O(n) |
| `printNtoOne(n)` | O(n) | O(n) |
| `factorialTail(n)` (Java) | O(n) | O(n) |
| `factorialLoop(n)` | O(n) | O(1) |

Each call does constant work and there are `n` calls, so time is O(n). The recursion keeps one frame per pending call, so the stack space is O(n).

---

## 8. Tips

- Write the base case first. Ask "when should this stop?" before writing the recursive call.
- Trust the recursive call. Assume `f(n-1)` returns the correct answer and focus on how to combine it with `n`.
- Draw the call stack for a small input such as `n = 3` to check the order of output.
- Put code before the recursive call if it should run on the way down, and after it if it should run on the way up.

---

## 9. Common Mistakes

- **Missing or wrong base case:** the recursion never ends, causing `StackOverflowError`.
- **Base case never reached:** for example, `n` moves away from the base case instead of toward it.
- **Wrong print order:** printing before vs after the recursive call changes the output order. Printing after a call that decrements `n` gives 1..N instead of N..1.
- **Off-by-one errors:** `n == 1` and `n == 0` as base cases give different call counts. This guide uses `n == 1` for factorial (as in the lecture) and `n == 0` for `printNtoOne` (so that `printNtoOne(0)` returns immediately).
- **Expecting Java to optimize tail calls:** Java does not guarantee this, so deep recursion can still overflow the stack.

---

## 10. Practice Problems

1. Write a recursive function to compute the sum of numbers from 1 to `n`.
2. Write a recursive function to compute the `n`-th Fibonacci number. Discuss its complexity.
3. Print numbers from `n` down to 1 without using a loop.
4. Write a tail-recursive function to compute the sum of digits of a number.
5. Write a recursive function that reverses a string.

---

## 11. Summary

- Recursion solves a problem by calling itself on a smaller input, with a base case to stop.
- Each call uses a stack frame. Code before the recursive call runs going down, and code after it runs coming up.
- Printing before the recursive call prints in the order the calls are made. Printing after it prints in reverse. With `i` increasing, printing first gives 1..N; with `n` decreasing, printing first gives N..1.
- Tail recursion has nothing left to do after the recursive call. An accumulator converts non-tail recursion into tail recursion, and a loop can replace it.
