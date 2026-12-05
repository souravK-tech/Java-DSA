
# Array Problems in Java

This folder contains my Java solutions to common array problems.

## Problem Checklist

- [x] Two Sum
- [x] Second Largest Element
- [x] Maximum Subarray Sum
- [x] Best Time to Buy and Sell Stock
- [x] Contains Duplicate
- [x] Product of Array Except Self

---

## 1. Two Sum

**Problem:** Find two numbers whose sum equals the target and return their indices.

**Example:**
- Input: nums = [2, 7, 11, 15], target = 9
- Output: [0, 1]

**Approach:**
- Use a HashMap to store numbers and their indices.
- Calculate the complement: target - nums[i].
- Check whether the complement already exists.
- If found, return both indices.

**Complexity:**
- Time: O(n)
- Space: O(n)

**Solution:** [TwoSum.java](TwoSum.java)

---

## 2. Second Largest Element

**Problem:** Find the second largest distinct element without sorting the array.

**Example:**
- Input: [12, 35, 1, 10, 34, 1]
- Output: 34

**Approach:**
- Track the largest and second largest elements.
- Traverse the array once.
- Update both values when necessary.

**Complexity:**
- Time: O(n)
- Space: O(1)

**Solution:** [SecondLargest.java](SecondLargest.java)
