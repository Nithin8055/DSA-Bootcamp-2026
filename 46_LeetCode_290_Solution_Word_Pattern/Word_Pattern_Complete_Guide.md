# LeetCode 290 – Word Pattern

**Video Link:** https://www.youtube.com/watch?v=tCuRp0lOTNI
**Video Title:** LeetCode 290 Solution in Hindi | Word Pattern | Leetcode Bootcamp

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept](#core-concept)
4. [Approach 1: Single HashMap + containsValue (as taught)](#approach-1-single-hashmap--containsvalue-as-taught)
5. [Approach 2: Two HashMaps (Bidirectional, Bonus)](#approach-2-two-hashmaps-bidirectional-bonus)
6. [Worked Example](#worked-example)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Word_Pattern_Complete_Guide.md` – this guide
- `WordPattern.java` – runnable solution with `main` (both approaches)
- `WordPatternHashMap.java` – standalone single-HashMap approach (matches the video)
- `WordPatternBiMap.java` – standalone two-HashMap bidirectional approach

---

## Introduction
**Word Pattern** is the direct sibling of **LeetCode 205 – Isomorphic Strings**. The underlying rule is identical — a strict **one-to-one mapping** — but instead of mapping *character → character*, this problem maps *character → word*. If you already understand Isomorphic Strings, Word Pattern is simply the same logic with a `String` on one side instead of a `char`.

---

## Problem Statement
Given a `pattern` and a string `s`, find out if `s` follows the same pattern.

Here, *follow* means a full match such that there is a **bijection** between a letter in `pattern` and a **non-empty** word in `s` (split by single spaces).

Rules:
- Every character in `pattern` must map to exactly one word in `s`, consistently.
- Every word in `s` must map back to exactly one character in `pattern` (reverse must also be unique).
- `s` does not contain any leading/trailing empty spaces, and `pattern` only has lowercase letters.

| pattern | s | Output | Why |
|---|---|---|---|
| `"abba"` | `"dog cat cat dog"` | true | `a→dog`, `b→cat`, consistent both directions |
| `"abba"` | `"dog cat cat fish"` | false | last `a` should map to `dog`, but word is `fish` |
| `"aaaa"` | `"dog cat cat dog"` | false | `a` first maps to `dog`, later sees `cat` — conflict |
| `"abba"` | `"dog dog dog dog"` | false | `a→dog` and `b→dog`: two characters share one word (not one-to-one) |

If the number of words in `s` does not equal the length of `pattern`, the answer is immediately `false` — a bijection is impossible when the two sides have different sizes.

---

## Core Concept
Exactly like Isomorphic Strings, the mapping must hold in **both directions**:

1. **Forward consistency:** if a pattern character was already mapped, it must still map to the same word at this position.
2. **Reverse uniqueness:** if the character is new, the word must **not** already be used as the mapping of a different character.

```mermaid
graph LR
    A["pattern: a b b a"] --> M1["a -> dog"]
    A --> M2["b -> cat"]
    M1 --> R["s: dog cat cat dog"]
    M2 --> R
```

```mermaid
graph LR
    P["pattern: a a a a"] --> O1["a -> dog (first time)"]
    P --> O2["a -> cat (third word)"]
    O1 --> X["conflict: a already maps to dog"]
    O2 --> X
```

---

## Approach 1: Single HashMap + containsValue (as taught)
This is exactly the LeetCode 205 solution, with the value type changed from `Character` to `String`.

1. Split `s` by spaces into a `words` array (`s.split(" ")`).
2. If `pattern.length() != words.length`, return `false` immediately (sizes must match for a bijection).
3. Create `Map<Character, String> map` (pattern character → word in `s`).
4. Loop over every index `i`: let `c = pattern.charAt(i)` and `word = words[i]`.
5. If `c` is already a key in the map: its stored value **must equal** `word` (`.equals`, since these are `String` objects); otherwise return `false`.
6. If `c` is **not** in the map: make sure `word` is not already a **value** (`map.containsValue(word)`); if it is, another character already maps to that word → return `false`. Otherwise `map.put(c, word)`.
7. If the loop finishes, return `true`.

```mermaid
flowchart TD
    S0["words = s.split(' ')"] --> Chk{"pattern.length() == words.length?"}
    Chk -- No --> F0["return false"]
    Chk -- Yes --> S["for each i: c = pattern[i], word = words[i]"]
    S --> Q1{"map has key c?"}
    Q1 -- Yes --> Q2{"map.get(c).equals(word)?"}
    Q2 -- No --> F["return false"]
    Q2 -- Yes --> N["next i"]
    Q1 -- No --> Q3{"map.containsValue(word)?"}
    Q3 -- Yes --> F
    Q3 -- No --> P["map.put(c, word)"]
    P --> N
    N --> S
    N -- loop done --> T["return true"]
```

Why the `containsValue` check matters: with only the forward check, `pattern = "ab"`, `s = "dog dog"` would wrongly return `true`, because `b` is a new key and nothing contradicts it directly. The value check enforces the reverse (one-to-one) rule — the same word cannot belong to two different characters.

Why `.equals` instead of `!=`: the mapped value is a `String` object (not a primitive like `char`), so `!=` would compare references instead of content. Always compare `String`s with `.equals()`.

---

## Approach 2: Two HashMaps (Bidirectional, Bonus)
The single-map approach relies on `containsValue`, which internally scans all map **values** — fine here since the map is bounded by 26 pattern letters, but worth knowing a cleaner alternative that avoids the value scan altogether: keep **two** maps, one for each direction.

- `charToWord` – pattern character → word.
- `wordToChar` – word → pattern character.

For each index `i` with `c = pattern.charAt(i)`, `word = words[i]`:

| Condition | Meaning | Action |
|---|---|---|
| `charToWord` has no entry for `c` **and** `wordToChar` has no entry for `word` | neither side mapped yet | record both: `charToWord.put(c, word)`, `wordToChar.put(word, c)` |
| otherwise | at least one side already mapped | both existing entries must agree: if `!word.equals(charToWord.get(c))` **or** `c != wordToChar.get(word)` → return `false` |

```mermaid
flowchart TD
    S["charToWord, wordToChar = new HashMap()"] --> L["for each i: c = pattern[i], word = words[i]"]
    L --> Q{"charToWord has c? OR wordToChar has word?"}
    Q -- Neither has it --> M["charToWord.put(c, word); wordToChar.put(word, c)"]
    Q -- At least one has it --> C{"charToWord.get(c) equals word AND wordToChar.get(word) equals c?"}
    C -- No --> F["return false"]
    C -- Yes --> N["next i"]
    M --> N
    N --> L
    N -- loop done --> T["return true"]
```

Recording both directions at once guarantees the one-to-one rule directly — no need to scan all values, each lookup is a plain O(1) hash lookup.

---

## Worked Example
`pattern = "abba"`, `s = "dog cat cat dog"` — tracing **Approach 1**:

| i | c | word | map before | Action |
|---|---|---|---|---|
| 0 | `a` | `dog` | `{}` | new → `map.put('a', "dog")` |
| 1 | `b` | `cat` | `{a:dog}` | new → `map.put('b', "cat")` |
| 2 | `b` | `cat` | `{a:dog, b:cat}` | key exists, `map.get('b')="cat"` equals `"cat"` → ok |
| 3 | `a` | `dog` | `{a:dog, b:cat}` | key exists, `map.get('a')="dog"` equals `"dog"` → ok |

Loop completes → **return true**.

`pattern = "abba"`, `s = "dog cat cat fish"`:

| i | c | word | Action |
|---|---|---|---|
| 0 | `a` | `dog` | new → record `a↔dog` |
| 1 | `b` | `cat` | new → record `b↔cat` |
| 2 | `b` | `cat` | matches stored value → ok |
| 3 | `a` | `fish` | key exists, `map.get('a')="dog" != "fish"` → **return false** |

`pattern = "abba"`, `s = "dog dog dog dog"` (shows why `containsValue` / reverse check is needed):

| i | c | word | Action |
|---|---|---|---|
| 0 | `a` | `dog` | new → record `a↔dog` |
| 1 | `b` | `dog` | `b` not a key, but `map.containsValue("dog")` is true → **return false** |

---

## Code

### Approach 1 – Single HashMap (as taught in the video)
```java
public static boolean wordPatternHashMap(String pattern, String s) {
    String[] words = s.split(" ");
    if (pattern.length() != words.length) {
        return false;
    }

    Map<Character, String> map = new HashMap<>();
    for (int i = 0; i < pattern.length(); i++) {
        char c = pattern.charAt(i);
        String word = words[i];

        if (map.containsKey(c)) {
            if (!map.get(c).equals(word)) {
                return false;
            }
        } else {
            if (map.containsValue(word)) {
                return false;
            }
            map.put(c, word);
        }
    }
    return true;
}
```

### Approach 2 – Two HashMaps (bidirectional, bonus)
```java
public static boolean wordPatternBiMap(String pattern, String s) {
    String[] words = s.split(" ");
    if (pattern.length() != words.length) {
        return false;
    }

    Map<Character, String> charToWord = new HashMap<>();
    Map<String, Character> wordToChar = new HashMap<>();

    for (int i = 0; i < pattern.length(); i++) {
        char c = pattern.charAt(i);
        String word = words[i];

        if (!charToWord.containsKey(c) && !wordToChar.containsKey(word)) {
            charToWord.put(c, word);
            wordToChar.put(word, c);
        } else if (!word.equals(charToWord.get(c)) || c != wordToChar.getOrDefault(word, '\0')) {
            return false;
        }
    }
    return true;
}
```

Run:
```bash
javac WordPattern.java
java WordPattern
```
Expected output:
```
true
false
false
true
```

---

## Complexity
Let `P` = length of `pattern`, `S` = length of string `s`.

| | Approach 1 (single map) | Approach 2 (two maps) |
|---|---|---|
| Time | **O(P + S)** — splitting `s` costs O(S); `containsValue` scans at most as many entries as unique pattern letters (bounded by 26), so each step stays effectively O(1) | **O(P + S)** — every lookup is a direct hash lookup, no scanning |
| Space | **O(S)** — the map stores up to as many words as there are unique pattern characters, and words themselves take up to O(S) total characters | **O(S)** — two maps together still bounded by the total characters in `s` |

If we treat the pattern's alphabet as bounded (lowercase only, max 26 unique letters) the number of **map entries** is O(1), but the **space** consumed by the stored words is still proportional to `S`, so the overall space is best described as **O(S)**.

---

## Tips & Tricks
- Word Pattern = Isomorphic Strings with `String` values instead of `char` values — reuse the same mental model.
- Always check **both directions** for a bijection: forward consistency (`containsKey` + `.equals`) and reverse uniqueness (`containsValue`, or a second map).
- Compare `String` values with `.equals()`, never `==` or `!=` — those compare object references, not content.
- Check `pattern.length() != words.length` **before** the loop — it is a cheap, early exit, and iterating index-by-index would otherwise risk an `ArrayIndexOutOfBoundsException`.
- `s.split(" ")` is sufficient here because the problem guarantees no leading/trailing/extra spaces; for messier input prefer `s.trim().split("\\s+")`.

---

## Practice Problems
- LeetCode 205 – Isomorphic Strings
- LeetCode 242 – Valid Anagram
- LeetCode 49 – Group Anagrams
- LeetCode 383 – Ransom Note

---

## Common Mistakes to Avoid
- Forgetting the length check between `pattern` and `words`, causing an index-out-of-bounds error.
- Checking only the forward mapping (`pattern → word`), which wrongly accepts cases like `pattern = "ab"`, `s = "dog dog"`.
- Comparing `String` values with `!=` instead of `.equals()`.
- Returning `true` inside the loop instead of after it finishes.

---

## Summary
- Word Pattern asks for a **one-to-one mapping** between pattern characters and words — the exact same rule as Isomorphic Strings, just with words instead of characters.
- Split `s` into words first and bail out early if the word count doesn't match the pattern length.
- Single HashMap approach: check an existing key's value matches with `.equals`, and for a new key ensure the word isn't already a value (`containsValue`).
- Bonus two-HashMap approach records both directions directly, avoiding the value scan.
- Both run in O(P + S) time and O(S) space.

