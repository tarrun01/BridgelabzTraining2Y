package com.gla.queues;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class SlidingWindowMaximum {
    public static int[] find(int[] values, int k) {
        if (k < 1 || k > values.length) {
            throw new IllegalArgumentException("Window size must be between 1 and the array length");
        }
        int[] maximums = new int[values.length - k + 1];
        Deque<Integer> indices = new ArrayDeque<>();
        for (int i = 0; i < values.length; i++) {
            if (!indices.isEmpty() && indices.peekFirst() <= i - k) indices.removeFirst();
            while (!indices.isEmpty() && values[indices.peekLast()] <= values[i]) {
                indices.removeLast();
            }
            indices.addLast(i);
            if (i >= k - 1) maximums[i - k + 1] = values[indices.peekFirst()];
        }
        return maximums;
    }

    public static void main(String[] args) {
        int[] values = {1, 3, -1, -3, 5, 3, 6, 7};
        System.out.println("Maximums: " + Arrays.toString(find(values, 3)));
    }
}
