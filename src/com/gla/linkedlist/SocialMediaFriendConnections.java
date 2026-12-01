package com.gla.linkedlist;

import java.util.ArrayList;

public class SocialMediaFriendConnections {
    private static class User {
        int id, age;
        String name;
        ArrayList<Integer> friends = new ArrayList<>();
        User next;

        User(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }

        public String toString() {
            return id + " " + name + " " + age;
        }
    }

    private User head, tail;

    private boolean addUser(int id, String name, int age) {
        if (searchById(id) != null) return false;
        User user = new User(id, name, age);
        if (head == null) head = user;
        else tail.next = user;
        tail = user;
        return true;
    }

    private User searchById(int id) {
        for (User user = head; user != null; user = user.next) {
            if (user.id == id) return user;
        }
        return null;
    }

    private void searchByName(String name) {
        for (User user = head; user != null; user = user.next) {
            if (user.name.equalsIgnoreCase(name)) System.out.println(user);
        }
    }

    private boolean addFriend(int firstId, int secondId) {
        User first = searchById(firstId);
        User second = searchById(secondId);
        if (first == null || second == null || first == second || first.friends.contains(secondId)) {
            return false;
        }
        first.friends.add(secondId);
        second.friends.add(firstId);
        return true;
    }

    private boolean removeFriend(int firstId, int secondId) {
        User first = searchById(firstId);
        User second = searchById(secondId);
        if (first == null || second == null || !first.friends.remove(Integer.valueOf(secondId))) {
            return false;
        }
        second.friends.remove(Integer.valueOf(firstId));
        return true;
    }

    private void mutualFriends(int firstId, int secondId) {
        User first = searchById(firstId);
        User second = searchById(secondId);
        if (first == null || second == null) return;
        for (int id : first.friends) {
            if (second.friends.contains(id)) System.out.println(searchById(id));
        }
    }

    private void displayFriends(int id) {
        User user = searchById(id);
        if (user == null) return;
        for (int friendId : user.friends) System.out.println(searchById(friendId));
    }

    private void displayFriendCounts() {
        for (User user = head; user != null; user = user.next) {
            System.out.println(user.name + ": " + user.friends.size());
        }
    }

    public static void main(String[] args) {
        SocialMediaFriendConnections network = new SocialMediaFriendConnections();
        network.addUser(1, "Aman", 18);
        network.addUser(2, "Riya", 19);
        network.addUser(3, "Kabir", 18);
        network.addFriend(1, 2);
        network.addFriend(1, 3);
        network.addFriend(2, 3);
        System.out.println("Search by ID: " + network.searchById(2));
        System.out.println("Search by name:");
        network.searchByName("Kabir");
        System.out.println("Mutual friends of users 1 and 2:");
        network.mutualFriends(1, 2);
        network.removeFriend(1, 3);
        System.out.println("Friends of user 1:");
        network.displayFriends(1);
        System.out.println("Friend counts:");
        network.displayFriendCounts();
    }
}
