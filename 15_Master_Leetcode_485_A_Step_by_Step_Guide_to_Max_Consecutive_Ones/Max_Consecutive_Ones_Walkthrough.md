# Walkthrough: Max Consecutive Ones — Step-by-Step Trace

This walkthrough traces the **sliding window** approach from `MaxConsecutiveOnes.java` / `SlidingWindowMaxConsecutiveOnes.java` index-by-index for both examples, showing exactly when the window expands, when it shrinks, and how `answer` updates at each step.

Recall the window-validity rule (a window of all `1`s):
```
r - l + 1 == windowSum      (every element in the window is a 1)
```
When this fails (a `0` entered the window), the `while` loop shrinks from the left (removing `nums[left]`, then `left++`) until the window is valid again — which, since there's no flip allowed here, means shrinking all the way past the `0`.

> **Note on the shrink rows:** `windowSum` and `r-l+1` only ever go **down to 0, never below**. Once a window fully collapses (`left` catches up to `right+1`), `r-l+1` is exactly `0` and the loop always exits right there (a window of length 0 trivially satisfies `0 == 0`). If your own trace shows a negative value, you've subtracted one extra time — recompute `r-l+1` fresh after every `left++` and stop the instant the check passes.

---

## Example 1: `nums1 = [1,1,0,1,1,1]`, answer = 3

Indices: `0:1  1:1  2:0  3:1  4:1  5:1`

**Array reference (keep this in view while reading the table below):**
```
idx:  0  1  2  3  4  5
val:  1  1  0  1  1  1
```

### Step-by-step table

| right | nums[right] | left (after shrink) | windowSum | r-l+1 | window contents | shrink happened? | answer |
|---|---|---|---|---|---|---|---|
| 0 | 1 | 0 | 1 | 1 | [1] | no | 1 |
| 1 | 1 | 0 | 2 | 2 | [1,1] | no | **2** |
| 2 | 0 | 3 | 0 | 0 | [] | **yes** (3 micro-steps — see below) | 2 |
| 3 | 1 | 3 | 1 | 1 | [1] | no | 2 |
| 4 | 1 | 3 | 2 | 2 | [1,1] | no | 2 |
| 5 | 1 | 3 | 3 | 3 | [1,1,1] | no | **3** |

### Zoomed-in: what happens at `right = 2` (the full-collapse row)

```
idx:  0  1  2  3  4  5
val:  1  1  0  1  1  1
            ^-- right=2, shrinking removes idx 0,1,2 (full collapse)
```

Before this row begins: `left=0`, `windowSum=2` (carried over from `right=1`).

**EXPAND:** `windowSum = 2 + nums[2] = 2 + 0 = 2`; `r-l+1 = 2 - 0 + 1 = 3`

| Pass | Check: r-l+1 == windowSum ? | Valid? | Action taken | windowSum after | left after | new r-l+1 |
|---|---|---|---|---|---|---|
| 1 | 3 == 2 ? | no → **invalid** | remove `nums[0]=1`: `windowSum = 2 - 1 = 1`; `left = 0 + 1 = 1` | 1 | 1 | 2-1+1=2 |
| 2 | 2 == 1 ? | no → **invalid** | remove `nums[1]=1`: `windowSum = 1 - 1 = 0`; `left = 1 + 1 = 2` | 0 | 2 | 2-2+1=1 |
| 3 | 1 == 0 ? | no → **invalid** | remove `nums[2]=0`: `windowSum = 0 - 0 = 0`; `left = 2 + 1 = 3` | 0 | 3 | 2-3+1=0 |
| exit | 0 == 0 ? | **yes, loop exits** | — | 0 | 3 | 0 |

**Answer update:** `answer = max(2, 0) = 2` (the collapsed window has length 0, so it can't win).

Notice `windowSum` goes `2 → 1 → 0` and stays at `0` (it can't go negative — once the lone remaining `1` is removed, the only thing left to remove is the `0` itself, which doesn't change the sum). `r-l+1` goes `3 → 2 → 1 → 0` and stops exactly at `0`, because a window of length 0 trivially satisfies `0 == 0`, so the loop never tries to shrink past that point.

```mermaid
flowchart TD
    A["Before right=2: left=0, windowSum=2 (carried over)"] --> B["EXPAND: windowSum=2+0=2, r-l+1=2-0+1=3"]
    B --> C{"3 == 2? NO -> shrink"}
    C --> D["Pass 1: remove nums[0]=1 -> windowSum=1, left=1, r-l+1=2"]
    D --> E{"2 == 1? NO -> shrink"}
    E --> F["Pass 2: remove nums[1]=1 -> windowSum=0, left=2, r-l+1=1"]
    F --> G{"1 == 0? NO -> shrink"}
    G --> H["Pass 3: remove nums[2]=0 -> windowSum=0, left=3, r-l+1=0"]
    H --> I{"0 == 0? YES -> stop shrinking"}
    I --> J["answer = max(2, 0) = 2"]
```

```mermaid
graph TD
    S["Start: left=0, windowSum=0, answer=0"] --> R01["right=0,1: two 1s expand window -> answer=2"]
    R01 --> R2["right=2: a 0 arrives -> SHRINK all the way past it (3 passes), left jumps to 3"]
    R2 --> R345["right=3,4,5: three fresh 1s expand window=[1,1,1] -> answer=3"]
    R345 --> F["Final answer = 3"]
```

### The winning window

```
idx:  0  1  2  3  4  5
val:  1  1  0  1  1  1
                     ^-- right=5, winning window ends here (starts idx 3)
```

The winning window is at `right=5`: indices **3–5**, `[1,1,1]` — length **3**, matching `findMaxConsecutiveOnesSlidingWindow(nums1) = 3`.

```mermaid
flowchart LR
    subgraph winner["Winning window: indices 3-5, length 3"]
        direction LR
        a0["1"] --> a1["1"] --> a2["1"]
    end
```

---

## Example 2: `nums2 = [1,0,1,1,0,1]`, answer = 2

Indices: `0:1  1:0  2:1  3:1  4:0  5:1`

**Array reference (keep this in view while reading the table below):**
```
idx:  0  1  2  3  4  5
val:  1  0  1  1  0  1
```

### Step-by-step table

| right | nums[right] | left (after shrink) | windowSum | r-l+1 | window contents | shrink happened? | answer |
|---|---|---|---|---|---|---|---|
| 0 | 1 | 0 | 1 | 1 | [1] | no | **1** |
| 1 | 0 | 2 | 0 | 0 | [] | **yes** (2 micro-steps — see below) | 1 |
| 2 | 1 | 2 | 1 | 1 | [1] | no | 1 |
| 3 | 1 | 2 | 2 | 2 | [1,1] | no | **2** |
| 4 | 0 | 5 | 0 | 0 | [] | **yes** (3 micro-steps — see below) | 2 |
| 5 | 1 | 5 | 1 | 1 | [1] | no | 2 |

### Zoomed-in: what happens at `right = 1`

```
idx:  0  1  2  3  4  5
val:  1  0  1  1  0  1
         ^-- right=1, shrinking removes idx 0,1 (full collapse)
```

Before: `left=0`, `windowSum=1` (carried over from `right=0`).

**EXPAND:** `windowSum = 1 + nums[1] = 1 + 0 = 1`; `r-l+1 = 1 - 0 + 1 = 2`

| Pass | Check: r-l+1 == windowSum ? | Valid? | Action | windowSum after | left after | new r-l+1 |
|---|---|---|---|---|---|---|
| 1 | 2 == 1 ? | no invalid | remove `nums[0]=1`: `1-1=0`; `left=1` | 0 | 1 | 1-1+1=1 |
| 2 | 1 == 0 ? | no invalid | remove `nums[1]=0`: `0-0=0`; `left=2` | 0 | 2 | 1-2+1=0 |
| exit | 0 == 0 ? | yes, stop | — | 0 | 2 | 0 |

`answer = max(1, 0) = 1` (unchanged).

### Zoomed-in: what happens at `right = 4` (the longer collapse)

```
idx:  0  1  2  3  4  5
val:  1  0  1  1  0  1
                  ^-- right=4, shrinking removes idx 2,3,4 (full collapse)
```

Before: `left=2`, `windowSum=2` (carried over from `right=3`).

**EXPAND:** `windowSum = 2 + nums[4] = 2 + 0 = 2`; `r-l+1 = 4 - 2 + 1 = 3`

| Pass | Check: r-l+1 == windowSum ? | Valid? | Action | windowSum after | left after | new r-l+1 |
|---|---|---|---|---|---|---|
| 1 | 3 == 2 ? | no invalid | remove `nums[2]=1`: `2-1=1`; `left=3` | 1 | 3 | 4-3+1=2 |
| 2 | 2 == 1 ? | no invalid | remove `nums[3]=1`: `1-1=0`; `left=4` | 0 | 4 | 4-4+1=1 |
| 3 | 1 == 0 ? | no invalid | remove `nums[4]=0`: `0-0=0`; `left=5` | 0 | 5 | 4-5+1=0 |
| exit | 0 == 0 ? | yes, stop | — | 0 | 5 | 0 |

`answer = max(2, 0) = 2` (unchanged).

Every value in both breakdowns bottoms out at exactly `0` and never dips below — `windowSum` stops decreasing once there are no `1`s left to remove, and `r-l+1` always reaches `0` right when the loop exits (never a negative window length).

### What happens here, overall

Every time a `0` is hit, the window collapses completely (no flip budget to tolerate even one zero), so `left` jumps straight past it. The best run of consecutive `1`s found is `[1,1]` at indices 2–3 — length **2**, matching `findMaxConsecutiveOnesSlidingWindow(nums2) = 2`.

```mermaid
graph TD
    S["Start: left=0, windowSum=0, answer=0"] --> R0["right=0: single 1 -> answer=1"]
    R0 --> R1["right=1: a 0 arrives -> SHRINK past it (2 passes), left jumps to 2"]
    R1 --> R23["right=2,3: two 1s expand window=[1,1] -> answer=2"]
    R23 --> R4["right=4: another 0 arrives -> SHRINK past it (3 passes), left jumps to 5"]
    R4 --> R5["right=5: single 1, window=[1], length 1 -> doesn't beat answer=2"]
    R5 --> F["Final answer = 2"]
```

### The winning window

```
idx:  0  1  2  3  4  5
val:  1  0  1  1  0  1
               ^-- right=3, winning window ends here (starts idx 2)
```

```mermaid
flowchart LR
    subgraph winner["Winning window: indices 2-3, length 2"]
        direction LR
        b0["1"] --> b1["1"]
    end
```

---

## Note on the Simple Counter Approach

`SimpleCounterMaxConsecutiveOnes.java` reaches the identical answers (3 and 2) with far less bookkeeping: it just tracks a running streak that resets to `0` on every `0` encountered, and keeps the max streak seen so far. The sliding window trace above is really just a more elaborate way of arriving at the same runs of consecutive `1`s — useful to study because the *same* left/right/shrink skeleton generalizes directly to Max Consecutive Ones II and III, where a simple counter alone would no longer be enough.

## Key Takeaways

- Because this version allows **zero** flips, hitting any `0` forces the window to shrink **all the way past it** — there is no partial tolerance.
- `windowSum` and `r-l+1` bottom out at exactly `0` and never go negative — the micro-step tables above confirm every pass stays at or above zero.
- `answer` only ever increases when the window is valid and has grown to a **new best length**.
- `left` only ever moves **forward**, confirming the O(n) time complexity even with the shrink loop.
- Both traces confirm the implementation output: `findMaxConsecutiveOnesSlidingWindow(nums1) = 3` and `findMaxConsecutiveOnesSlidingWindow(nums2) = 2`.
