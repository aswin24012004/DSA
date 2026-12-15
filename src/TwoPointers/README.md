from pathlib import Path

content = r"""# Two Pointers & Sliding Window — Java Practice Roadmap

A structured **Zero-to-Pro** roadmap for mastering Two Pointers and Sliding Window in Java.

The goal is to understand the patterns, recognize when to apply them, move from brute force to optimized solutions, and solve interview-level problems independently.

---

## How to Use This Roadmap

For every problem:

1. Understand the input, output, and constraints.
2. Explain a brute-force approach before optimizing.
3. Identify the pattern and explain why it applies.
4. Write the Java solution without looking at an editorial.
5. Dry-run the code with a small example.
6. Test edge cases.
7. Record time and space complexity.
8. Revisit problems you could not solve after a few days.

**Suggested rule:** Move to the next level when you can solve most problems in the current level and explain your pointer/window movements clearly.

### Difficulty Legend

- 🟢 Easy — learn the basic pattern.
- 🟡 Medium — combine conditions or data structures.
- 🔴 Hard — advanced pattern recognition and optimization.
- 🛠️ Custom — implement the pattern yourself; not necessarily a LeetCode problem.

### Progress Tracker

- [ ] Level 0 — Prerequisites
- [ ] Level 1 — Two Pointers Fundamentals
- [ ] Level 2 — Two Pointers Intermediate
- [ ] Level 3 — Fixed-Size Sliding Window
- [ ] Level 4 — Variable-Size Sliding Window
- [ ] Level 5 — Frequency / Hashing Windows
- [ ] Level 6 — Advanced Two Pointers & Sliding Window
- [ ] Level 7 — Interview Practice & Mastery

---

# Level 0 — Prerequisites

**Objective:** Become comfortable with arrays, strings, indexes, loops, and complexity analysis before learning pointer patterns.

## Topic 0.1 — Array Fundamentals

- [ ] 🟢 Find the maximum element in an array.
- [ ] 🟢 Find the minimum element in an array.
- [ ] 🟢 Calculate the sum and average of array elements.
- [ ] 🟢 Find the second-largest element.
- [ ] 🟢 Reverse an array using a temporary array.
- [ ] 🟢 Reverse an array in place.
- [ ] 🟢 Count the occurrences of a target value.
- [ ] 🟢 Check whether an array is sorted.
- [ ] 🛠️ Shift all elements one position to the left.
- [ ] 🛠️ Rotate an array by `k` positions.

## Topic 0.2 — String Fundamentals

- [ ] 🟢 Reverse a string.
- [ ] 🟢 Count vowels and consonants.
- [ ] 🟢 Count the frequency of each character.
- [ ] 🟢 Check whether a string is a palindrome.
- [ ] 🟢 Find the first non-repeating character.
- [ ] 🛠️ Remove spaces from a string.
- [ ] 🛠️ Check whether two strings are equal without using `equals()`.

## Topic 0.3 — Loops, Indexes & Complexity

- [ ] 🛠️ Trace nested loops and count iterations.
- [ ] 🛠️ Explain the difference between `i++` and `++i`.
- [ ] 🛠️ Trace `left`, `right`, `start`, and `end` index changes.
- [ ] 🛠️ Identify O(1), O(n), O(n log n), and O(n²) examples.
- [ ] 🛠️ Compare a nested-loop solution with a single-loop solution.

**Level 0 checkpoint:** You should be able to access any array element safely, write loops without off-by-one errors, and explain basic Big-O complexity.

---

# Level 1 — Two Pointers Fundamentals

**Objective:** Learn how two indexes can process an array or string without repeatedly scanning the same elements.

## Topic 1.1 — Opposite-Direction Pointers

**Pattern:** Start one pointer at the beginning and another at the end. Move them toward each other.

Typical structure:

```java
int left = 0;
int right = arr.length - 1;

while (left < right) {
    // Process arr[left] and arr[right]

    left++;
    right--;
}
```

Practice:

- [ ] 🟢 [344. Reverse String](https://leetcode.com/problems/reverse-string/)
- [ ] 🟢 [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/)
- [ ] 🟢 [167. Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)
- [ ] 🟢 [977. Squares of a Sorted Array](https://leetcode.com/problems/squares-of-a-sorted-array/)
- [ ] 🛠️ Check whether an integer array is a palindrome.
- [ ] 🛠️ Find a pair in a sorted array whose sum equals a target.
- [ ] 🛠️ Find a pair in a sorted array whose difference equals a target.

## Topic 1.2 — Same-Direction Pointers

**Pattern:** Both pointers move from left to right, but they serve different purposes. One often scans; the other tracks the position where a valid element should be placed.

Practice:

- [ ] 🟢 [26. Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)
- [ ] 🟢 [27. Remove Element](https://leetcode.com/problems/remove-element/)
- [ ] 🟢 [283. Move Zeroes](https://leetcode.com/problems/move-zeroes/)
- [ ] 🟢 [88. Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/)
- [ ] 🛠️ Move all negative numbers to the beginning.
- [ ] 🛠️ Remove all occurrences of a target in place.
- [ ] 🛠️ Keep only unique elements in a sorted array.

## Topic 1.3 — Pointer Conditions & Boundary Control

- [ ] 🛠️ Implement a loop using `left < right`.
- [ ] 🛠️ Implement a loop using `left <= right` and explain the difference.
- [ ] 🛠️ Find the middle index of an array.
- [ ] 🛠️ Handle empty arrays, one-element arrays, and duplicate values.
- [ ] 🛠️ Explain why a sorted array makes the Two Sum II pointer movement valid.

**Level 1 checkpoint:** Solve Reverse String, Valid Palindrome, Two Sum II, Move Zeroes, and Remove Duplicates without viewing solutions.

---

# Level 2 — Two Pointers Intermediate

**Objective:** Learn fast/slow pointers, partitioning, and problems involving three or more values.

## Topic 2.1 — Fast & Slow Pointers

**Pattern:** Two pointers move in the same direction at different speeds, or one pointer advances only when a condition is met.

Practice:

- [ ] 🟢 [876. Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/)
- [ ] 🟢 [141. Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/)
- [ ] 🟡 [142. Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/)
- [ ] 🟢 [19. Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/)
- [ ] 🛠️ Find the middle of an array using slow and fast indexes.
- [ ] 🛠️ Detect a cycle in a linked list and explain why the pointers meet.

## Topic 2.2 — Partitioning & Rearrangement

Practice:

- [ ] 🟢 [905. Sort Array By Parity](https://leetcode.com/problems/sort-array-by-parity/)
- [ ] 🟡 [75. Sort Colors](https://leetcode.com/problems/sort-colors/)
- [ ] 🟡 [2161. Partition Array According to Given Pivot](https://leetcode.com/problems/partition-array-according-to-given-pivot/)
- [ ] 🛠️ Put even numbers before odd numbers.
- [ ] 🛠️ Partition an array into values smaller than, equal to, and greater than a pivot.
- [ ] 🛠️ Separate positive and negative numbers while preserving order (try both extra-space and in-place approaches).

## Topic 2.3 — Two Pointers with Greedy Decisions

Practice:

- [ ] 🟡 [11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/)
- [ ] 🟡 [42. Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/)
- [ ] 🟡 [881. Boats to Save People](https://leetcode.com/problems/boats-to-save-people/)
- [ ] 🟡 [1498. Number of Subsequences That Satisfy the Given Sum Condition](https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/)

## Topic 2.4 — Three Pointers / N-Sum Patterns

**Pattern:** Sort the array, fix one value, and use two pointers to search the remaining range.

Practice:

- [ ] 🟡 [15. 3Sum](https://leetcode.com/problems/3sum/)
- [ ] 🟡 [16. 3Sum Closest](https://leetcode.com/problems/3sum-closest/)
- [ ] 🟡 [18. 4Sum](https://leetcode.com/problems/4sum/)
- [ ] 🟡 [259. 3Sum Smaller](https://leetcode.com/problems/3sum-smaller/)
- [ ] 🛠️ Find all unique triplets with a given sum.
- [ ] 🛠️ Explain how sorting helps skip duplicate triplets.

**Level 2 checkpoint:** Be able to explain why a pointer moves in Container With Most Water and 3Sum, not just reproduce the code.

---

# Level 3 — Fixed-Size Sliding Window

**Objective:** Maintain a contiguous range of exactly `k` elements and update it efficiently.

## Topic 3.1 — Fixed Window Sum

**Pattern:**

```java
// Build the first window
for (int i = 0; i < k; i++) {
    windowSum += arr[i];
}

// Slide the window
for (int right = k; right < arr.length; right++) {
    windowSum += arr[right] - arr[right - k];
}
```

Practice:

- [ ] 🛠️ Calculate the sum of every subarray of size `k`.
- [ ] 🛠️ Find the maximum sum of `k` consecutive elements.
- [ ] 🛠️ Find the minimum sum of `k` consecutive elements.
- [ ] 🛠️ Find the average of every subarray of size `k`.
- [ ] 🛠️ Count windows whose sum is greater than a given target.
- [ ] 🛠️ Find the first window with a given sum (for positive values).

## Topic 3.2 — Fixed Window on LeetCode

- [ ] 🟢 [643. Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/)
- [ ] 🟡 [1456. Maximum Number of Vowels in a Substring of Given Length](https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/)
- [ ] 🟡 [1343. Number of Sub-arrays of Size K and Average Greater than or Equal to Threshold](https://leetcode.com/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/)
- [ ] 🟡 [2379. Minimum Recolors to Get K Consecutive Black Blocks](https://leetcode.com/problems/minimum-recolors-to-get-k-consecutive-black-blocks/)
- [ ] 🟡 [1052. Grumpy Bookstore Owner](https://leetcode.com/problems/grumpy-bookstore-owner/)
- [ ] 🟡 [2461. Maximum Sum of Distinct Subarrays With Length K](https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/)

## Topic 3.3 — Fixed Window with Counts

- [ ] 🛠️ Find the number of vowels in every substring of length `k`.
- [ ] 🛠️ Find the number of distinct elements in every window of size `k`.
- [ ] 🛠️ Find the maximum frequency of a character in each window.
- [ ] 🛠️ Find whether each window contains all unique elements.

**Level 3 checkpoint:** Convert an O(n × k) repeated-sum solution into O(n) using a running window.

---

# Level 4 — Variable-Size Sliding Window

**Objective:** Expand and shrink a contiguous window to find the longest or shortest range satisfying a condition.

## Topic 4.1 — Expand and Shrink

**Pattern for positive numbers / monotonic constraints:**

```java
int left = 0;

for (int right = 0; right < arr.length; right++) {
    // Expand: include arr[right]

    while (/* window is invalid or condition is met */) {
        // Update answer when appropriate

        // Shrink: remove arr[left]
        left++;
    }
}
```

Practice:

- [ ] 🟡 [209. Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/)
- [ ] 🟡 [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/)
- [ ] 🟡 [1004. Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/)
- [ ] 🟡 [1493. Longest Subarray of 1's After Deleting One Element](https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/)
- [ ] 🟡 [904. Fruit Into Baskets](https://leetcode.com/problems/fruit-into-baskets/)
- [ ] 🛠️ Find the longest subarray with sum at most `k` (positive numbers).
- [ ] 🛠️ Find the shortest subarray with sum at least `k` (positive numbers).
- [ ] 🛠️ Find the longest range containing at most two distinct values.

## Topic 4.2 — Longest Valid Window

Practice:

- [ ] 🟡 [2024. Maximize the Confusion of an Exam](https://leetcode.com/problems/maximize-the-confusion-of-an-exam/)
- [ ] 🟡 [1208. Get Equal Substrings Within Budget](https://leetcode.com/problems/get-equal-substrings-within-budget/)
- [ ] 🟡 [1438. Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit](https://leetcode.com/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/)
- [ ] 🟡 [1658. Minimum Operations to Reduce X to Zero](https://leetcode.com/problems/minimum-operations-to-reduce-x-to-zero/)

## Topic 4.3 — Important Constraint Awareness

- [ ] 🛠️ Explain why the basic sum-based variable window works for positive numbers.
- [ ] 🛠️ Give an example showing why negative numbers can break that approach.
- [ ] 🛠️ Decide whether the window condition is monotonic.
- [ ] 🛠️ Identify whether to update the answer before or after shrinking.

**Level 4 checkpoint:** For each problem, clearly state what makes the current window valid and exactly when to shrink it.

---

# Level 5 — Sliding Window with HashMap, HashSet & Frequency Arrays

**Objective:** Track character or element frequencies inside a moving window.

## Topic 5.1 — HashSet / Uniqueness

Practice:

- [ ] 🟡 [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/)
- [ ] 🟡 [2461. Maximum Sum of Distinct Subarrays With Length K](https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/)
- [ ] 🛠️ Find the longest substring with all unique characters.
- [ ] 🛠️ Find the longest subarray with no duplicate values.

## Topic 5.2 — HashMap / At Most K Distinct

Practice:

- [ ] 🟡 [904. Fruit Into Baskets](https://leetcode.com/problems/fruit-into-baskets/)
- [ ] 🟡 [340. Longest Substring with At Most K Distinct Characters](https://leetcode.com/problems/longest-substring-with-at-most-k-distinct-characters/)
- [ ] 🟡 [992. Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/)
- [ ] 🛠️ Find the longest substring containing at most `k` distinct characters.
- [ ] 🛠️ Count subarrays containing at most `k` distinct integers.
- [ ] 🛠️ Derive exactly `k` distinct = at most `k` minus at most `k - 1`.

## Topic 5.3 — Character Frequency Matching

Practice:

- [ ] 🟡 [567. Permutation in String](https://leetcode.com/problems/permutation-in-string/)
- [ ] 🟡 [438. Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/)
- [ ] 🔴 [76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/)
- [ ] 🟡 [187. Repeated DNA Sequences](https://leetcode.com/problems/repeated-dna-sequences/)
- [ ] 🛠️ Check whether two strings are anagrams using frequency arrays.
- [ ] 🛠️ Find all fixed-length substrings that match a target character frequency.
- [ ] 🛠️ Find the smallest substring containing all required characters.

## Topic 5.4 — Frequency Array Optimization

- [ ] 🛠️ Implement character counts using `int[26]`.
- [ ] 🛠️ Compare two frequency arrays.
- [ ] 🛠️ Maintain a count of how many character frequencies currently match.
- [ ] 🛠️ Compare a HashMap solution with a fixed-size frequency-array solution.

**Level 5 checkpoint:** Be comfortable updating a frequency map when an element enters or leaves the window.

---

# Level 6 — Advanced Two Pointers & Sliding Window

**Objective:** Handle monotonic data structures, multiple constraints, and more complex optimization problems.

## Topic 6.1 — Monotonic Deque / Sliding Window Maximum

A deque can maintain useful maximum or minimum candidates while the window moves.

Practice:

- [ ] 🔴 [239. Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/)
- [ ] 🔴 [1438. Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit](https://leetcode.com/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/)
- [ ] 🛠️ Find the minimum value in every window of size `k`.
- [ ] 🛠️ Find both minimum and maximum in every window of size `k`.
- [ ] 🛠️ Explain why indexes, rather than only values, are stored in the deque.

## Topic 6.2 — Advanced Window Counting

Practice:

- [ ] 🟡 [930. Binary Subarrays With Sum](https://leetcode.com/problems/binary-subarrays-with-sum/)
- [ ] 🟡 [1248. Count Number of Nice Subarrays](https://leetcode.com/problems/count-number-of-nice-subarrays/)
- [ ] 🟡 [1358. Number of Substrings Containing All Three Characters](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/)
- [ ] 🟡 [1695. Maximum Erasure Value](https://leetcode.com/problems/maximum-erasure-value/)
- [ ] 🟡 [1918. Kth Smallest Subarray Sum](https://leetcode.com/problems/kth-smallest-subarray-sum/) — advanced study.
- [ ] 🛠️ Count subarrays with exactly `k` qualifying elements.
- [ ] 🛠️ Count substrings that contain every required character.

## Topic 6.3 — Advanced Two Pointers

Practice:

- [ ] 🟡 [923. 3Sum With Multiplicity](https://leetcode.com/problems/3sum-with-multiplicity/)
- [ ] 🟡 [986. Interval List Intersections](https://leetcode.com/problems/interval-list-intersections/)
- [ ] 🟡 [1574. Shortest Subarray to be Removed to Make Array Sorted](https://leetcode.com/problems/shortest-subarray-to-be-removed-to-make-array-sorted/)
- [ ] 🟡 [845. Longest Mountain in Array](https://leetcode.com/problems/longest-mountain-in-array/)
- [ ] 🛠️ Merge two sorted arrays using two pointers.
- [ ] 🛠️ Find the intersection of two sorted arrays.
- [ ] 🛠️ Find the union of two sorted arrays without duplicates.

## Topic 6.4 — Mixed / Hard Problems

- [ ] 🔴 [30. Substring with Concatenation of All Words](https://leetcode.com/problems/substring-with-concatenation-of-all-words/)
- [ ] 🔴 [395. Longest Substring with At Least K Repeating Characters](https://leetcode.com/problems/longest-substring-with-at-least-k-repeating-characters/)
- [ ] 🔴 [992. Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/)
- [ ] 🔴 [76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/)
- [ ] 🔴 [42. Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/)
- [ ] 🔴 [239. Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/)

**Level 6 checkpoint:** You should be able to select between a HashMap, HashSet, frequency array, and deque based on what the window needs to maintain.

---

# Level 7 — Interview Practice & Mastery

**Objective:** Recognize the correct pattern without being told which technique to use.

## Topic 7.1 — Pattern Recognition Drills

For each prompt, write down the likely pattern and explain why before coding.

- [ ] A sorted array contains two values that add to a target.
- [ ] A string must be checked from both ends.
- [ ] A fixed number of consecutive elements must be examined.
- [ ] The longest substring must satisfy a uniqueness condition.
- [ ] The smallest valid contiguous subarray is required.
- [ ] The maximum value in every moving range is required.
- [ ] Three numbers must add to a target.
- [ ] A window must contain a required set of characters.
- [ ] Two sorted lists must be merged.
- [ ] A linked list may contain a cycle.

## Topic 7.2 — Timed Practice Sets

**Set A — Beginner (30–45 minutes)**

- [ ] Reverse String
- [ ] Valid Palindrome
- [ ] Move Zeroes
- [ ] Maximum Average Subarray I

**Set B — Intermediate (60–90 minutes)**

- [ ] Two Sum II
- [ ] Container With Most Water
- [ ] Longest Substring Without Repeating Characters
- [ ] Minimum Size Subarray Sum
- [ ] Permutation in String

**Set C — Advanced (90–120 minutes)**

- [ ] 3Sum
- [ ] Fruit Into Baskets
- [ ] Sliding Window Maximum
- [ ] Subarrays with K Different Integers
- [ ] Minimum Window Substring

## Topic 7.3 — Interview Explanation Checklist

For every solution, make sure you can answer:

- [ ] Why is brute force too slow?
- [ ] Why does this pattern apply?
- [ ] What does each pointer represent?
- [ ] When does each pointer move?
- [ ] What invariant is maintained?
- [ ] Why will the algorithm not skip a valid answer?
- [ ] What is the time complexity?
- [ ] What is the auxiliary space complexity?
- [ ] What happens for empty input, one element, duplicates, or no valid answer?

---

# Java Templates — Quick Revision

## 1. Opposite-Direction Two Pointers

```java
int left = 0;
int right = arr.length - 1;

while (left < right) {
    if (/* condition */) {
        left++;
    } else {
        right--;
    }
}
```

## 2. Same-Direction Two Pointers

```java
int slow = 0;

for (int fast = 0; fast < arr.length; fast++) {
    if (/* keep arr[fast] */) {
        arr[slow] = arr[fast];
        slow++;
    }
}
```

## 3. Fixed-Size Sliding Window

```java
int windowSum = 0;

for (int i = 0; i < k; i++) {
    windowSum += arr[i];
}

int answer = windowSum;

for (int right = k; right < arr.length; right++) {
    windowSum += arr[right] - arr[right - k];
    answer = Math.max(answer, windowSum);
}
```

## 4. Variable-Size Sliding Window

```java
int left = 0;
int answer = 0;

for (int right = 0; right < arr.length; right++) {
    // Add arr[right] to the window.

    while (/* window must shrink */) {
        // Update answer at the correct point.
        // Remove arr[left] from the window.
        left++;
    }

    // For longest-valid-window problems, update the answer
    // at the appropriate point after restoring validity.
}
```

> **Warning:** These are templates, not universal copy-paste solutions. The condition and answer-update position depend on the problem. In particular, a sum-based shrinking window generally needs non-negative or positive values for its usual monotonic reasoning.

---

# Common Mistakes to Avoid

- [ ] Moving the wrong pointer in a sorted-array problem.
- [ ] Using `left <= right` when the algorithm should stop at `left == right`.
- [ ] Forgetting to remove the outgoing element from a sliding window.
- [ ] Shrinking a window before recording a valid answer.
- [ ] Updating a longest-window answer while the window is invalid.
- [ ] Assuming a variable sum window works with negative numbers.
- [ ] Forgetting duplicate handling in 3Sum and 4Sum.
- [ ] Using `int` when a subarray sum may require `long`.
- [ ] Accessing `arr[right]` before checking the boundary.
- [ ] Claiming O(1) space when a HashMap or deque uses O(k) space.

---

# Recommended Study Schedule

A suggested 6-week schedule. Adjust the pace based on how independently you solve the problems.

| Week | Focus | Target |
|---|---|---|
| 1 | Prerequisites + Two Pointers basics | Levels 0–1 |
| 2 | Fast/slow + partitioning + N-Sum | Level 2 |
| 3 | Fixed-size Sliding Window | Level 3 |
| 4 | Variable-size Sliding Window | Level 4 |
| 5 | HashMap / HashSet / frequency windows | Level 5 |
| 6 | Deque + advanced problems + interviews | Levels 6–7 |

## Personal Progress Log

Use this section to record your learning after each study session.

| Date | Level / Topic | Problems Solved | Problems to Revisit | Confidence (1–5) |
|---|---|---:|---:|---:|
| | | | | |
| | | | | |
| | | | | |
| | | | | |

---

# Completion Criteria — Zero to Pro

You can consider this roadmap complete when you can:

- [ ] Recognize opposite-direction, same-direction, and fast/slow pointer patterns.
- [ ] Solve fixed-size window problems in O(n).
- [ ] Build and shrink variable-size windows correctly.
- [ ] Use HashMap / HashSet / frequency arrays inside a window.
- [ ] Implement a monotonic deque for window maximum/minimum.
- [ ] Explain the correctness of pointer movements.
- [ ] Analyze time and auxiliary space complexity accurately.
- [ ] Solve unseen Easy and Medium problems independently.
- [ ] Approach Hard problems by identifying and combining known patterns.

**Final rule:** Understanding 30 problems deeply is more valuable than copying 100 solutions. Write your own Java code, dry-run it, and explain the reasoning.
"""

path = Path("/mnt/data/Two_Pointers_Sliding_Window_Java_Roadmap_README.md")
path.write_text(content, encoding="utf-8")
print(f"Created: {path}")
print(f"Size: {path.stat().st_size:,} bytes")
