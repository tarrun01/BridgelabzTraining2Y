package com.gla.queues;

public class CircularTour {
    public static int findStart(int[] petrol, int[] distance) {
        if (petrol.length != distance.length) {
            throw new IllegalArgumentException("Each pump needs a petrol and distance value");
        }
        if (petrol.length == 0) return -1;

        int start = 0;
        long balance = 0, total = 0;
        for (int i = 0; i < petrol.length; i++) {
            long surplus = (long) petrol[i] - distance[i];
            balance += surplus;
            total += surplus;
            if (balance < 0) {
                start = i + 1;
                balance = 0;
            }
        }
        return total < 0 ? -1 : start;
    }

    public static void main(String[] args) {
        int[] petrol = {4, 6, 7, 4};
        int[] distance = {6, 5, 3, 5};
        System.out.println("Starting pump index: " + findStart(petrol, distance));
    }
}
