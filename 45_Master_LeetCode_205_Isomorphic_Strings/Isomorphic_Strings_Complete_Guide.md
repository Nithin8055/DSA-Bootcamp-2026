# LeetCode 205 – Isomorphic Strings

**Video Link:** https://www.youtube.com/watch?v=1UNjU3YMUCs
**Video Title:** Master LeetCode 205 with the Best Solution! | Isomorphic Strings

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept](#core-concept)
4. [Approach 1: HashMap + containsValue](#approach-1-hashmap--containsvalue)
5. [Approach 2: Two ASCII Arrays (256)](#approach-2-two-ascii-arrays-256)
6. [Worked Example](#worked-example)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Isomorphic_Strings_Complete_Guide.md` – this guide
- `IsomorphicStrings.java` – runnable solution with `main` (both approaches)
- `IsomorphicStringsHashMap.java` – standalone HashMap approach
- `IsomorphicStringsAsciiArrays.java` – standalone two-array approach

---

## Introduction
Two strings are **isomorphic** when the characters of one can be consistently replaced to obtain the other. The replacement must be a strict **one-to-one mapping**: the same character always maps to the same replacement, and no two different characters may share a replacement.

---

## Problem Statement
Given two strings `s` and `t`, return `true` if they are isomorphic, otherwise `false`.

Rules:
- Every occurrence of a character in `s` must be replaced by the same character in `t`.
- The order of characters must be preserved.
- No two different characters in `s` may map to the same character in `t`.
- A character may map to itself.

| s | t | Output | Why |
|---|---|---|---|
| `"egg"` | `"add"` | true | `e→a`, `g→d`, second `g` also `→d` |
| `"foo"` | `"bar"` | false | `o` maps to `a` first, later needs to map to `r` |
| `"paper"` | `"title"` | true | `p→t`, `a→i`, `e→l`, `r→e`; every mapping is consistent and unique |
| `"abc"` | `"abd"` | true | `a→a`, `b→b`, `c→d`; all distinct |
| `"ab"` | `"aa"` | false | `a→a` and `b→a`: two characters share one target (not one-to-one) |

The lengths of `s` and `t` are equal by constraint, so no length check is needed.

---

## Core Concept
A valid mapping must work in **both directions** (one-to-one):

1. **Forward consistency:** if `s[i]` was already mapped, it must still map to `t[i]`.
2. **Reverse uniqueness:** if `s[i]` is new, `t[i]` must **not** already be used as the target of another character.

```mermaid
graph LR
    A["egg"] --> M1["e → a"]
    A --> M2["g → d"]
    M1 --> R["add"]
    M2 --> R
```

```mermaid
graph LR
    F["foo"] --> O1["o → a (first time)"]
    F --> O2["o → r (second time)"]
    O1 --> X["conflict: o already maps to a"]
    O2 --> X
```

---

## Approach 1: HashMap + containsValue
1. Create `Map<Character, Character> map` (character in `s` → character in `t`).
2. Loop over every index `i` and let `a = s.charAt(i)`, `b = t.charAt(i)`.
3. If `a` is already a key in the map: its stored value **must equal** `b`; otherwise return `false`.
4. If `a` is **not** in the map: make sure `b` is not already a **value** (`map.containsValue(b)`); if it is, another character already maps to `b` → return `false`. Otherwise store `map.put(a, b)`.
5. If the loop finishes, return `true`.

```mermaid
flowchart TD
    S["for each i: a = s[i], b = t[i]"] --> Q1{"map has key a?"}
    Q1 -- Yes --> Q2{"map.get(a) == b?"}
    Q2 -- No --> F["return false"]
    Q2 -- Yes --> N["next i"]
    Q1 -- No --> Q3{"map.containsValue(b)?"}
    Q3 -- Yes --> F
    Q3 -- No --> P["map.put(a, b)"]
    P --> N
    N --> S
    N -- loop done --> T["return true"]
```

Why the `containsValue` check matters: with only the forward check, `s = "ab"` and `t = "aa"` would wrongly return `true`, because `b` is a new key and nothing contradicts it. The value check enforces the reverse (one-to-one) rule.

---

## Approach 2: Two ASCII Arrays (256)
Because characters come from the ASCII set (at most **256** distinct values), the map can be replaced by two fixed-size arrays:

- `sToT[256]` – `sToT[a]` stores the character in `t` that `a` maps to.
- `tToS[256]` – `tToS[b]` stores the character in `s` that maps to `b`.

Fill both with `-1` (an unused marker — no character has a negative ASCII code).

For each index `i` with `a = s.charAt(i)`, `b = t.charAt(i)`:

| Condition | Meaning | Action |
|---|---|---|
| `sToT[a] == -1` **and** `tToS[b] == -1` | neither character has been mapped | record both: `sToT[a] = b`, `tToS[b] = a` |
| otherwise | at least one side already has a mapping | the existing mapping must agree: if `sToT[a] != b` **or** `tToS[b] != a` → return `false` |

```mermaid
flowchart TD
    S["sToT, tToS = int[256] filled with -1"] --> L["for each i: a = s[i], b = t[i]"]
    L --> Q{"sToT[a] == -1 and tToS[b] == -1?"}
    Q -- Yes --> M["sToT[a] = b; tToS[b] = a"]
    Q -- No --> C{"sToT[a] != b or tToS[b] != a?"}
    C -- Yes --> F["return false"]
    C -- No --> N["next i"]
    M --> N
    N --> L
    N -- loop done --> T["return true"]
```

Mapping both directions at once guarantees the one-to-one rule: if either side is already used, the pair must match exactly the previously recorded pair.

---

## Worked Example
`s = "foo"`, `t = "bar"` — tracing **Approach 2**:

| i | a | b | sToT[a] | tToS[b] | Action |
|---|---|---|---|---|---|
| 0 | `f` | `b` | -1 | -1 | record `f↔b` |
| 1 | `o` | `a` | -1 | -1 | record `o↔a` |
| 2 | `o` | `r` | `a` (set) | -1 | `sToT['o'] = 'a' != 'r'` → **return false** |

`s = "paper"`, `t = "title"`:

| i | a | b | Action |
|---|---|---|---|
| 0 | `p` | `t` | new → record `p↔t` |
| 1 | `a` | `i` | new → record `a↔i` |
| 2 | `p` | `t` | mapped, `sToT[p] = t == t`, `tToS[t] = p == p` → ok |
| 3 | `e` | `l` | new → record `e↔l` |
| 4 | `r` | `e` | new → record `r↔e` |

Loop completes → **return true**.

`s = "ab"`, `t = "aa"` (shows why both directions are needed):

| i | a | b | Action |
|---|---|---|---|
| 0 | `a` | `a` | new → record `a↔a` |
| 1 | `b` | `a` | `sToT[b] = -1` but `tToS[a] = a != -1` → mismatch → **return false** |

---

## Code

### Approach 1 – HashMap + containsValue
```java
public static boolean isIsomorphicHashMap(String s, String t) {
    Map<Character, Character> map = new HashMap<>();
    for (int i = 0; i < s.length(); i++) {
        char a = s.charAt(i);
        char b = t.charAt(i);
        if (map.containsKey(a)) {
            if (map.get(a) != b) {
                return false;
            }
        } else {
            if (map.containsValue(b)) {
                return false;
            }
            map.put(a, b);
        }
    }
    return true;
}
```

### Approach 2 – two ASCII arrays
```java
public static boolean isIsomorphicArrays(String s, String t) {
    int[] sToT = new int[256];
    int[] tToS = new int[256];
    Arrays.fill(sToT, -1);
    Arrays.fill(tToS, -1);
    for (int i = 0; i < s.length(); i++) {
        char a = s.charAt(i);
        char b = t.charAt(i);
        if (sToT[a] == -1 && tToS[b] == -1) {
            sToT[a] = b;
            tToS[b] = a;
        } else if (sToT[a] != b || tToS[b] != a) {
            return false;
        }
    }
    return true;
}
```

Run:
```bash
javac IsomorphicStrings.java
java IsomorphicStrings
```
Expected output:
```
true
false
true
false
true
```

---

## Complexity
| | Approach 1 (HashMap) | Approach 2 (ASCII arrays) |
|---|---|---|
| Time | **O(n)** — `containsValue` scans at most 256 map entries, so each step is effectively O(1) | **O(n)** |
| Space | **O(1)** — the map holds at most 256 characters | **O(1)** — two fixed arrays of 256 |

Space is constant (not `O(n)`) because the character set is bounded; the map can never grow with the string length.

---

## Tips & Tricks
- Isomorphism is a **bijection**: always check the mapping in **both** directions.
- Use `-1` as the "unmapped" marker in character arrays — it can never be a valid character code, unlike `0`, which is a legitimate (null) character.
- Indexing an `int[256]` with a `char` works directly because `char` is automatically widened to its numeric code.
- `map.get(a) != b` compares a boxed `Character` with a primitive `char`, so it is unboxed and compared by value; with two boxed values use `.equals`.

---

## Practice Problems
- LeetCode 290 – Word Pattern
- LeetCode 242 – Valid Anagram
- LeetCode 49 – Group Anagrams
- LeetCode 383 – Ransom Note

---

## Common Mistakes to Avoid
- Checking only the forward mapping (`s → t`), which wrongly accepts `s = "ab"`, `t = "aa"`.
- Filling the arrays with `0` instead of `-1`, which collides with the null character.
- Returning `true` inside the loop instead of after it finishes.
- Comparing boxed `Character` objects with `==` (works only for cached values); use `.equals` or unbox.

---

## Summary
- Isomorphic strings require a consistent **one-to-one** character mapping.
- HashMap approach: check an existing key's value matches, and for a new key ensure the target isn't already a value (`containsValue`).
- Array approach: keep `sToT` and `tToS` arrays of size 256 initialised to `-1`; record both directions for new pairs, and otherwise verify both existing entries agree.
- Both run in O(n) time and O(1) space (bounded character set).



