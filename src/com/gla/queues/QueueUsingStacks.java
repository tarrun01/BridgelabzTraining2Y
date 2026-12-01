package com.gla.queues;

import java.util.ArrayDeque;
import java.util.Deque;

public class QueueUsingStacks {
    private final Deque<Integer> incoming = new ArrayDeque<>();
    private final Deque<Integer> outgoing = new ArrayDeque<>();

    public void enqueue(int value) {
        incoming.push(value);
    }

    public Integer dequeue() {
        moveIfNeeded();
        return outgoing.poll();
    }

    public Integer peek() {
        moveIfNeeded();
        return outgoing.peek();
    }

    public boolean isEmpty() {
        return incoming.isEmpty() && outgoing.isEmpty();
    }

    private void moveIfNeeded() {
        if (outgoing.isEmpty()) {
            while (!incoming.isEmpty()) outgoing.push(incoming.pop());
        }
    }

    public static void main(String[] args) {
        QueueUsingStacks queue = new QueueUsingStacks();
        queue.enqueue(10);
        queue.enqueue(20);
        System.out.println("Removed: " + queue.dequeue());
        queue.enqueue(30);
        System.out.println("Front: " + queue.peek());
        while (!queue.isEmpty()) System.out.println("Removed: " + queue.dequeue());
    }
}
