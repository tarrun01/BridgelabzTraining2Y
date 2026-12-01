package com.gla.queues;

import java.util.ArrayDeque;
import java.util.Deque;

public class RecursiveStackSort {
    public static void sort(Deque<Integer> stack) {
        if (stack.isEmpty()) return;
        int value = stack.pop();
        sort(stack);
        insert(stack, value);
    }

    private static void insert(Deque<Integer> stack, int value) {
        if (stack.isEmpty() || value <= stack.peek()) {
            stack.push(value);
            return;
        }
        int top = stack.pop();
        insert(stack, value);
        stack.push(top);
    }

    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int value : new int[]{5, 2, 4, 2, 1}) stack.push(value);
        sort(stack);
        System.out.println("Sorted from top to bottom: " + stack);
    }
}
