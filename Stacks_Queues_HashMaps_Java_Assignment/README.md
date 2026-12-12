# Stacks, Queues, Hash Maps & Hash Functions — Java Assignment

This repository contains Java solutions for all 10 sample problems in the supplied assignment PDF.

## Folder structure

```text
Stacks_Queues_HashMaps_Java_Assignment/
├── Stacks/
│   ├── QueueUsingStacks.java
│   ├── SortStackUsingRecursion.java
│   ├── StockSpanProblem.java
│   ├── SlidingWindowMaximum.java
│   └── CircularTourProblem.java
├── HashMaps/
│   ├── AllSubarraysWithZeroSum.java
│   ├── PairWithGivenSum.java
│   ├── LongestConsecutiveSequence.java
│   ├── CustomHashMap.java
│   └── TwoSum.java
└── README.md
```

## Requirements

- Java JDK 8 or later
- Any Java IDE or terminal

## How to compile and run

Open a terminal in the relevant folder. Compile and run one file at a time:

```bash
javac QueueUsingStacks.java
java QueueUsingStacks
```

Use the corresponding class name for another program. Each file has its own `main` method.

## Problems and complexity

| No. | Problem | Time complexity | Extra space |
|---:|---|---|---|
| 1 | Queue Using Two Stacks | Enqueue O(1), dequeue amortized O(1) | O(n) |
| 2 | Sort Stack Using Recursion | O(n²) | O(n) recursion |
| 3 | Stock Span | O(n) | O(n) |
| 4 | Sliding Window Maximum | O(n) | O(k) |
| 5 | Circular Tour | O(n) | O(1) |
| 6 | All Subarrays With Zero Sum | O(n + output) average | O(n + output) |
| 7 | Pair With Given Sum | O(n) average | O(n) |
| 8 | Longest Consecutive Sequence | O(n) average | O(n) |
| 9 | Custom Hash Map | Average O(1) per operation; worst O(n) | O(n) |
| 10 | Two Sum | O(n) average | O(n) |

## Input formats and sample tests

### 1. Queue Using Two Stacks

Input:
```text
5
enqueue 10
enqueue 20
dequeue
peek
dequeue
```
Output:
```text
10
20
```

### 2. Sort Stack Using Recursion

Input:
```text
5
3 1 4 2 5
```
The program prints the stack from top to bottom after sorting (largest to smallest).

### 3. Stock Span

Input:
```text
7
100 80 60 70 60 75 85
```
Output:
```text
1 1 1 2 1 4 6
```

### 4. Sliding Window Maximum

Input:
```text
8
1 3 -1 -3 5 3 6 7
3
```
Output:
```text
3 3 5 5 6 7
```

### 5. Circular Tour

Input:
```text
4
4 6
6 5
7 3
4 5
```
Output:
```text
Starting pump index: 1
```

Each pump line contains `petrol distance`. The answer uses a zero-based index.

### 6. All Subarrays With Zero Sum

Input:
```text
5
6 3 -1 -3 4 -2
```
For this sample, use `6` as the array size if entering all six values:
```text
6
6 3 -1 -3 4 -2
```
The program prints the start and end indices (zero-based) of every zero-sum subarray.

### 7. Pair With Given Sum

Input:
```text
5
2 7 11 15 3
9
```
Output:
```text
Pair found: 2 and 7
```

### 8. Longest Consecutive Sequence

Input:
```text
6
100 4 200 1 3 2
```
Output:
```text
Longest consecutive sequence length: 4
```

### 9. Custom Hash Map

Run `CustomHashMap.java` directly. Its `main` method demonstrates insertion, retrieval, update, collision handling, and deletion.

### 10. Two Sum

Input:
```text
4
2 7 11 15
9
```
Output:
```text
Indices: [0, 1]
```

## Notes

- Array indices and the circular-tour starting position are zero-based.
- The custom hash map is an educational implementation for integer keys and integer values. It uses separate chaining to handle collisions.
- The zero-sum subarray solution prints all matching index ranges, not just whether one exists.
- Invalid or empty queue removal is handled safely in the queue implementation.
