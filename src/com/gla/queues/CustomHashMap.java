package com.gla.queues;

public class CustomHashMap {
    private static class Entry {
        final int key;
        int value;
        Entry next;

        Entry(int key, int value, Entry next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private final Entry[] buckets;

    public CustomHashMap(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
        buckets = new Entry[capacity];
    }

    private int index(int key) {
        return Math.floorMod(key, buckets.length);
    }

    private Entry find(int key) {
        for (Entry entry = buckets[index(key)]; entry != null; entry = entry.next) {
            if (entry.key == key) return entry;
        }
        return null;
    }

    public void put(int key, int value) {
        Entry entry = find(key);
        if (entry != null) {
            entry.value = value;
        } else {
            int bucket = index(key);
            buckets[bucket] = new Entry(key, value, buckets[bucket]);
        }
    }

    public Integer get(int key) {
        Entry entry = find(key);
        return entry == null ? null : entry.value;
    }

    public boolean remove(int key) {
        int bucket = index(key);
        Entry previous = null;
        for (Entry entry = buckets[bucket]; entry != null; entry = entry.next) {
            if (entry.key == key) {
                if (previous == null) buckets[bucket] = entry.next;
                else previous.next = entry.next;
                return true;
            }
            previous = entry;
        }
        return false;
    }

    public static void main(String[] args) {
        CustomHashMap map = new CustomHashMap(4);
        map.put(1, 10);
        map.put(5, 50);
        map.put(-3, 30);
        map.put(5, 55);
        System.out.println("Key 5: " + map.get(5));
        System.out.println("Removed key 1: " + map.remove(1));
        System.out.println("Key 1: " + map.get(1));
        System.out.println("Key -3: " + map.get(-3));
    }
}
