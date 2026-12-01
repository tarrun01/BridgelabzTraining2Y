package com.gla.linkedlist;

public class StudentRecordManagement {
    private static class Student {
        int rollNumber, age;
        String name, grade;
        Student next;

        Student(int rollNumber, String name, int age, String grade) {
            this.rollNumber = rollNumber;
            this.name = name;
            this.age = age;
            this.grade = grade;
        }

        public String toString() {
            return rollNumber + " " + name + " " + age + " " + grade;
        }
    }

    private Student head, tail;
    private int size;

    private void add(int position, Student student) {
        if (position < 1 || position > size + 1) {
            throw new IllegalArgumentException("Invalid position");
        }
        if (position == 1) {
            student.next = head;
            head = student;
            if (tail == null) tail = student;
        } else if (position == size + 1) {
            tail.next = student;
            tail = student;
        } else {
            Student previous = head;
            for (int i = 2; i < position; i++) previous = previous.next;
            student.next = previous.next;
            previous.next = student;
        }
        size++;
    }

    private boolean remove(int rollNumber) {
        Student previous = null;
        for (Student student = head; student != null; student = student.next) {
            if (student.rollNumber == rollNumber) {
                if (previous == null) head = student.next;
                else previous.next = student.next;
                if (student == tail) tail = previous;
                student.next = null;
                size--;
                return true;
            }
            previous = student;
        }
        return false;
    }

    private Student search(int rollNumber) {
        for (Student student = head; student != null; student = student.next) {
            if (student.rollNumber == rollNumber) return student;
        }
        return null;
    }

    private boolean updateGrade(int rollNumber, String grade) {
        Student student = search(rollNumber);
        if (student == null) return false;
        student.grade = grade;
        return true;
    }

    private void display() {
        for (Student student = head; student != null; student = student.next) {
            System.out.println(student);
        }
    }

    public static void main(String[] args) {
        StudentRecordManagement list = new StudentRecordManagement();
        list.add(1, new Student(102, "Riya", 19, "B"));
        list.add(1, new Student(101, "Aman", 18, "A"));
        list.add(list.size + 1, new Student(104, "Neha", 19, "B"));
        list.add(3, new Student(103, "Kabir", 18, "C"));
        System.out.println("Found: " + list.search(103));
        list.updateGrade(103, "A");
        list.remove(102);
        list.display();
    }
}
