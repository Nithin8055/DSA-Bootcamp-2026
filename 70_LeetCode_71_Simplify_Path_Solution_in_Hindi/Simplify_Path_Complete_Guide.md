# LeetCode 71 – Simplify Path

**Video Link:** https://www.youtube.com/watch?v=jFyOrLNvJQM
**Video Title:** LeetCode 71: Simplify Path Solution in Hindi

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Split and Stack](#approach-1-split-and-stack)
5. [Approach 2: Manual Scan Without Split](#approach-2-manual-scan-without-split)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Simplify_Path_Complete_Guide.md` – this guide
- `SimplifyPath.java` – combined demo running both approaches
- `SplitAndStack.java` – standalone solution using `split("/")` and a stack
- `ScanWithoutSplit.java` – standalone solution that parses the path manually

```powershell
javac SplitAndStack.java
java SplitAndStack
```

---

## Introduction

Given a messy Unix-style absolute path, return its **canonical** form. The path can contain the current-folder reference `.`, the parent-folder reference `..`, repeated slashes and a trailing slash. Since we do not know what comes next while reading, going back to a previous folder means undoing the last step, which is a **stack** pattern, like in the previous problems of this series.

---

## Problem Statement

Given an absolute path `path`, convert it to the canonical path:

1. It starts with a single `/`.
2. Folder names are separated by exactly one `/`.
3. There is no trailing `/` (except for the root `/` itself).
4. There are no `.` or `..` entries.

| `path` | Canonical path | Why |
|---|---|---|
| `/home/` | `/home` | trailing slash removed |
| `/home//foo/` | `/home/foo` | double slash becomes single |
| `/home/user/./Desktop/../Movies/` | `/home/user/Movies` | `.` ignored, `..` leaves `Desktop` |
| `/../` | `/` | cannot go above root |
| `/.../a/../b/c/../d/./` | `/.../b/d` | `...` is a normal folder name |

---

## Core Concepts

### Concept 1: `.` and `..`
Every folder contains two hidden references (visible with `ls -a`):

| Entry | Meaning |
|---|---|
| `.` | the **current** folder |
| `..` | the **previous (parent)** folder |

`cd ..` moves one level up. Staying in place (`.`) changes nothing.

### Concept 2: The three things to handle
```mermaid
flowchart TD
    A["Messy path"] --> B["Collapse repeated slashes"]
    A --> C["Remove trailing slash"]
    A --> D["Resolve . and .."]
    B --> E["Canonical path"]
    C --> E
    D --> E
```

### Concept 3: Why a stack
We do not know what is coming next. If a `..` appears, the most recently entered folder must be undone; otherwise the folder is kept. "Undo the last one" is LIFO, so a stack fits.

```mermaid
graph LR
    A["/home/user/Desktop/../Movies"] --> B["stack: home, user, Desktop"]
    B -- "'..' pops Desktop" --> C["stack: home, user"]
    C -- "push Movies" --> D["stack: home, user, Movies"]
```

### Concept 4: Decision for each piece

```mermaid
flowchart TD
    S["Read next piece"] --> D{"piece is '..'?"}
    D -- Yes --> E{"stack empty?"}
    E -- No --> P["pop"]
    E -- Yes --> I1["ignore (already at root)"]
    D -- No --> F{"piece is '' or '.'?"}
    F -- Yes --> I2["ignore"]
    F -- No --> U["push folder name"]
```

---

## Approach 1: Split and Stack

1. Split the path on `/`. Consecutive slashes produce **empty strings** in the array, which are skipped later. For `/home//user/./Desktop/../Movies/` the pieces are: `""`, `home`, `""`, `user`, `.`, `Desktop`, `..`, `Movies`.
2. Loop over the pieces with a stack:
   - `..` → pop **only if the stack is not empty** (a leading `..` at the root must not throw an exception).
   - empty piece or `.` → ignore.
   - anything else → push.
3. Build the answer with a `StringBuilder`: for every stack element append `/` and then the name. This puts the slash before each name, so the result starts with `/` and has no trailing one.
4. If nothing was appended (empty stack), return `"/"`.

The stack is read from bottom to top, so a `Deque` used with `addLast` / `removeLast` can simply be iterated in order.

```mermaid
flowchart LR
    A["split('/')"] --> B["loop pieces + stack"] --> C["StringBuilder: '/' + name"] --> D{"length == 0?"}
    D -- Yes --> E["return '/'"]
    D -- No --> F["return builder"]
```

---

## Approach 2: Manual Scan Without Split

Walk through the string with an index `i`:
1. Skip every `/`.
2. Mark the start and advance until the next `/` or the end; the substring is one piece.
3. Apply the same stack rules as Approach 1.

It avoids the temporary array and the empty strings created by `split`, but the logic is the same.

---

## Worked Examples

### Example 1: `/home/user/./Desktop/../Movies/`

| Piece | Action | Stack (bottom → top) |
|---|---|---|
| `""` | ignore | `` |
| `home` | push | `home` |
| `user` | push | `home, user` |
| `.` | ignore | `home, user` |
| `Desktop` | push | `home, user, Desktop` |
| `..` | pop `Desktop` | `home, user` |
| `Movies` | push | `home, user, Movies` |

Result: `/home/user/Movies` ✅

### Example 2: `/../`

| Piece | Action | Stack |
|---|---|---|
| `""` | ignore | `` |
| `..` | stack empty, ignore | `` |

Stack is empty, so the answer is `/` ✅

### Example 3: `/a/../../b/../c//.//`

| Piece | Action | Stack |
|---|---|---|
| `a` | push | `a` |
| `..` | pop | `` |
| `..` | empty, ignore | `` |
| `b` | push | `b` |
| `..` | pop | `` |
| `c` | push | `c` |
| `""`, `.`, `""` | ignore | `c` |

Result: `/c` ✅

### Example 4: `/.../a/../b/c/../d/./`

`...` is an ordinary folder name, not a reference. Stack evolves: `...` → `..., a` → `...` → `..., b` → `..., b, c` → `..., b` → `..., b, d`.

Result: `/.../b/d` ✅

---

## Code

### Approach 1 – Split and Stack

```java
public static String simplifyPath(String path) {
    String[] parts = path.split("/");
    Deque<String> stack = new ArrayDeque<>();
    for (String part : parts) {
        if (part.equals("..")) {
            if (!stack.isEmpty()) {
                stack.removeLast();
            }
        } else if (!part.isEmpty() && !part.equals(".")) {
            stack.addLast(part);
        }
    }
    StringBuilder result = new StringBuilder();
    for (String name : stack) {
        result.append('/').append(name);
    }
    return result.length() == 0 ? "/" : result.toString();
}
```

### Approach 2 – Manual Scan

```java
public static String simplifyPath(String path) {
    Deque<String> stack = new ArrayDeque<>();
    int i = 0;
    int n = path.length();
    while (i < n) {
        while (i < n && path.charAt(i) == '/') {
            i++;
        }
        int start = i;
        while (i < n && path.charAt(i) != '/') {
            i++;
        }
        String part = path.substring(start, i);
        if (part.equals("..")) {
            if (!stack.isEmpty()) {
                stack.removeLast();
            }
        } else if (!part.isEmpty() && !part.equals(".")) {
            stack.addLast(part);
        }
    }
    StringBuilder result = new StringBuilder();
    for (String name : stack) {
        result.append('/').append(name);
    }
    return result.length() == 0 ? "/" : result.toString();
}
```

### Output of the demo

Test cases in order: `/home/`, `/home//foo/`, `/home/user/./Desktop/../Movies/`, `/../`, `/.../a/../b/c/../d/./`, `/a/../../b/../c//.//`, `/`.

```text
"/home/" -> "/home"
"/home//foo/" -> "/home/foo"
"/home/user/./Desktop/../Movies/" -> "/home/user/Movies"
"/../" -> "/"
"/.../a/../b/c/../d/./" -> "/.../b/d"
"/a/../../b/../c//.//" -> "/c"
"/" -> "/"
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| Split and stack | `O(n)` | `O(n)` |
| Manual scan | `O(n)` | `O(n)` |

The split array and the stack each hold up to `n` characters in total, which is still `O(n)` overall. The manual scan avoids the split array.

---

## Tips & Tricks

- Put the slash **before** each folder name when building the result, so no leading or trailing slash fix-up is needed.
- Always handle the empty stack at the end by returning `"/"`.
- Treat `...` (three or more dots) as a normal folder name; only exactly `.` and `..` are special.
- When the next input is unknown and you may need to undo recent work, reach for a stack.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 1047 – Remove All Adjacent Duplicates In String | stack, cancel neighbours |
| LeetCode 844 – Backspace String Compare | stack simulation of typing |
| LeetCode 2390 – Removing Stars From a String | `*` pops the previous character |
| LeetCode 1598 – Crawler Log Folder | depth counter for `../` and `./` |
| LeetCode 20 – Valid Parentheses | stack matching |

---

## Common Mistakes to Avoid

- **Popping from an empty stack** – a path such as `/../` starts with `..` at the root and would throw an exception.
- **Pushing empty strings** produced by `split` for `//` or a leading `/`.
- **Pushing `..` or `.`** after the pop branch was skipped. When `..` meets an empty stack, it must still not be pushed.
- **Returning an empty string** for the root path instead of `"/"`.
- **Treating `...` as special** – it is a valid folder name.
- **Forgetting the leading slash** when joining the stack.

---

## Summary

- `.` means current folder, `..` means parent folder; neither remains in the canonical path.
- Split on `/`, skip empty pieces and `.`, pop on `..` (if not empty), push everything else.
- Join the stack with a `/` before each name; return `/` if the stack is empty.
- Time `O(n)`, space `O(n)`.

