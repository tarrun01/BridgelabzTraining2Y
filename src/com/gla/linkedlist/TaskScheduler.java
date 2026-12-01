package com.gla.linkedlist;

public class TaskScheduler {
    private static class Task {
        int id, priority;
        String name, dueDate;
        Task next;

        Task(int id, String name, int priority, String dueDate) {
            this.id = id;
            this.name = name;
            this.priority = priority;
            this.dueDate = dueDate;
        }

        public String toString() {
            return id + " " + name + " | priority " + priority + " | due " + dueDate;
        }
    }

    private Task head, tail, current;
    private int size;

    private void add(int position, Task task) {
        if (position < 1 || position > size + 1) {
            throw new IllegalArgumentException("Invalid position");
        }
        if (head == null) {
            head = tail = current = task;
            task.next = task;
        } else if (position == 1) {
            task.next = head;
            head = task;
            tail.next = head;
        } else if (position == size + 1) {
            task.next = head;
            tail.next = task;
            tail = task;
        } else {
            Task previous = head;
            for (int i = 2; i < position; i++) previous = previous.next;
            task.next = previous.next;
            previous.next = task;
        }
        size++;
    }

    private boolean remove(int id) {
        if (head == null) return false;
        Task previous = tail;
        Task task = head;
        do {
            if (task.id == id) {
                if (size == 1) {
                    head = tail = current = null;
                } else {
                    previous.next = task.next;
                    if (task == head) head = task.next;
                    if (task == tail) tail = previous;
                    if (task == current) current = task.next;
                }
                task.next = null;
                size--;
                return true;
            }
            previous = task;
            task = task.next;
        } while (task != head);
        return false;
    }

    private Task viewCurrent() {
        return current;
    }

    private void moveNext() {
        if (current != null) current = current.next;
    }

    private void display() {
        Task task = head;
        for (int i = 0; i < size; i++) {
            System.out.println(task);
            task = task.next;
        }
    }

    private void searchByPriority(int priority) {
        Task task = head;
        for (int i = 0; i < size; i++) {
            if (task.priority == priority) System.out.println(task);
            task = task.next;
        }
    }

    public static void main(String[] args) {
        TaskScheduler list = new TaskScheduler();
        list.add(1, new Task(1, "Read", 2, "2026-12-03"));
        list.add(1, new Task(2, "Submit assignment", 1, "2026-12-02"));
        list.add(list.size + 1, new Task(3, "Practice", 2, "2026-12-04"));
        list.add(2, new Task(4, "Review notes", 1, "2026-12-02"));
        list.display();
        System.out.println("Current: " + list.viewCurrent());
        list.moveNext();
        System.out.println("Next: " + list.viewCurrent());
        list.remove(3);
        System.out.println("Current after removal: " + list.viewCurrent());
        System.out.println("Priority 1:");
        list.searchByPriority(1);
    }
}
