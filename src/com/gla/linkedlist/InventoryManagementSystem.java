package com.gla.linkedlist;

import java.util.Comparator;

public class InventoryManagementSystem {
    private static class Item {
        int id, quantity;
        String name;
        double price;
        Item next;

        Item(int id, String name, int quantity, double price) {
            this.id = id;
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }

        public String toString() {
            return id + " " + name + " | quantity " + quantity + " | price " + price;
        }
    }

    private Item head, tail;
    private int size;

    private void add(int position, Item item) {
        if (position < 1 || position > size + 1) {
            throw new IllegalArgumentException("Invalid position");
        }
        if (position == 1) {
            item.next = head;
            head = item;
            if (tail == null) tail = item;
        } else if (position == size + 1) {
            tail.next = item;
            tail = item;
        } else {
            Item previous = head;
            for (int i = 2; i < position; i++) previous = previous.next;
            item.next = previous.next;
            previous.next = item;
        }
        size++;
    }

    private boolean remove(int id) {
        Item previous = null;
        for (Item item = head; item != null; item = item.next) {
            if (item.id == id) {
                if (previous == null) head = item.next;
                else previous.next = item.next;
                if (item == tail) tail = previous;
                item.next = null;
                size--;
                return true;
            }
            previous = item;
        }
        return false;
    }

    private Item searchById(int id) {
        for (Item item = head; item != null; item = item.next) {
            if (item.id == id) return item;
        }
        return null;
    }

    private void searchByName(String name) {
        for (Item item = head; item != null; item = item.next) {
            if (item.name.equalsIgnoreCase(name)) System.out.println(item);
        }
    }

    private boolean updateQuantity(int id, int quantity) {
        Item item = searchById(id);
        if (item == null) return false;
        item.quantity = quantity;
        return true;
    }

    private double totalValue() {
        double total = 0;
        for (Item item = head; item != null; item = item.next) {
            total += item.price * item.quantity;
        }
        return total;
    }

    private void sort(boolean byName, boolean ascending) {
        Comparator<Item> order = byName
            ? Comparator.comparing(item -> item.name, String.CASE_INSENSITIVE_ORDER)
            : Comparator.comparingDouble(item -> item.price);
        if (!ascending) order = order.reversed();
        head = mergeSort(head, order);
        tail = head;
        while (tail != null && tail.next != null) tail = tail.next;
    }

    private Item mergeSort(Item first, Comparator<Item> order) {
        if (first == null || first.next == null) return first;
        Item middle = first;
        Item fast = first.next;
        while (fast != null && fast.next != null) {
            middle = middle.next;
            fast = fast.next.next;
        }
        Item second = middle.next;
        middle.next = null;
        return merge(mergeSort(first, order), mergeSort(second, order), order);
    }

    private Item merge(Item left, Item right, Comparator<Item> order) {
        Item dummy = new Item(0, "", 0, 0);
        Item last = dummy;
        while (left != null && right != null) {
            if (order.compare(left, right) <= 0) {
                last.next = left;
                left = left.next;
            } else {
                last.next = right;
                right = right.next;
            }
            last = last.next;
        }
        last.next = left == null ? right : left;
        return dummy.next;
    }

    private void display() {
        for (Item item = head; item != null; item = item.next) System.out.println(item);
    }

    public static void main(String[] args) {
        InventoryManagementSystem list = new InventoryManagementSystem();
        list.add(1, new Item(1, "Notebook", 4, 45));
        list.add(1, new Item(2, "Pen", 10, 15));
        list.add(list.size + 1, new Item(3, "Eraser", 6, 8));
        list.add(2, new Item(4, "Pencil", 8, 10));
        System.out.println("Found by ID: " + list.searchById(2));
        list.updateQuantity(2, 12);
        System.out.println("Found by name:");
        list.searchByName("pen");
        list.remove(4);
        System.out.printf("Total value: %.2f%n", list.totalValue());
        System.out.println("By name, ascending:");
        list.sort(true, true);
        list.display();
        System.out.println("By price, descending:");
        list.sort(false, false);
        list.display();
    }
}
