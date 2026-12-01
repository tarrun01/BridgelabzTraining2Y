package com.gla.linkedlist;

public class LibraryManagementSystem {
    private static class Book {
        int id;
        String title, author, genre;
        boolean available;
        Book next, prev;

        Book(int id, String title, String author, String genre, boolean available) {
            this.id = id;
            this.title = title;
            this.author = author;
            this.genre = genre;
            this.available = available;
        }

        public String toString() {
            return id + " " + title + " | " + author + " | " + genre
                + " | " + (available ? "Available" : "Borrowed");
        }
    }

    private Book head, tail;
    private int size;

    private void add(int position, Book book) {
        if (position < 1 || position > size + 1) {
            throw new IllegalArgumentException("Invalid position");
        }
        if (position == 1) {
            book.next = head;
            if (head == null) tail = book;
            else head.prev = book;
            head = book;
        } else if (position == size + 1) {
            book.prev = tail;
            tail.next = book;
            tail = book;
        } else {
            Book next = head;
            for (int i = 1; i < position; i++) next = next.next;
            book.prev = next.prev;
            book.next = next;
            next.prev.next = book;
            next.prev = book;
        }
        size++;
    }

    private Book findById(int id) {
        for (Book book = head; book != null; book = book.next) {
            if (book.id == id) return book;
        }
        return null;
    }

    private boolean remove(int id) {
        Book book = findById(id);
        if (book == null) return false;
        if (book.prev == null) head = book.next;
        else book.prev.next = book.next;
        if (book.next == null) tail = book.prev;
        else book.next.prev = book.prev;
        book.next = book.prev = null;
        size--;
        return true;
    }

    private void searchByTitle(String title) {
        for (Book book = head; book != null; book = book.next) {
            if (book.title.equalsIgnoreCase(title)) System.out.println(book);
        }
    }

    private void searchByAuthor(String author) {
        for (Book book = head; book != null; book = book.next) {
            if (book.author.equalsIgnoreCase(author)) System.out.println(book);
        }
    }

    private boolean updateAvailability(int id, boolean available) {
        Book book = findById(id);
        if (book == null) return false;
        book.available = available;
        return true;
    }

    private void display(boolean reverse) {
        Book book = reverse ? tail : head;
        while (book != null) {
            System.out.println(book);
            book = reverse ? book.prev : book.next;
        }
    }

    private int count() {
        return size;
    }

    public static void main(String[] args) {
        LibraryManagementSystem list = new LibraryManagementSystem();
        list.add(1, new Book(1, "Matilda", "Roald Dahl", "Fiction", true));
        list.add(1, new Book(2, "The Hobbit", "J.R.R. Tolkien", "Fantasy", true));
        list.add(list.size + 1, new Book(3, "Animal Farm", "George Orwell", "Satire", true));
        list.add(2, new Book(4, "The BFG", "Roald Dahl", "Fantasy", true));
        System.out.println("Title search:");
        list.searchByTitle("Matilda");
        list.updateAvailability(1, false);
        System.out.println("Author search:");
        list.searchByAuthor("Roald Dahl");
        list.remove(3);
        System.out.println("Forward:");
        list.display(false);
        System.out.println("Reverse:");
        list.display(true);
        System.out.println("Total books: " + list.count());
    }
}
