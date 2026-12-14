# Walkthrough: Max Consecutive Ones III — Step-by-Step Trace

This walkthrough traces the sliding window algorithm from `MaxConsecutiveOnesIII.java` index-by-index for both examples, showing exactly when the window expands, when it shrinks, and how `answer` updates at each step.

Recall the window-validity rule:
```
windowSum + k >= windowLength      (valid: at most k zeros in the window)
windowLength = right - left + 1    (this is the "r-l+1" column below)
```
When this fails, the `while` loop shrinks from the left (removing `nums[left]`, then `left++`) until the window is valid again.

> **Note on the confusing "shrink" rows:** every quantity in this algorithm — `windowSum`, `k`, and `r-l+1` — stays **zero or positive** at every single step, for both examples, confirmed below by re-running the exact Java code with extra logging. If your pencil-and-paper trace produces a negative `windowSum` or a negative `r-l+1`, it means a step was skipped or an index was shrunk past `right` by mistake — not that negative values are expected. The detailed breakdowns below show every single intermediate addition/subtraction so you can check your own trace line-by-line.

---

## Example 1: `nums1 = [1,1,1,0,0,0,1,1,1,1,0]`, `k = 2`

Indices: `0:1  1:1  2:1  3:0  4:0  5:0  6:1  7:1  8:1  9:1  10:0`

**Array reference (keep this in view while reading the table below):**
```
idx:  0  1  2  3  4  5  6  7  8  9 10
val:  1  1  1  0  0  0  1  1  1  1  0
```

### Step-by-step table

| right | nums[right] | left (after shrink) | windowSum | r-l+1 | window contents | shrink happened? | answer |
|---|---|---|---|---|---|---|---|
| 0 | 1 | 0 | 1 | 0-0+1=1 | [1] | no | 1 |
| 1 | 1 | 0 | 2 | 1-0+1=2 | [1,1] | no | 2 |
| 2 | 1 | 0 | 3 | 2-0+1=3 | [1,1,1] | no | 3 |
| 3 | 0 | 0 | 3 | 3-0+1=4 | [1,1,1,0] | no | 4 |
| 4 | 0 | 0 | 3 | 4-0+1=5 | [1,1,1,0,0] | no | **5** |
| 5 | 0 | 4 | 0 | 5-4+1=2 | [0,0] | **yes** (4 micro-steps — see below) | 5 |
| 6 | 1 | 4 | 1 | 6-4+1=3 | [0,0,1] | no | 5 |
| 7 | 1 | 4 | 2 | 7-4+1=4 | [0,0,1,1] | no | 5 |
| 8 | 1 | 4 | 3 | 8-4+1=5 | [0,0,1,1,1] | no | 5 |
| 9 | 1 | 4 | 4 | 9-4+1=6 | [0,0,1,1,1,1] | no | **6** |
| 10 | 0 | 5 | 4 | 10-5+1=6 | [0,1,1,1,1,0] | **yes** (1 micro-step — see below) | 6 |

### Zoomed-in: what actually happens at `right = 5` (the confusing row)

```
idx:  0  1  2  3  4  5  6  7  8  9 10
val:  1  1  1  0  0  0  1  1  1  1  0
                     ^-- right=5, shrinking removes idx 0,1,2,3
```

Before this row begins, state is: `left=0`, `windowSum=3` (carried over from `right=4`).

**Step A — EXPAND (always happens first, once per `right`):**
```
windowSum = windowSum + nums[5] = 3 + 0 = 3
r - l + 1 = 5 - 0 + 1 = 6
```

**Step B — enter the `while` loop, because the window is now invalid.** Each pass through the loop body does exactly 3 things, in this order: (1) check validity, (2) subtract `nums[left]` from `windowSum`, (3) increment `left`. Here is every single pass, with no steps skipped:

| Pass | Check: windowSum + k  vs  r-l+1 | Valid? | Action taken | windowSum after | left after | new r-l+1 |
|---|---|---|---|---|---|---|
| 1 | 3 + 2 = 5  vs  5 - 0 + 1 = 6 | 5 < 6 → **invalid** | remove `nums[0]=1`: `windowSum = 3 - 1 = 2`; `left = 0 + 1 = 1` | 2 | 1 | 5-1+1=5 |
| 2 | 2 + 2 = 4  vs  5 - 1 + 1 = 5 | 4 < 5 → **invalid** | remove `nums[1]=1`: `windowSum = 2 - 1 = 1`; `left = 1 + 1 = 2` | 1 | 2 | 5-2+1=4 |
| 3 | 1 + 2 = 3  vs  5 - 2 + 1 = 4 | 3 < 4 → **invalid** | remove `nums[2]=1`: `windowSum = 1 - 1 = 0`; `left = 2 + 1 = 3` | 0 | 3 | 5-3+1=3 |
| 4 | 0 + 2 = 2  vs  5 - 3 + 1 = 3 | 2 < 3 → **invalid** | remove `nums[3]=0`: `windowSum = 0 - 0 = 0`; `left = 3 + 1 = 4` | 0 | 4 | 5-4+1=2 |
| — (exit) | 0 + 2 = 2  vs  5 - 4 + 1 = 2 | 2 ≥ 2 → **valid, loop exits** | — | 0 | 4 | 2 |

**Step C — update answer:** `answer = max(5, 2) = 5` (the new window `[0,0]` is only length 2, so it doesn't beat the existing best of 5).

Notice: at **every single pass**, `windowSum` only ever goes `3 → 2 → 1 → 0` (never negative — it stops decreasing once we run out of `1`s to remove, and the next removed value is a `0` which doesn't change it), and `r-l+1` only ever goes `6 → 5 → 4 → 3 → 2` (always positive, shrinking by exactly 1 each pass since `left` increases by 1 and `right` stays fixed at 5). If you worked this out on paper and got a negative number for either quantity, double-check that you are recomputing `r-l+1` fresh after *every* `left++` (not reusing a stale value), and that you stop removing elements the instant the check becomes valid (`2 >= 2`), not one extra time.

```mermaid
flowchart TD
    A["Before right=5: left=0, windowSum=3 (carried over)"] --> B["EXPAND: windowSum=3+0=3, r-l+1=5-0+1=6"]
    B --> C{"3+2=5 >= 6? NO -> shrink"}
    C --> D["Pass 1: remove nums[0]=1 -> windowSum=2, left=1, r-l+1=5"]
    D --> E{"2+2=4 >= 5? NO -> shrink"}
    E --> F["Pass 2: remove nums[1]=1 -> windowSum=1, left=2, r-l+1=4"]
    F --> G{"1+2=3 >= 4? NO -> shrink"}
    G --> H["Pass 3: remove nums[2]=1 -> windowSum=0, left=3, r-l+1=3"]
    H --> I{"0+2=2 >= 3? NO -> shrink"}
    I --> J["Pass 4: remove nums[3]=0 -> windowSum=0, left=4, r-l+1=2"]
    J --> K{"0+2=2 >= 2? YES -> stop shrinking"}
    K --> L["answer = max(5, 2) = 5"]
```

### Zoomed-in: what happens at `right = 10` (the other shrink row, for contrast — only 1 micro-step)

```
idx:  0  1  2  3  4  5  6  7  8  9 10
val:  1  1  1  0  0  0  1  1  1  1  0
                                    ^-- right=10, shrinking removes idx 4
```

Before this row begins: `left=4`, `windowSum=4` (carried over from `right=9`).

| Step | Detail |
|---|---|
| EXPAND | `windowSum = 4 + nums[10] = 4 + 0 = 4`; `r-l+1 = 10-4+1 = 7` |
| Pass 1 check | `4 + 2 = 6` vs `7` → `6 < 7` → invalid |
| Pass 1 action | remove `nums[4]=0`: `windowSum = 4 - 0 = 4`; `left = 4+1 = 5` |
| Exit check | `4 + 2 = 6` vs `10-5+1 = 6` → `6 >= 6` → valid, stop |
| answer update | `answer = max(6, 6) = 6` (ties, doesn't exceed) |

### The winning window

```
idx:  0  1  2  3  4  5  6  7  8  9 10
val:  1  1  1  0  0  0  1  1  1  1  0
                                 ^-- right=9, winning window ends here (starts idx 4)
```

The best window found is at `right=9`: `[0,0,1,1,1,1]` (original indices 4–9), containing exactly 2 zeros (which can both be flipped to 1s) and 4 ones — length **6**.

```mermaid
flowchart LR
    subgraph winner["Winning window: indices 4-9, length 6"]
        direction LR
        a0["0 (flip)"] --> a1["0 (flip)"] --> a2["1"] --> a3["1"] --> a4["1"] --> a5["1"]
    end
```

After flipping both zeros: `1,1,1,1,1,1` — six consecutive ones, matching `longestOnes(nums1, 2) = 6`.

```mermaid
graph TD
    S["Start: left=0, windowSum=0, answer=0"] --> R0["right=0..2: three 1s expand window -> answer=3"]
    R0 --> R3["right=3,4: two 0s join, still <=2 zeros -> answer=5"]
    R3 --> R5["right=5: 3rd zero breaks validity -> SHRINK left from 0 to 4 (4 passes)"]
    R5 --> R69["right=6..9: four 1s expand window=[0,0,1,1,1,1] -> answer=6"]
    R69 --> R10["right=10: new zero breaks validity -> SHRINK left to 5 (1 pass), window length stays 6"]
    R10 --> F["Final answer = 6"]
```

---

## Example 2: `nums2 = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1]`, `k = 3`

Indices: `0:0 1:0 2:1 3:1 4:0 5:0 6:1 7:1 8:1 9:0 10:1 11:1 12:0 13:0 14:0 15:1 16:1 17:1 18:1`

**Array reference (keep this in view while reading the table below):**
```
idx:  0  1  2  3  4  5  6  7  8  9 10 11 12 13 14 15 16 17 18
val:  0  0  1  1  0  0  1  1  1  0  1  1  0  0  0  1  1  1  1
```

### Step-by-step table

| right | nums[right] | left (after shrink) | windowSum | r-l+1 | window contents | shrink happened? | answer |
|---|---|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0-0+1=1 | [0] | no | 1 |
| 1 | 0 | 0 | 0 | 1-0+1=2 | [0,0] | no | 2 |
| 2 | 1 | 0 | 1 | 2-0+1=3 | [0,0,1] | no | 3 |
| 3 | 1 | 0 | 2 | 3-0+1=4 | [0,0,1,1] | no | 4 |
| 4 | 0 | 0 | 2 | 4-0+1=5 | [0,0,1,1,0] | no | **5** |
| 5 | 0 | 1 | 2 | 5-1+1=5 | [0,1,1,0,0] | **yes** (1 micro-step) | 5 |
| 6 | 1 | 1 | 3 | 6-1+1=6 | [0,1,1,0,0,1] | no | **6** |
| 7 | 1 | 1 | 4 | 7-1+1=7 | [0,1,1,0,0,1,1] | no | **7** |
| 8 | 1 | 1 | 5 | 8-1+1=8 | [0,1,1,0,0,1,1,1] | no | **8** |
| 9 | 0 | 2 | 5 | 9-2+1=8 | [1,1,0,0,1,1,1,0] | **yes** (1 micro-step) | 8 |
| 10 | 1 | 2 | 6 | 10-2+1=9 | [1,1,0,0,1,1,1,0,1] | no | **9** |
| 11 | 1 | 2 | 7 | 11-2+1=10 | [1,1,0,0,1,1,1,0,1,1] | no | **10** |
| 12 | 0 | 5 | 5 | 12-5+1=8 | [0,1,1,1,0,1,1,0] | **yes** (3 micro-steps) | 10 |
| 13 | 0 | 6 | 5 | 13-6+1=8 | [1,1,1,0,1,1,0,0] | **yes** (1 micro-step) | 10 |
| 14 | 0 | 10 | 2 | 14-10+1=5 | [1,1,0,0,0] | **yes** (4 micro-steps) | 10 |
| 15 | 1 | 10 | 3 | 15-10+1=6 | [1,1,0,0,0,1] | no | 10 |
| 16 | 1 | 10 | 4 | 16-10+1=7 | [1,1,0,0,0,1,1] | no | 10 |
| 17 | 1 | 10 | 5 | 17-10+1=8 | [1,1,0,0,0,1,1,1] | no | 10 |
| 18 | 1 | 10 | 6 | 18-10+1=9 | [1,1,0,0,0,1,1,1,1] | no | 10 |

### Zoomed-in: `right = 12` (3 shrink micro-steps)

```
idx:  0  1  2  3  4  5  6  7  8  9 10 11 12 13 14 15 16 17 18
val:  0  0  1  1  0  0  1  1  1  0  1  1  0  0  0  1  1  1  1
                                          ^-- right=12, shrinking removes idx 2,3,4
```

Before: `left=2`, `windowSum=7` (carried over from `right=11`).

**EXPAND:** `windowSum = 7 + nums[12] = 7 + 0 = 7`; `r-l+1 = 12-2+1 = 11`

| Pass | Check: windowSum + k  vs  r-l+1 | Valid? | Action | windowSum after | left after | new r-l+1 |
|---|---|---|---|---|---|---|
| 1 | 7+3=10  vs  12-2+1=11 | 10<11 invalid | remove `nums[2]=1`: `7-1=6`; `left=3` | 6 | 3 | 12-3+1=10 |
| 2 | 6+3=9  vs  12-3+1=10 | 9<10 invalid | remove `nums[3]=1`: `6-1=5`; `left=4` | 5 | 4 | 12-4+1=9 |
| 3 | 5+3=8  vs  12-4+1=9 | 8<9 invalid | remove `nums[4]=0`: `5-0=5`; `left=5` | 5 | 5 | 12-5+1=8 |
| exit | 5+3=8  vs  12-5+1=8 | 8≥8 valid, stop | — | 5 | 5 | 8 |

`answer = max(10, 8) = 10` (unchanged — this window is shorter than the existing best).

### Zoomed-in: `right = 14` (the longest shrink chain — 4 micro-steps)

```
idx:  0  1  2  3  4  5  6  7  8  9 10 11 12 13 14 15 16 17 18
val:  0  0  1  1  0  0  1  1  1  0  1  1  0  0  0  1  1  1  1
                                                ^-- right=14, shrinking removes idx 6,7,8,9
```

Before: `left=6`, `windowSum=5` (carried over from `right=13`).

**EXPAND:** `windowSum = 5 + nums[14] = 5 + 0 = 5`; `r-l+1 = 14-6+1 = 9`

| Pass | Check: windowSum + k  vs  r-l+1 | Valid? | Action | windowSum after | left after | new r-l+1 |
|---|---|---|---|---|---|---|
| 1 | 5+3=8  vs  14-6+1=9 | 8<9 invalid | remove `nums[6]=1`: `5-1=4`; `left=7` | 4 | 7 | 14-7+1=8 |
| 2 | 4+3=7  vs  14-7+1=8 | 7<8 invalid | remove `nums[7]=1`: `4-1=3`; `left=8` | 3 | 8 | 14-8+1=7 |
| 3 | 3+3=6  vs  14-8+1=7 | 6<7 invalid | remove `nums[8]=1`: `3-1=2`; `left=9` | 2 | 9 | 14-9+1=6 |
| 4 | 2+3=5  vs  14-9+1=6 | 5<6 invalid | remove `nums[9]=0`: `2-0=2`; `left=10` | 2 | 10 | 14-10+1=5 |
| exit | 2+3=5  vs  14-10+1=5 | 5≥5 valid, stop | — | 2 | 10 | 5 |

`answer = max(10, 5) = 10` (unchanged).

Just like in Example 1, every value in these tables stays at or above zero: `windowSum` only ever decreases toward `0` (never past it, because `left` is only incremented up to — and never beyond — `right`, by construction of the loop), and `r-l+1` only ever decreases by exactly 1 per pass (never jumping past 0 either, for the same reason).

### The winning window

```
idx:  0  1  2  3  4  5  6  7  8  9 10 11 12 13 14 15 16 17 18
val:  0  0  1  1  0  0  1  1  1  0  1  1  0  0  0  1  1  1  1
                                       ^-- right=11, winning window ends here (starts idx 2)
```

The best window is found at `right=11`: original indices **2–11**: `[1,1,0,0,1,1,1,0,1,1]` — exactly 3 zeros (indices 4,5,9) and 7 ones — length **10**. This window never gets beaten afterward.

```mermaid
flowchart LR
    subgraph winner["Winning window: indices 2-11, length 10"]
        direction LR
        b0["1"] --> b1["1"] --> b2["0 (flip)"] --> b3["0 (flip)"] --> b4["1"] --> b5["1"] --> b6["1"] --> b7["0 (flip)"] --> b8["1"] --> b9["1"]
    end
```

After flipping the 3 zeros: all ten become `1`s, matching `longestOnes(nums2, 3) = 10`.

```mermaid
graph TD
    S["Start: left=0, windowSum=0, answer=0"] --> R04["right=0..4: window=[0,0,1,1,0], 3 zeros, still valid -> answer=5"]
    R04 --> R5["right=5: 4th zero -> SHRINK left to 1 (1 pass)"]
    R5 --> R68["right=6..8: expand with three 1s -> answer grows to 8"]
    R68 --> R9["right=9: 4th zero again -> SHRINK left to 2 (1 pass)"]
    R9 --> R1011["right=10,11: expand with two 1s, window=[1,1,0,0,1,1,1,0,1,1] -> answer=10 (best)"]
    R1011 --> R1214["right=12,13,14: more zeros force repeated shrinking (3, then 1, then 4 passes), left moves to 10"]
    R1214 --> R1518["right=15..18: expand with four 1s but never beat length 10"]
    R1518 --> F["Final answer = 10"]
```

---

## Key Takeaways From Both Traces

- The window **never shrinks more than necessary** — the `while` loop exits the instant the check `windowSum + k >= r-l+1` becomes true, which the micro-step tables above confirm happens on the very first pass where it's satisfied.
- `windowSum` and `r-l+1` are **never negative** in a correct trace: `windowSum` bottoms out at `0` (all remaining `1`s removed) and stays there while `0`s are removed; `r-l+1` shrinks by exactly 1 per pass and the loop always stops before `left` could pass `right` (if it ever decremented a 1-length window, the check `windowSum + k >= 1` would already be true for any `k >= 0`, so it can never shrink to 0).
- `answer` only ever increases when the window is valid and has grown to a **new best length** — it's a simple running maximum, never recalculated from scratch.
- `left` only ever moves **forward**, and across the entire run it cannot move more than `n` times total — this is the basis for the O(n) time complexity claim, confirmed concretely in the tables above (left goes 0→1→2→...→10 in example 2, monotonically, one pass at a time).
- Both examples confirm the implementation output: `longestOnes(nums1, 2) = 6` and `longestOnes(nums2, 3) = 10`.
