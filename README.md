# Contains Duplicate
---
#### Easy

## Question

Given an integer array nums, return true if any value appears more than once in the array, otherwise return false.

Example 1:

```
Input: nums = [1, 2, 3, 3]
Output: true
```

```
Example 2:
Input: nums = [1, 2, 3, 4]
Output: false
```

## Time & Space Complexity

- time: $O(n)$
- space: $O(n)$
- n = size of input array

## Approach 
Given this is a question based on array and hashing, I decided to use a Hashset for it's duplicate property, or only allowing unique elements, and for it's $O(1)$ lookup time. Mapping the numbers from the input array into the Hashset and then comparing the sizes of each collection proved to be, in fact, both $O(n)$ time and space complexity.