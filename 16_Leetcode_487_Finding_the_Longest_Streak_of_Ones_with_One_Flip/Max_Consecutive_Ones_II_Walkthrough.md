# Walkthrough: Max Consecutive Ones II — Step-by-Step Trace

This walkthrough traces the sliding window algorithm from `MaxConsecutiveOnesII.java` index-by-index for both examples, showing exactly when the window expands, when it shrinks, and how `answer` updates at each step.

Recall the window-validity rule (at most **one** zero in the window):
```
windowSum == r-l+1            (zero 0s in the window), OR
windowSum == r-l+1 - 1        (exactly one 0 in the window)
```
When neither holds, the `while` loop shrinks from the left (removing `nums[left]`, then `left++`) until the window is valid again.

> **Note on the shrink rows:** `windowSum` and `r-l+1` only ever decrease toward `0`/`1` and never go negative — each pass removes exactly one element and the loop always stops the instant the window becomes valid again (it never shrinks the window down to length 0 here, because a window containing the single tolerated zero is reached first). The micro-step tables below show every pass so you can check your own trace line-by-line.

---

## Example 1: `nums1 = [1,0,1,1,0]`, answer = 4

Indices: `0:1  1:0  2:1  3:1  4:0`

**Array reference (keep this in view while reading the table below):**
```
idx:  0  1  2  3  4
val:  1  0  1  1  0
```

### Step-by-step table

| right | nums[right] | left (after shrink) | windowSum | r-l+1 | window contents | shrink happened? | answer |
|---|---|---|---|---|---|---|---|
| 0 | 1 | 0 | 1 | 1 | [1] | no | 1 |
| 1 | 0 | 0 | 1 | 2 | [1,0] | no (1 zero, 1==2-1) | **2** |
| 2 | 1 | 0 | 2 | 3 | [1,0,1] | no (1 zero, 2==3-1) | **3** |
| 3 | 1 | 0 | 3 | 4 | [1,0,1,1] | no (1 zero, 3==4-1) | **4** |
| 4 | 0 | 2 | 2 | 3 | [1,1,0] | **yes** (2 micro-steps — see below) | 4 |

### Zoomed-in: what happens at `right = 4` (the shrink row)

```
idx:  0  1  2  3  4
val:  1  0  1  1  0
                  ^-- right=4, shrinking removes idx 0,1
```

Before this row begins: `left=0`, `windowSum=3` (carried over from `right=3`, which was valid: window `[1,0,1,1]`, exactly one zero).

**EXPAND:** `windowSum = 3 + nums[4] = 3 + 0 = 3`; `r-l+1 = 4 - 0 + 1 = 5`

A **second** zero has just entered. Check: `windowSum==r-l+1` → `3==5`? no. `windowSum==r-l+1-1` → `3==4`? no. Neither holds → invalid, shrink.

| Pass | Check: windowSum==r-l+1 OR windowSum==r-l+1-1 ? | Valid? | Action taken | windowSum after | left after | new r-l+1 |
|---|---|---|---|---|---|---|
| 1 | `3==5`? no; `3==4`? no | **invalid** | remove `nums[0]=1`: `windowSum = 3 - 1 = 2`; `left = 0 + 1 = 1` | 2 | 1 | 4-1+1=4 |
| 2 | `2==4`? no; `2==3`? no | **invalid** | remove `nums[1]=0`: `windowSum = 2 - 0 = 2`; `left = 1 + 1 = 2` | 2 | 2 | 4-2+1=3 |
| exit | `2==3`? no; `2==2`? **yes** | **valid, loop exits** | — | 2 | 2 | 3 |

**Answer update:** `answer = max(4, 3) = 4` (the shrunk window `[1,1,0]` is only length 3, doesn't beat the existing best of 4).

Both passes only ever decreased `windowSum` by at most 1 and `r-l+1` by exactly 1 — nothing here goes negative, and the loop stops the moment the window has exactly one zero again (it does **not** shrink all the way past the zero, unlike Module 15, because one zero is now tolerable).

```mermaid
flowchart TD
    A["Before right=4: left=0, windowSum=3 (carried over)"] --> B["EXPAND: windowSum=3+0=3, r-l+1=4-0+1=5"]
    B --> C{"3==5 or 3==4? NO -> shrink"}
    C --> D["Pass 1: remove nums[0]=1 -> windowSum=2, left=1, r-l+1=4"]
    D --> E{"2==4 or 2==3? NO -> shrink"}
    E --> F["Pass 2: remove nums[1]=0 -> windowSum=2, left=2, r-l+1=3"]
    F --> G{"2==3 or 2==2? YES -> stop shrinking"}
    G --> H["answer = max(4, 3) = 4"]
```

```mermaid
graph TD
    S["Start: left=0, windowSum=0, answer=0"] --> R01["right=0,1: 1 then 0 -> exactly one zero, valid -> answer=2"]
    R01 --> R23["right=2,3: two more 1s join, still exactly one zero -> answer=4"]
    R23 --> R4["right=4: 2nd zero breaks validity -> SHRINK left from 0 to 2 (2 passes)"]
    R4 --> F["Final answer = 4 (never beaten after the shrink)"]
```

### The winning window

```
idx:  0  1  2  3  4
val:  1  0  1  1  0
               ^-- right=3, winning window ends here (starts idx 0)
```

The winning window is at `right=3`: indices **0–3**, `[1,0,1,1]` — length **4**, matching `findMaxConsecutiveOnesWithOneFlip(nums1) = 4`.

```mermaid
flowchart LR
    subgraph winner["Winning window: indices 0-3, length 4"]
        direction LR
        a0["1"] --> a1["0 (flip)"] --> a2["1"] --> a3["1"]
    end
```

After flipping the single zero: `1,1,1,1` — four consecutive ones.

---

## Example 2: `nums2 = [1,0,1,1,0,1]`, answer = 4

Indices: `0:1  1:0  2:1  3:1  4:0  5:1`

**Array reference (keep this in view while reading the table below):**
```
idx:  0  1  2  3  4  5
val:  1  0  1  1  0  1
```

### Step-by-step table

| right | nums[right] | left (after shrink) | windowSum | r-l+1 | window contents | shrink happened? | answer |
|---|---|---|---|---|---|---|---|
| 0 | 1 | 0 | 1 | 1 | [1] | no | 1 |
| 1 | 0 | 0 | 1 | 2 | [1,0] | no (1==2-1) | **2** |
| 2 | 1 | 0 | 2 | 3 | [1,0,1] | no (2==3-1) | **3** |
| 3 | 1 | 0 | 3 | 4 | [1,0,1,1] | no (3==4-1) | **4** |
| 4 | 0 | 2 | 2 | 3 | [1,1,0] | **yes** (2 micro-steps — see below) | 4 |
| 5 | 1 | 2 | 3 | 4 | [1,1,0,1] | no (3==4-1) | **4** (tied, not beaten) |

### Zoomed-in: what happens at `right = 4` (identical shrink to Example 1)

```
idx:  0  1  2  3  4  5
val:  1  0  1  1  0  1
                  ^-- right=4, shrinking removes idx 0,1
```

Before: `left=0`, `windowSum=3` (carried over from `right=3`).

**EXPAND:** `windowSum = 3 + nums[4] = 3 + 0 = 3`; `r-l+1 = 4 - 0 + 1 = 5`

| Pass | Check: windowSum==r-l+1 OR windowSum==r-l+1-1 ? | Valid? | Action | windowSum after | left after | new r-l+1 |
|---|---|---|---|---|---|---|
| 1 | `3==5`? no; `3==4`? no | invalid | remove `nums[0]=1`: `3-1=2`; `left=1` | 2 | 1 | 4-1+1=4 |
| 2 | `2==4`? no; `2==3`? no | invalid | remove `nums[1]=0`: `2-0=2`; `left=2` | 2 | 2 | 4-2+1=3 |
| exit | `2==3`? no; `2==2`? yes | valid, stop | — | 2 | 2 | 3 |

`answer = max(4, 3) = 4` (unchanged).

### What happens at `right = 5` (no shrink — a tie is produced)

Before: `left=2`, `windowSum=2` (carried over from `right=4`).

**EXPAND:** `windowSum = 2 + nums[5] = 2 + 1 = 3`; `r-l+1 = 5 - 2 + 1 = 4`. Check: `3==4`? no; `3==4-1=3`? **yes** → already valid, no shrink needed.

`answer = max(4, 4) = 4` — this window `[1,1,0,1]` (indices 2–5) **ties** the existing best of 4 but doesn't exceed it.

This example is identical to Example 1 for the first 5 steps (same prefix `[1,0,1,1,0]`), then one extra `1` arrives at `right=5`, matching `findMaxConsecutiveOnesWithOneFlip(nums2) = 4`.

```mermaid
graph TD
    S["Start: left=0, windowSum=0, answer=0"] --> R03["right=0..3: window=[1,0,1,1], exactly one zero -> answer=4"]
    R03 --> R4["right=4: 2nd zero breaks validity -> SHRINK left from 0 to 2 (2 passes)"]
    R4 --> R5["right=5: window=[1,1,0,1], exactly one zero, length 4 -> ties answer, stays 4"]
    R5 --> F["Final answer = 4"]
```

### The winning windows

```
idx:  0  1  2  3  4  5
val:  1  0  1  1  0  1
               ^-- right=3, one winning window ends here (starts idx 0)
```

```
idx:  0  1  2  3  4  5
val:  1  0  1  1  0  1
                     ^-- right=5, tied window ends here (starts idx 2)
```

```mermaid
flowchart LR
    subgraph winner["One of the winning windows: indices 0-3, length 4"]
        direction LR
        b0["1"] --> b1["0 (flip)"] --> b2["1"] --> b3["1"]
    end
    subgraph tie["Tied window found later: indices 2-5, also length 4"]
        direction LR
        c0["1"] --> c1["1"] --> c2["0 (flip)"] --> c3["1"]
    end
```

---

## Key Takeaways

- The window tolerates **exactly one** zero before it must shrink — contrast with Module 15 (Max Consecutive Ones), where *any* zero forced an immediate full collapse.
- When a second zero arrives, the window only needs to shrink until the **first** zero (and everything before it) has been pushed out — not all the way to `right`, since one zero remains tolerable. The micro-step tables above confirm this: the loop stops as soon as exactly one zero remains, never shrinking further.
- `windowSum` and `r-l+1` never go negative — each pass removes exactly one element and the loop re-checks validity immediately afterward.
- `answer` tracks a running maximum and can legitimately **tie** a previous best (as seen in Example 2 at `right=5`) without updating — this is expected, not a bug.
- `left` only ever moves **forward**, confirming the O(n) time complexity even with the shrink loop.
- Both traces confirm the implementation output: `findMaxConsecutiveOnesWithOneFlip(nums1) = 4` and `findMaxConsecutiveOnesWithOneFlip(nums2) = 4`.
