# Day 5: Intersection of Two Linked Lists

Problem reference: [Leetcode 160. Intersection of Two Linked Lists](https://leetcode.com/problems/intersection-of-two-linked-lists/)

---

## Problem Statement

You are given the heads of two singly linked-lists `headA` and `headB`.<br>
Return the **node at which the two lists intersect**. If the two linked lists have no intersection at all, return `null`.

#### Note

- Linked lists must **retain their structure** after the function returns.
- Intersection means nodes share the **same memory reference** (not just the same value).
- The test cases are guaranteed to have **no cycles**.

#### Example 1

Input: intersectVal = 8,
listA = ,
listB = ,
skipA = 2, skipB = 3

Output: Intersected at '8'
Representation:

listA: 4 -> 1

8 -> 4 -> 5
/
listB: 5 -> 6 -> 1

text

#### Example 2

Input: intersectVal = 2, listA = , listB = , skipA = 3, skipB = 1
Output: Intersected at '2'

text

#### Example 3

Input: intersectVal = 0, listA = , listB = , skipA = 3, skipB = 2
Output: No intersection

text

---

## Constraints

- `1 <= m, n <= 3 * 10^4`
- `1 <= Node.val <= 10^5`
- `0 <= skipA < m`
- `0 <= skipB < n`
- `intersectVal` is `0` if no intersection, otherwise: `listA[skipA] == listB[skipB] == intersectVal`

---

## Solution

### **Optimal Approach (O(m + n) time, O(1) space):**

- Use two pointers, each starting at the head of each list.
- Move both pointers forward one node at a time.
- When either pointer hits the end of its list, reset it to the head of the other list.
- Eventually, both pointers will either meet at the intersection node, or null (if no intersection).

**Benefits:**  
This works because by switching head, both pointers traverse the **same number of nodes** (m+n).

---

### Implementation (Java)

**File: `day5/Solution.java`**
/**

Definition for singly-linked list.

public class ListNode {

text
int val;
text
ListNode next;
text
ListNode(int x) {
text
    val = x;
text
    next = null;
text
}
}
*/
public class Solution {
public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
ListNode t1 = headA;
ListNode t2 = headB;
if (t1 == null || t2 == null) return null;
while (t1 != t2) {
t1 = (t1 == null) ? headB : t1.next;
t2 = (t2 == null) ? headA : t2.next;
}
return t1;
}
}

text

---

## Dry Run & Representation

### **Test Case 1: Intersection**

listA =
listB =
Starting pointers:
A: 4 B: 5

1

intersection at 8 --> 4 --> 5
/
6--1

text

**Step-by-step:**
- Both pointers move, eventually switch to opposite lists when they hit null.
- Nodes are checked by reference, not by value.
- Both finally arrive at node `8` by reference.

### **Test Case 2: No Intersection**

listA =
listB =
A: 2 -> 6 -> 4
B: 1 -> 5

Pointers reach end and switch lists, but never match by reference, so return null.

text

### **Test Case 3: Early Intersection**

listA: , skipA = 3
listB: , skipB = 1
Intersection at value 2 (reference node).

text

---

## Explanation

- Both pointers travel m + n steps.  
- If lists intersect, they'll meet at the intersection node after at most m+n moves.
- If lists do not intersect, both pointers will be null after m+n steps.

---

## Multiple Test Cases

**Add test cases in `day5/testcases.md`:**

---- TEST CASE 1 ----
listA =
listB =
Expected Output: 8

---- TEST CASE 2 ----
listA =
listB =
Expected Output: null

---- TEST CASE 3 ----
listA =
listB =
Expected Output: 2

text

## Easy Representation Trick

- Draw lists as parallel tracks.  
- When lists share a node (by address), merge the tracks.

---

## Time & Space Complexity

- **Time:** O(m + n)
- **Space:** O(1)
- No extra data structures used, only pointer manipulation.

---

## References

- [Leetcode Problem Statement](https://leetcode.com/problems/intersection-of-two-linked-lists/)
- Dry run images & explanation adapted for clarity.

---
<!---LeetCode Topics Start-->
# LeetCode Topics
## Linked List
|  |
| ------- |
| [0002-add-two-numbers](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0002-add-two-numbers) |
| [0023-merge-k-sorted-lists](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0023-merge-k-sorted-lists) |
| [0061-rotate-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0061-rotate-list) |
| [0082-remove-duplicates-from-sorted-list-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0082-remove-duplicates-from-sorted-list-ii) |
| [0114-flatten-binary-tree-to-linked-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0114-flatten-binary-tree-to-linked-list) |
| [0141-linked-list-cycle](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0141-linked-list-cycle) |
| [0142-linked-list-cycle-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0142-linked-list-cycle-ii) |
| [0143-reorder-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0143-reorder-list) |
| [0146-lru-cache](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0146-lru-cache) |
| [0148-sort-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0148-sort-list) |
| [0206-reverse-linked-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0206-reverse-linked-list) |
| [0237-delete-node-in-a-linked-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0237-delete-node-in-a-linked-list) |
| [0876-middle-of-the-linked-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0876-middle-of-the-linked-list) |
| [3507-minimum-pair-removal-to-sort-array-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3507-minimum-pair-removal-to-sort-array-i) |
## Recursion
|  |
| ------- |
| [0002-add-two-numbers](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0002-add-two-numbers) |
| [0050-powx-n](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0050-powx-n) |
| [0143-reorder-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0143-reorder-list) |
| [0206-reverse-linked-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0206-reverse-linked-list) |
| [1545-find-kth-bit-in-nth-binary-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1545-find-kth-bit-in-nth-binary-string) |
| [1922-count-good-numbers](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1922-count-good-numbers) |
## Array
|  |
| ------- |
| [0001-two-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0001-two-sum) |
| [0011-container-with-most-water](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0011-container-with-most-water) |
| [0014-longest-common-prefix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0014-longest-common-prefix) |
| [0015-3sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0015-3sum) |
| [0018-4sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0018-4sum) |
| [0026-remove-duplicates-from-sorted-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0026-remove-duplicates-from-sorted-array) |
| [0033-search-in-rotated-sorted-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0033-search-in-rotated-sorted-array) |
| [0036-valid-sudoku](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0036-valid-sudoku) |
| [0041-first-missing-positive](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0041-first-missing-positive) |
| [0045-jump-game-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0045-jump-game-ii) |
| [0046-permutations](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0046-permutations) |
| [0049-group-anagrams](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0049-group-anagrams) |
| [0053-maximum-subarray](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0053-maximum-subarray) |
| [0055-jump-game](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0055-jump-game) |
| [0056-merge-intervals](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0056-merge-intervals) |
| [0057-insert-interval](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0057-insert-interval) |
| [0064-minimum-path-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0064-minimum-path-sum) |
| [0066-plus-one](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0066-plus-one) |
| [0074-search-a-2d-matrix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0074-search-a-2d-matrix) |
| [0075-sort-colors](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0075-sort-colors) |
| [0078-subsets](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0078-subsets) |
| [0079-word-search](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0079-word-search) |
| [0081-search-in-rotated-sorted-array-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0081-search-in-rotated-sorted-array-ii) |
| [0084-largest-rectangle-in-histogram](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0084-largest-rectangle-in-histogram) |
| [0085-maximal-rectangle](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0085-maximal-rectangle) |
| [0090-subsets-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0090-subsets-ii) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0106-construct-binary-tree-from-inorder-and-postorder-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0106-construct-binary-tree-from-inorder-and-postorder-traversal) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0120-triangle](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0120-triangle) |
| [0128-longest-consecutive-sequence](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0128-longest-consecutive-sequence) |
| [0134-gas-station](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0134-gas-station) |
| [0135-candy](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0135-candy) |
| [0137-single-number-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0137-single-number-ii) |
| [0139-word-break](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0139-word-break) |
| [0152-maximum-product-subarray](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0152-maximum-product-subarray) |
| [0162-find-peak-element](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0162-find-peak-element) |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0167-two-sum-ii-input-array-is-sorted) |
| [0179-largest-number](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0179-largest-number) |
| [0198-house-robber](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0198-house-robber) |
| [0200-number-of-islands](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0200-number-of-islands) |
| [0204-count-primes](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0204-count-primes) |
| [0209-minimum-size-subarray-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0209-minimum-size-subarray-sum) |
| [0213-house-robber-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0213-house-robber-ii) |
| [0216-combination-sum-iii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0216-combination-sum-iii) |
| [0229-majority-element-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0229-majority-element-ii) |
| [0238-product-of-array-except-self](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0238-product-of-array-except-self) |
| [0239-sliding-window-maximum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0239-sliding-window-maximum) |
| [0240-search-a-2d-matrix-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0240-search-a-2d-matrix-ii) |
| [0260-single-number-iii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0260-single-number-iii) |
| [0283-move-zeroes](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0283-move-zeroes) |
| [0287-find-the-duplicate-number](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0287-find-the-duplicate-number) |
| [0300-longest-increasing-subsequence](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0300-longest-increasing-subsequence) |
| [0309-best-time-to-buy-and-sell-stock-with-cooldown](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0309-best-time-to-buy-and-sell-stock-with-cooldown) |
| [0315-count-of-smaller-numbers-after-self](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0315-count-of-smaller-numbers-after-self) |
| [0322-coin-change](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0322-coin-change) |
| [0334-increasing-triplet-subsequence](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0334-increasing-triplet-subsequence) |
| [0347-top-k-frequent-elements](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0347-top-k-frequent-elements) |
| [0373-find-k-pairs-with-smallest-sums](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0373-find-k-pairs-with-smallest-sums) |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0378-kth-smallest-element-in-a-sorted-matrix) |
| [0410-split-array-largest-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0410-split-array-largest-sum) |
| [0416-partition-equal-subset-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0416-partition-equal-subset-sum) |
| [0421-maximum-xor-of-two-numbers-in-an-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0421-maximum-xor-of-two-numbers-in-an-array) |
| [0435-non-overlapping-intervals](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0435-non-overlapping-intervals) |
| [0493-reverse-pairs](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0493-reverse-pairs) |
| [0494-target-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0494-target-sum) |
| [0560-subarray-sum-equals-k](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0560-subarray-sum-equals-k) |
| [0621-task-scheduler](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0621-task-scheduler) |
| [0643-maximum-average-subarray-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0643-maximum-average-subarray-i) |
| [0646-maximum-length-of-pair-chain](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0646-maximum-length-of-pair-chain) |
| [0704-binary-search](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0704-binary-search) |
| [0733-flood-fill](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0733-flood-fill) |
| [0739-daily-temperatures](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0739-daily-temperatures) |
| [0744-find-smallest-letter-greater-than-target](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0744-find-smallest-letter-greater-than-target) |
| [0875-koko-eating-bananas](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0875-koko-eating-bananas) |
| [0877-stone-game](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0877-stone-game) |
| [0930-binary-subarrays-with-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0930-binary-subarrays-with-sum) |
| [0961-n-repeated-element-in-size-2n-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0961-n-repeated-element-in-size-2n-array) |
| [0994-rotting-oranges](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0994-rotting-oranges) |
| [1004-max-consecutive-ones-iii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1004-max-consecutive-ones-iii) |
| [1011-capacity-to-ship-packages-within-d-days](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1011-capacity-to-ship-packages-within-d-days) |
| [1046-last-stone-weight](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1046-last-stone-weight) |
| [1200-minimum-absolute-difference](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1200-minimum-absolute-difference) |
| [1266-minimum-time-visiting-all-points](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1266-minimum-time-visiting-all-points) |
| [1268-search-suggestions-system](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1268-search-suggestions-system) |
| [1283-find-the-smallest-divisor-given-a-threshold](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1283-find-the-smallest-divisor-given-a-threshold) |
| [1288-remove-covered-intervals](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1288-remove-covered-intervals) |
| [1331-rank-transform-of-an-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1331-rank-transform-of-an-array) |
| [1343-number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1343-number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold) |
| [1356-sort-integers-by-the-number-of-1-bits](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1356-sort-integers-by-the-number-of-1-bits) |
| [1458-max-dot-product-of-two-subsequences](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1458-max-dot-product-of-two-subsequences) |
| [1481-least-number-of-unique-integers-after-k-removals](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1481-least-number-of-unique-integers-after-k-removals) |
| [1482-minimum-number-of-days-to-make-m-bouquets](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1482-minimum-number-of-days-to-make-m-bouquets) |
| [1514-path-with-maximum-probability](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1514-path-with-maximum-probability) |
| [1539-kth-missing-positive-number](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1539-kth-missing-positive-number) |
| [1582-special-positions-in-a-binary-matrix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1582-special-positions-in-a-binary-matrix) |
| [1594-maximum-non-negative-product-in-a-matrix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1594-maximum-non-negative-product-in-a-matrix) |
| [1658-minimum-operations-to-reduce-x-to-zero](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1658-minimum-operations-to-reduce-x-to-zero) |
| [1727-largest-submatrix-with-rearrangements](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1727-largest-submatrix-with-rearrangements) |
| [1732-find-the-highest-altitude](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1732-find-the-highest-altitude) |
| [1833-maximum-ice-cream-bars](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1833-maximum-ice-cream-bars) |
| [1838-frequency-of-the-most-frequent-element](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1838-frequency-of-the-most-frequent-element) |
| [1886-determine-whether-matrix-can-be-obtained-by-rotation](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1886-determine-whether-matrix-can-be-obtained-by-rotation) |
| [1901-find-a-peak-element-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1901-find-a-peak-element-ii) |
| [1929-concatenation-of-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1929-concatenation-of-array) |
| [1979-find-greatest-common-divisor-of-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1979-find-greatest-common-divisor-of-array) |
| [1980-find-unique-binary-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1980-find-unique-binary-string) |
| [2016-maximum-difference-between-increasing-elements](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2016-maximum-difference-between-increasing-elements) |
| [2053-kth-distinct-string-in-an-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2053-kth-distinct-string-in-an-array) |
| [2099-find-subsequence-of-length-k-with-the-largest-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2099-find-subsequence-of-length-k-with-the-largest-sum) |
| [2105-watering-plants-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2105-watering-plants-ii) |
| [2149-rearrange-array-elements-by-sign](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2149-rearrange-array-elements-by-sign) |
| [2183-count-array-pairs-divisible-by-k](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2183-count-array-pairs-divisible-by-k) |
| [2527-find-xor-beauty-of-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2527-find-xor-beauty-of-array) |
| [2906-construct-product-matrix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2906-construct-product-matrix) |
| [2965-find-missing-and-repeated-values](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2965-find-missing-and-repeated-values) |
| [3010-divide-an-array-into-subarrays-with-minimum-cost-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3010-divide-an-array-into-subarrays-with-minimum-cost-i) |
| [3070-count-submatrices-with-top-left-element-and-sum-less-than-k](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3070-count-submatrices-with-top-left-element-and-sum-less-than-k) |
| [3074-apple-redistribution-into-boxes](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3074-apple-redistribution-into-boxes) |
| [3105-longest-strictly-increasing-or-strictly-decreasing-subarray](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3105-longest-strictly-increasing-or-strictly-decreasing-subarray) |
| [3212-count-submatrices-with-equal-frequency-of-x-and-y](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3212-count-submatrices-with-equal-frequency-of-x-and-y) |
| [3296-minimum-number-of-seconds-to-make-mountain-height-zero](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3296-minimum-number-of-seconds-to-make-mountain-height-zero) |
| [3300-minimum-element-after-replacement-with-digit-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3300-minimum-element-after-replacement-with-digit-sum) |
| [3315-construct-the-minimum-bitwise-array-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3315-construct-the-minimum-bitwise-array-ii) |
| [3379-transformed-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3379-transformed-array) |
| [3453-separate-squares-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3453-separate-squares-i) |
| [3471-find-the-largest-almost-missing-integer](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3471-find-the-largest-almost-missing-integer) |
| [3507-minimum-pair-removal-to-sort-array-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3507-minimum-pair-removal-to-sort-array-i) |
| [3508-implement-router](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3508-implement-router) |
| [3546-equal-sum-grid-partition-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3546-equal-sum-grid-partition-i) |
| [3637-trionic-array-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3637-trionic-array-i) |
| [3643-flip-square-submatrix-vertically](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3643-flip-square-submatrix-vertically) |
| [3689-maximum-total-subarray-value-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3689-maximum-total-subarray-value-i) |
| [3718-smallest-missing-multiple-of-k](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3718-smallest-missing-multiple-of-k) |
| [3867-sum-of-gcd-of-formed-pairs](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3867-sum-of-gcd-of-formed-pairs) |
| [3934-smallest-unique-subarray](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3934-smallest-unique-subarray) |
## Backtracking
|  |
| ------- |
| [0046-permutations](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0046-permutations) |
| [0078-subsets](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0078-subsets) |
| [0079-word-search](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0079-word-search) |
| [0090-subsets-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0090-subsets-ii) |
| [0113-path-sum-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0113-path-sum-ii) |
| [0216-combination-sum-iii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0216-combination-sum-iii) |
| [0494-target-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0494-target-sum) |
| [1980-find-unique-binary-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1980-find-unique-binary-string) |
## Hash Table
|  |
| ------- |
| [0001-two-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0001-two-sum) |
| [0003-longest-substring-without-repeating-characters](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0003-longest-substring-without-repeating-characters) |
| [0013-roman-to-integer](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0013-roman-to-integer) |
| [0036-valid-sudoku](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0036-valid-sudoku) |
| [0041-first-missing-positive](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0041-first-missing-positive) |
| [0049-group-anagrams](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0049-group-anagrams) |
| [0076-minimum-window-substring](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0076-minimum-window-substring) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0106-construct-binary-tree-from-inorder-and-postorder-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0106-construct-binary-tree-from-inorder-and-postorder-traversal) |
| [0128-longest-consecutive-sequence](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0128-longest-consecutive-sequence) |
| [0139-word-break](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0139-word-break) |
| [0141-linked-list-cycle](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0141-linked-list-cycle) |
| [0142-linked-list-cycle-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0142-linked-list-cycle-ii) |
| [0146-lru-cache](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0146-lru-cache) |
| [0202-happy-number](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0202-happy-number) |
| [0205-isomorphic-strings](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0205-isomorphic-strings) |
| [0208-implement-trie-prefix-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0208-implement-trie-prefix-tree) |
| [0229-majority-element-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0229-majority-element-ii) |
| [0347-top-k-frequent-elements](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0347-top-k-frequent-elements) |
| [0387-first-unique-character-in-a-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0387-first-unique-character-in-a-string) |
| [0421-maximum-xor-of-two-numbers-in-an-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0421-maximum-xor-of-two-numbers-in-an-array) |
| [0424-longest-repeating-character-replacement](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0424-longest-repeating-character-replacement) |
| [0560-subarray-sum-equals-k](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0560-subarray-sum-equals-k) |
| [0621-task-scheduler](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0621-task-scheduler) |
| [0865-smallest-subtree-with-all-the-deepest-nodes](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0865-smallest-subtree-with-all-the-deepest-nodes) |
| [0930-binary-subarrays-with-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0930-binary-subarrays-with-sum) |
| [0961-n-repeated-element-in-size-2n-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0961-n-repeated-element-in-size-2n-array) |
| [0987-vertical-order-traversal-of-a-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0987-vertical-order-traversal-of-a-binary-tree) |
| [1123-lowest-common-ancestor-of-deepest-leaves](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1123-lowest-common-ancestor-of-deepest-leaves) |
| [1189-maximum-number-of-balloons](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1189-maximum-number-of-balloons) |
| [1331-rank-transform-of-an-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1331-rank-transform-of-an-array) |
| [1358-number-of-substrings-containing-all-three-characters](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1358-number-of-substrings-containing-all-three-characters) |
| [1461-check-if-a-string-contains-all-binary-codes-of-size-k](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1461-check-if-a-string-contains-all-binary-codes-of-size-k) |
| [1481-least-number-of-unique-integers-after-k-removals](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1481-least-number-of-unique-integers-after-k-removals) |
| [1658-minimum-operations-to-reduce-x-to-zero](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1658-minimum-operations-to-reduce-x-to-zero) |
| [1796-second-largest-digit-in-a-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1796-second-largest-digit-in-a-string) |
| [1980-find-unique-binary-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1980-find-unique-binary-string) |
| [2053-kth-distinct-string-in-an-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2053-kth-distinct-string-in-an-array) |
| [2099-find-subsequence-of-length-k-with-the-largest-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2099-find-subsequence-of-length-k-with-the-largest-sum) |
| [2183-count-array-pairs-divisible-by-k](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2183-count-array-pairs-divisible-by-k) |
| [2514-count-anagrams](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2514-count-anagrams) |
| [2965-find-missing-and-repeated-values](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2965-find-missing-and-repeated-values) |
| [3120-count-the-number-of-special-characters-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3120-count-the-number-of-special-characters-i) |
| [3471-find-the-largest-almost-missing-integer](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3471-find-the-largest-almost-missing-integer) |
| [3507-minimum-pair-removal-to-sort-array-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3507-minimum-pair-removal-to-sort-array-i) |
| [3508-implement-router](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3508-implement-router) |
| [3713-longest-balanced-substring-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3713-longest-balanced-substring-i) |
| [3718-smallest-missing-multiple-of-k](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3718-smallest-missing-multiple-of-k) |
| [3934-smallest-unique-subarray](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3934-smallest-unique-subarray) |
## Sorting
|  |
| ------- |
| [0015-3sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0015-3sum) |
| [0018-4sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0018-4sum) |
| [0049-group-anagrams](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0049-group-anagrams) |
| [0056-merge-intervals](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0056-merge-intervals) |
| [0075-sort-colors](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0075-sort-colors) |
| [0148-sort-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0148-sort-list) |
| [0179-largest-number](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0179-largest-number) |
| [0229-majority-element-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0229-majority-element-ii) |
| [0295-find-median-from-data-stream](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0295-find-median-from-data-stream) |
| [0347-top-k-frequent-elements](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0347-top-k-frequent-elements) |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0378-kth-smallest-element-in-a-sorted-matrix) |
| [0435-non-overlapping-intervals](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0435-non-overlapping-intervals) |
| [0621-task-scheduler](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0621-task-scheduler) |
| [0646-maximum-length-of-pair-chain](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0646-maximum-length-of-pair-chain) |
| [0987-vertical-order-traversal-of-a-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0987-vertical-order-traversal-of-a-binary-tree) |
| [1200-minimum-absolute-difference](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1200-minimum-absolute-difference) |
| [1268-search-suggestions-system](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1268-search-suggestions-system) |
| [1288-remove-covered-intervals](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1288-remove-covered-intervals) |
| [1331-rank-transform-of-an-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1331-rank-transform-of-an-array) |
| [1356-sort-integers-by-the-number-of-1-bits](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1356-sort-integers-by-the-number-of-1-bits) |
| [1481-least-number-of-unique-integers-after-k-removals](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1481-least-number-of-unique-integers-after-k-removals) |
| [1727-largest-submatrix-with-rearrangements](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1727-largest-submatrix-with-rearrangements) |
| [1833-maximum-ice-cream-bars](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1833-maximum-ice-cream-bars) |
| [1838-frequency-of-the-most-frequent-element](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1838-frequency-of-the-most-frequent-element) |
| [2099-find-subsequence-of-length-k-with-the-largest-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2099-find-subsequence-of-length-k-with-the-largest-sum) |
| [3010-divide-an-array-into-subarrays-with-minimum-cost-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3010-divide-an-array-into-subarrays-with-minimum-cost-i) |
| [3074-apple-redistribution-into-boxes](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3074-apple-redistribution-into-boxes) |
| [3867-sum-of-gcd-of-formed-pairs](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3867-sum-of-gcd-of-formed-pairs) |
## Counting
|  |
| ------- |
| [0229-majority-element-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0229-majority-element-ii) |
| [0347-top-k-frequent-elements](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0347-top-k-frequent-elements) |
| [0387-first-unique-character-in-a-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0387-first-unique-character-in-a-string) |
| [0621-task-scheduler](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0621-task-scheduler) |
| [1189-maximum-number-of-balloons](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1189-maximum-number-of-balloons) |
| [1356-sort-integers-by-the-number-of-1-bits](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1356-sort-integers-by-the-number-of-1-bits) |
| [1481-least-number-of-unique-integers-after-k-removals](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1481-least-number-of-unique-integers-after-k-removals) |
| [2053-kth-distinct-string-in-an-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2053-kth-distinct-string-in-an-array) |
| [2183-count-array-pairs-divisible-by-k](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2183-count-array-pairs-divisible-by-k) |
| [2514-count-anagrams](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2514-count-anagrams) |
| [3713-longest-balanced-substring-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3713-longest-balanced-substring-i) |
## Dynamic Programming
|  |
| ------- |
| [0045-jump-game-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0045-jump-game-ii) |
| [0053-maximum-subarray](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0053-maximum-subarray) |
| [0055-jump-game](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0055-jump-game) |
| [0062-unique-paths](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0062-unique-paths) |
| [0064-minimum-path-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0064-minimum-path-sum) |
| [0070-climbing-stairs](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0070-climbing-stairs) |
| [0072-edit-distance](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0072-edit-distance) |
| [0085-maximal-rectangle](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0085-maximal-rectangle) |
| [0091-decode-ways](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0091-decode-ways) |
| [0120-triangle](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0120-triangle) |
| [0124-binary-tree-maximum-path-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0124-binary-tree-maximum-path-sum) |
| [0139-word-break](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0139-word-break) |
| [0152-maximum-product-subarray](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0152-maximum-product-subarray) |
| [0198-house-robber](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0198-house-robber) |
| [0213-house-robber-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0213-house-robber-ii) |
| [0300-longest-increasing-subsequence](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0300-longest-increasing-subsequence) |
| [0309-best-time-to-buy-and-sell-stock-with-cooldown](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0309-best-time-to-buy-and-sell-stock-with-cooldown) |
| [0322-coin-change](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0322-coin-change) |
| [0410-split-array-largest-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0410-split-array-largest-sum) |
| [0416-partition-equal-subset-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0416-partition-equal-subset-sum) |
| [0435-non-overlapping-intervals](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0435-non-overlapping-intervals) |
| [0494-target-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0494-target-sum) |
| [0646-maximum-length-of-pair-chain](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0646-maximum-length-of-pair-chain) |
| [0712-minimum-ascii-delete-sum-for-two-strings](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0712-minimum-ascii-delete-sum-for-two-strings) |
| [0799-champagne-tower](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0799-champagne-tower) |
| [0877-stone-game](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0877-stone-game) |
| [1143-longest-common-subsequence](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1143-longest-common-subsequence) |
| [1411-number-of-ways-to-paint-n-3-grid](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1411-number-of-ways-to-paint-n-3-grid) |
| [1458-max-dot-product-of-two-subsequences](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1458-max-dot-product-of-two-subsequences) |
| [1594-maximum-non-negative-product-in-a-matrix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1594-maximum-non-negative-product-in-a-matrix) |
| [1653-minimum-deletions-to-make-string-balanced](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1653-minimum-deletions-to-make-string-balanced) |
## Binary Search
|  |
| ------- |
| [0033-search-in-rotated-sorted-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0033-search-in-rotated-sorted-array) |
| [0074-search-a-2d-matrix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0074-search-a-2d-matrix) |
| [0081-search-in-rotated-sorted-array-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0081-search-in-rotated-sorted-array-ii) |
| [0162-find-peak-element](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0162-find-peak-element) |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0167-two-sum-ii-input-array-is-sorted) |
| [0209-minimum-size-subarray-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0209-minimum-size-subarray-sum) |
| [0240-search-a-2d-matrix-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0240-search-a-2d-matrix-ii) |
| [0278-first-bad-version](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0278-first-bad-version) |
| [0287-find-the-duplicate-number](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0287-find-the-duplicate-number) |
| [0300-longest-increasing-subsequence](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0300-longest-increasing-subsequence) |
| [0315-count-of-smaller-numbers-after-self](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0315-count-of-smaller-numbers-after-self) |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0378-kth-smallest-element-in-a-sorted-matrix) |
| [0410-split-array-largest-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0410-split-array-largest-sum) |
| [0493-reverse-pairs](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0493-reverse-pairs) |
| [0704-binary-search](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0704-binary-search) |
| [0744-find-smallest-letter-greater-than-target](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0744-find-smallest-letter-greater-than-target) |
| [0875-koko-eating-bananas](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0875-koko-eating-bananas) |
| [1004-max-consecutive-ones-iii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1004-max-consecutive-ones-iii) |
| [1011-capacity-to-ship-packages-within-d-days](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1011-capacity-to-ship-packages-within-d-days) |
| [1268-search-suggestions-system](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1268-search-suggestions-system) |
| [1283-find-the-smallest-divisor-given-a-threshold](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1283-find-the-smallest-divisor-given-a-threshold) |
| [1482-minimum-number-of-days-to-make-m-bouquets](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1482-minimum-number-of-days-to-make-m-bouquets) |
| [1539-kth-missing-positive-number](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1539-kth-missing-positive-number) |
| [1658-minimum-operations-to-reduce-x-to-zero](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1658-minimum-operations-to-reduce-x-to-zero) |
| [1838-frequency-of-the-most-frequent-element](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1838-frequency-of-the-most-frequent-element) |
| [1901-find-a-peak-element-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1901-find-a-peak-element-ii) |
| [3296-minimum-number-of-seconds-to-make-mountain-height-zero](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3296-minimum-number-of-seconds-to-make-mountain-height-zero) |
| [3453-separate-squares-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3453-separate-squares-i) |
| [3508-implement-router](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3508-implement-router) |
| [3934-smallest-unique-subarray](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3934-smallest-unique-subarray) |
## Math
|  |
| ------- |
| [0002-add-two-numbers](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0002-add-two-numbers) |
| [0013-roman-to-integer](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0013-roman-to-integer) |
| [0029-divide-two-integers](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0029-divide-two-integers) |
| [0050-powx-n](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0050-powx-n) |
| [0062-unique-paths](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0062-unique-paths) |
| [0066-plus-one](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0066-plus-one) |
| [0070-climbing-stairs](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0070-climbing-stairs) |
| [0171-excel-sheet-column-number](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0171-excel-sheet-column-number) |
| [0202-happy-number](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0202-happy-number) |
| [0204-count-primes](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0204-count-primes) |
| [0258-add-digits](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0258-add-digits) |
| [0319-bulb-switcher](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0319-bulb-switcher) |
| [0371-sum-of-two-integers](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0371-sum-of-two-integers) |
| [0537-complex-number-multiplication](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0537-complex-number-multiplication) |
| [0762-prime-number-of-set-bits-in-binary-representation](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0762-prime-number-of-set-bits-in-binary-representation) |
| [0780-reaching-points](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0780-reaching-points) |
| [0877-stone-game](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0877-stone-game) |
| [1266-minimum-time-visiting-all-points](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1266-minimum-time-visiting-all-points) |
| [1344-angle-between-hands-of-a-clock](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1344-angle-between-hands-of-a-clock) |
| [1903-largest-odd-number-in-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1903-largest-odd-number-in-string) |
| [1922-count-good-numbers](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1922-count-good-numbers) |
| [1979-find-greatest-common-divisor-of-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1979-find-greatest-common-divisor-of-array) |
| [2183-count-array-pairs-divisible-by-k](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2183-count-array-pairs-divisible-by-k) |
| [2514-count-anagrams](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2514-count-anagrams) |
| [2527-find-xor-beauty-of-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2527-find-xor-beauty-of-array) |
| [2965-find-missing-and-repeated-values](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2965-find-missing-and-repeated-values) |
| [3296-minimum-number-of-seconds-to-make-mountain-height-zero](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3296-minimum-number-of-seconds-to-make-mountain-height-zero) |
| [3300-minimum-element-after-replacement-with-digit-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3300-minimum-element-after-replacement-with-digit-sum) |
| [3754-concatenate-non-zero-digits-and-multiply-by-sum-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3754-concatenate-non-zero-digits-and-multiply-by-sum-i) |
| [3756-concatenate-non-zero-digits-and-multiply-by-sum-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3756-concatenate-non-zero-digits-and-multiply-by-sum-ii) |
| [3789-minimum-cost-to-acquire-required-items](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3789-minimum-cost-to-acquire-required-items) |
| [3867-sum-of-gcd-of-formed-pairs](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3867-sum-of-gcd-of-formed-pairs) |
## Two Pointers
|  |
| ------- |
| [0011-container-with-most-water](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0011-container-with-most-water) |
| [0015-3sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0015-3sum) |
| [0018-4sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0018-4sum) |
| [0026-remove-duplicates-from-sorted-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0026-remove-duplicates-from-sorted-array) |
| [0061-rotate-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0061-rotate-list) |
| [0075-sort-colors](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0075-sort-colors) |
| [0082-remove-duplicates-from-sorted-list-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0082-remove-duplicates-from-sorted-list-ii) |
| [0125-valid-palindrome](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0125-valid-palindrome) |
| [0141-linked-list-cycle](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0141-linked-list-cycle) |
| [0142-linked-list-cycle-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0142-linked-list-cycle-ii) |
| [0143-reorder-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0143-reorder-list) |
| [0148-sort-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0148-sort-list) |
| [0151-reverse-words-in-a-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0151-reverse-words-in-a-string) |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0167-two-sum-ii-input-array-is-sorted) |
| [0202-happy-number](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0202-happy-number) |
| [0283-move-zeroes](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0283-move-zeroes) |
| [0287-find-the-duplicate-number](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0287-find-the-duplicate-number) |
| [0295-find-median-from-data-stream](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0295-find-median-from-data-stream) |
| [0696-count-binary-substrings](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0696-count-binary-substrings) |
| [0876-middle-of-the-linked-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0876-middle-of-the-linked-list) |
| [1768-merge-strings-alternately](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1768-merge-strings-alternately) |
| [2105-watering-plants-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2105-watering-plants-ii) |
| [2149-rearrange-array-elements-by-sign](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2149-rearrange-array-elements-by-sign) |
| [3643-flip-square-submatrix-vertically](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3643-flip-square-submatrix-vertically) |
| [3867-sum-of-gcd-of-formed-pairs](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3867-sum-of-gcd-of-formed-pairs) |
## Greedy
|  |
| ------- |
| [0011-container-with-most-water](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0011-container-with-most-water) |
| [0045-jump-game-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0045-jump-game-ii) |
| [0055-jump-game](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0055-jump-game) |
| [0134-gas-station](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0134-gas-station) |
| [0135-candy](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0135-candy) |
| [0179-largest-number](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0179-largest-number) |
| [0334-increasing-triplet-subsequence](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0334-increasing-triplet-subsequence) |
| [0402-remove-k-digits](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0402-remove-k-digits) |
| [0410-split-array-largest-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0410-split-array-largest-sum) |
| [0435-non-overlapping-intervals](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0435-non-overlapping-intervals) |
| [0621-task-scheduler](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0621-task-scheduler) |
| [0646-maximum-length-of-pair-chain](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0646-maximum-length-of-pair-chain) |
| [1081-smallest-subsequence-of-distinct-characters](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1081-smallest-subsequence-of-distinct-characters) |
| [1481-least-number-of-unique-integers-after-k-removals](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1481-least-number-of-unique-integers-after-k-removals) |
| [1689-partitioning-into-minimum-number-of-deci-binary-numbers](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1689-partitioning-into-minimum-number-of-deci-binary-numbers) |
| [1727-largest-submatrix-with-rearrangements](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1727-largest-submatrix-with-rearrangements) |
| [1833-maximum-ice-cream-bars](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1833-maximum-ice-cream-bars) |
| [1838-frequency-of-the-most-frequent-element](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1838-frequency-of-the-most-frequent-element) |
| [1903-largest-odd-number-in-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1903-largest-odd-number-in-string) |
| [3074-apple-redistribution-into-boxes](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3074-apple-redistribution-into-boxes) |
| [3296-minimum-number-of-seconds-to-make-mountain-height-zero](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3296-minimum-number-of-seconds-to-make-mountain-height-zero) |
| [3689-maximum-total-subarray-value-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3689-maximum-total-subarray-value-i) |
| [3789-minimum-cost-to-acquire-required-items](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3789-minimum-cost-to-acquire-required-items) |
## Heap (Priority Queue)
|  |
| ------- |
| [0023-merge-k-sorted-lists](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0023-merge-k-sorted-lists) |
| [0239-sliding-window-maximum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0239-sliding-window-maximum) |
| [0295-find-median-from-data-stream](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0295-find-median-from-data-stream) |
| [0347-top-k-frequent-elements](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0347-top-k-frequent-elements) |
| [0373-find-k-pairs-with-smallest-sums](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0373-find-k-pairs-with-smallest-sums) |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0378-kth-smallest-element-in-a-sorted-matrix) |
| [0621-task-scheduler](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0621-task-scheduler) |
| [0703-kth-largest-element-in-a-stream](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0703-kth-largest-element-in-a-stream) |
| [0743-network-delay-time](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0743-network-delay-time) |
| [1046-last-stone-weight](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1046-last-stone-weight) |
| [1268-search-suggestions-system](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1268-search-suggestions-system) |
| [1514-path-with-maximum-probability](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1514-path-with-maximum-probability) |
| [2099-find-subsequence-of-length-k-with-the-largest-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2099-find-subsequence-of-length-k-with-the-largest-sum) |
| [3296-minimum-number-of-seconds-to-make-mountain-height-zero](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3296-minimum-number-of-seconds-to-make-mountain-height-zero) |
| [3507-minimum-pair-removal-to-sort-array-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3507-minimum-pair-removal-to-sort-array-i) |
## Divide and Conquer
|  |
| ------- |
| [0023-merge-k-sorted-lists](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0023-merge-k-sorted-lists) |
| [0053-maximum-subarray](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0053-maximum-subarray) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0106-construct-binary-tree-from-inorder-and-postorder-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0106-construct-binary-tree-from-inorder-and-postorder-traversal) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0148-sort-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0148-sort-list) |
| [0190-reverse-bits](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0190-reverse-bits) |
| [0240-search-a-2d-matrix-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0240-search-a-2d-matrix-ii) |
| [0315-count-of-smaller-numbers-after-self](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0315-count-of-smaller-numbers-after-self) |
| [0347-top-k-frequent-elements](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0347-top-k-frequent-elements) |
| [0493-reverse-pairs](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0493-reverse-pairs) |
## Tree
|  |
| ------- |
| [0094-binary-tree-inorder-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0094-binary-tree-inorder-traversal) |
| [0099-recover-binary-search-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0099-recover-binary-search-tree) |
| [0101-symmetric-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0101-symmetric-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0102-binary-tree-level-order-traversal) |
| [0103-binary-tree-zigzag-level-order-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0103-binary-tree-zigzag-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0104-maximum-depth-of-binary-tree) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0106-construct-binary-tree-from-inorder-and-postorder-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0106-construct-binary-tree-from-inorder-and-postorder-traversal) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0110-balanced-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0110-balanced-binary-tree) |
| [0111-minimum-depth-of-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0111-minimum-depth-of-binary-tree) |
| [0112-path-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0112-path-sum) |
| [0113-path-sum-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0113-path-sum-ii) |
| [0114-flatten-binary-tree-to-linked-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0114-flatten-binary-tree-to-linked-list) |
| [0124-binary-tree-maximum-path-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0124-binary-tree-maximum-path-sum) |
| [0144-binary-tree-preorder-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0144-binary-tree-preorder-traversal) |
| [0226-invert-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0226-invert-binary-tree) |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0236-lowest-common-ancestor-of-a-binary-tree) |
| [0543-diameter-of-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0543-diameter-of-binary-tree) |
| [0703-kth-largest-element-in-a-stream](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0703-kth-largest-element-in-a-stream) |
| [0865-smallest-subtree-with-all-the-deepest-nodes](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0865-smallest-subtree-with-all-the-deepest-nodes) |
| [0987-vertical-order-traversal-of-a-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0987-vertical-order-traversal-of-a-binary-tree) |
| [1022-sum-of-root-to-leaf-binary-numbers](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1022-sum-of-root-to-leaf-binary-numbers) |
| [1123-lowest-common-ancestor-of-deepest-leaves](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1123-lowest-common-ancestor-of-deepest-leaves) |
| [1161-maximum-level-sum-of-a-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1161-maximum-level-sum-of-a-binary-tree) |
## Binary Search Tree
|  |
| ------- |
| [0099-recover-binary-search-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0099-recover-binary-search-tree) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0703-kth-largest-element-in-a-stream](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0703-kth-largest-element-in-a-stream) |
## Binary Tree
|  |
| ------- |
| [0094-binary-tree-inorder-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0094-binary-tree-inorder-traversal) |
| [0099-recover-binary-search-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0099-recover-binary-search-tree) |
| [0101-symmetric-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0101-symmetric-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0102-binary-tree-level-order-traversal) |
| [0103-binary-tree-zigzag-level-order-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0103-binary-tree-zigzag-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0104-maximum-depth-of-binary-tree) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0106-construct-binary-tree-from-inorder-and-postorder-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0106-construct-binary-tree-from-inorder-and-postorder-traversal) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0110-balanced-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0110-balanced-binary-tree) |
| [0111-minimum-depth-of-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0111-minimum-depth-of-binary-tree) |
| [0112-path-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0112-path-sum) |
| [0113-path-sum-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0113-path-sum-ii) |
| [0114-flatten-binary-tree-to-linked-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0114-flatten-binary-tree-to-linked-list) |
| [0124-binary-tree-maximum-path-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0124-binary-tree-maximum-path-sum) |
| [0144-binary-tree-preorder-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0144-binary-tree-preorder-traversal) |
| [0226-invert-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0226-invert-binary-tree) |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0236-lowest-common-ancestor-of-a-binary-tree) |
| [0543-diameter-of-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0543-diameter-of-binary-tree) |
| [0703-kth-largest-element-in-a-stream](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0703-kth-largest-element-in-a-stream) |
| [0865-smallest-subtree-with-all-the-deepest-nodes](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0865-smallest-subtree-with-all-the-deepest-nodes) |
| [0987-vertical-order-traversal-of-a-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0987-vertical-order-traversal-of-a-binary-tree) |
| [1022-sum-of-root-to-leaf-binary-numbers](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1022-sum-of-root-to-leaf-binary-numbers) |
| [1123-lowest-common-ancestor-of-deepest-leaves](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1123-lowest-common-ancestor-of-deepest-leaves) |
| [1161-maximum-level-sum-of-a-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1161-maximum-level-sum-of-a-binary-tree) |
## Depth-First Search
|  |
| ------- |
| [0079-word-search](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0079-word-search) |
| [0094-binary-tree-inorder-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0094-binary-tree-inorder-traversal) |
| [0099-recover-binary-search-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0099-recover-binary-search-tree) |
| [0101-symmetric-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0101-symmetric-tree) |
| [0104-maximum-depth-of-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0104-maximum-depth-of-binary-tree) |
| [0110-balanced-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0110-balanced-binary-tree) |
| [0111-minimum-depth-of-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0111-minimum-depth-of-binary-tree) |
| [0112-path-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0112-path-sum) |
| [0113-path-sum-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0113-path-sum-ii) |
| [0114-flatten-binary-tree-to-linked-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0114-flatten-binary-tree-to-linked-list) |
| [0124-binary-tree-maximum-path-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0124-binary-tree-maximum-path-sum) |
| [0144-binary-tree-preorder-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0144-binary-tree-preorder-traversal) |
| [0200-number-of-islands](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0200-number-of-islands) |
| [0207-course-schedule](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0207-course-schedule) |
| [0226-invert-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0226-invert-binary-tree) |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0236-lowest-common-ancestor-of-a-binary-tree) |
| [0543-diameter-of-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0543-diameter-of-binary-tree) |
| [0733-flood-fill](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0733-flood-fill) |
| [0743-network-delay-time](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0743-network-delay-time) |
| [0865-smallest-subtree-with-all-the-deepest-nodes](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0865-smallest-subtree-with-all-the-deepest-nodes) |
| [0987-vertical-order-traversal-of-a-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0987-vertical-order-traversal-of-a-binary-tree) |
| [1022-sum-of-root-to-leaf-binary-numbers](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1022-sum-of-root-to-leaf-binary-numbers) |
| [1123-lowest-common-ancestor-of-deepest-leaves](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1123-lowest-common-ancestor-of-deepest-leaves) |
| [1161-maximum-level-sum-of-a-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1161-maximum-level-sum-of-a-binary-tree) |
| [3310-remove-methods-from-project](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3310-remove-methods-from-project) |
## Breadth-First Search
|  |
| ------- |
| [0101-symmetric-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0101-symmetric-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0102-binary-tree-level-order-traversal) |
| [0103-binary-tree-zigzag-level-order-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0103-binary-tree-zigzag-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0104-maximum-depth-of-binary-tree) |
| [0111-minimum-depth-of-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0111-minimum-depth-of-binary-tree) |
| [0112-path-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0112-path-sum) |
| [0200-number-of-islands](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0200-number-of-islands) |
| [0207-course-schedule](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0207-course-schedule) |
| [0226-invert-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0226-invert-binary-tree) |
| [0322-coin-change](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0322-coin-change) |
| [0733-flood-fill](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0733-flood-fill) |
| [0743-network-delay-time](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0743-network-delay-time) |
| [0865-smallest-subtree-with-all-the-deepest-nodes](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0865-smallest-subtree-with-all-the-deepest-nodes) |
| [0987-vertical-order-traversal-of-a-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0987-vertical-order-traversal-of-a-binary-tree) |
| [0994-rotting-oranges](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0994-rotting-oranges) |
| [1123-lowest-common-ancestor-of-deepest-leaves](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1123-lowest-common-ancestor-of-deepest-leaves) |
| [1161-maximum-level-sum-of-a-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1161-maximum-level-sum-of-a-binary-tree) |
| [3310-remove-methods-from-project](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3310-remove-methods-from-project) |
## String
|  |
| ------- |
| [0003-longest-substring-without-repeating-characters](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0003-longest-substring-without-repeating-characters) |
| [0013-roman-to-integer](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0013-roman-to-integer) |
| [0014-longest-common-prefix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0014-longest-common-prefix) |
| [0020-valid-parentheses](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0020-valid-parentheses) |
| [0038-count-and-say](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0038-count-and-say) |
| [0049-group-anagrams](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0049-group-anagrams) |
| [0071-simplify-path](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0071-simplify-path) |
| [0072-edit-distance](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0072-edit-distance) |
| [0076-minimum-window-substring](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0076-minimum-window-substring) |
| [0079-word-search](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0079-word-search) |
| [0091-decode-ways](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0091-decode-ways) |
| [0125-valid-palindrome](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0125-valid-palindrome) |
| [0139-word-break](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0139-word-break) |
| [0151-reverse-words-in-a-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0151-reverse-words-in-a-string) |
| [0171-excel-sheet-column-number](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0171-excel-sheet-column-number) |
| [0179-largest-number](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0179-largest-number) |
| [0205-isomorphic-strings](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0205-isomorphic-strings) |
| [0208-implement-trie-prefix-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0208-implement-trie-prefix-tree) |
| [0387-first-unique-character-in-a-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0387-first-unique-character-in-a-string) |
| [0402-remove-k-digits](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0402-remove-k-digits) |
| [0424-longest-repeating-character-replacement](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0424-longest-repeating-character-replacement) |
| [0537-complex-number-multiplication](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0537-complex-number-multiplication) |
| [0696-count-binary-substrings](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0696-count-binary-substrings) |
| [0712-minimum-ascii-delete-sum-for-two-strings](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0712-minimum-ascii-delete-sum-for-two-strings) |
| [1081-smallest-subsequence-of-distinct-characters](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1081-smallest-subsequence-of-distinct-characters) |
| [1143-longest-common-subsequence](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1143-longest-common-subsequence) |
| [1189-maximum-number-of-balloons](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1189-maximum-number-of-balloons) |
| [1190-reverse-substrings-between-each-pair-of-parentheses](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1190-reverse-substrings-between-each-pair-of-parentheses) |
| [1268-search-suggestions-system](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1268-search-suggestions-system) |
| [1358-number-of-substrings-containing-all-three-characters](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1358-number-of-substrings-containing-all-three-characters) |
| [1404-number-of-steps-to-reduce-a-number-in-binary-representation-to-one](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1404-number-of-steps-to-reduce-a-number-in-binary-representation-to-one) |
| [1461-check-if-a-string-contains-all-binary-codes-of-size-k](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1461-check-if-a-string-contains-all-binary-codes-of-size-k) |
| [1545-find-kth-bit-in-nth-binary-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1545-find-kth-bit-in-nth-binary-string) |
| [1614-maximum-nesting-depth-of-the-parentheses](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1614-maximum-nesting-depth-of-the-parentheses) |
| [1653-minimum-deletions-to-make-string-balanced](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1653-minimum-deletions-to-make-string-balanced) |
| [1689-partitioning-into-minimum-number-of-deci-binary-numbers](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1689-partitioning-into-minimum-number-of-deci-binary-numbers) |
| [1758-minimum-changes-to-make-alternating-binary-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1758-minimum-changes-to-make-alternating-binary-string) |
| [1768-merge-strings-alternately](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1768-merge-strings-alternately) |
| [1784-check-if-binary-string-has-at-most-one-segment-of-ones](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1784-check-if-binary-string-has-at-most-one-segment-of-ones) |
| [1796-second-largest-digit-in-a-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1796-second-largest-digit-in-a-string) |
| [1903-largest-odd-number-in-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1903-largest-odd-number-in-string) |
| [1980-find-unique-binary-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1980-find-unique-binary-string) |
| [2053-kth-distinct-string-in-an-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2053-kth-distinct-string-in-an-array) |
| [2264-largest-3-same-digit-number-in-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2264-largest-3-same-digit-number-in-string) |
| [2514-count-anagrams](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2514-count-anagrams) |
| [3120-count-the-number-of-special-characters-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3120-count-the-number-of-special-characters-i) |
| [3713-longest-balanced-substring-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3713-longest-balanced-substring-i) |
| [3756-concatenate-non-zero-digits-and-multiply-by-sum-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3756-concatenate-non-zero-digits-and-multiply-by-sum-ii) |
## Stack
|  |
| ------- |
| [0020-valid-parentheses](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0020-valid-parentheses) |
| [0071-simplify-path](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0071-simplify-path) |
| [0084-largest-rectangle-in-histogram](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0084-largest-rectangle-in-histogram) |
| [0085-maximal-rectangle](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0085-maximal-rectangle) |
| [0094-binary-tree-inorder-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0094-binary-tree-inorder-traversal) |
| [0114-flatten-binary-tree-to-linked-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0114-flatten-binary-tree-to-linked-list) |
| [0143-reorder-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0143-reorder-list) |
| [0144-binary-tree-preorder-traversal](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0144-binary-tree-preorder-traversal) |
| [0155-min-stack](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0155-min-stack) |
| [0402-remove-k-digits](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0402-remove-k-digits) |
| [0739-daily-temperatures](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0739-daily-temperatures) |
| [1081-smallest-subsequence-of-distinct-characters](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1081-smallest-subsequence-of-distinct-characters) |
| [1190-reverse-substrings-between-each-pair-of-parentheses](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1190-reverse-substrings-between-each-pair-of-parentheses) |
| [1614-maximum-nesting-depth-of-the-parentheses](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1614-maximum-nesting-depth-of-the-parentheses) |
| [1653-minimum-deletions-to-make-string-balanced](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1653-minimum-deletions-to-make-string-balanced) |
## Matrix
|  |
| ------- |
| [0036-valid-sudoku](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0036-valid-sudoku) |
| [0064-minimum-path-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0064-minimum-path-sum) |
| [0074-search-a-2d-matrix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0074-search-a-2d-matrix) |
| [0079-word-search](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0079-word-search) |
| [0085-maximal-rectangle](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0085-maximal-rectangle) |
| [0200-number-of-islands](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0200-number-of-islands) |
| [0240-search-a-2d-matrix-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0240-search-a-2d-matrix-ii) |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0378-kth-smallest-element-in-a-sorted-matrix) |
| [0733-flood-fill](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0733-flood-fill) |
| [0994-rotting-oranges](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0994-rotting-oranges) |
| [1582-special-positions-in-a-binary-matrix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1582-special-positions-in-a-binary-matrix) |
| [1594-maximum-non-negative-product-in-a-matrix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1594-maximum-non-negative-product-in-a-matrix) |
| [1727-largest-submatrix-with-rearrangements](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1727-largest-submatrix-with-rearrangements) |
| [1886-determine-whether-matrix-can-be-obtained-by-rotation](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1886-determine-whether-matrix-can-be-obtained-by-rotation) |
| [1901-find-a-peak-element-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1901-find-a-peak-element-ii) |
| [2906-construct-product-matrix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2906-construct-product-matrix) |
| [2965-find-missing-and-repeated-values](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2965-find-missing-and-repeated-values) |
| [3070-count-submatrices-with-top-left-element-and-sum-less-than-k](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3070-count-submatrices-with-top-left-element-and-sum-less-than-k) |
| [3212-count-submatrices-with-equal-frequency-of-x-and-y](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3212-count-submatrices-with-equal-frequency-of-x-and-y) |
| [3546-equal-sum-grid-partition-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3546-equal-sum-grid-partition-i) |
| [3643-flip-square-submatrix-vertically](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3643-flip-square-submatrix-vertically) |
## Monotonic Stack
|  |
| ------- |
| [0084-largest-rectangle-in-histogram](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0084-largest-rectangle-in-histogram) |
| [0085-maximal-rectangle](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0085-maximal-rectangle) |
| [0402-remove-k-digits](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0402-remove-k-digits) |
| [0739-daily-temperatures](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0739-daily-temperatures) |
| [1081-smallest-subsequence-of-distinct-characters](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1081-smallest-subsequence-of-distinct-characters) |
## Bit Manipulation
|  |
| ------- |
| [0029-divide-two-integers](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0029-divide-two-integers) |
| [0078-subsets](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0078-subsets) |
| [0090-subsets-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0090-subsets-ii) |
| [0137-single-number-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0137-single-number-ii) |
| [0190-reverse-bits](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0190-reverse-bits) |
| [0260-single-number-iii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0260-single-number-iii) |
| [0287-find-the-duplicate-number](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0287-find-the-duplicate-number) |
| [0371-sum-of-two-integers](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0371-sum-of-two-integers) |
| [0421-maximum-xor-of-two-numbers-in-an-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0421-maximum-xor-of-two-numbers-in-an-array) |
| [0693-binary-number-with-alternating-bits](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0693-binary-number-with-alternating-bits) |
| [0762-prime-number-of-set-bits-in-binary-representation](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0762-prime-number-of-set-bits-in-binary-representation) |
| [0868-binary-gap](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0868-binary-gap) |
| [1009-complement-of-base-10-integer](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1009-complement-of-base-10-integer) |
| [1356-sort-integers-by-the-number-of-1-bits](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1356-sort-integers-by-the-number-of-1-bits) |
| [1404-number-of-steps-to-reduce-a-number-in-binary-representation-to-one](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1404-number-of-steps-to-reduce-a-number-in-binary-representation-to-one) |
| [1461-check-if-a-string-contains-all-binary-codes-of-size-k](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1461-check-if-a-string-contains-all-binary-codes-of-size-k) |
| [2527-find-xor-beauty-of-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2527-find-xor-beauty-of-array) |
| [2595-number-of-even-and-odd-bits](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2595-number-of-even-and-odd-bits) |
| [3315-construct-the-minimum-bitwise-array-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3315-construct-the-minimum-bitwise-array-ii) |
## Geometry
|  |
| ------- |
| [1266-minimum-time-visiting-all-points](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1266-minimum-time-visiting-all-points) |
## Sliding Window
|  |
| ------- |
| [0003-longest-substring-without-repeating-characters](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0003-longest-substring-without-repeating-characters) |
| [0076-minimum-window-substring](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0076-minimum-window-substring) |
| [0209-minimum-size-subarray-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0209-minimum-size-subarray-sum) |
| [0239-sliding-window-maximum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0239-sliding-window-maximum) |
| [0424-longest-repeating-character-replacement](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0424-longest-repeating-character-replacement) |
| [0643-maximum-average-subarray-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0643-maximum-average-subarray-i) |
| [0930-binary-subarrays-with-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0930-binary-subarrays-with-sum) |
| [1004-max-consecutive-ones-iii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1004-max-consecutive-ones-iii) |
| [1343-number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1343-number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold) |
| [1358-number-of-substrings-containing-all-three-characters](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1358-number-of-substrings-containing-all-three-characters) |
| [1658-minimum-operations-to-reduce-x-to-zero](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1658-minimum-operations-to-reduce-x-to-zero) |
| [1838-frequency-of-the-most-frequent-element](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1838-frequency-of-the-most-frequent-element) |
## Bucket Sort
|  |
| ------- |
| [0347-top-k-frequent-elements](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0347-top-k-frequent-elements) |
## Quickselect
|  |
| ------- |
| [0347-top-k-frequent-elements](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0347-top-k-frequent-elements) |
## Simulation
|  |
| ------- |
| [0258-add-digits](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0258-add-digits) |
| [0537-complex-number-multiplication](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0537-complex-number-multiplication) |
| [1404-number-of-steps-to-reduce-a-number-in-binary-representation-to-one](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1404-number-of-steps-to-reduce-a-number-in-binary-representation-to-one) |
| [1545-find-kth-bit-in-nth-binary-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1545-find-kth-bit-in-nth-binary-string) |
| [1929-concatenation-of-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1929-concatenation-of-array) |
| [2105-watering-plants-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2105-watering-plants-ii) |
| [2149-rearrange-array-elements-by-sign](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2149-rearrange-array-elements-by-sign) |
| [3379-transformed-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3379-transformed-array) |
| [3507-minimum-pair-removal-to-sort-array-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3507-minimum-pair-removal-to-sort-array-i) |
| [3867-sum-of-gcd-of-formed-pairs](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3867-sum-of-gcd-of-formed-pairs) |
## Doubly-Linked List
|  |
| ------- |
| [0146-lru-cache](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0146-lru-cache) |
| [3507-minimum-pair-removal-to-sort-array-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3507-minimum-pair-removal-to-sort-array-i) |
## Ordered Set
|  |
| ------- |
| [0315-count-of-smaller-numbers-after-self](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0315-count-of-smaller-numbers-after-self) |
| [0493-reverse-pairs](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0493-reverse-pairs) |
| [3507-minimum-pair-removal-to-sort-array-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3507-minimum-pair-removal-to-sort-array-i) |
| [3508-implement-router](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3508-implement-router) |
## Merge Sort
|  |
| ------- |
| [0023-merge-k-sorted-lists](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0023-merge-k-sorted-lists) |
| [0148-sort-list](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0148-sort-list) |
| [0315-count-of-smaller-numbers-after-self](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0315-count-of-smaller-numbers-after-self) |
| [0493-reverse-pairs](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0493-reverse-pairs) |
## Number Theory
|  |
| ------- |
| [0204-count-primes](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0204-count-primes) |
| [0258-add-digits](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0258-add-digits) |
| [1979-find-greatest-common-divisor-of-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1979-find-greatest-common-divisor-of-array) |
| [2183-count-array-pairs-divisible-by-k](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2183-count-array-pairs-divisible-by-k) |
| [3867-sum-of-gcd-of-formed-pairs](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3867-sum-of-gcd-of-formed-pairs) |
## Enumeration
|  |
| ------- |
| [0204-count-primes](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0204-count-primes) |
| [1291-sequential-digits](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1291-sequential-digits) |
| [3010-divide-an-array-into-subarrays-with-minimum-cost-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3010-divide-an-array-into-subarrays-with-minimum-cost-i) |
| [3546-equal-sum-grid-partition-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3546-equal-sum-grid-partition-i) |
| [3713-longest-balanced-substring-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3713-longest-balanced-substring-i) |
## Prefix Sum
|  |
| ------- |
| [0209-minimum-size-subarray-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0209-minimum-size-subarray-sum) |
| [0238-product-of-array-except-self](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0238-product-of-array-except-self) |
| [0410-split-array-largest-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0410-split-array-largest-sum) |
| [0560-subarray-sum-equals-k](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0560-subarray-sum-equals-k) |
| [0930-binary-subarrays-with-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0930-binary-subarrays-with-sum) |
| [1004-max-consecutive-ones-iii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1004-max-consecutive-ones-iii) |
| [1658-minimum-operations-to-reduce-x-to-zero](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1658-minimum-operations-to-reduce-x-to-zero) |
| [1732-find-the-highest-altitude](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1732-find-the-highest-altitude) |
| [1838-frequency-of-the-most-frequent-element](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1838-frequency-of-the-most-frequent-element) |
| [2906-construct-product-matrix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2906-construct-product-matrix) |
| [3070-count-submatrices-with-top-left-element-and-sum-less-than-k](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3070-count-submatrices-with-top-left-element-and-sum-less-than-k) |
| [3212-count-submatrices-with-equal-frequency-of-x-and-y](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3212-count-submatrices-with-equal-frequency-of-x-and-y) |
| [3546-equal-sum-grid-partition-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3546-equal-sum-grid-partition-i) |
| [3756-concatenate-non-zero-digits-and-multiply-by-sum-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3756-concatenate-non-zero-digits-and-multiply-by-sum-ii) |
## Union-Find
|  |
| ------- |
| [0128-longest-consecutive-sequence](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0128-longest-consecutive-sequence) |
| [0200-number-of-islands](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0200-number-of-islands) |
## Queue
|  |
| ------- |
| [0239-sliding-window-maximum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0239-sliding-window-maximum) |
| [0387-first-unique-character-in-a-string](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0387-first-unique-character-in-a-string) |
| [3508-implement-router](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3508-implement-router) |
## Design
|  |
| ------- |
| [0146-lru-cache](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0146-lru-cache) |
| [0155-min-stack](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0155-min-stack) |
| [0208-implement-trie-prefix-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0208-implement-trie-prefix-tree) |
| [0295-find-median-from-data-stream](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0295-find-median-from-data-stream) |
| [0703-kth-largest-element-in-a-stream](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0703-kth-largest-element-in-a-stream) |
| [3508-implement-router](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3508-implement-router) |
## Combinatorics
|  |
| ------- |
| [0062-unique-paths](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0062-unique-paths) |
| [2514-count-anagrams](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/2514-count-anagrams) |
## Rolling Hash
|  |
| ------- |
| [1461-check-if-a-string-contains-all-binary-codes-of-size-k](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1461-check-if-a-string-contains-all-binary-codes-of-size-k) |
| [3934-smallest-unique-subarray](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3934-smallest-unique-subarray) |
## Hash Function
|  |
| ------- |
| [1461-check-if-a-string-contains-all-binary-codes-of-size-k](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1461-check-if-a-string-contains-all-binary-codes-of-size-k) |
| [3934-smallest-unique-subarray](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3934-smallest-unique-subarray) |
## Binary Indexed Tree
|  |
| ------- |
| [0315-count-of-smaller-numbers-after-self](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0315-count-of-smaller-numbers-after-self) |
| [0493-reverse-pairs](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0493-reverse-pairs) |
## Segment Tree
|  |
| ------- |
| [0315-count-of-smaller-numbers-after-self](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0315-count-of-smaller-numbers-after-self) |
| [0493-reverse-pairs](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0493-reverse-pairs) |
## Trie
|  |
| ------- |
| [0014-longest-common-prefix](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0014-longest-common-prefix) |
| [0139-word-break](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0139-word-break) |
| [0208-implement-trie-prefix-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0208-implement-trie-prefix-tree) |
| [0421-maximum-xor-of-two-numbers-in-an-array](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0421-maximum-xor-of-two-numbers-in-an-array) |
| [1268-search-suggestions-system](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1268-search-suggestions-system) |
## Database
|  |
| ------- |
| [0176-second-highest-salary](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0176-second-highest-salary) |
| [0181-employees-earning-more-than-their-managers](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0181-employees-earning-more-than-their-managers) |
| [0182-duplicate-emails](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0182-duplicate-emails) |
| [0183-customers-who-never-order](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0183-customers-who-never-order) |
| [0196-delete-duplicate-emails](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0196-delete-duplicate-emails) |
| [0197-rising-temperature](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0197-rising-temperature) |
| [0511-game-play-analysis-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0511-game-play-analysis-i) |
| [0570-managers-with-at-least-5-direct-reports](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0570-managers-with-at-least-5-direct-reports) |
| [0584-find-customer-referee](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0584-find-customer-referee) |
| [0595-big-countries](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0595-big-countries) |
| [0596-classes-with-at-least-5-students](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0596-classes-with-at-least-5-students) |
| [0620-not-boring-movies](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0620-not-boring-movies) |
| [1068-product-sales-analysis-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1068-product-sales-analysis-i) |
| [1075-project-employees-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1075-project-employees-i) |
| [1148-article-views-i](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1148-article-views-i) |
| [1174-immediate-food-delivery-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1174-immediate-food-delivery-ii) |
| [1211-queries-quality-and-percentage](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1211-queries-quality-and-percentage) |
| [1251-average-selling-price](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1251-average-selling-price) |
| [1280-students-and-examinations](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1280-students-and-examinations) |
| [1378-replace-employee-id-with-the-unique-identifier](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1378-replace-employee-id-with-the-unique-identifier) |
| [1527-patients-with-a-condition](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1527-patients-with-a-condition) |
| [1581-customer-who-visited-but-did-not-make-any-transactions](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1581-customer-who-visited-but-did-not-make-any-transactions) |
| [1661-average-time-of-process-per-machine](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1661-average-time-of-process-per-machine) |
| [1667-fix-names-in-a-table](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1667-fix-names-in-a-table) |
| [1683-invalid-tweets](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1683-invalid-tweets) |
| [1757-recyclable-and-low-fat-products](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1757-recyclable-and-low-fat-products) |
| [1934-confirmation-rate](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1934-confirmation-rate) |
## Monotonic Queue
|  |
| ------- |
| [0239-sliding-window-maximum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0239-sliding-window-maximum) |
## Graph Theory
|  |
| ------- |
| [0207-course-schedule](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0207-course-schedule) |
| [0743-network-delay-time](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0743-network-delay-time) |
| [1514-path-with-maximum-probability](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1514-path-with-maximum-probability) |
| [1791-find-center-of-star-graph](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1791-find-center-of-star-graph) |
| [3310-remove-methods-from-project](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3310-remove-methods-from-project) |
## Topological Sort
|  |
| ------- |
| [0207-course-schedule](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0207-course-schedule) |
## Counting Sort
|  |
| ------- |
| [1833-maximum-ice-cream-bars](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1833-maximum-ice-cream-bars) |
## Memoization
|  |
| ------- |
| [0070-climbing-stairs](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0070-climbing-stairs) |
| [0139-word-break](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0139-word-break) |
## Game Theory
|  |
| ------- |
| [0877-stone-game](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0877-stone-game) |
## DP on Trees
|  |
| ------- |
| [0543-diameter-of-binary-tree](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0543-diameter-of-binary-tree) |
## Pigeonhole Principle
|  |
| ------- |
| [0287-find-the-duplicate-number](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0287-find-the-duplicate-number) |
## Floyd's Cycle Finding Algorithm
|  |
| ------- |
| [0142-linked-list-cycle-ii](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0142-linked-list-cycle-ii) |
| [0202-happy-number](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0202-happy-number) |
| [0287-find-the-duplicate-number](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0287-find-the-duplicate-number) |
## Treap
|  |
| ------- |
| [0315-count-of-smaller-numbers-after-self](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0315-count-of-smaller-numbers-after-self) |
## Data Stream
|  |
| ------- |
| [0295-find-median-from-data-stream](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0295-find-median-from-data-stream) |
| [0703-kth-largest-element-in-a-stream](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0703-kth-largest-element-in-a-stream) |
## Knapsack Problem
|  |
| ------- |
| [0322-coin-change](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0322-coin-change) |
| [0416-partition-equal-subset-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0416-partition-equal-subset-sum) |
| [0494-target-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0494-target-sum) |
## 0-1 Knapsack
|  |
| ------- |
| [0416-partition-equal-subset-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0416-partition-equal-subset-sum) |
| [0494-target-sum](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0494-target-sum) |
## Longest Common Subsequence
|  |
| ------- |
| [1143-longest-common-subsequence](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1143-longest-common-subsequence) |
## Complete Knapsack
|  |
| ------- |
| [0322-coin-change](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0322-coin-change) |
## Brute-Force Search
|  |
| ------- |
| [0139-word-break](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0139-word-break) |
## Longest Increasing Subsequence
|  |
| ------- |
| [0300-longest-increasing-subsequence](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0300-longest-increasing-subsequence) |
## Suffix Array
|  |
| ------- |
| [3934-smallest-unique-subarray](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/3934-smallest-unique-subarray) |
## Tournament Sort
|  |
| ------- |
| [0023-merge-k-sorted-lists](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0023-merge-k-sorted-lists) |
## Shortest Path
|  |
| ------- |
| [0743-network-delay-time](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0743-network-delay-time) |
| [1514-path-with-maximum-probability](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1514-path-with-maximum-probability) |
## Dijkstra's Algorithm
|  |
| ------- |
| [0743-network-delay-time](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0743-network-delay-time) |
| [1514-path-with-maximum-probability](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/1514-path-with-maximum-probability) |
## Brainteaser
|  |
| ------- |
| [0319-bulb-switcher](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0319-bulb-switcher) |
## Interactive
|  |
| ------- |
| [0278-first-bad-version](https://github.com/Pawar-Sudharshan/DSA-problems/tree/master/0278-first-bad-version) |
<!---LeetCode Topics End-->