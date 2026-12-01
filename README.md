# Stacks, Queues, Hash Maps and Hash Functions - BridgeLabz Training 2Y

This branch contains ten Java programs. Each program runs with sample data.

## Folder Structure

```text
Queues/
├── README.md
└── src/
    └── com/
        └── gla/
            └── queues/
                ├── QueueUsingStacks.java
                ├── RecursiveStackSort.java
                ├── StockSpan.java
                ├── SlidingWindowMaximum.java
                ├── CircularTour.java
                ├── ZeroSumSubarrays.java
                ├── PairWithGivenSum.java
                ├── LongestConsecutiveSequence.java
                ├── CustomHashMap.java
                └── TwoSum.java
```

## Stacks and Queues

1. `QueueUsingStacks.java` - FIFO queue built with two stacks
2. `RecursiveStackSort.java` - Sorts a stack from smallest to largest, top to bottom
3. `StockSpan.java` - Counts consecutive days with prices at or below the current price
4. `SlidingWindowMaximum.java` - Finds the maximum of each window using a deque
5. `CircularTour.java` - Finds a valid starting pump by tracking the fuel balance

## Hash Maps and Hash Functions

1. `ZeroSumSubarrays.java` - Finds every zero-sum range using a prefix-sum map
2. `PairWithGivenSum.java` - Checks whether two values add up to the target
3. `LongestConsecutiveSequence.java` - Finds the longest consecutive run using a hash set
4. `CustomHashMap.java` - Stores integer keys and values using separate chaining
5. `TwoSum.java` - Finds the indices of two values that add up to the target

## How to Run

```bash
javac -d out src/com/gla/queues/*.java
java -cp out com.gla.queues.QueueUsingStacks
```

Replace `QueueUsingStacks` with any class name listed above. Array and pump indices start at 0.
