package com.gla.queues;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static int[] find(int[] values, int target) {
        Map<Long, Integer> indices = new HashMap<>();
        for (int i = 0; i < values.length; i++) {
            long complement = (long) target - values[i];
            Integer previous = indices.get(complement);
            if (previous != null) return new int[]{previous, i};
            indices.putIfAbsent((long) values[i], i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        int[] values = {2, 7, 11, 15};
        System.out.println("Pair indices: " + Arrays.toString(find(values, 9)));
    }
}
