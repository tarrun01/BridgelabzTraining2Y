package com.gla.linkedlist;

public class MovieManagementSystem {
    private static class Movie {
        String title, director;
        int year;
        double rating;
        Movie next, prev;

        Movie(String title, String director, int year, double rating) {
            this.title = title;
            this.director = director;
            this.year = year;
            this.rating = rating;
        }

        public String toString() {
            return title + " | " + director + " | " + year + " | " + rating;
        }
    }

    private Movie head, tail;
    private int size;

    private void add(int position, Movie movie) {
        if (position < 1 || position > size + 1) {
            throw new IllegalArgumentException("Invalid position");
        }
        if (position == 1) {
            movie.next = head;
            if (head == null) tail = movie;
            else head.prev = movie;
            head = movie;
        } else if (position == size + 1) {
            movie.prev = tail;
            tail.next = movie;
            tail = movie;
        } else {
            Movie next = head;
            for (int i = 1; i < position; i++) next = next.next;
            movie.prev = next.prev;
            movie.next = next;
            next.prev.next = movie;
            next.prev = movie;
        }
        size++;
    }

    private Movie findTitle(String title) {
        for (Movie movie = head; movie != null; movie = movie.next) {
            if (movie.title.equalsIgnoreCase(title)) return movie;
        }
        return null;
    }

    private boolean remove(String title) {
        Movie movie = findTitle(title);
        if (movie == null) return false;
        if (movie.prev == null) head = movie.next;
        else movie.prev.next = movie.next;
        if (movie.next == null) tail = movie.prev;
        else movie.next.prev = movie.prev;
        movie.prev = movie.next = null;
        size--;
        return true;
    }

    private void searchByDirector(String director) {
        for (Movie movie = head; movie != null; movie = movie.next) {
            if (movie.director.equalsIgnoreCase(director)) System.out.println(movie);
        }
    }

    private void searchByRating(double rating) {
        for (Movie movie = head; movie != null; movie = movie.next) {
            if (Double.compare(movie.rating, rating) == 0) System.out.println(movie);
        }
    }

    private boolean updateRating(String title, double rating) {
        Movie movie = findTitle(title);
        if (movie == null) return false;
        movie.rating = rating;
        return true;
    }

    private void display(boolean reverse) {
        Movie movie = reverse ? tail : head;
        while (movie != null) {
            System.out.println(movie);
            movie = reverse ? movie.prev : movie.next;
        }
    }

    public static void main(String[] args) {
        MovieManagementSystem list = new MovieManagementSystem();
        list.add(1, new Movie("Inception", "Christopher Nolan", 2010, 8.8));
        list.add(1, new Movie("Spirited Away", "Hayao Miyazaki", 2001, 8.6));
        list.add(list.size + 1, new Movie("Dunkirk", "Christopher Nolan", 2017, 7.8));
        list.add(2, new Movie("Interstellar", "Christopher Nolan", 2014, 8.7));
        System.out.println("Director search:");
        list.searchByDirector("Christopher Nolan");
        list.updateRating("Interstellar", 8.8);
        System.out.println("Rating search:");
        list.searchByRating(8.8);
        list.remove("Dunkirk");
        System.out.println("Forward:");
        list.display(false);
        System.out.println("Reverse:");
        list.display(true);
    }
}
