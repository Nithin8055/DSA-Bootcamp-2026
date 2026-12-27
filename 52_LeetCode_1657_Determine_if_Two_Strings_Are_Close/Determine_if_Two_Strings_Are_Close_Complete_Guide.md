# LeetCode 1657 – Determine if Two Strings Are Close

**Video Link:** https://www.youtube.com/watch?v=GC1AWJgnwio
**Video Title:** LeetCode 1657 | Determine if Two Strings Are Close

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Why Swap Doesn't Matter (Key Insight)](#why-swap-doesnt-matter-key-insight)
4. [Core Concept: Two Conditions on Frequencies](#core-concept-two-conditions-on-frequencies)
5. [Approach: Frequency Arrays + Sort & Compare](#approach-frequency-arrays--sort--compare)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Determine_if_Two_Strings_Are_Close_Complete_Guide.md` – this guide
- `CloseStrings.java` – runnable solution with `main`
- `CloseStringsFrequencyArray.java` – standalone frequency-array approach

---

## Introduction
This problem looks intimidating because of two unusual allowed "operations", but the key trick is realizing that **one of the two operations is completely irrelevant** to the final answer. Once that's stripped away, the problem reduces to a simple comparison of **which characters appear** and **how often each distinct count occurs** — both comparable with plain frequency arrays.

---

## Problem Statement
Two strings are considered **close** if you can attain one from the other using the following operations, any number of times, in any order:

- **Operation 1 (Swap):** Swap any two **existing** characters. For example, `abcde -> aecdb`.
- **Operation 2 (Transform):** Transform **every** occurrence of one existing character into another **existing** character, and do the same with the other character in return. For example, `aacabb -> bbcbaa` (all `a`'s become `b`'s and all `b`'s become `a`'s at the same time).

You can use both operations as many times as you want on **either** string.

Given two strings `word1` and `word2`, return `true` if `word1` and `word2` are **close**, otherwise `false`.

| word1 | word2 | Output | Why |
|---|---|---|---|
| `"abc"` | `"bca"` | true | same characters, same frequencies (1,1,1) — just reordered |
| `"a"` | `"aa"` | false | different lengths — impossible to make equal |
| `"cabbba"` | `"abbccc"` | true | same characters `{a,b,c}`; frequency multiset `{1,3,2}` matches `{1,2,3}` once reordered |
| `"aabbb"` | `"aaccc"` | false | character sets differ (`b` vs `c` appear where frequencies don't line up) |

---

## Why Swap Doesn't Matter (Key Insight)
**Operation 1 (swap)** only rearranges characters **within** a string — it never changes which characters exist or how many times each appears. Since we're free to rearrange either string however we like, **order never matters** for this problem. We can always sort or rearrange freely at zero cost — it contributes nothing toward deciding whether a transformation is *possible*.

The only operation that actually changes anything meaningful is **Operation 2 (transform)**: swapping the **roles** of two existing characters. This means we can relabel characters, but we **cannot change how many times each distinct count occurs** — we can only reassign which letter has which count.

```mermaid
graph LR
    A["word1: c a b b b a"] -->|"swap (free rearrangement)"| B["a a b b b c"]
    B -->|"transform: swap roles of b and c"| C["a a c c c b"]
```

---

## Core Concept: Two Conditions on Frequencies
Two strings can be transformed into each other if and only if **both** of these hold:

1. **Same set of characters used.** If `word1` contains a character that `word2` never contains (or vice versa), no amount of transforming can introduce or remove a character entirely — transform only relabels characters that **already exist** in both strings.
2. **Same multiset of frequencies**, ignoring which character has which frequency. If `word1` has some character appearing exactly `k` times, `word2` must also have **some** character (not necessarily the same letter) appearing exactly `k` times. Since transform can relabel characters at will, it doesn't matter *which* letter holds a given count — only that the **same counts exist on both sides**.

```mermaid
flowchart TD
    A["word1, word2"] --> L{"lengths equal?"}
    L -- No --> F["return false"]
    L -- Yes --> C{"same set of characters used in both?"}
    C -- No --> F
    C -- Yes --> S{"sorted frequency arrays equal?"}
    S -- No --> F
    S -- Yes --> T["return true"]
```

---

## Approach: Frequency Arrays + Sort & Compare
1. If `word1.length() != word2.length()`, return `false` immediately — different lengths can never be made equal.
2. Build two frequency arrays of size 26 (lowercase English letters only): `freq1` for `word1`, `freq2` for `word2`, where `freq[c - 'a']` counts occurrences of character `c`.
3. **Character-set check:** loop `i` from `0` to `25`. If `freq1[i] > 0` but `freq2[i] == 0` (or vice versa), some character exists in one string but not the other → return `false`.
4. **Frequency-multiset check:** sort both `freq1` and `freq2` (sorting a fixed-size-26 array is effectively constant time), then compare them with `Arrays.equals`. If they differ, return `false`.
5. If both checks pass, return `true`.

---

## Worked Examples
`word1 = "cabbba"`, `word2 = "abbccc"`

| Letter | freq1 | freq2 |
|---|---|---|
| a | 2 | 1 |
| b | 3 | 2 |
| c | 1 | 3 |

- **Character-set check:** both strings use exactly `{a, b, c}` → passes.
- **Sorted frequencies:** `freq1` sorted → `[1, 2, 3]`; `freq2` sorted → `[1, 2, 3]` → **equal** → **return true**.

`word1 = "aabbb"`, `word2 = "aaccc"`

| Letter | freq1 | freq2 |
|---|---|---|
| a | 2 | 2 |
| b | 3 | 0 |
| c | 0 | 3 |

- **Character-set check:** `word1` has `b` (`freq1['b'] = 3 > 0`) but `word2` has no `b` (`freq2['b'] = 0`) → **mismatch found → return false** immediately (never even needs the frequency-sort step).

`word1 = "abc"`, `word2 = "bca"`

- Lengths equal (3 = 3). Character sets both `{a, b, c}`. Frequencies both `[1, 1, 1]` sorted → equal → **return true**.

---

## Code

### Approach – Frequency Arrays, Sort & Compare
```java
public static boolean closeStrings(String word1, String word2) {
    if (word1.length() != word2.length()) {
        return false;
    }

    int[] freq1 = new int[26];
    int[] freq2 = new int[26];
    for (char c : word1.toCharArray()) {
        freq1[c - 'a']++;
    }
    for (char c : word2.toCharArray()) {
        freq2[c - 'a']++;
    }

    // Both strings must use exactly the same set of characters.
    for (int i = 0; i < 26; i++) {
        if ((freq1[i] > 0) != (freq2[i] > 0)) {
            return false;
        }
    }

    // The multiset of frequencies must match (regardless of which letter has it).
    Arrays.sort(freq1);
    Arrays.sort(freq2);
    return Arrays.equals(freq1, freq2);
}
```

Run:
```bash
javac CloseStrings.java
java CloseStrings
```
Expected output:
```
true
false
true
false
```

---

## Complexity
Let `n` = length of the strings.

| | Frequency Arrays + Sort |
|---|---|
| Time | **O(n)** — building the frequency arrays is O(n); sorting and comparing two fixed-size-26 arrays is **O(1)** (constant, independent of `n`) |
| Space | **O(1)** — two arrays of fixed size 26, regardless of input size |

---

## Tips & Tricks
- Always handle the **length check** first — it's a cheap early exit and a prerequisite for any transformation to be possible.
- The character-set check and the frequency-multiset check are **independent** and **both required** — passing only one is not sufficient (see the worked examples above).
- Sorting a fixed-size array (here, size 26) is technically `O(26 log 26)`, a constant, so it doesn't affect the overall `O(n)` time complexity.
- `(freq1[i] > 0) != (freq2[i] > 0)` is a concise boolean XOR-style check — it catches the case where exactly one of the two frequencies is zero and the other isn't.

---

## Practice Problems
- LeetCode 242 – Valid Anagram
- LeetCode 49 – Group Anagrams
- LeetCode 438 – Find All Anagrams in a String
- LeetCode 1347 – Minimum Number of Steps to Make Two Strings Anagram

---

## Common Mistakes to Avoid
- Forgetting the length check, which can cause index errors or incorrect results when strings have different sizes.
- Checking only character sets (ignoring frequency multisets), or only frequency multisets (ignoring character sets) — **both** checks are mandatory.
- Comparing frequency arrays **without sorting** first — since transform can reassign which letter owns which count, the raw (unsorted) per-letter frequencies will often legitimately differ even for a valid "close" pair.
- Assuming the swap operation matters for the algorithm — it only justifies why order/arrangement is irrelevant; it contributes no actual constraint to check.

---

## Summary
- "Close" strings only require: (1) the exact same set of characters appears in both, and (2) the multiset of character frequencies matches between the two strings.
- The **swap** operation is a red herring for the algorithm — it just means character order never matters.
- The **transform** operation is why *which letter* holds a given frequency doesn't matter — only that the same frequencies exist on both sides.
- Implemented with two frequency arrays of size 26: compare "used or not" per letter, then sort and compare the frequency values directly.
- Time: **O(n)**, Space: **O(1)**.

