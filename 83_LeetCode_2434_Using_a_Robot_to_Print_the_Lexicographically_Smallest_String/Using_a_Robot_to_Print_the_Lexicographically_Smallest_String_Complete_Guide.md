# LeetCode 2434 – Using a Robot to Print the Lexicographically Smallest String

**Video Link:** https://www.youtube.com/watch?v=xnz1lnJ0F3c
**Video Title:** LeetCode 2434: Using a Robot to Print the Lexicographically Smallest String

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Stack + Minimum Suffix Array](#approach-1-stack--minimum-suffix-array)
5. [Approach 2: Stack + Remaining Letter Counts (Bonus)](#approach-2-stack--remaining-letter-counts-bonus)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Using_a_Robot_to_Print_the_Lexicographically_Smallest_String_Complete_Guide.md` – this guide
- `RobotLexSmallest.java` – combined demo running both approaches
- `MinSuffixStack.java` – standalone stack + minimum suffix array solution
- `FrequencyCountStack.java` – standalone stack + letter count solution

```powershell
javac MinSuffixStack.java
java MinSuffixStack
```

---

## Introduction

A robot can move characters from the front of `s` onto a stack `t`, and move characters from the top of `t` onto a paper. The goal is the **lexicographically smallest** paper. The solution is a **greedy** choice combined with a **stack**: a character is written to the paper as soon as nothing smaller can still arrive, and not before.

---

## Problem Statement

You are given a string `s` of lowercase letters and a robot holding an empty string `t`. Until both `s` and `t` are empty, the robot does one of two operations:

1. Remove the **first** character of `s` and append it to the **end** of `t`.
2. Remove the **last** character of `t` and write it on the paper.

Return the lexicographically smallest string that can be written on the paper.

| `s` | Result |
|---|---|
| `"zza"` | `"azz"` |
| `"bac"` | `"abc"` |
| `"bdda"` | `"addb"` |

```mermaid
flowchart LR
    S["s: remaining input"] -- "operation 1: move first char" --> T["t: stack"]
    T -- "operation 2: write last char" --> P["paper: answer"]
```

---

## Core Concepts

### Concept 1: `t` is a stack
Characters enter `t` at the end and leave from the end: last in, first out. `s` is simply scanned from left to right, and the paper is built with a `StringBuilder`.

### Concept 2: Sorting is not the answer
Plain sorting is not allowed. The stack imposes an order: a character that is pushed early can only reach the paper after everything pushed above it has been written. For `"bac"`, sorted order is `"abc"` and happens to be reachable, but for `"bdda"` the sorted string `"abdd"` is **not** reachable; the answer is `"addb"`.

### Concept 3: When is it safe to write the top character?
Let `top` be the character at the top of the stack and `rest` the part of `s` not yet pushed.

- If some character in `rest` is **strictly smaller** than `top`, writing `top` now would put a larger letter at this position of the paper than necessary. Keep it in the stack and push more characters, hoping to write the smaller one first.
- If **no** character in `rest` is smaller than `top` (all are `>= top`), nothing better can come, so write `top` now.

```mermaid
flowchart TD
    A["top of stack"] --> B{"is top <= smallest char in rest?"}
    B -- Yes --> C["write top on the paper"]
    B -- No --> D["keep it, push the next character"]
    C --> A
```

### Concept 4: Equal letters are written immediately
The condition is `<=`, not `<`. If `top` equals the smallest remaining letter, writing it now yields the same prefix, and keeping it would only delay it.

### Concept 5: When `s` is exhausted, pop everything
With no remaining part, the condition holds for every character, so the whole stack is written, from top to bottom.

### Concept 6: Precompute the smallest remaining character
Rescanning the rest of the string for every step would be `O(n^2)`. Instead, precompute for each position the smallest character in the suffix that starts there.

```mermaid
graph LR
    A["s = b a c a"] --> B["minSuffix[3] = a"]
    B --> C["minSuffix[2] = a"]
    C --> D["minSuffix[1] = a"]
    D --> E["minSuffix[0] = a"]
```

Computing it from the **back** works because the answer for position `i` only needs the answer for `i + 1`: `minSuffix[i] = min(s[i], minSuffix[i + 1])`.

---

## Approach 1: Stack + Minimum Suffix Array

1. Let `n = s.length()`. Create `minSuffix` of size `n + 1`.
2. Set `minSuffix[n]` to a value larger than `'z'` (a sentinel meaning "no characters left").
3. For `i` from `n - 1` down to `0`: `minSuffix[i] = min(s[i], minSuffix[i + 1])`.
4. Create an empty stack `t` and an empty `StringBuilder paper`.
5. For each index `i` from `0` to `n - 1`:
   - Push `s[i]` on `t`.
   - While `t` is not empty and `t.peek() <= minSuffix[i + 1]`, pop `t` and append the character to `paper`.
6. Return `paper.toString()`.

`minSuffix[i + 1]` is the smallest character of the **remaining** part (everything after the character just pushed). At the last index it is the sentinel, so the stack is fully emptied.

---

## Approach 2: Stack + Remaining Letter Counts (Bonus)

The smallest remaining letter can also be found from a count of letters still to come, without the extra array.

1. Count every letter of `s` in `count[26]`.
2. Keep an index `smallest` of the smallest letter whose count is greater than `0`.
3. For each character `c` of `s`: decrement `count[c]`, push `c`, then move `smallest` forward while `count[smallest] == 0`.
4. While the stack is not empty and either `smallest == 26` (nothing remains) or `top <= smallest`, pop the top onto the paper.

`smallest` only ever moves forward, because counts never increase, so the total work stays linear.

---

## Worked Examples

### Example 1: `s = "baca"` (Approach 1)

`minSuffix = [a, a, a, a, sentinel]` (indices 0 to 4).

| `i` | Push | Stack (bottom → top) | Smallest in rest | Pops | Paper |
|---|---|---|---|---|---|
| 0 | `b` | b | `a` | `b <= a`? no | "" |
| 1 | `a` | b a | `a` | `a <= a` yes → write `a`; then `b <= a`? no | "a" |
| 2 | `c` | b c | `a` | `c <= a`? no | "a" |
| 3 | `a` | b c a | sentinel | everything: `a`, `c`, `b` | "aacb" |

Result: `"aacb"` ✅

```mermaid
sequenceDiagram
    participant S as s = b a c a
    participant T as stack t
    participant P as paper
    S->>T: b pushed, an a is still to come, keep b
    S->>T: a pushed
    T->>P: a written (nothing smaller remains)
    S->>T: c pushed, an a is still to come, keep c
    S->>T: a pushed, nothing remains
    T->>P: a, c, b written
    Note over P: aacb
```

### Example 2: `s = "bdda"`

`minSuffix = [a, a, a, a, sentinel]`.

- Push `b`, `d`, `d`: each time an `a` is still to come, so nothing is written.
- Push `a`: nothing remains, so the whole stack is written from the top: `a`, `d`, `d`, `b`.

Result: `"addb"` ✅ (the sorted string `"abdd"` cannot be produced).

### Example 3: `s = "zza"`
- Push `z`, `z`: the remaining part always contains `a`, so keep both.
- Push `a`: write `a`, then `z`, then `z`.

Result: `"azz"` ✅

### Example 4: `s = "bac"`
- Push `b`: remaining smallest is `a`, keep `b`.
- Push `a`: remaining smallest is `c`; `a <= c` → write `a`; then `b <= c` → write `b`. Paper `"ab"`.
- Push `c`: nothing remains → write `c`.

Result: `"abc"` ✅

### Example 5: edge cases
- `"a"` → push `a`, nothing remains, write it → `"a"`.
- `"cba"` → `c` and `b` wait because `a` is coming; then `a`, `b`, `c` are written → `"abc"`.
- `"abc"` → each character is `<=` the rest, so it is written immediately → `"abc"`.

---

## Code

### Approach 1 – Stack + Minimum Suffix Array

```java
public static String robotWithString(String s) {
    int n = s.length();

    // minSuffix[i] = smallest character in s[i..n-1]; sentinel at index n
    char[] minSuffix = new char[n + 1];
    minSuffix[n] = (char) ('z' + 1);
    for (int i = n - 1; i >= 0; i--) {
        minSuffix[i] = (char) Math.min(s.charAt(i), minSuffix[i + 1]);
    }

    Stack<Character> t = new Stack<>();
    StringBuilder paper = new StringBuilder();

    for (int i = 0; i < n; i++) {
        t.push(s.charAt(i));
        while (!t.isEmpty() && t.peek() <= minSuffix[i + 1]) {
            paper.append(t.pop());
        }
    }
    return paper.toString();
}
```

### Approach 2 – Stack + Remaining Letter Counts

```java
public static String robotWithString(String s) {
    int[] count = new int[26];
    for (int i = 0; i < s.length(); i++) {
        count[s.charAt(i) - 'a']++;
    }

    Stack<Character> t = new Stack<>();
    StringBuilder paper = new StringBuilder();
    int smallest = 0; // index of the smallest letter that still has count > 0

    for (int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);
        count[c - 'a']--;   // c is no longer part of the remaining text
        t.push(c);

        while (smallest < 26 && count[smallest] == 0) {
            smallest++;
        }
        // smallest == 26 means nothing remains, so everything can be popped
        while (!t.isEmpty() && (smallest == 26 || t.peek() - 'a' <= smallest)) {
            paper.append(t.pop());
        }
    }
    return paper.toString();
}
```

### Output of the demo

Test inputs in order: `"zza"`, `"bac"`, `"bdda"`, `"baca"`, `"a"`, `"cba"`, `"abc"`.

```text
"zza" -> "azz" (approaches agree: true)
"bac" -> "abc" (approaches agree: true)
"bdda" -> "addb" (approaches agree: true)
"baca" -> "aacb" (approaches agree: true)
"a" -> "a" (approaches agree: true)
"cba" -> "abc" (approaches agree: true)
"abc" -> "abc" (approaches agree: true)
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| Stack + minimum suffix array | `O(n)` | `O(n)` |
| Stack + letter counts | `O(n)` | `O(n)` |

- Each character is pushed once and popped once.
- The minimum suffix array is computed in one backward pass and takes `O(n)` space; the stack and the paper also take `O(n)`.
- In the count version the `count` array has a fixed size of 26, so the extra space beyond the stack and the paper is constant, and the `smallest` pointer moves at most 26 times in total.

---

## Tips & Tricks

- "Lexicographically smallest" with a stack in between → think **greedy**: write a character as soon as nothing smaller can still arrive.
- Ask for each character: "is there anything smaller still to come?"
- To answer "smallest in the rest" quickly, precompute it from the back (suffix minimum), or maintain counts of the remaining letters.
- Use `<=`, not `<`, when comparing with the remaining minimum.
- When the input is exhausted, empty the stack completely.
- The stack allows only top-first access, so the result is generally not a sorted string.
- `Math.min` on characters returns an `int`; cast back to `char` when storing in a `char[]`.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 316 – Remove Duplicate Letters | greedy stack, lexicographically smallest |
| LeetCode 402 – Remove K Digits | monotonic stack, smallest number |
| LeetCode 1081 – Smallest Subsequence of Distinct Characters | same as 316 |
| LeetCode 739 – Daily Temperatures | monotonic stack |
| LeetCode 496 – Next Greater Element I | monotonic stack |
| LeetCode 321 – Create Maximum Number | greedy stack plus merging |

---

## Common Mistakes to Avoid

- **Sorting the string** – the stack restricts the reachable orders; `"bdda"` gives `"addb"`, not `"abdd"`.
- **Writing the top immediately** – a smaller character still to come must be written first.
- **Using `<` instead of `<=`** – equal characters would sit in the stack unnecessarily and the order can come out wrong.
- **Forgetting the final emptying** – without the sentinel (or the `smallest == 26` check) the stack stays full at the end.
- **Computing suffix minimums from the front** – the smallest character of a suffix depends on what comes after, so the array must be built from the back.
- **Using index `i` instead of `i + 1`** – the check must use the part **after** the character just pushed.
- **Rescanning the rest for every step** – this makes the solution `O(n^2)` and too slow for long strings.

---

## Summary

- `t` is a stack: push characters of `s` in order, pop them onto the paper.
- Greedy rule: pop the top while it is `<=` the smallest character still left in `s`.
- Precompute the smallest remaining character with a backward suffix minimum array, or with letter counts.
- At the end nothing remains, so everything left in the stack is written.
- Time `O(n)`, space `O(n)`.

