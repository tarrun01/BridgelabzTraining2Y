package com.gla.queues;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ZeroSumSubarrays {
    public static List<int[]> findAll(int[] values) {
        List<int[]> ranges = new ArrayList<>();
        Map<Long, List<Integer>> positions = new HashMap<>();
        positions.computeIfAbsent(0L, sum -> new ArrayList<>()).add(-1);

        long sum = 0;
        for (int end = 0; end < values.length; end++) {
            sum += values[end];
            List<Integer> previous = positions.computeIfAbsent(sum, key -> new ArrayList<>());
            for (int index : previous) ranges.add(new int[]{index + 1, end});
            previous.add(end);
        }
        return ranges;
    }

    public static void main(String[] args) {
        int[] values = {4, 2, -3, 1, 6, -6};
        for (int[] range : findAll(values)) {
            System.out.println("Start: " + range[0] + ", end: " + range[1]);
        }
    }
}
