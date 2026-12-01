package com.gla.linkedlist;

public class RoundRobinScheduling {
    private static class Process {
        int id, burstTime, remaining, priority;
        Process next;

        Process(int id, int burstTime, int priority) {
            this.id = id;
            this.burstTime = burstTime;
            this.remaining = burstTime;
            this.priority = priority;
        }
    }

    private Process head, tail;
    private int size;

    private void add(int id, int burstTime, int priority) {
        if (burstTime <= 0) throw new IllegalArgumentException("Burst time must be positive");
        Process process = new Process(id, burstTime, priority);
        if (head == null) head = process;
        else tail.next = process;
        tail = process;
        tail.next = head;
        size++;
    }

    private Process remove(int id) {
        if (head == null) return null;
        Process previous = tail;
        Process process = head;
        do {
            if (process.id == id) {
                if (size == 1) {
                    head = tail = null;
                } else {
                    previous.next = process.next;
                    if (process == head) head = process.next;
                    if (process == tail) tail = previous;
                }
                process.next = null;
                size--;
                return process;
            }
            previous = process;
            process = process.next;
        } while (process != head);
        return null;
    }

    private void display() {
        if (head == null) {
            System.out.println("Queue is empty");
            return;
        }
        Process process = head;
        do {
            System.out.print("P" + process.id + "(" + process.remaining
                + " left, priority " + process.priority + ") ");
            process = process.next;
        } while (process != head);
        System.out.println();
    }

    private void schedule(int quantum) {
        if (quantum <= 0) throw new IllegalArgumentException("Quantum must be positive");
        if (size == 0) {
            display();
            return;
        }
        int count = size;
        int round = 0;
        long time = 0, totalWaiting = 0, totalTurnaround = 0;
        while (head != null) {
            int turns = size;
            for (int i = 0; i < turns; i++) {
                int runTime = Math.min(quantum, head.remaining);
                time += runTime;
                head.remaining -= runTime;
                if (head.remaining == 0) {
                    Process finished = remove(head.id);
                    long waiting = time - finished.burstTime;
                    totalWaiting += waiting;
                    totalTurnaround += time;
                    System.out.println("P" + finished.id + " finished at " + time
                        + " | waiting " + waiting + " | turnaround " + time);
                } else {
                    tail = head;
                    head = head.next;
                }
            }
            System.out.print("Queue after round " + ++round + ": ");
            display();
        }
        System.out.printf("Average waiting time: %.2f%n", (double) totalWaiting / count);
        System.out.printf("Average turnaround time: %.2f%n", (double) totalTurnaround / count);
    }

    public static void main(String[] args) {
        RoundRobinScheduling queue = new RoundRobinScheduling();
        queue.add(1, 5, 2);
        queue.add(2, 3, 1);
        queue.add(3, 1, 3);
        queue.schedule(2);
    }
}
