# Linked List - BridgeLabz Training 2Y

This branch contains nine Java programs for the Linked List assignment. Each program runs with sample data.

## Folder Structure

```text
Linked-List/
├── README.md
└── src/
    └── com/
        └── gla/
            └── linkedlist/
                ├── StudentRecordManagement.java
                ├── MovieManagementSystem.java
                ├── TaskScheduler.java
                ├── InventoryManagementSystem.java
                ├── LibraryManagementSystem.java
                ├── RoundRobinScheduling.java
                ├── SocialMediaFriendConnections.java
                ├── TextEditorUndoRedo.java
                └── OnlineTicketReservationSystem.java
```

## Programs

1. `StudentRecordManagement.java` - Singly linked list for student records
2. `MovieManagementSystem.java` - Doubly linked list for movie records
3. `TaskScheduler.java` - Circular linked list for tasks
4. `InventoryManagementSystem.java` - Singly linked inventory with merge sort
5. `LibraryManagementSystem.java` - Doubly linked list for library books
6. `RoundRobinScheduling.java` - Circular queue for CPU scheduling
7. `SocialMediaFriendConnections.java` - Singly linked list for users and their friends
8. `TextEditorUndoRedo.java` - Doubly linked text history with a 10-state limit
9. `OnlineTicketReservationSystem.java` - Circular linked list for ticket bookings

## How to Run

```bash
javac -d out src/com/gla/linkedlist/*.java
java -cp out com.gla.linkedlist.StudentRecordManagement
```

Replace `StudentRecordManagement` with any class name from the list above. Insert positions start at 1. The round-robin demo assumes all processes arrive at time 0.
