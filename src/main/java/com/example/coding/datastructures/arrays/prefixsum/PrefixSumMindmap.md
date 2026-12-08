# Prefix Sum Mindmap

**Mental Model:** **Odometer / Streak Problems** — track the running total from the start; any contiguous slice is just `current reading - earlier reading`.

```mermaid
flowchart LR
    Root["Prefix Sum<br/>(Odometer / Streak)"] --> Q["Range Queries<br/>(Measure a Fixed Streak)"]
    Root --> H["With HashMap<br/>(Streak with a Condition)"]
    Root --> K["Kadane's Algorithm<br/>(Best Streak)"]

    Q --> Q1["Range Sum & 2D Sum<br/>Subtract earlier reading"]
    Q --> Q2["Range XOR<br/>XOR cancels earlier prefix"]
    Q --> Q3["Equilibrium Index<br/>Left streak == Right streak"]

    H --> H1["Count Sum == K<br/>Count prior (sum - K)"]
    H --> H2["Divisible by K<br/>Match prior (sum % K)"]
    H --> H3["Max Length Sum == K<br/>Store earliest index (longest streak)"]
    H --> H4["Reduce X to Zero<br/>Flip to longest middle streak (total - X)"]

    K --> K1["Best Streak Ending Here<br/>Extend or start fresh"]
    K --> K2["Drop Dead Weight<br/>Reset if prior streak < 0"]
```

## Quick Cheat Sheet

- **Prefix Sum (Odometer):** Precompute running totals so any range is `O(1)` subtraction.
- **Range Queries (Fixed Streak):**
  - *Range Sum / 2D Sum:* Subtract earlier odometer reading(s).
  - *Range XOR:* XOR with earlier prefix to cancel it out.
  - *Equilibrium Index:* Find where left streak equals right streak.
- **Prefix Sum + HashMap (Streak with a Condition):**
  - *Count Subarrays Sum == K:* Store frequencies of readings; look up `current - K`.
  - *Divisible by K:* Store frequencies of remainders `current % K`.
  - *Max Length (Longest Streak):* Store only the **earliest** index for each reading.
  - *Reduce X to Zero:* Reframe as longest middle streak with sum `total - X`.
- **Kadane's Algorithm (Best Streak):**
  - At each step, either extend the previous streak or start fresh; drop the prior streak whenever it turns negative.
