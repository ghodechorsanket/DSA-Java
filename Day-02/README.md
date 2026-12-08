# Day 02 — Searching and hashing

| Program | Time | Auxiliary space |
| --- | --- | --- |
| TwoPointer | O(n) | O(1), excluding printing |
| SortedArray | O(n) | O(1) |
| LinearSearch | O(n) | O(1) |
| BinarySearch | O(log n) | O(1) |
| SearchInsertPosition | O(log n) | O(1) |
| ContainsDuplicate | O(n) average | O(n) |
| FrequencyCount | O(n) average | O(n) |

Hashing and HashMapPractice are collection-method demonstrations. Lookup, insertion and deletion are normally constant time on average; insertion is amortized.

Lessons: return results rather than only printing; validate adjacent array indices; keep `mid` (index) distinct from `arr[mid]` (value); return `left` for an unsuccessful search insert; use HashMap keys as array values and map values as counts. Hash-based collection order is not guaranteed.

LeetCode practice implementations are in `LeetCode/`. Online acceptance is not verified.
