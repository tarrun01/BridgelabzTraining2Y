package com.gla.queues;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {
    public static int length(int[] values) {
        Set<Integer> numbers = new HashSet<>();
        for (int value : values) numbers.add(value);

        int longest = 0;
        for (int value : numbers) {
            if (value != Integer.MIN_VALUE && numbers.contains(value - 1)) continue;
            int end = value;
            int length = 1;
            while (end != Integer.MAX_VALUE && numbers.contains(end + 1)) {
                end++;
                length++;
            }
            longest = Math.max(longest, length);
        }
        return longest;
    }

    public static void main(String[] args) {
        int[] values = {100, 4, 200, 1, 3, 2, 2};
        System.out.println("Longest sequence length: " + length(values));
    }
}
