# LeetCode 791: Custom Sort String — Complete Guide

**Video Title:** LeetCode 791 Solution in Hindi | LeetCode Custom Sort String | DSA Bootcamp
**Video Link:** https://www.youtube.com/watch?v=mgTy-kXJX0k

## Files in this module

| File | Description | Run it |
|---|---|---|
| `CustomSortString.java` | Complete solution (count array + set lookup) | `javac CustomSortString.java && java CustomSortString` |

This problem has a single, natural solution, so one self-contained file serves as both the combined demo and the standalone runnable program.

---

## Table of Contents

1. [Problem Statement](#problem-statement)
2. [Building Up the Approach](#building-up-the-approach)
3. [Final Algorithm](#final-algorithm)
4. [Worked Example](#worked-example)
5. [Java Implementation](#java-implementation)
6. [Complexity Analysis](#complexity-analysis)
7. [Tips for Interviews](#tips-for-interviews)
8. [Common Mistakes](#common-mistakes)
9. [Practice Problems](#practice-problems)
10. [Summary](#summary)

---

## Problem Statement

You are given two strings `order` and `s`. All characters of `order` are **unique**.

Permute the characters of `s` so they match the relative order given by `order`: if a character `x` occurs before a character `y` in `order`, then `x` must occur before `y` in the result.

Characters in `s` that do **not** appear in `order` can be placed anywhere in the result — any valid permutation is accepted.

**Example 1**
```
Input:  order = "cba", s = "abcd"
Output: "cbad"   (any permutation where c comes before b before a is valid, e.g. "dcba")
```

**Example 2**
```
Input:  order = "kqep", s = "pekeq"
Output: "kqeep"
```

---

## Building Up the Approach

A first instinct might be to scan `s`, and for each character ask "is this one of the constrained characters in `order`?" using `order.contains(ch)`. That check costs `O(order.length())` every single time it's called, which adds unnecessary overhead when repeated for every character of `s`.

```mermaid
flowchart TD
    A["Naive: order.contains(ch) for every char of s"] --> B["O(order.length) per lookup -> slow when repeated"]
    B --> C["Replace with a HashSet of order's characters"]
    C --> D["O(1) lookup per character"]
```

Once lookups are O(1), the remaining question is: how do we actually reorder the constrained characters? The key insight is a **frequency/count array**: count how many times each letter appears in `s`, then walk through `order` and append each character exactly as many times as it was counted. This naturally reproduces the required relative order in one linear pass.

---

## Final Algorithm

```mermaid
flowchart TD
    A[Start] --> B["Build orderSet = set of characters in order"]
    B --> C["count = int array of size 26, all zero"]
    C --> D["For each char ch in s"]
    D --> E{"orderSet.contains(ch)?"}
    E -- No --> F["Append ch directly to result (unconstrained)"]
    E -- Yes --> G["count[ch - 'a']++"]
    F --> H
    G --> H["Next char in s"]
    H --> I["For each char c in order"]
    I --> J["Append c, count[c-'a'] times"]
    J --> K["Return result"]
```

- Pass 1 (over `s`): separates unconstrained characters (appended immediately) from constrained ones (just counted).
- Pass 2 (over `order`): reconstructs the constrained characters in the exact required relative order, using the counts gathered in pass 1.

---

## Worked Example

`order = "cba"`, `s = "abcd"`

```mermaid
graph TD
    S["orderSet = {c, b, a}"] --> A["Scan s = a,b,c,d"]
    A --> B["'a' in orderSet -> count[a]=1"]
    B --> C["'b' in orderSet -> count[b]=1"]
    C --> D["'c' in orderSet -> count[c]=1"]
    D --> E["'d' NOT in orderSet -> append 'd' -> result='d'"]
    E --> F["Scan order = c,b,a"]
    F --> G["'c': count=1 -> append 'c' -> result='dc'"]
    G --> H["'b': count=1 -> append 'b' -> result='dcb'"]
    H --> I["'a': count=1 -> append 'a' -> result='dcba'"]
    I --> R["Final result = 'dcba' (valid: c before b before a)"]
```

---

## Java Implementation

```java
private static String customSortString(String order, String s) {
    Set<Character> orderSet = new HashSet<Character>();
    for (char c : order.toCharArray()) {
        orderSet.add(c);
    }

    int[] count = new int[26];
    StringBuilder sb = new StringBuilder();
    for (char ch : s.toCharArray()) {
        if (orderSet.contains(ch)) {
            count[ch - 'a']++;
        } else {
            sb.append(ch);
        }
    }

    for (char c : order.toCharArray()) {
        int frequency = count[c - 'a'];
        while (frequency-- > 0) {
            sb.append(c);
        }
    }

    return sb.toString();
}
```

**Expected output (from `CustomSortString.java`):**
```
customSortString("cba", "abcd") = dcba
customSortString("cbafg", "abcd") = dcba
customSortString("kqep", "pekeq") = kqeep
```

All three outputs satisfy the relative-order constraint (verify by checking that constrained characters appear in the same relative sequence as in `order`); unconstrained characters (like `d` in the first two examples) may legally appear anywhere.

---

## Complexity Analysis

| Step | Time | Space |
|---|---|---|
| Build `orderSet` from `order` | O(m) | O(1) — at most 26 letters |
| Scan `s`, count/append | O(n) | O(1) — 26-length count array |
| Rebuild from `order` + counts | O(m + n) | — |
| **Total** | **O(n + m)** | **O(1)** extra (ignoring output) |

Where `n = s.length()` and `m = order.length()`.

---

## Tips for Interviews

- Narrate the naive `String.contains` idea first, then explain *why* swapping it for a `HashSet` improves the lookup from O(m) to O(1) — this demonstrates incremental optimization thinking.
- Point out that because `order` and `s` only contain lowercase English letters, a fixed 26-length array is a cheap, O(1)-space substitute for a general-purpose map.
- Clarify explicitly that LeetCode accepts **any** valid permutation — don't waste time trying to match an exact expected string byte-for-byte.
- Two linear passes (over `s`, then over `order`) combine to O(n + m) — make sure to state this instead of claiming a vague "O(n)".

## Common Mistakes

- Using `order.indexOf(ch)` or `order.contains(ch)` inside a loop over every character of `s` — correct but needlessly slow compared to a `HashSet`/count-array lookup.
- Forgetting to handle characters in `s` that are **not** present in `order` — they must still appear in the output, just without a position constraint.
- Assuming the output must exactly equal a sample answer shown in examples; only the *relative order* of constrained characters needs to match.
- Off-by-one or wrong index math when mapping `char` to array index (`ch - 'a'` only works correctly for lowercase letters; mixing cases would break this).

## Practice Problems

1. **LeetCode 791** — Custom Sort String (this problem).
2. **LeetCode 451** — Sort Characters By Frequency (same counting-array idea, different sort key).
3. **LeetCode 242** — Valid Anagram (character frequency counting fundamentals).
4. **LeetCode 49** — Group Anagrams (character-frequency-based grouping).

## Summary

- The relative-order constraint only applies to characters present in `order`; everything else is free to place anywhere.
- A `HashSet` of `order`'s characters turns membership checks from O(m) into O(1).
- A 26-length frequency/count array captures how many times each letter appears in `s` in O(n).
- Replaying `order` and appending each character by its counted frequency reconstructs the required relative order in a single additional pass — giving an overall O(n + m) time, O(1) extra space solution.
