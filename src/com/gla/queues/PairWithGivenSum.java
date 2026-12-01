package com.gla.queues;

public class PairWithGivenSum {
    public static boolean exists(int[] values, int target) {
        return TwoSum.find(values, target).length == 2;
    }

    public static void main(String[] args) {
        int[] values = {8, 3, 5, -2};
        System.out.println("Pair for 6 exists: " + exists(values, 6));
        System.out.println("Pair for 20 exists: " + exists(values, 20));
    }
}
