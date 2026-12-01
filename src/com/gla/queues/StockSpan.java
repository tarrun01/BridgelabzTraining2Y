package com.gla.queues;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class StockSpan {
    public static int[] calculate(int[] prices) {
        int[] spans = new int[prices.length];
        Deque<Integer> days = new ArrayDeque<>();
        for (int day = 0; day < prices.length; day++) {
            while (!days.isEmpty() && prices[days.peek()] <= prices[day]) days.pop();
            spans[day] = days.isEmpty() ? day + 1 : day - days.peek();
            days.push(day);
        }
        return spans;
    }

    public static void main(String[] args) {
        int[] prices = {100, 80, 60, 70, 60, 75, 85};
        System.out.println("Spans: " + Arrays.toString(calculate(prices)));
    }
}
